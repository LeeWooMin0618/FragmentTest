package com.example.actionbar_test01;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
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
import androidx.appcompat.widget.Toolbar;

import java.util.Objects;

public class BlankFragmentA extends Fragment {

    // 툴바 변수 추가
    private Toolbar toolbar;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        Log.i("MyCheck", "Fragment의 onAttach 실행");
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // actionBar에 메뉴가 있는지 설정
        setHasOptionsMenu(true); // deprecated
        Log.i("MyCheck", "Fragment의 onCreate 실행");
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_blank_a, container, false);
        //return inflater.inflate(R.layout.fragment_blank_a, container, false);
        Log.i("MyCheck", "Fragment의 oncreateView 실행");
        return view;
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Log.i("MyCheck", "Fragment의 onViewCreated 실행");
        // 프래그먼트에서 상위 Activity의 title 확인 - 기본 프로젝트 이름이 된다.
        MainActivity mainActivity = (MainActivity) getActivity();
        String title = mainActivity.getTitle().toString();
        Log.i("Check", title + " : FragementA에서 확인한 것");
        // 프래그먼트에서 상위 Activito의 title 확인
        // Activity의 actionBar를 가져온다.
        ActionBar actionBar = ((MainActivity) getActivity()).getSupportActionBar();
        // actionBar가 있으면... actionBar의 getTitle()로 title 가져온다. / actionBar의 title 다시 설저 ㅇ
        if(actionBar != null) {
            String currentTitle = Objects.requireNonNull(actionBar.getTitle()).toString();
            Log.i("Check", "프래그먼트A에서 확인한 activity actionbar의 title은 " + currentTitle);
            // actionbar의 title 변경하기
            actionBar.setTitle("프래그먼트A에서 제목 변경");
        }

        // 메뉴 설정
        MenuHost menuHost = requireActivity(); // Activity가 MenuHost 역할을 한다.
        menuHost.addMenuProvider(new MenuProvider() {
            @Override
            public void onCreateMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
                menu.clear(); // 기존 메뉴 제거
                menuInflater.inflate(R.menu.menu_item_frag_a, menu); // 프래그먼트 전용 메뉴 추가
            }

            @Override
            public boolean onMenuItemSelected(@NonNull MenuItem menuItem) {
                if(menuItem.getItemId() == R.id.frag_a_1) {
                    Log.d("Check", "프래그먼트에서 a_1 메뉴 선택");
                    return true;
                } else if(menuItem.getItemId() == R.id.frag_a_2) {
                    Log.d("Check", "프래그먼트에서 a_2 메뉴 선택");
                    return true;
                } else if(menuItem.getItemId() == R.id.frag_a_3) {
                    Log.d("Check", "프래그먼트에서 a_3 메뉴 선택");
                    return true;
                } else {
                    return false;
                }
            }
        });
    }

    @Override
    public void onStart() {
        super.onStart();
        Log.i("MyCheck", "Fragment의 onStart 실행");
    }

    @Override
    public void onResume() {
        super.onResume();
        Log.i("MyCheck", "Fragment의 onResume 실행");
    }

    @Override
    public void onPause() {
        super.onPause();
        Log.i("MyCheck", "Fragment의 onPause 실행");
    }

    @Override
    public void onStop() {
        super.onStop();
        Log.i("MyCheck", "Fragment의 onStop 실행");
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        Log.i("MyCheck", "Fragment의 onDestroyView 실행");
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.i("MyCheck", "Fragment의 onDestroy 실행");
    }

    @Override
    public void onDetach() {
        super.onDetach();
        Log.i("MyCheck", "Fragment의 onDetach 실행");
    }
}