package com.poker.monitoring.entity

import jakarta.persistence.*


@Entity
@Table(name = "tournaments", schema = "poker")
data class Tournament(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long,

    @Column(nullable = false)
    val name: String,

    @OneToMany(mappedBy = "tournament")
    val players: List<Player> = mutableListOf(),

    @OneToOne(mappedBy = "tournament")
    val levelConfig: LevelConfig
)
