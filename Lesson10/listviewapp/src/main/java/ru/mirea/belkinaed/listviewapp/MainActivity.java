package ru.mirea.belkinaed.listviewapp;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private String[] countries = {"Анна Каренина", "Идиот", "Отцы и дети", "Мёртвые души",
            "Вишнёвый сад", "Мастер и Маргарита", "Доктор Живаго", "Архипелаг ГУЛАГ", "Лолита",
            "Часть речи", "Сто лет одиночества", "Сад расходящихся тропок", "Игра в классики",
            "Если однажды зимней ночью путник", "Имя розы", "Процесс", "Улисс",
            "В поисках утраченного времени", "Волшебная гора", "Человек без свойств", "1984",
            "О дивный новый мир", "451 градус по Фаренгейту", "Солярис", "Пикник на обочине",
            "Криптономикон", "Цветы для Элджернона", "Над пропастью во ржи", "Облако в штанах",
            "Реквием", "Крысолов", "Шум времени", "Зангези", "Чевенгур"};
    ListView countriesList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        countriesList = findViewById(R.id.country_list_view);
        ArrayAdapter adapter = new ArrayAdapter(this,
                android.R.layout.simple_list_item_2, android.R.id.text1, countries) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent)
            {
                View view = super.getView(position, convertView, parent);
                TextView text1 = view.findViewById(android.R.id.text1);
                TextView text2 = view.findViewById(android.R.id.text2);
                text2.setText(getItem(position).toString());
                text1.setText(String.valueOf(position+1));
                return view;
            }
        };
        countriesList.setAdapter(adapter);
    }
}