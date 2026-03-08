package com.helloworld.util

import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit

object DateFormatter {
    
    fun formatTimestamp(timestamp: Long): String {
        val now = System.currentTimeMillis()
        
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = timestamp
        
        val nowCalendar = Calendar.getInstance()
        nowCalendar.timeInMillis = now
        
        return when {
            isSameDay(calendar, nowCalendar) -> {
                val timeFormat = SimpleDateFormat("h:mm a", Locale.getDefault())
                "Today at ${timeFormat.format(Date(timestamp))}"
            }
            isYesterday(calendar, nowCalendar) -> {
                val timeFormat = SimpleDateFormat("h:mm a", Locale.getDefault())
                "Yesterday at ${timeFormat.format(Date(timestamp))}"
            }
            isSameYear(calendar, nowCalendar) -> {
                val dateFormat = SimpleDateFormat("MMM d 'at' h:mm a", Locale.getDefault())
                dateFormat.format(Date(timestamp))
            }
            else -> {
                val dateFormat = SimpleDateFormat("MMM d, yyyy 'at' h:mm a", Locale.getDefault())
                dateFormat.format(Date(timestamp))
            }
        }
    }
    
    private fun isSameDay(cal1: Calendar, cal2: Calendar): Boolean {
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
                cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR)
    }
    
    private fun isYesterday(cal1: Calendar, cal2: Calendar): Boolean {
        val yesterday = Calendar.getInstance()
        yesterday.timeInMillis = cal2.timeInMillis
        yesterday.add(Calendar.DAY_OF_YEAR, -1)
        
        return cal1.get(Calendar.YEAR) == yesterday.get(Calendar.YEAR) &&
                cal1.get(Calendar.DAY_OF_YEAR) == yesterday.get(Calendar.DAY_OF_YEAR)
    }
    
    private fun isSameYear(cal1: Calendar, cal2: Calendar): Boolean {
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR)
    }
}
