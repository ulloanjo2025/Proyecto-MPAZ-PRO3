package cl.duoc.mpazest3.data.repository

import cl.duoc.mpazest3.data.local.dao.StudentProgressDao
import cl.duoc.mpazest3.data.local.entity.StudentAttemptEntity
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeSameInstanceAs
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.slot
import kotlinx.coroutines.flow.flowOf

class StudentRepositorySpec : FunSpec({

    test("allAttempts expone el flujo entregado por el DAO") {
        val attempts = flowOf(emptyList<StudentAttemptEntity>())
        val dao = mockk<StudentProgressDao>()

        every { dao.getAllAttempts() } returns attempts

        val repository = StudentRepository(dao)

        repository.allAttempts shouldBeSameInstanceAs attempts
    }

    test("getAttemptsBySubject solicita los intentos de la asignatura") {
        val attempts = flowOf(emptyList<StudentAttemptEntity>())
        val dao = mockk<StudentProgressDao>()

        every { dao.getAllAttempts() } returns
                flowOf(emptyList<StudentAttemptEntity>())
        every { dao.getAttemptsBySubject("MAT") } returns attempts

        val repository = StudentRepository(dao)

        repository.getAttemptsBySubject("MAT") shouldBeSameInstanceAs attempts
    }

    test("saveAttempt envía al DAO un intento con los datos recibidos") {
        val dao = mockk<StudentProgressDao>(relaxed = true)

        every { dao.getAllAttempts() } returns
                flowOf(emptyList<StudentAttemptEntity>())

        val repository = StudentRepository(dao)
        val savedAttempt = slot<StudentAttemptEntity>()

        repository.saveAttempt(
            studentName = "JP01",
            subjectId = "MAT",
            isCorrect = true
        )

        coVerify(exactly = 1) {
            dao.insertAttempt(capture(savedAttempt))
        }

        savedAttempt.captured.studentName shouldBe "JP01"
        savedAttempt.captured.subjectId shouldBe "MAT"
        savedAttempt.captured.isCorrect shouldBe true
    }
})