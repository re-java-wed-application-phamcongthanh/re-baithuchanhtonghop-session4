package com.example.session4foodmanagerapp.repository;

import com.example.session4foodmanagerapp.model.DiningTable;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class TableRepository {
    private List<DiningTable> tables;

    public TableRepository() {
        tables = new ArrayList<>();
        tables.add(new DiningTable(1, "Bàn T1", 2, false));
        tables.add(new DiningTable(2, "Bàn T2", 4, true));
        tables.add(new DiningTable(3, "Bàn VIP 1", 10, false));
    }

    public List<DiningTable> findAll() { return tables; }

    public DiningTable findById(Integer id) {
        return tables.stream().filter(t -> t.getId().equals(id)).findFirst().orElse(null);
    }

    public List<DiningTable> findByCapacity(Integer capacity) {
        return tables.stream().filter(t -> t.getCapacity() >= capacity).collect(Collectors.toList());
    }

    public void remove(DiningTable table) { tables.remove(table); }
}