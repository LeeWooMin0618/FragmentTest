package com.example.actionbar_test01;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuProvider;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

import java.util.Objects;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link BlankFragmentB#newInstance} factory method to
 * create an instance of this fragment.
 */
public class BlankFragmentB extends Fragment {

    private Toolbar toolbar;
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public BlankFragmentB() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment BlankFragmentB.
     */
    // TODO: Rename and change types and number of parameters
    public static BlankFragmentB newInstance(String param1, String param2) {
        BlankFragmentB fragment = new BlankFragmentB();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        //return inflater.inflate(R.layout.fragment_blank_b, container, false);
        View view = inflater.inflate(R.layout.fragment_blank_b, container, false);
        //return inflater.inflate(R.layout.fragment_blank_a, container, false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 프래그먼트에서 상위 Activity의 title 확인 - 기본 프로젝트 이름이 된다.
        MainActivity mainActivity = (MainActivity) getActivity();
        String title = mainActivity.getTitle().toString();
        Log.i("Check", title + " : FragementB에서 확인한 것");
        // 프래그먼트에서 상위 Activito의 title 확인
        // Activity의 actionBar를 가져온다.
        ActionBar actionBar = ((MainActivity) getActivity()).getSupportActionBar();
        // actionBar가 있으면... actionBar의 getTitle()로 title 가져온다. / actionBar의 title 다시 설저 ㅇ
        if(actionBar != null) {
            String currentTitle = Objects.requireNonNull(actionBar.getTitle()).toString();
            Log.i("Check", "프래그먼트B에서 확인한 activity actionbar의 title은 " + currentTitle);
            // actionbar의 title 변경하기
            actionBar.setTitle("프래그먼트B에서 제목 변경");
        }

        // 메뉴 설정
        MenuHost menuHost = requireActivity(); // Activity가 MenuHost 역할을 한다.
        menuHost.addMenuProvider(new MenuProvider() {
            @Override
            public void onCreateMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
                menu.clear(); // 기존 메뉴 제거
                menuInflater.inflate(R.menu.menu_item_frag_b, menu); // 프래그먼트 전용 메뉴 추가
            }

            @Override
            public boolean onMenuItemSelected(@NonNull MenuItem menuItem) {
                if(menuItem.getItemId() == R.id.frag_b_1) {
                    Log.d("Check", "프래그먼트에서 b_1 메뉴 선택");
                    return true;
                } else if(menuItem.getItemId() == R.id.frag_b_2) {
                    Log.d("Check", "프래그먼트에서 b_2 메뉴 선택");
                    return true;
                } else if(menuItem.getItemId() == R.id.frag_b_3) {
                    Log.d("Check", "프래그먼트에서 b_3 메뉴 선택");
                    return true;
                } else {
                    return false;
                }
            }
        });

    }
}