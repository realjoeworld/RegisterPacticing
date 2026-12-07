package com.example.RegisterPracticing.person

import com.example.RegisterPracticing.cafeteria.entity.Cafeteria
import com.example.RegisterPracticing.cafeteria.repository.CafeteriaRepository
import com.example.RegisterPracticing.exceptions.ResourceNotFoundException
import com.example.RegisterPracticing.person.repository.PersonRepository
import com.example.RegisterPracticing.role.repository.RoleRepository
import org.springframework.transaction.annotation.Transactional
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.web.client.HttpClientErrorException
import kotlin.collections.map

@Service
class PersonService(
   private val personRepository: PersonRepository,
   private val roleRepository: RoleRepository,
   private val cafeteriaRepository: CafeteriaRepository
) {

    @Transactional(readOnly = true)
    fun getAllPeople(): List<PersonResponse> {

        return personRepository.findAll().map {

            PersonResponse(
                id = it.id!!,
                fullName = it.fullName,
                email = it.email,
                phone = it.phone,
                role = it.role,
                cafeteria = it.cafeteria

            );

        }


    }

    @Transactional(readOnly = true)
    fun getPersonById(id: Long): PersonResponse {

        val getPerson = personRepository.findById(id).orElseThrow( {ResourceNotFoundException("Person With Id: $id not found")})

           return PersonResponse(
                id = getPerson.id!!,
                fullName = getPerson.fullName,
                email = getPerson.email,
                phone = getPerson.phone,
                role = getPerson.role,
                cafeteria = getPerson.cafeteria

            );
    }

    @Transactional
    fun deletePerson(id: Long) : Unit {

        val person = personRepository.findById(id).orElseThrow( {ResourceNotFoundException("Person With Id: $id not found")})
         personRepository.delete(person)

    }

    @Transactional
    fun updatePerson(id : Long, updatedPerson: PersonRequest) : PersonResponse {


        val personMustBeUpdated = personRepository.findByIdOrNull(id) ?:
            throw ResourceNotFoundException("Person With Id: ${id} not found")

        if (updatedPerson.email != personMustBeUpdated.email && personRepository.existsByEmail(updatedPerson.email))
            throw IllegalArgumentException("Email already in use")

        val role = roleRepository.findByIdOrNull(updatedPerson.roleId) ?:
        throw ResourceNotFoundException("Role With Id: ${updatedPerson.roleId} not found")

        var cafeteria : Cafeteria? = null

        if(role.roleName != "CUSTOMER") {

            val cafeteriaId = updatedPerson.cafeteriaId ?: throw IllegalArgumentException("Employees Must Have Cafeteria Id")

                cafeteria  = cafeteriaRepository.findByIdOrNull(cafeteriaId) ?:
                        throw ResourceNotFoundException("No Cafeteria With Id: ${cafeteriaId}")

        }

        else {

            if(updatedPerson.cafeteriaId != null) {
                throw IllegalArgumentException("Customer Should Not Accept Cafeteria Id")
            }

        }


            personMustBeUpdated.fullName = updatedPerson.fullName
            personMustBeUpdated.email = updatedPerson.email
            personMustBeUpdated.phone = updatedPerson.phone

            personMustBeUpdated.role = role
            personMustBeUpdated.cafeteria = cafeteria


            return PersonResponse(
                id = personMustBeUpdated.id!!,
                fullName = personMustBeUpdated.fullName,
                email = personMustBeUpdated.email,
                phone = personMustBeUpdated.phone,
                cafeteria = personMustBeUpdated.cafeteria,
                role = personMustBeUpdated.role
            )

    }

}