package dev.dead.springcrudkt

import jakarta.transaction.Transactional
import org.slf4j.LoggerFactory
import org.springframework.boot.context.event.ApplicationReadyEvent
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component
import java.lang.Thread.sleep
import java.util.UUID
import kotlin.concurrent.thread
import kotlin.random.Random

@Component
 class UserLoader(val userRepo: UserRepository) {
    companion object
    {
        private val log = LoggerFactory.getLogger(UserLoader::class.java)
    }
    @EventListener(ApplicationReadyEvent::class)
    @Transactional
     fun loadUsers() {
        log.info("Loading users...")
        if (userRepo.count() == 0L) {
            userRepo.saveAll(listOf(
                User(),
                User(),
                User(),
                User(),
                User(),
                User(),
            ))
            sleep(3000)

            log.info("Loaded users.")
            log.info("users count: {}",userRepo.count())
        }else
            log.info("Users already loaded.")
        log.info("users count: {}",userRepo.count())
    }
}