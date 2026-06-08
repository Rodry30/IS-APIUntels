package pe.edu.untels.apiuntels.servicesinterfaces;

import pe.edu.untels.apiuntels.entities.Provider;

import java.util.List;
import java.util.Optional;

public interface IProviderService {
    public List<Provider>list();
    public Provider insert(Provider p);
    public Provider listId(int id);

}
