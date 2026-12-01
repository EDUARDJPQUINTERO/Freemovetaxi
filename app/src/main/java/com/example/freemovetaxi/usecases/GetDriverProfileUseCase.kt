package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.repositories.DriverRepository

class GetDriverProfileUseCase(

    private val repository:
    DriverRepository =
        DriverRepository()

) {

    fun execute() =
        repository.getDriver()

}