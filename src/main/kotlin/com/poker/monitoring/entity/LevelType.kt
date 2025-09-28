package com.poker.monitoring.entity

import jakarta.persistence.*


@Entity
@Table(name = "level_types", schema = "poker")
data class LevelType(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long,

    @Column(nullable = false)
    val type: String,
)