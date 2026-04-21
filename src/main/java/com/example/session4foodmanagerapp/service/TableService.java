package com.example.session4foodmanagerapp.service;

import com.example.session4foodmanagerapp.model.DiningTable;
import com.example.session4foodmanagerapp.repository.TableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TableService {

    @Autowired
    private TableRepository tableRepository;

    public List<DiningTable> searchTables(Integer minCapacity) {
        if (minCapacity == null) return tableRepository.findAll();
        if (minCapacity < 0) {
            throw new IllegalArgumentException("Sức chứa không được là số âm.");
        }
        return tableRepository.findByCapacity(minCapacity);
    }

    public DiningTable getTableDetails(Integer id) {
        DiningTable table = tableRepository.findById(id);
        if (table == null) throw new RuntimeException("Không tìm thấy bàn!");
        return table;
    }

    public void toggleStatus(Integer id) {
        DiningTable table = getTableDetails(id);
        table.setOccupied(!table.isOccupied());
    }

    public void deleteTable(Integer id) {
        DiningTable table = getTableDetails(id);
        if (table.isOccupied()) {
            throw new IllegalStateException("Cảnh báo: Không thể xóa bàn đang có khách!");
        }
        tableRepository.remove(table);
    }
}