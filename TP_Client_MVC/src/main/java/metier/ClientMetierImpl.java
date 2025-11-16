package metier;

import dao.DaoClientImpl;
import dao.IDaoClient;
import model.Client;

import java.util.List;

public class ClientMetierImpl implements IClientMetier {

    IDaoClient dao = new DaoClientImpl();

    @Override
    public Client addClient(Client c) { return dao.save(c); }

    @Override
    public List<Client> getAllClients() { return dao.findAll(); }

    @Override
    public List<Client> searchClients(String kw) { return dao.search(kw); }

    @Override
    public Client getClient(int id) { return dao.getById(id); }

    @Override
    public Client updateClient(Client c) { return dao.update(c); }

    @Override
    public boolean deleteClient(int id) { return dao.delete(id); }
}
