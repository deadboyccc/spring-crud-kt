package dev.dead.springcrudkt

import org.springframework.stereotype.Service
import java.util.UUID

@Service

class UserServiceImpl (val userRepository: UserRepository) : UserService {
    override fun getAll(): List<User> {
        return userRepository.findAll().map { it }

    }

    override fun getById(id: UUID): User? {
        return userRepository.findById(id).orElseGet {null}

    }
}