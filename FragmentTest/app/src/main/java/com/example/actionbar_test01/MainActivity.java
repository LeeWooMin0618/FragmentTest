package com.example.actionbar_test01;

import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.actionbar_test01.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.i("MyCheck", "Activity에서 onCreate");
        EdgeToEdge.enable(this);
        //setContentView(R.layout.activity_main);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(binding.main  , (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("MainActivity");

    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i("MyCheck", "Activity에서 onStart");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i("MyCheck", "Activity에서 onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i("MyCheck", "Activity에서 onDestroy");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i("MyCheck", "Activity에서 onPause");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i("MyCheck", "Activity에서 onResume");
    }

    public void setFragA(View v) {
       FragmentManager manager = getSupportFragmentManager();
       FragmentTransaction ft = manager.beginTransaction();
       ft.replace(R.id.frame_container, new BlankFragmentA(), "fragA");
       ft.commit();
   }

   public void setFragB(View v) {
       FragmentManager manager = getSupportFragmentManager();
       FragmentTransaction ft = manager.beginTransaction();
       ft.replace(R.id.frame_container, new BlankFragmentB(), "fragB");
       ft.commit();
   }


}