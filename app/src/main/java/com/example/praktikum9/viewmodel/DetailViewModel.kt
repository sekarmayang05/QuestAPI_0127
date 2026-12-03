@file:OptIn(InternalSerializationApi::class)

package com.example.praktikum9.viewmodel

import com.example.praktikum9.modeldata.DataSiswa
import kotlinx.serialization.InternalSerializationApi


sealed interface StatusUIDetail {
    data class Success(val satuSiswa: DataSiswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}