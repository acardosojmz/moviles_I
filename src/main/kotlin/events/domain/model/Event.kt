package events.domain.model

import java.time.LocalDate

class Event(
    val id: String,
    val name: String,
    val date: LocalDate
) {

    private val activities = mutableSetOf<Activity>()

    fun addActivity(activity: Activity) {
        activities.add(activity)
    }

    fun getActivities(): Set<Activity> =
        activities.toSet()

    fun findActivity(activityId: String): Activity =
        activities.firstOrNull { it.id == activityId }
            ?: throw NoSuchElementException("Activity not found")
}