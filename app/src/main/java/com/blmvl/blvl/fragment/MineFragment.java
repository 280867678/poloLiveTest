package com.blmvl.blvl.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.blmvl.blvl.R;
import com.bumptech.glide.Glide;
import com.slzhibo.library.ui.view.widget.SquareImageView;
import com.slzhibo.library.utils.GlideUtils;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link MineFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class MineFragment extends Fragment {


    private String mParam1;
    private String mParam2;
    Context mContext;

    public MineFragment() {
        // Required empty public constructor
    }
    @Override // android.support.p001v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext =   context;
    }

    public static MineFragment newInstance(String param1, String param2) {
        MineFragment fragment = new MineFragment();
        Bundle args = new Bundle();
//        args.putString(ARG_PARAM1, param1);
//        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
//            mParam1 = getArguments().getString(ARG_PARAM1);
//            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment


        View view = inflater.inflate(R.layout.fragment_mine, container, false);
        SquareImageView ivCover = view.findViewById(R.id.iv_cover);
        ImageView  ivCovers = view.findViewById(R.id.iv_covers);
        ImageView  fuck = view.findViewById(R.id.fuck);

//        GlideUtils.loadAdBannerImageForRoundView(mContext, (ImageView) ivCover, "https://pic1.iqiyipic.com/image/20251017/49/74/a_100680349_m_601_m5_318_424.webp", R.drawable.fq_ic_placeholder_corners);
        Glide.with(mContext).load("https://pic1.iqiyipic.com/image/20251017/49/74/a_100680349_m_601_m5_318_424.webp").into(ivCover);
        Glide.with(mContext).load("https://pic1.iqiyipic.com/image/20251017/49/74/a_100680349_m_601_m5_318_424.webp").into(ivCovers);
        Glide.with(mContext).load("https://pic1.iqiyipic.com/image/20251017/49/74/a_100680349_m_601_m5_318_424.jpg").into(fuck);

        return view;
    }

    public static Fragment newInstance() {
        return new MineFragment();
    }

}