package com.example.a10syrenpr_23103;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.a10syrenpr_23103.Draw2D; // Добавляем импорт нашего класса

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Создаем экземпляр нашего графического класса
        Draw2D draw2D = new Draw2D(this);

        // Устанавливаем его как основное содержимое активности
        setContentView(draw2D);

        // Все остальные строки из оригинального кода закомментированы,
        // так как они не нужны для нашего графического приложения
    }
}