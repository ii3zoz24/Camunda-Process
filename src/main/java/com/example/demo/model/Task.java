package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.DialectOverride;
import org.hibernate.annotations.Where;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "task")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Audited
@Where(clause = "\"deleted\" != 'true'")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "instance_id", nullable = false)
    private String instanceId;
    private String name;
    private String status;
    @Column(nullable = false)
    private boolean deleted = false;


    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "users")
    @JsonBackReference
    private User user;
}
