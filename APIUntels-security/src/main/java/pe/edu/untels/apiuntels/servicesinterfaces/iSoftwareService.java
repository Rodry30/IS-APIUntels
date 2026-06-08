package pe.edu.untels.apiuntels.servicesinterfaces;

import pe.edu.untels.apiuntels.entities.Provider;
import pe.edu.untels.apiuntels.entities.Software;

import java.util.List;
import java.util.Optional;

public interface iSoftwareService {
    public List<Software> list();
    public Software insert(Software s);
    public Optional<Software> listId(int id);
    public void edit(Software s);
    public void delete(int id);
    public List<Software> buscarPorProveedor(String nameProvider);

}
