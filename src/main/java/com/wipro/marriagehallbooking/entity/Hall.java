package com.wipro.marriagehallbooking.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Data;

@Data
@Entity
@Table(name = "hall")
public class Hall {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long hallId;

        private String name;
        private String location;
        private Integer capacity;
    }

