package com.example.freemovetaxi.utils

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

class NotificationManagerHelper(

    private val context: Context

) {

    companion object {

        const val CHANNEL_ID =
            "freemove_notifications"

    }

    fun createChannel() {

        if (
            Build.VERSION.SDK_INT >=
            Build.VERSION_CODES.O
        ) {

            val channel =

                NotificationChannel(

                    CHANNEL_ID,

                    "FreeMove Taxi",

                    NotificationManager.IMPORTANCE_DEFAULT

                )

            val notificationManager =

                context.getSystemService(
                    Context.NOTIFICATION_SERVICE
                ) as NotificationManager

            notificationManager.createNotificationChannel(
                channel
            )

        }

    }

}