package btvn.it211_ss20_ex4.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student_tokens")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String tokenString;

    @Column(columnDefinition = "TEXT")
    private String accessToken;

    private Boolean isRevoked;

    private Boolean isExpired;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;
}