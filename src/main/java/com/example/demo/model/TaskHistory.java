package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "task_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
//@Where(clause = "\"Deleted\" != 'true'")
public class TaskHistory {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private long id;
        @Column(name = "original_task_id", nullable = false)
        private long OriginalTaskId;
        private String OriginalTaskInstanceId;
        private String name;
        private String status;

        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "users")
        @JsonBackReference
        private User user;

        private LocalDateTime completedAt;
}
