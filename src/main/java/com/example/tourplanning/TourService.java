package com.example.tourplanning;


import com.example.tourplanning.Tour;
import com.example.tourplanning.TourRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TourService {
    private final TourRepository repo;

    public TourService(TourRepository repo) {
        this.repo = repo;
    }

    public List<Tour> listAll() {
        return repo.findAll();
    }

    public Tour save(Tour tour) {
        return repo.save(tour);
    }

    public Optional<Tour> getById(Long id) {
        return repo.findById(id);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
