package com.chadenapela

import jakarta.persistence.*

@Entity
class Rsvp {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id

    String guestName
    Integer companionsCount
    String phone
    String confirmationDate
}