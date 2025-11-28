package com.example.preferencesdatastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class ApplicationPref(val context: Context) {
    private val Context.dataStore : DataStore<Preferences> by preferencesDataStore("local")

    //For Saving
    suspend fun saveStringPref(key:String , value : String){
        context.dataStore.edit {
            it[stringPreferencesKey(key)] =value
        }
    }

    //For Fetching
    suspend fun getStringPref(key: String): String? {
        return context.dataStore.data.map {
            it[stringPreferencesKey(key)]
        }.first()
    }
}