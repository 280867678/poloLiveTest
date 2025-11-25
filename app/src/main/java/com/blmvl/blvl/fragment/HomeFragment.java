package com.blmvl.blvl.fragment;

import android.graphics.drawable.Drawable;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;

import com.blmvl.blvl.R;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;


public class HomeFragment extends AbsLazyFragment {
    public ImageView f1189f;
    public Button button;


    public static HomeFragment newInstance() {
        return new HomeFragment();
    }

    @Override
    public int mo20158r() {
        return R.layout.fragment_home;
    }

    @Override
    public void initView(View view) {
        this.f1189f =  view.findViewById(R.id.imageView);
        button =  view.findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Glide.with(getContext()).load("http://pic0.iqiyipic.com/image/20220418/0c/c4/a_100453685_m_601_m4_480_270.jpg").into(f1189f);

                // 如果图片尺寸不固定，使用合适的大小
        Glide.with(getContext())
                .load("http://pic0.iqiyipic.com/image/20220418/0c/c4/a_100453685_m_601_m4_480_270.jpg")
                .apply(new RequestOptions()
                        .fitCenter()
                        .diskCacheStrategy(DiskCacheStrategy.ALL)
                        .skipMemoryCache(false))
                .into(f1189f);


            }
        });
    }

    @Override
    public void onLazyLoad() {
//        Glide.with(getContext()).load("http://pic0.iqiyipic.com/image/20220418/0c/c4/a_100453685_m_601_m4_480_270.jpg").into(this.f1189f);
        Glide.with(getContext())
                .load("http://pic0.iqiyipic.com/image/20220418/0c/c4/a_100453685_m_601_m4_480_270.jpg")
                .override(318, 424) // 指定实际尺寸
//                .error(R.drawable.error_placeholder) // 添加错误占位图
//                .placeholder(R.drawable.loading_placeholder) // 加载中占位图
                .listener(new RequestListener<Drawable>() {
                    @Override
                    public boolean onLoadFailed(@Nullable GlideException e, Object model,
                                                Target<Drawable> target, boolean isFirstResource) {
                        // 在onLoadFailed方法中添加详细判断
                        if (e != null) {
                            String errorMsg = e.getMessage();
                            if (errorMsg.contains("404") || errorMsg.contains("Not Found")) {
                                Log.e("GLIDExxxx", "图片资源不存在");
                            } else if (errorMsg.contains("timeout") || errorMsg.contains("Timeout")) {
                                Log.e("GLIDExxxx", "网络超时");
                            } else if (errorMsg.contains("SSL") || errorMsg.contains("certificate")) {
                                Log.e("GLIDExxxx", "SSL证书问题");
                            } else if (errorMsg.contains("ENOENT") || errorMsg.contains("No such file")) {
                                Log.e("GLIDExxxx", "文件路径错误");
                            } else {
                                Log.e("GLIDExxxx", "其他错误: " + errorMsg);
                            }
                        }

                        return false;
                    }

                    @Override
                    public boolean onResourceReady(Drawable resource, Object model,
                                                   Target<Drawable> target, DataSource dataSource,
                                                   boolean isFirstResource) {
                        return false;
                    }
                })
                .into(this.f1189f);
// 如果图片尺寸不固定，使用合适的大小
//        Glide.with(getContext())
//                .load("http://pic0.iqiyipic.com/image/20220418/0c/c4/a_100453685_m_601_m4_480_270.jpg")
//                .apply(new RequestOptions()
//                        .fitCenter()
//                        .diskCacheStrategy(DiskCacheStrategy.ALL)
//                        .skipMemoryCache(false))
//                .into(this.f1189f);

    }
}