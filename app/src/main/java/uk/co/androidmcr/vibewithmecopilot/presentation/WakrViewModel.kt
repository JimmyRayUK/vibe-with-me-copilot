package uk.co.androidmcr.vibewithmecopilot.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import uk.co.androidmcr.vibewithmecopilot.data.WakrRepository

class WakrViewModel(private val repository: WakrRepository) : ViewModel() {

    private val _volumeLevel = MutableStateFlow(0f)
    val volumeLevel: StateFlow<Float> = _volumeLevel.asStateFlow()

    private val _wakeUpTrack = MutableStateFlow("")
    val wakeUpTrack: StateFlow<String> = _wakeUpTrack.asStateFlow()

    init {
        // Simulate checking calendar for meetings
        val meetingCount = (0..10).random()
        _wakeUpTrack.value = repository.getWakeUpTrack(meetingCount)
        startCrescendoProtocol()
    }

    private fun startCrescendoProtocol() {
        viewModelScope.launch {
            // Ramp up from 0f to 1f over 10 seconds (for demo)
            val duration = 10000L
            val steps = 100
            val delayPerStep = duration / steps

            for (i in 0..steps) {
                // Check if alarm stopped? Ideally checks a flag or job cancellation
                _volumeLevel.value = i / steps.toFloat()
                delay(delayPerStep)
            }
        }
    }

    fun stopAlarm() {
        // In a real app, this would stop the media player
        Log.d("WAKR", "ALARM STOPPED. Welcome to existence.")
        _volumeLevel.value = 0f
    }

    fun onSnooze() {
        Log.d("WAKR", "POSTING TWEET: I am choosing mediocrity today. @Boss")
    }
}
