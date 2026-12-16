package com.kas.organizer
import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters
class ReviewWorker(context:Context, params:WorkerParameters):Worker(context,params){override fun doWork():Result {applicationContext.getSharedPreferences("settings",Context.MODE_PRIVATE).edit().putLong("lastReviewDue",System.currentTimeMillis()).apply();return Result.success()}}
