package com.example.lab2.logic

data class ExampleData(
    val B: Double,
    val Qr: Double,
    val Ar: Double,
    val aVin: Double,
    val etaZu: Double,
    val kOverride: Double?
)

object ControlExamples {
    // Значення для вугілля — за прикладом у PDF (приблизно)
    fun coalExample(): ExampleData {
        return ExampleData(
            B = 1_096_363.0,   // т
            Qr = 20.47,        // МДж/кг
            Ar = 12.0,         // % (приклад — поставлено наближено; у PDF є точніші дані)
            aVin = 0.2,        // доля леткої золи (прибл.)
            etaZu = 0.985,     // ефективність уловлювання (приклад)
            kOverride = 150.0  // у PDF k ≈ 150 г/ГДж для прикладу (задане явно)
        )
    }

    // Приклад для мазуту (приблизно)
    fun mazutExample(): ExampleData {
        return ExampleData(
            B = 2.8,          // т (приклад для лабораторної — заміни на значення з твого варіанту)
            Qr = 40.4,
            Ar = 0.15,
            aVin = 0.0,
            etaZu = 0.99,
            kOverride = null
        )
    }

    // Приклад для газу
    fun gasExample(): ExampleData {
        return ExampleData(
            B = 1000.0,
            Qr = 50.0,
            Ar = 0.0,
            aVin = 0.0,
            etaZu = 1.0,
            kOverride = 0.01
        )
    }
}
