package pe.edu.untels.apiuntels.servicesimplements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.untels.apiuntels.entities.Provider;
import pe.edu.untels.apiuntels.repositories.IProviderRepository;
import pe.edu.untels.apiuntels.servicesinterfaces.IProviderService;

import java.util.List;
import java.util.Optional;

@Service
public class ProviderServiceImplement implements IProviderService {
    @Autowired
    private IProviderRepository provR;

    @Override
    public List<Provider> list() {
        return provR.findAll();
    }

    @Override
    public Provider insert(Provider p) {
        return provR.save(p);
    }

    @Override
    public Provider listId(int id) {
        return provR.findById(id)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado con id: " + id));
        //  ↑ ya no devuelve Optional, lanza excepción si no existe
    }
}
