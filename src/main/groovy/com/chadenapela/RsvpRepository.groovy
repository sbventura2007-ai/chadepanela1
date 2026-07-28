package com.chadenapela

import org.springframework.data.jpa.repository.JpaRepository

interface RsvpRepository extends JpaRepository<Rsvp, Long> {
}