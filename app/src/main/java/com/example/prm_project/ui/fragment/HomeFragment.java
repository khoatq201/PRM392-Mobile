package com.example.prm_project.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.prm_project.R;
import com.example.prm_project.data.model.Category;
import com.example.prm_project.ui.adapter.CategoryAdapter;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.categoryRecyclerView);
        recyclerView.setLayoutManager(
                new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));

        List<Category> list = new ArrayList<>();
        list.add(new Category("Koi Nhật", R.drawable.ic_koi_fish));
        list.add(new Category("Koi Việt", R.drawable.ic_koi_vietnam));
        list.add(new Category("Phụ kiện", R.drawable.ic_koi_food));
        list.add(new Category("Hồ cá", R.drawable.ic_pond));

        recyclerView.setAdapter(new CategoryAdapter(list));

        return view;
    }
}
