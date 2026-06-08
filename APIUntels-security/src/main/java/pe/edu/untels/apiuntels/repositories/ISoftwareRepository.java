package pe.edu.untels.apiuntels.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.untels.apiuntels.entities.Software;

import java.util.List;

@Repository
public interface ISoftwareRepository extends JpaRepository<Software, Integer> {
    public List<Software> findByProviderNameProvider(String nameProvider);
}
