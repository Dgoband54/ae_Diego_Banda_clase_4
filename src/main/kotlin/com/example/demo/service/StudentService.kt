package com.example.demo.service

import com.example.demo.dto.StudentRequest
import com.example.demo.dto.StudentResponse
import com.example.demo.entity.Student
import com.example.demo.repository.StudentRepository
import org.springframework.stereotype.Service

@Service
class StudentService(private val repository: StudentRepository) {

    fun create(request: StudentRequest): StudentResponse {
        val student = repository.save(Student(name = request.name, email = request.email))
        return student.toResponse()
    }

    fun findAll(): List<StudentResponse> = repository.findAll().map { it.toResponse() }

    private fun Student.toResponse() = StudentResponse(id = id, name = name, email = email)
}
