package events.domain.model

class Attendee(
    val id: String,
    val name: String,
    val email: String
) {

    private val registeredActivities = mutableSetOf<Activity>()

    fun registerActivity(activity: Activity) {
        registeredActivities.add(activity)
    }

    fun hasScheduleConflict(activity: Activity): Boolean {

        return registeredActivities.any {
            it.schedule.overlaps(activity.schedule)
        }
    }

    fun getActivities(): Set<Activity> =
        registeredActivities.toSet()
}