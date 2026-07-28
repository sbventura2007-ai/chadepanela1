package com.chadenapela

import org.springframework.data.jpa.repository.JpaRepository

interface GiftRepository extends JpaRepository<Gift, Long> {
    List<Gift> findByReservedTrue()
}