package metier;

import model.Client;
import java.util.List;

public interface IClientMetier {
    Client addClient(Client c);
    List<Client> getAllClients();
    List<Client> searchClients(String kw);
    Client getClient(int id);
    Client updateClient(Client c);
    boolean deleteClient(int id);
}
