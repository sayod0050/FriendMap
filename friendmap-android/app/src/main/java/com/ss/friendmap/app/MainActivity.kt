package com.ss.friendmap.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ss.friendmap.navigation.FriendMapNavGraph
import com.ss.friendmap.ui.theme.FriendMapTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FriendMapTheme {
                FriendMapNavGraph()
            }
        }
    }
}
