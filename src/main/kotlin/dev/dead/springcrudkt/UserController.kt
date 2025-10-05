package dev.dead.springcrudkt

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/users")
class UserController(val userService: UserService) {
    @GetMapping
    fun getAllUser(): ResponseEntity<List<User>> = userService.getAll().let { ResponseEntity.ok(it) }
    @GetMapping("/{id}")
    fun getUserById(@PathVariable("id") id: UUID): ResponseEntity<User?> =
        userService.getById(id).let { ResponseEntity.ok(it) }
}