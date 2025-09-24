package br.com.fiap.supply.domain.repository;
import br.com.fiap.supply.domain.model.Item;
import java.util.*;
public interface ItemRepository {
    Optional<Item> findById(int id);
    List<Item> findAll();
    void save(Item i);
    void update(Item i);
    void delete(int id);
}