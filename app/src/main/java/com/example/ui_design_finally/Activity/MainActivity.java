package com.example.ui_design_finally.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ui_design_finally.Activity.Adapter.TrendAdapter;
import com.example.ui_design_finally.Activity.Domain.TrendSDomain;
import com.example.ui_design_finally.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView.Adapter adapterTrendsList;
    private RecyclerView recyclerViewTrends;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        initRecyclerView();
        BottomNavigation();
        HomeNavigation();

    }

    private void BottomNavigation() {
        LinearLayout profileBtn = findViewById(R.id.profileBtn);
        profileBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
              startActivity(new Intent(MainActivity.this, activity_profile.class));
            }
        });

    }

    private void HomeNavigation() {
        LinearLayout homeBtn = findViewById(R.id.homeBtn);
        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, activity_intro.class));
            }
        });

    }

    private void initRecyclerView(){
        ArrayList<TrendSDomain>
                items = new ArrayList<>();
        items.add(new TrendSDomain("Future in AI, What will tomorrow be like","The national ","trends"));
        items.add(new TrendSDomain("Future in Ai, What will tomorrow be like","Reuters ","trends2"));
        items.add(new TrendSDomain("Future in AI, What will tomorrow be like","The national ","trends"));

        recyclerViewTrends = findViewById(R.id.view1);
        recyclerViewTrends.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        adapterTrendsList = new TrendAdapter(items);
        recyclerViewTrends.setAdapter(adapterTrendsList);
    }
}