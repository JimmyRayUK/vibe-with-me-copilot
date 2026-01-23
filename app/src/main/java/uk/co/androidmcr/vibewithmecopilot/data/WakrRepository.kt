package uk.co.androidmcr.vibewithmecopilot.data

interface WakrRepository {
    fun getWakeUpTrack(meetingCount: Int): String
}

class WakrRepositoryImpl : WakrRepository {
    override fun getWakeUpTrack(meetingCount: Int): String {
        return if (meetingCount > 5) "Ride of the Valkyries" else "White Noise"
    }
}
