package com.example.RegisterPracticing.stock

import com.example.RegisterPracticing.cafeteria.entity.Cafeteria
import com.example.RegisterPracticing.items.Item
import com.example.RegisterPracticing.role.entity.Role
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import java.math.BigDecimal
import jakarta.persistence.UniqueConstraint

@Entity
@Table(
    name = "stock",
    uniqueConstraints = [UniqueConstraint(columnNames = ["cafeteria_id", "item_id"])]
)
class Stock(

    @Id
    @GeneratedValue(GenerationType.IDENTITY)
    val id : Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cafeteria_id", nullable = false)
    var cafeteria : Cafeteria,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false)
    var item : Item,

    @Column(nullable = false)
    var quantity : Int

    )