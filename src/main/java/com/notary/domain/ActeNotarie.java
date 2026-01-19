package com.notary.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActeNotarie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String typeActe; // Vente, Succession, etc.

    private LocalDateTime dateCreation = LocalDateTime.now();

    private String description;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    public ActeNotarie(Long id, String typeActe, LocalDateTime dateCreation, String description, Client client) {
        this.id = id;
        this.typeActe = typeActe;
        this.dateCreation = dateCreation;
        this.description = description;
        this.client = client;
    }
}
