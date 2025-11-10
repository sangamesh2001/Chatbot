package com.girmiti.geminichatbot

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.girmiti.geminichatbot.ui.theme.Purple80
import com.girmiti.geminichatbot.ui.theme.UserModelColor
import com.girmiti.geminichatbot.ui.theme.UserMsgColor


@Preview
@Composable
private fun Check() {

}

@Composable
fun ChatPage(modifier: Modifier, msgViewModel: MsgViewModel) {
    Column(modifier) {
        AppHeader()
        MessageList(modifier = Modifier.weight(1f),messageList = msgViewModel.messageList)
        MessageInput(
            onSendMessage = { msg->
                 msgViewModel.sendMessage(msg)
            }
        )
    }
}

@Composable
fun MessageList(modifier: Modifier = Modifier,messageList: List<UserModel>) {
    Box(modifier = modifier){
        if(messageList.isEmpty()){
            Column(modifier = modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    modifier = Modifier.size(60.dp)
                    ,painter = painterResource(id = R.drawable.baseline_message_24)
                    , contentDescription = "Icon", tint = Purple80)
                Text(text = "Ask me anything...", fontSize = 22.sp)
            }
        }else{
            LazyColumn(
                modifier = modifier,
                reverseLayout = true
            ) {
                items(messageList.reversed()){
                    MessageRow(userModel = it)
                }
            }
        }
    }
}

@Composable
fun MessageRow(userModel: UserModel) {

    val isModel = userModel.role == "model"
    Row (
        verticalAlignment = Alignment.CenterVertically
    ){
       Box(modifier = Modifier.fillMaxWidth()){
           Box(modifier = Modifier
               .align(
                   if (isModel) Alignment.BottomStart else Alignment.BottomEnd
               )
               .padding(
                   start = if (isModel) 8.dp else 70.dp,
                   end = if (isModel) 70.dp else 8.dp,
                   top = 8.dp
               )
               .clip(RoundedCornerShape(48f))
               .background(if (isModel) UserModelColor else UserMsgColor)
               .padding(16.dp)
           ) {
               Text(text = userModel.msg, fontWeight = FontWeight.W500)
           }
       }
    }
}

@Composable
fun AppHeader() {
    Box(modifier = Modifier
        .fillMaxWidth()
        .background(MaterialTheme.colorScheme.primary)) {
          Text(text = "Easy Bot",
              modifier = Modifier.padding(16.dp),
              color = Color.White,
              fontSize = 22.sp
          )
    }
}

@Composable
fun MessageInput(onSendMessage: (String)->Unit) {
    var message by remember {
        mutableStateOf("")
    }
    Row(
        modifier = Modifier.padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        OutlinedTextField(
            modifier = Modifier.weight(1f),
            value = message,
            onValueChange = { message = it },
            placeholder = {Text(text = "Ask something...")}
        )
        IconButton(onClick = {
           if(message.isNotEmpty()){
               onSendMessage(message)
               message = ""
           }
        }) {
            Icon(imageVector = Icons.Default.Send, contentDescription = "send")
        }
    }
}