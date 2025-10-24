package com.ffucks.service

import com.ffucks.entity.User
import com.ffucks.repository.UserRepository
import org.springframework.stereotype.Service
import scala.jdk.CollectionConverters._

@Service
class UserService(val userRepository: UserRepository):

    def findAll(): List[User] = userRepository.findAll().asScala.toList

    def save(user: User): User = userRepository.save(user)
