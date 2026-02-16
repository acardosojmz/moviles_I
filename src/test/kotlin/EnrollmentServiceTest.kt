
import courses.*

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class EnrollmentServiceTest {

    private lateinit var courseRepository: CourseRepository
    private lateinit var studentRepository: StudentRepository
    private lateinit var enrollmentService: EnrollmentService

    @BeforeEach
    fun setup() {
        courseRepository = InMemoryCourseRepository()
        studentRepository = InMemoryStudentRepository()
        enrollmentService = EnrollmentService(
            courseRepository = courseRepository,
            studentRepository = studentRepository
        )
    }

    @Test
    fun `should enroll student successfully when course has capacity`() {
        val student = Student("1", "Juan")
        val course = Course("C1", "Kotlin")

        studentRepository.add(student)
        courseRepository.add(course)

        enrollmentService.enroll("1", "C1")

        assertTrue(course.getStudents().contains(student))
        assertTrue(student.getCourses().contains(course))
    }

    @Test
    fun `should not allow duplicate enrollment`() {
        val student = Student("1", "Juan")
        val course = Course("C1", "Kotlin")

        studentRepository.add(student)
        courseRepository.add(course)

        enrollmentService.enroll("1", "C1")

        val exception = assertThrows(IllegalStateException::class.java) {
            enrollmentService.enroll("1", "C1")
        }

        assertEquals(
            "Enrollment failed: duplicated or full course",
            exception.message
        )
    }

    @Test
    fun `should not allow enrollment when course is full`() {
        val course = Course("C1", "Kotlin", capacity = 1)
        val student1 = Student("1", "Juan")
        val student2 = Student("2", "Maria")

        studentRepository.add(student1)
        studentRepository.add(student2)
        courseRepository.add(course)

        enrollmentService.enroll("1", "C1")

        val exception = assertThrows(IllegalStateException::class.java) {
            enrollmentService.enroll("2", "C1")
        }

        assertEquals(
            "Enrollment failed: duplicated or full course",
            exception.message
        )
    }

    @Test
    fun `should throw exception when student does not exist`() {
        val course = Course("C1", "Kotlin")
        courseRepository.add(course)

        val exception = assertThrows(IllegalArgumentException::class.java) {
            enrollmentService.enroll("99", "C1")
        }

        assertEquals("Student not found", exception.message)
    }

    @Test
    fun `should throw exception when course does not exist`() {
        val student = Student("1", "Juan")
        studentRepository.add(student)

        val exception = assertThrows(IllegalArgumentException::class.java) {
            enrollmentService.enroll("1", "XX")
        }

        assertEquals("Course not found", exception.message)
    }
}
