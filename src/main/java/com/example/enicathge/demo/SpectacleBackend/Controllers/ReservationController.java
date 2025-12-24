package com.example.enicathge.demo.SpectacleBackend.Controllers;


import com.example.enicathge.demo.SpectacleBackend.DTO.ReservationDTO;
import com.example.enicathge.demo.SpectacleBackend.Models.Client;
import com.example.enicathge.demo.SpectacleBackend.Models.Reservation;
import com.example.enicathge.demo.SpectacleBackend.Models.Spectacle;
import com.example.enicathge.demo.SpectacleBackend.Repositories.ClientRepository;
import com.example.enicathge.demo.SpectacleBackend.Repositories.ReservationRepository;


import com.example.enicathge.demo.SpectacleBackend.Repositories.SpectacleRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private SpectacleRepository spectacleRepository;

    @GetMapping
    public List<ReservationDTO> getAllReservations() {
        return reservationRepository.findAll()
                .stream()
                .map(ReservationDTO::new)
                .collect(Collectors.toList());
    }
    @GetMapping("/user/{id}")
    public List<ReservationDTO> getAllReservationsByUserId(@PathVariable Long id) {
        return reservationRepository.findByClientId(id)
                .stream()
                .map(ReservationDTO::new)
                .collect(Collectors.toList());
    }


    @GetMapping("/{id}")
    public ReservationDTO getReservationById(@PathVariable Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found with id: " + id));
        return new ReservationDTO(reservation);
    }

    @PostMapping
    public ResponseEntity<?> createReservation(@Valid @RequestBody ReservationDTO reservationDTO) {
        try {
            Reservation reservation = new Reservation();
            reservation.setNbPlaces(reservationDTO.getNbPlaces());
            reservation.setDateReservation(LocalDate.now()); // Date actuelle

            Client client = clientRepository.findById(reservationDTO.getClientId().getId_client())
                    .orElseThrow(() -> new RuntimeException("Client non trouvé"));
            reservation.setClient(client);

            Spectacle spectacle = spectacleRepository.findById(reservationDTO.getSpectacleId().getId())
                    .orElseThrow(() -> new RuntimeException("Spectacle non trouvé"));
            reservation.setSpectacle(spectacle);

            reservation.setCategorie(reservationDTO.getCategorie());
            reservation.setPrixUnitaire(reservationDTO.getPrixUnitaire());
            reservation.setPrixTotal(reservationDTO.getPrixTotal());
            reservation.setStatutPaiement(reservationDTO.getStatutPaiement());

            Reservation saved = reservationRepository.save(reservation);
            return ResponseEntity.ok(new ReservationDTO(saved));

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ReservationDTO updateReservation(@PathVariable Long id, @RequestBody ReservationDTO dto) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        reservation.setNbPlaces(dto.getNbPlaces());
        reservation.setDateReservation(dto.getDateReservation());

        Client client = clientRepository.findById(dto.getClientId().getId_client())
                .orElseThrow(() -> new RuntimeException("Client not found"));
        reservation.setClient(client);

        Spectacle spectacle = spectacleRepository.findById(dto.getSpectacleId().getId())
                .orElseThrow(() -> new RuntimeException("Spectacle not found"));
        reservation.setSpectacle(spectacle);

        return new ReservationDTO(reservationRepository.save(reservation));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
        reservationRepository.delete(reservation);
        return ResponseEntity.noContent().build();
    }
}

