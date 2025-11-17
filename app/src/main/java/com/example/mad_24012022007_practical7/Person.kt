package com.example.mad_24012022007_practical7

import java.io.Serializable

data class Person(
    var id: String = "",
    var name: String = "",
    var emailId: String = "",
    var phoneNo: String = "",
    var address: String = ""
) : Serializable
