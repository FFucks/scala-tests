package com.ffucks.controller

import com.ffucks.entity.User
import com.ffucks.service.UserService
import org.springframework.web.bind.annotation.{GetMapping, PostMapping, RequestBody, RequestMapping, RestController}
import scala.jdk.CollectionConverters._

@RestController
@RequestMapping("/api/user")
class UserController(val userService: UserService):

    @GetMapping
    def getAll(): java.util.List[User] =
        java.util.List.copyOf(userService.findAll().asJava)

    @PostMapping
    def create(@RequestBody user: User): User =
        userService.save(user)