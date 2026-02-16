package courses

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class CourseTest {

    @Test
    fun `should enroll student successfully when capacity allows`() {
        val course = Course(
            code = "C1",
            description = "Kotlin Básico",
            capacity = 30
        )
        val student = Student("1", "Juan")

        val result = course.enrollStudent(student)

        assertTrue(result)
        assertTrue(course.getStudents().contains(student))
        assertTrue(student.getCourses().contains(course))
    }

    @Test
    fun `should not allow duplicate student enrollment`() {
        val course = Course("C1", "Kotlin")
        val student = Student("1", "Juan")

        course.enrollStudent(student)
        val result = course.enrollStudent(student)

        assertFalse(result)
        assertEquals(1, course.getStudents().size)
    }

    @Test
    fun `should not allow enrollment when course is full`() {
        val course = Course(
            code = "C1",
            description = "Kotlin",
            capacity = 1
        )

        val student1 = Student("1", "Juan")
        val student2 = Student("2", "Maria")

        val firstEnrollment = course.enrollStudent(student1)
        val secondEnrollment = course.enrollStudent(student2)

        assertTrue(firstEnrollment)
        assertFalse(secondEnrollment)
        assertEquals(1, course.getStudents().size)
    }

    @Test
    fun `should assign teacher to course`() {
        val course = Course("C1", "Kotlin")
        val teacher = Teacher(
            id = "T1",
            name = "Carlos Pérez",
            speciality = "Programming"
        )

        course.assignTeacher(teacher)

        assertEquals(teacher, course.getTeacher())
    }

    @Test
    fun `students collection should be immutable from outside`() {
        val course = Course("C1", "Kotlin")
        val student = Student("1", "Juan")

        course.enrollStudent(student)

        val students = course.getStudents()

        assertThrows(UnsupportedOperationException::class.java) {
            (students as MutableSet).add(Student("2", "Maria"))
        }
    }
}
