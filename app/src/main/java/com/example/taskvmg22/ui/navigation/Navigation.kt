package com.example.taskvmg22.ui.navigation

import kotlinx.serialization.Serializable
@Serializable
object Splash
@Serializable
object TaskList

@Serializable
data class TaskDetail(
    val taskId: Int
)