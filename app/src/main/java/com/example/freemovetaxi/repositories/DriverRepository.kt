package com.example.freemovetaxi.repositories

import com.example.freemovetaxi.data.models.DriverModel

class DriverRepository {

    fun getDriver() : DriverModel {

        return DriverModel(

            uid = "DRIVER001",

            name = "Carlos Rodríguez",

            license = "123456789",

            rating = 4.9,

            active = true,

            documentsUpdated = true

        )

    }

}