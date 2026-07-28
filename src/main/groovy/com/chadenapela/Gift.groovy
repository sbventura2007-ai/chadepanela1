package com.chadenapela

import jakarta.persistence.*

@Entity
class Gift {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id

    String name
    @Column(length = 1000)
    String description
    String imageUrl
    Boolean reserved = false
    String reservedBy
    @Column(length = 1000)
    String message
    String reservationDate
}