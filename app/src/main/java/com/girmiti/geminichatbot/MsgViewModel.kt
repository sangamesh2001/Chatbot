package com.girmiti.geminichatbot

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MsgViewModel: ViewModel() {

    val messageList by lazy{
        mutableStateListOf<UserModel>()
    }
    fun sendMessage(message: String){
        viewModelScope.launch {
            try {
//                val generative = GenerativeModel()
                messageList.add(UserModel(message,"user"))
                messageList.add(UserModel("Typing...","model"))
            }catch (e:Exception) {
                Log.d("ERROR", "Exception: ${e.message}")
            }
        }
        Log.d("Message", "SendMessage: $message")
    }
}