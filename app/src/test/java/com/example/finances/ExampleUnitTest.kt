package com.example.finances

import org.junit.Test
import org.junit.Assert.*

class FinanceCalculationsTest {

    // Тесты форматирования сумм (из NumberFormatter)
    @Test
    fun formatWithSpace_smallNumber() {
        assertEquals("1 000", 1000.0.formatWithSpace())
    }

    @Test
    fun formatWithSpace_largeNumber() {
        assertEquals("1 250 000", 1250000.0.formatWithSpace())
    }

    @Test
    fun formatWithSpace_int() {
        assertEquals("45 000", 45000.formatWithSpace())
    }

    @Test
    fun formatWithSpaceFull_withKopecks() {
        assertEquals("1 234.56", 1234.56.formatWithSpaceFull())
    }

    // Финансовые расчёты
    @Test
    fun calculateSavingsRate() {
        val income = 100_000.0
        val expenses = 65_000.0
        val savingsRate = ((income - expenses) / income) * 100
        assertEquals(35.0, savingsRate, 0.01)
    }

    @Test
    fun calculateMonthlyGoalContribution() {
        val goalAmount = 300_000.0
        val months = 12
        val monthly = goalAmount / months
        assertEquals(25_000.0, monthly, 0.01)
    }

    @Test
    fun calculateRemainingToGoal() {
        val goal = 500_000.0
        val saved = 175_000.0
        val remaining = goal - saved
        assertEquals(325_000.0, remaining, 0.01)
    }

    @Test
    fun calculatePercentageOfBudget() {
        val categorySpent = 12_500.0
        val totalBudget = 50_000.0
        val percentage = (categorySpent / totalBudget) * 100
        assertEquals(25.0, percentage, 0.01)
    }

    @Test
    fun formatZero() {
        assertEquals("0", 0.0.formatWithSpace())
    }
}
