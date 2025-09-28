package com.poker.monitoring.entity

import jakarta.persistence.*


@Entity
@Table(name = "levels", schema = "poker")
data class Level(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long,

    @Column(nullable = true)
    val duration: Long,

    @Column(nullable = true)
    val bigBlind: Long,

    @Column(nullable = true)
    val smallBlind: Long,

    @Column(nullable = true)
    val ante: Long,

    @Column(nullable = true)
    val position: Int,

    @ManyToOne
    @JoinColumn(name = "level_config_id")
    val levelConfig: LevelConfig

)