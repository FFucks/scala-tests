package com.ffucks.entity

import jakarta.persistence.*


@Entity
@Table(name = "user")
case class User(@Id
               @GeneratedValue(strategy = GenerationType.IDENTITY)
               var id: java.lang.Long = null,
               var name: String = "",
               var email: String = "")
