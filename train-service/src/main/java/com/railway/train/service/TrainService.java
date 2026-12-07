
package com.railway.train.service;

import com.railway.train.entity.Route;
import com.railway.train.entity.Station;
import com.railway.train.entity.Train;
import com.railway.train.repository.RouteRepository;
import com.railway.train.repository.StationRepository;
import com.railway.train.repository.TrainRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainService {

    @Autowired
    private TrainRepository trainRepository;

    @Autowired
    private StationRepository stationRepository;

    @Autowired
    private RouteRepository routeRepository;

    public List<Train> getAllTrains() {
        return trainRepository.findAll();
    }

    public Train saveTrain(Train train) {
        return trainRepository.save(train);
    }

    public List<Route> findTrainsBetweenStations(
            String sourceCode,
            String destinationCode) {

        Station source = stationRepository
                .findByCodeIgnoreCase(sourceCode)
                .orElseThrow(() -> new RuntimeException(
                        "Source station not found: " + sourceCode));

        Station destination = stationRepository
                .findByCodeIgnoreCase(destinationCode)
                .orElseThrow(() -> new RuntimeException(
                        "Destination station not found: " + destinationCode));

        return routeRepository.findBySourceStationAndDestinationStation(
                source, destination);
    }

    public Station saveStation(Station station) {
        return stationRepository.save(station);
    }

    public Route saveRoute(Route route) {
        return routeRepository.save(route);
    }
}
