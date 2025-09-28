package com.poker.monitoring.entity

import jakarta.persistence.*

@Entity
@Table(name = "roles", schema = "adm")
data class Role(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long,

    @Column(nullable = false)
    val role: String
)