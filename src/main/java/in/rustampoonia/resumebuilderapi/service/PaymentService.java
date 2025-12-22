package in.rustampoonia.resumebuilderapi.service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import in.rustampoonia.resumebuilderapi.document.Payment;
import in.rustampoonia.resumebuilderapi.document.User;
import in.rustampoonia.resumebuilderapi.dto.AuthResponse;
import in.rustampoonia.resumebuilderapi.repository.PaymentRepository;
import in.rustampoonia.resumebuilderapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static in.rustampoonia.resumebuilderapi.util.AppConstants.PREMIUM;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final PaymentRepository paymentRepository;

    private final AuthService authService;

    private final UserRepository userRepository;

    @Value("${razorpay.key.id}")
    private String razorpayKeyId;
    @Value("${razorpay.key.secret}")
    private String razorpayKeySecret;

    public Payment createOrder(Object principal, String planType) throws RazorpayException {

        AuthResponse authResponse = authService.getProfile(principal);

        RazorpayClient razorpayClient = new RazorpayClient(razorpayKeyId,razorpayKeySecret);

        int amount = 99000;
        String currency ="INR";
        String receipt = PREMIUM+"_"+ UUID.randomUUID().toString().substring(8);

        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount",amount);
        orderRequest.put("currency",currency);
        orderRequest.put("receipt",receipt);

        Order razorpayOrder = razorpayClient.orders.create(orderRequest);

        Payment newPayment = Payment.builder()
                        .userId(authResponse.getId())
                        .razorpayOrderId(razorpayOrder.get("id"))
                        .amount(amount)
                        .currency(currency)
                        .planType(planType)
                        .status("created")
                        .receipt(receipt)
                        .build();

        return paymentRepository.save(newPayment);
    }

    public boolean verifyPayment(String razorpayOrderId, String razorpayPaymentId, String razorpaySignature) throws RazorpayException {
    try {
        JSONObject attributes = new JSONObject();
        attributes.put("razorpay_order_id", razorpayOrderId);
        attributes.put("razorpay_payment_id", razorpayPaymentId);
        attributes.put("razorpay_signature", razorpaySignature);

        boolean isValidSignature = Utils.verifyPaymentSignature(attributes, razorpayKeySecret);

        if (isValidSignature) {
            //  Updating the payment status
            Payment payment = paymentRepository.findByRazorpayPaymentId(razorpayOrderId).orElseThrow(() -> new RuntimeException("Payment not found"));

            payment.setRazorpayPaymentId(razorpayPaymentId);
            payment.setRazorpaySignature(razorpaySignature);
            payment.setStatus("paid");

            paymentRepository.save(payment);

            //Updating the user subscription
            upgradeUserSubscription(payment.getUserId(), payment.getPlanType());

            return true;
        }
        return false;
    }
    catch(Exception e){
        log.error("Error during verify Payment :",e);
        return false;
        }
    }

    private void upgradeUserSubscription(String userId, String planType) {
        User existingUser = userRepository.findById(userId)
                .orElseThrow(()-> new UsernameNotFoundException("User not found"));

        existingUser.setSubscriptionPlan(planType);
        userRepository.save(existingUser);
        log.info("User {} upgrades to {} plan", existingUser.getName(),existingUser.getSubscriptionPlan());
    }

    public List<Payment> getUserPaymentHistory(Object principal) {
         AuthResponse authResponse = authService.getProfile(principal);

         return paymentRepository.findByUserIdOrderByCreatedAtDesc(authResponse.getId());
    }

    public Payment getPaymentDetails(String orderId) {
       Payment payment =  paymentRepository.findByRazorpayOrderId(orderId).orElseThrow(() -> new RuntimeException("Payment not found"));

       return payment;
    }
}
