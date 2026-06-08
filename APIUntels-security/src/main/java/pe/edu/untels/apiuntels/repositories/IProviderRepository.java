package pe.edu.untels.apiuntels.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.untels.apiuntels.entities.Provider;

import java.util.List;
@Repository
public interface IProviderRepository extends JpaRepository<Provider,Integer> {
}
