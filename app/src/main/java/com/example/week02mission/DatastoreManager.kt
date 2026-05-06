package com.example.week02mission

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class DataStoreManager(private val context: Context) {

    private val Context.dataStore by preferencesDataStore(name = "app_data")

    private val gson = Gson()

    companion object {
        val ITEM_LIST = stringPreferencesKey("item_list")
    }


    // 저장
    suspend fun saveItems(items: List<Item>) {
        val json = gson.toJson(items)
        context.dataStore.edit {
            it[ITEM_LIST] = json
        }
    }

    // 불러오기
    suspend fun getItems(): List<Item> {
        val pref = context.dataStore.data.first()
        val json = pref[ITEM_LIST] ?: return emptyList()

        val type = object : TypeToken<List<Item>>() {}.type
        return gson.fromJson(json, type)
    }
}