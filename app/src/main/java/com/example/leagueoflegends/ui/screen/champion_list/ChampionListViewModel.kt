package com.example.leagueoflegends.ui.screen.champion_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.leagueoflegends.domain.model.toChampionList
import com.example.leagueoflegends.domain.repository.ApiRepository
import com.skydoves.sandwich.ktor.statusCode
import com.skydoves.sandwich.message
import com.skydoves.sandwich.onError
import com.skydoves.sandwich.onException
import com.skydoves.sandwich.onSuccess
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChampionListViewModel @Inject constructor(
    private val apiRepository: ApiRepository
) : ViewModel() {
    private val _state = MutableStateFlow(ChampionListState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            apiRepository.getAllChampion()
                // 1. Handle SUCCESS
                .onSuccess {
                    println("DEBUG: API Success! Raw data: $data")
                    // Optionally print the size of the mapped list to see if mapping is the issue
                    val mappedList = data.champion.toChampionList()
                    println("DEBUG: Mapped list size: ${mappedList.size}")

                    _state.update {
                        it.copy(
                            champions = mappedList
                        )
                    }
                }
                .onError {
                    println("DEBUG: API Error. Status Code: ${statusCode.code}")
                    println("DEBUG: Error Message: ${message()}")
                    // You can also log the raw error body if needed:
                    // println("DEBUG: Error Body: ${errorBody?.string()}")
                }
                // 3. Handle EXCEPTIONS (e.g., No Internet, JSON parsing error)
                .onException {
                    println("DEBUG: API Exception (Network/Parsing): $message")
//                    t?.printStackTrace()
                }
        }
    }


    fun OnSearchTextChange(text: String) {
        _state.update {
            it.copy(
                search = text,
                filteredChampions = it.champions.filter { champion ->
                    champion.name?.contains(text, ignoreCase = true) == true
                }
            )
        }
    }
}