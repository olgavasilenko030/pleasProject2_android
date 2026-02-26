package com.example.pleasproject2.examples;

import android.os.Bundle;
import android.view.View;
import  android.widget.*;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pleasproject2.R;

class Temp{
    public static void incrementHandler(View v)
    {

    }
}

public class ClickerActivity extends AppCompatActivity {
    Integer count =0;
    TextView labelCounter;
    Button incrementCounterButton;

    // класс AppCompatActivity содержит и реализует методы жизненного цикла приложения
    // Метод, который вызывается в момент когда приложение ставят на паузу(например, сворачивают)
    @Override
    protected void onPause(){
        super.onPause();
        System.out.println("OnPause");
    }
//Метод, который вызывается в момент когда приложение выводят из паузы(разворачивают)
    @Override
    protected void onRestart(){
        super.onRestart();
        System.out.println("OnStart");
    }
    /*
        onResume - запуск активностей, требующий фокуса: камера, гироскоп, ПОДЕЛИТЬСЯ
        onDestroy - запускается перед окончательным уничтожением Activity,
            уничтожение различных ресурсов,(закрыть приложение)
        onStart - метод, вызыващийся после onCreate, когда пользователь увидел картинку

    */

    // Метод onCreate, который вызывается 1 раз при запуске приложения
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_clicker);

        /*
        findViewById -найти инстанс виджета
        */
        labelCounter = findViewById(R.id.labelCounter);
        incrementCounterButton = findViewById(R.id.incrementCounterButton);
        init();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    void init()
    {
       updateUi();
       /*incrementCounterButton.setOnClickListener(
               e->{
                   count+=1;
                   updateUi();
               }
       );*/
        // Реализация паттерна  НАБЛЮДАТЕЛЬ(OBSERVER)
        incrementCounterButton.setOnClickListener(this::incrementHandler);

        // если вызывать статичный метод
        /// incrementCounterButton.setOnClickListener(Temp::incrementHandler);

        // если метод в классе Temp обычный, нужно объявить переменную
        // Temp t = new Temp();
        //incrementCounterButton.setOnClickListener(t::incrementHandler);
    }
    void incrementHandler(View v)
    {
        count +=1;
        updateUi();
    }
    void updateUi()
    {
        /*int x=1;
        String.valueOf(x); либо так */
        labelCounter.setText(count.toString());
    }
}