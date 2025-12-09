package in.rustampoonia.resumebuilderapi.repository;

import in.rustampoonia.resumebuilderapi.document.Resume;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResumeRepository extends MongoRepository<Resume , String> {

}
