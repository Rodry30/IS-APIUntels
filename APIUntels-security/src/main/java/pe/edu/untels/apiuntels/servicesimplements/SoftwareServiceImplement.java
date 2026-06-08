package pe.edu.untels.apiuntels.servicesimplements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.untels.apiuntels.entities.Provider;
import pe.edu.untels.apiuntels.entities.Software;
import pe.edu.untels.apiuntels.repositories.ISoftwareRepository;
import pe.edu.untels.apiuntels.servicesinterfaces.iSoftwareService;

import java.util.List;
import java.util.Optional;

@Service
public class SoftwareServiceImplement implements iSoftwareService {
    @Autowired
    private ISoftwareRepository sR;


    @Override
    public List<Software> list() {
        return sR.findAll();
    }

    @Override
    public Software insert(Software s) {
        return sR.save(s);
    }

    @Override
    public Optional<Software> listId(int id) {
        return sR.findById(id);
    }

    @Override
    public void edit(Software s) {
            sR.save(s);
    }

    @Override
    public void delete(int id) {
        sR.deleteById(id);
    }

    @Override
    public List<Software> buscarPorProveedor(String nameProvider) {
        return sR.findByProviderNameProvider(nameProvider);
    }
}
