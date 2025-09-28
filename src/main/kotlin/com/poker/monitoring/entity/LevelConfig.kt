package com.poker.monitoring.entity

import jakarta.persistence.*

@Entity
@Table(name = "level_configs", schema = "poker")
data class LevelConfig(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long,

    @OneToMany(mappedBy = "levelConfig")
    val levels: List<Level> = mutableListOf(),

    @OneToOne
    @JoinColumn(name = "tournament_id")
    val tournament: Tournament
)
