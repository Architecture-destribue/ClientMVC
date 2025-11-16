package dao;

import java.util.List;
import model.Client;

public interface IDaoClient {
    Client save(Client c);
    List<Client> findAll();
    List<Client> search(String kw);
    Client update(Client c);
    boolean delete(int id);
    Client getById(int id);
}
