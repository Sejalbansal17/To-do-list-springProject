package com.example.to_do;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class service {
    private final repo rp;

    public service(repo rp) {
        this.rp = rp;
    }
    public List<todo> getAll() {
        return rp.findAll();
    }

    public void deleteId(long id) {
         rp.deleteById(id);
    }

    public void newsave(todo td) {
        rp.save(td);
    }

    public todo getById(long id) {
        return rp.findById(id).orElse(null);
    }
}
