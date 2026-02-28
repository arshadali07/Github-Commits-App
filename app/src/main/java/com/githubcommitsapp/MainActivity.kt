package com.githubcommitsapp

import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import com.githubcommitsapp.presentation.app.GithubCommitsApplication
import com.githubcommitsapp.ui.theme.GithubCommitsAppTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GithubCommitsAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GithubCommitsApplication(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }

        val timer = object : CountDownTimer(30000, 1000) {
            override fun onTick(lapseTime: Long) {
                val sec = (lapseTime.div(1000)).rem(60)
                Log.e("TAG", "onTick: ----------> $sec")
            }

            override fun onFinish() {
                Log.d("TAG", "onFinish: -----------> ")
            }
        }

        timer.start()

        lifecycleScope.launch(Dispatchers.Main) {
            delay(10000)
            timer.start()
        }
    }
}