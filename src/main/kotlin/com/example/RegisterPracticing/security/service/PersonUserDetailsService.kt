package com.example.RegisterPracticing.security.service

import com.example.RegisterPracticing.exceptions.ResourceNotFoundException
import com.example.RegisterPracticing.person.repository.PersonRepository
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.stereotype.Service

@Service
class PersonUserDetailsService(
    private val personRepository: PersonRepository
) : UserDetailsService
{

    override fun loadUserByUsername(email: String): UserDetails {

        val user = personRepository.findByEmail(email) ?: throw ResourceNotFoundException("User $email not found")

        return User.builder()
            .username(user.email)
            .password(user.passwordHashed)
            .authorities("ROLE_${user.role.roleName}")
            .build()

    }

}