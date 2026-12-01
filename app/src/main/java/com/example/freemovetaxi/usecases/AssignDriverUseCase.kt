package com.example.freemovetaxi.usecases

import com.example.freemovetaxi.data.models.DriverModel

class AssignDriverUseCase {

    fun execute(
        drivers: List<DriverModel>
    ): DriverModel? {

        return drivers
            .filter {

                it.active &&
                        it.documentsUpdated

            }
            .maxByOrNull {
                it.rating
            }

    }

}