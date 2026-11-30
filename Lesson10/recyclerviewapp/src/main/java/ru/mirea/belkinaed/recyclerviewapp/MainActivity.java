package ru.mirea.belkinaed.recyclerviewapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        List<HistoricalEvent> events = getListData();
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setAdapter(new HistoricalEventRecyclerViewAdapter(events));

        LinearLayoutManager layoutManager = new LinearLayoutManager(this,
                LinearLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(layoutManager);
    }

    private List<HistoricalEvent> getListData() {
        List<HistoricalEvent> list = new ArrayList<>();
        list.add(new HistoricalEvent(
                "Первый полёт человека в космос",
                "12 апреля 1961 г.",
                "Юрий Гагарин совершил первый в истории человечества полёт в космос на корабле «Восток-1».",
                R.drawable.ic_rocket
        ));
        list.add(new HistoricalEvent(
                "Основание Санкт-Петербурга",
                "27 мая 1703 г.",
                "Пётр I заложил Петропавловскую крепость на Заячьем острове в устье реки Невы.",
                R.drawable.ic_city
        ));
        list.add(new HistoricalEvent(
                "Бородинское сражение",
                "7 сентября 1812 г.",
                "Крупнейшее сражение Отечественной войны 1812 года между русской армией под командованием М.И. Кутузова и французской армией Наполеона I.",
                R.drawable.ic_swords
        ));
        list.add(new HistoricalEvent(
                "Запуск первого спутника Земли",
                "4 октября 1957 г.",
                "В СССР был запущен «Спутник-1», положивший начало космической эре человечества.",
                R.drawable.ic_satellite
        ));
        list.add(new HistoricalEvent(
                "Первый выход человека в открытый космос",
                "18 марта 1965 г.",
                "Алексей Леонов совершил первый в истории выход в открытый космос с борта корабля «Восход-2».",
                R.drawable.ic_astronaut
        ));
        list.add(new HistoricalEvent(
                "Куликовская битва",
                "8 сентября 1380 г.",
                "Крупное сражение между объединённым русским войском во главе с князем Дмитрием Донским и ордынским войском.",
                R.drawable.ic_shield
        ));
        return list;
    }
}
