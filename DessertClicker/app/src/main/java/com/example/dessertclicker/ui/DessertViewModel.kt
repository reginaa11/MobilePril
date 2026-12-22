package com.example.dessertclicker.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.dessertclicker.data.Datasource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

internal class DessertViewModel(
    private val savedState: SavedStateHandle
) : ViewModel() {
    private val sales = savedState.get<IntArray>(SALES)
    private val _uiState = MutableStateFlow(
        dessertState(
            sold = sales?.getOrNull(0) ?: 0,
            revenue = sales?.getOrNull(1) ?: 0
        )
    )
    val uiState: StateFlow<DessertUiState> = _uiState.asStateFlow()

    fun sellDessert() {
        val previous = _uiState.value
        val sold = previous.dessertsSold + 1
        val revenue = previous.revenue + previous.currentDessert.price
        savedState[SALES] = intArrayOf(sold, revenue)
        _uiState.value = dessertState(sold, revenue)
    }

    private companion object {
        const val SALES = "sales"
    }
}

internal fun dessertState(sold: Int = 0, revenue: Int = 0): DessertUiState {
    val dessert = Datasource.dessertList.lastOrNull { sold >= it.startProductionAmount }
        ?: Datasource.dessertList.first()
    return DessertUiState(
        dessertsSold = sold,
        revenue = revenue,
        currentDessert = dessert
    )
}