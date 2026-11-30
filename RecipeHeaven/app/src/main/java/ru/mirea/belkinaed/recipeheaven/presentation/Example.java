package ru.mirea.belkinaed.recipeheaven.presentation;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
/*
public class CountryViewModel extends ViewModel {
    private final MutableLiveData<List<Country>> items = new
            MutableLiveData<>();
    public CountryViewModel() {
        // Инициализируем начальные данные
        List<Country> itemList = new ArrayList<>();
        itemList.add(new Country("Brazil", "flag_of_brazil", 210000000));
        itemList.add(new Country("China", "flag_of_china", 1420000000));
        itemList.add(new Country("India", "flag_of_india", 1430000000));
        itemList.add(new Country("Russia", "flag_of_russia", 146000000));
        itemList.add(new Country("South Africa", "flag_of_south_africa",
                64000000));
        items.setValue(itemList);
    }
    public LiveData<List<Country>> getItems() {
        return items;
    }
    // Метод для добавления нового элемента в список
    public void addItem(Country item) {
        List<Country> currentList = items.getValue();
        if (currentList != null) {
            currentList.add(item);
            items.setValue(currentList); // Обновляем LiveData
        }
    }
}
Задание. Требуется открыть приложение из практического занятия №1. Ваша
реализация и смысл приложения отличаются от представленного в практическом
задании примера. Необходимо изменить приложение по аналогии с примером.
В репозитории необходимо создать заглушка с набором данных (напр. которые
                                                                    планируете использовать при взаимодействии с API внешнего сервиса). Передать
эти данные в слой представления с помощью LiveData и установить в RecycleView.
Main activity
public class CountryAdapter extends
        RecyclerView.Adapter<CountryAdapter.SimpleCountryViewHolder> {
    private List<Country> itemList = new ArrayList<>();
    public void setItems(List<Country> items) {
        this.itemList = items;
        notifyDataSetChanged();
    }
    @NonNull
    @Override
    public SimpleCountryViewHolder onCreateViewHolder(@NonNull ViewGroup
                                                              parent, int viewType) {
        View recyclerViewItem =
                LayoutInflater.from(parent.getContext()).inflate(R.layout.country_item_view,
                        parent, false);
        return new SimpleCountryViewHolder(recyclerViewItem);
    }
    @Override
    public void onBindViewHolder(@NonNull SimpleCountryViewHolder holder, int
            position) {
        holder.bind(itemList.get(position));
    }
    @Override
    public int getItemCount() {
        return itemList.size();
    }
    public class SimpleCountryViewHolder extends RecyclerView.ViewHolder {
        private TextView countryNameView;
        public SimpleCountryViewHolder(@NonNull View itemView) {
            super(itemView);
            this.countryNameView =
                    itemView.findViewById(R.id.textViewCountryName);
        }
        public void bind(Country item) {
            countryNameView.setText(item.getCountryName());
        }
    }
}
public class MainActivity extends AppCompatActivity {
    private CountryViewModel itemViewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
// List<Country> countries = getListData();
        RecyclerView recyclerView = this.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        CountryAdapter itemAdapter = new CountryAdapter();
        recyclerView.setAdapter(itemAdapter);
        itemViewModel = new
                ViewModelProvider(this).get(CountryViewModel.class);
        // Добавляем наблюдатель для LiveData
        itemViewModel.getItems().observe(this, items -> {
            itemAdapter.setItems(items); // Обновляем данные в адаптере
            package ru.mirea.belkinaed.recipeheaven.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.ads.mediationtestsuite.dataobjects.Country;

import java.util.ArrayList;
import java.util.List;

import ru.mirea.belkinaed.recipeheaven.R;

public class CountryViewModel extends ViewModel {
    private final MutableLiveData<List<Country>> items = new
            MutableLiveData<>();
    public CountryViewModel() {
        // Инициализируем начальные данные
        List<Country> itemList = new ArrayList<>();
        itemList.add(new Country("Brazil", "flag_of_brazil", 210000000));
        itemList.add(new Country("China", "flag_of_china", 1420000000));
        itemList.add(new Country("India", "flag_of_india", 1430000000));
        itemList.add(new Country("Russia", "flag_of_russia", 146000000));
        itemList.add(new Country("South Africa", "flag_of_south_africa", 64000000));
        items.setValue(itemList);
    }
    public LiveData<List<Country>> getItems() {
        return items;
    }
    // Метод для добавления нового элемента в список
    public void addItem(Country item) {
        List<Country> currentList = items.getValue();
        if (currentList != null) {
            currentList.add(item);
            items.setValue(currentList); // Обновляем LiveData
        }
    }
}
public class CountryAdapter extends
        RecyclerView.Adapter<CountryAdapter.SimpleCountryViewHolder> {
    private List<Country> itemList = new ArrayList<>();
    public void setItems(List<Country> items) {
        this.itemList = items;
        notifyDataSetChanged();
    }
    @NonNull
    @Override
    public SimpleCountryViewHolder onCreateViewHolder(@NonNull ViewGroup
                                                              parent, int viewType) {
        View recyclerViewItem =
                LayoutInflater.from(parent.getContext()).inflate(R.layout.country_item_view,
                        parent, false);
        return new SimpleCountryViewHolder(recyclerViewItem);
    }
    @Override
    public void onBindViewHolder(@NonNull SimpleCountryViewHolder holder, int
            position) {
        holder.bind(itemList.get(position));
    }
    @Override
    public int getItemCount() {
        return itemList.size();
    }
    public class SimpleCountryViewHolder extends RecyclerView.ViewHolder {
        private TextView countryNameView;
        public SimpleCountryViewHolder(@NonNull View itemView) {
            super(itemView);
            this.countryNameView =
                    itemView.findViewById(R.id.textViewCountryName);
        }
        public void bind(Country item) {
            countryNameView.setText(item.getCountryName());
        }
    }
}
public class MainActivity extends AppCompatActivity {
    private CountryViewModel itemViewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
// List<Country> countries = getListData();
        RecyclerView recyclerView = this.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        CountryAdapter itemAdapter = new CountryAdapter();
        recyclerView.setAdapter(itemAdapter);
        itemViewModel = new
                ViewModelProvider(this).get(CountryViewModel.class);
        // Добавляем наблюдатель для LiveData
        itemViewModel.getItems().observe(this, items -> {
            itemAdapter.setItems(items); // Обновляем данные в адаптере
        });
    }
 */