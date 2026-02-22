package com.skydev.timerapp.domain

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.IBinder
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.skydev.timerapp.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class TimerService : Service() {

    val scope = CoroutineScope(Dispatchers.Default)
    var timer: Long = 0
    var timerJob: Job? = null
    private lateinit var builder: NotificationCompat.Builder

    override fun onBind(p0: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            TimerCommand.START.name -> {
                start()
            }

            TimerCommand.STOP.name -> {
                stop()
            }

            TimerCommand.PAUSE.name -> {

            }

            else -> {}
        }
        return START_REDELIVER_INTENT
    }

    private fun start() {
        timerJob?.cancel()
        showNotification()
        timerJob = scope.launch {
            while (isActive) {
                timer += 1
                updateNotification()
                delay(1000L)
            }
        }
    }

    private fun stop() {
        timerJob?.cancel()
        timer = 0L
    }


    private fun updateNotification() {
        builder.setContentText(timer.toString())
        builder.setProgress(100,timer.toInt(),false)
        with(NotificationManagerCompat.from(this)) {
            if (ActivityCompat.checkSelfPermission(
                    this@TimerService,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                return@with
            } else {
                notify(NOTIFICATION_ID, builder.build())
            }
        }
    }

    private fun showNotification() {
        validateNotificationChannel()
        createNotification()
    }

    private fun validateNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "TimerChannel"
            val descriptionText = "TimerChannel"
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val mChannel = NotificationChannel(NOTIFICATION_CHANNEL_ID, name, importance)
            mChannel.description = descriptionText
            val notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(mChannel)
        }
    }

    private fun createNotification() {
        builder = NotificationCompat.Builder(this, NOTIFICATION_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("Timer")
            .setContentText(timer.toString())
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setStyle(NotificationCompat.ProgressStyle())
    }

}

enum class TimerCommand {
    START, STOP, PAUSE
}