package com.example.vendr.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class LocationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(updatable = true, nullable = false)
    private Double longitude;


    @Column(updatable = true, nullable = false)
    private Double latitude;

    @OneToOne
    @JoinColumn( name = "user_id")
    @JsonBackReference
    private UserEntity userEntity;


}
