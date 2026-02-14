package com.example.cams

data class Notice(
    val noticeType: String = "",
    val title: String = "",
    val description: String = "",
    val externalLink: String? = null,
    val targetDepartments: List<String> = emptyList(),
    val targetYears: List<String> = emptyList(),
    val isEvent: Boolean = false
)
