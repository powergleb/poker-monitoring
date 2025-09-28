package com.poker.monitoring.entity

import jakarta.persistence.*

@Entity
@Table(name = "users", schema = "adm")
data class User(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long,

    @Column(nullable = false)
    val username: String,

    @Column(nullable = false)
    val email: String,

    @Column(nullable = false)
    val password: String,

    @OneToMany(mappedBy = "role")
    val roles: List<Role> = mutableListOf(),
)