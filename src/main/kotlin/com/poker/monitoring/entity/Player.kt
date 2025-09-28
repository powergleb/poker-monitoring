package com.poker.monitoring.entity

import jakarta.persistence.*

@Entity
@Table(name = "players", schema = "poker")
data class Player(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long,

    @Column(nullable = false)
    val name: String,

    @OneToOne
    @JoinColumn(name = "id")
    val user: User,

    @ManyToOne
    @JoinColumn(name = "tournament_id")
    val tournament: Tournament
)
