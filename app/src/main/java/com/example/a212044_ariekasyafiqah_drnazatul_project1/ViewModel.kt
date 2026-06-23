package com.example.a212044_ariekasyafiqah_drnazatul_project1

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import java.time.LocalDate

data class Workout(
    val title: String,
    val minutes: String,
    val time: String,
    val date: LocalDate = LocalDate.now()
)

data class SleepEntry(
    val hours: Float,
    val date: LocalDate = LocalDate.now()
)

class MainViewModel : ViewModel() {

    var userName = mutableStateOf("")
        private set

    var userNickname = mutableStateOf("")
        private set

    var userGender = mutableStateOf("")
        private set

    var userHeight = mutableStateOf("")
        private set

    var userWeight = mutableStateOf("")
        private set

    var userBirthday = mutableStateOf("")
        private set

    var userAvatar = mutableStateOf("🐱")
        private set

    var waterIntake = mutableStateOf("0")
        private set

    var workouts = mutableStateListOf<Workout>()

    var sleepEntries = mutableStateListOf<SleepEntry>()

    fun updateName(name: String) { userName.value = name }
    fun updateNickname(n: String) { userNickname.value = n }
    fun updateGender(g: String) { userGender.value = g }
    fun updateHeight(h: String) { userHeight.value = h }
    fun updateWeight(w: String) { userWeight.value = w }
    fun updateBirthday(b: String) { userBirthday.value = b }
    fun updateAvatar(a: String) { userAvatar.value = a }
    fun updateWater(amount: String) { waterIntake.value = amount }

    fun addWorkout(title: String, minutes: String, time: String) {
        workouts.add(Workout(title, minutes, time, LocalDate.now()))
    }

    fun addSleep(hours: Float) {
        val today = LocalDate.now()
        val existing = sleepEntries.indexOfFirst { it.date == today }
        if (existing >= 0) sleepEntries[existing] = SleepEntry(hours, today)
        else sleepEntries.add(SleepEntry(hours, today))
    }

    fun getTodaySleep(): Float {
        return sleepEntries.firstOrNull { it.date == LocalDate.now() }?.hours ?: 0f
    }

    fun getWorkoutsForDate(date: LocalDate): List<Workout> {
        return workouts.filter { it.date == date }
    }

    fun getTodayWater(): Int {
        return waterIntake.value.toIntOrNull() ?: 0
    }
}