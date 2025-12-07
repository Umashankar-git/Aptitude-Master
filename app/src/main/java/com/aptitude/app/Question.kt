package com.aptitude.app

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Question(
    val id: Int,
    val questionText: String,
    val options: List<String>,
    val correctOption: Int,
    val explanation: String
) : Parcelable
