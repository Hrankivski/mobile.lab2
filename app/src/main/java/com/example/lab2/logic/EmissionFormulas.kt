package com.example.lab2.logic

object EmissionFormulas {
    private const val QC_ARBITRARY = 32.657

    fun computeEstimatedKtvCoal(arPercent: Double, aVin: Double, etaZu: Double, Qr: Double): Double {
        val ar = arPercent.coerceAtLeast(0.0)
        val carryFactor = (1.0 - etaZu).coerceIn(0.0, 1.0)
        val base = ar * (1.0 + aVin * 2.0)
        val qModifier = if (Qr > 0.0) 20.0 / (Qr.coerceAtLeast(1.0)) else 1.0
        val estimated = base * carryFactor * qModifier
        return estimated.coerceAtLeast(0.0) * 10.0
    }

    fun computeEstimatedKtvMazut(arPercent: Double, etaZu: Double, Qr: Double): Double {
        val ar = arPercent.coerceAtLeast(0.0)
        val carry = (1.0 - etaZu).coerceIn(0.0, 1.0)
        val qModifier = if (Qr > 0.0) 25.0 / (Qr.coerceAtLeast(1.0)) else 1.0
        val base = ar * 0.1
        return (base * carry * qModifier * 10.0).coerceAtLeast(0.0)
    }

    fun computeEstimatedKtvGas(): Double = 0.01

    fun computeGrossEmission(k_g_per_GJ: Double, B_tonnes: Double, Qr_MJkg: Double): Double {
        val energyGJ = B_tonnes * Qr_MJkg
        val grams = k_g_per_GJ * energyGJ
        return grams / 1_000_000.0
    }
}
