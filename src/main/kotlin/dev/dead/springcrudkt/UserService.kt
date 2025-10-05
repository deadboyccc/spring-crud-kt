package dev.dead.springcrudkt

import java.util.UUID

interface UserService {
    fun getAll(): List<User>
    fun getById(id: UUID): User?
}