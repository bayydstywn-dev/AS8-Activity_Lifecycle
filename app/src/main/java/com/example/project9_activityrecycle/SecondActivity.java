package com.example.project9_activityrecycle;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    private static final String LOG_TAG = SecondActivity.class.getSimpleName();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        Log.d(LOG_TAG, "-------------");
        Log.d(LOG_TAG, "onCreate");

    }
        @Override
        protected void onStart() {
            super.onStart();
            Log.d(LOG_TAG, "onStart");
        }

        public void openActivity (View view) {
            Intent intent = new Intent(this,MainActivity.class);
            startActivity(intent);
        }

        @Override
        protected void onPause (){
            super.onPause();
            Log.d(LOG_TAG, "onPause");
        }

        @Override
        protected void onRestart (){
            super.onRestart();
            Log.d(LOG_TAG, "onRestart");
        }
        @Override
        protected void onResume(){
            super.onResume();
            Log.d(LOG_TAG, "onResume");
        }
        @Override
        protected void onStop (){
            super.onStop();
            Log.d(LOG_TAG, "onStop");
        }

        @Override
        protected void onDestroy (){
            super.onDestroy();
            Log.d(LOG_TAG, "onDestroy");
        }


}