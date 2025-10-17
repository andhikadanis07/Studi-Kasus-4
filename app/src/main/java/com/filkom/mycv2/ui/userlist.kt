package com.filkom.mycv2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State

data class UserData(
    val nim: String = "",
    val nama: String = "",
    val email: String = "",
    val alamat: String = ""
)

class UserListViewModel : ViewModel() {
    private val _userData = mutableStateOf(UserData())
    val userData: State<UserData> = _userData

    fun simpanData(nim: String, nama: String, email: String, alamat: String) {
        _userData.value = UserData(nim, nama, email, alamat)
    }
}
