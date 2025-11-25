package com.blmvl.blvl.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.os.Environment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.blmvl.blvl.AppContext;
import com.blmvl.blvl.R;
import com.blmvl.blvl.activity.LivePlayActivity;
//import com.blmvl.blvl.ijkplayer.IjkVideoView;
import com.slzhibo.library.ui.activity.live.PlayActivity;
//import com.slzhibo.library.ui.view.ijkplayer.IjkVideoView;
import com.slzhibo.library.ui.view.ijkplayer.IjkVideoView;
import com.slzhibo.library.utils.AnimUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.LogManager;
import com.slzhibo.library.utils.live.PlayManager;
import com.tomato.ijk.media.player.IMediaPlayer;
import com.tomato.ijk.media.player.IjkMediaPlayer;


public class GameFragment extends AbsFragment {


    public static GameFragment m20456b(String str, int i) {
        GameFragment gameFragment = new GameFragment();
        Bundle bundle = new Bundle();
        bundle.putString("data_bean", str);
        bundle.putInt("key_type", i);
        gameFragment.setArguments(bundle);
        return gameFragment;
    }
    Button button;
    EditText editText;
    LinearLayout lin;
    private PlayManager playManager;
    public Context mContext;
    private IjkVideoView mIjkplayerView;

    @Override
    public void mo20157a(View view) {
        button = view.findViewById(R.id.button);
        editText = view.findViewById(R.id.edit);
        lin = view.findViewById(R.id.line);
//        IjkMediaPlayer.loadLibrariesOnce(null);
//        IjkMediaPlayer.native_profileBegin("libfqplayer.so");
        this.mIjkplayerView = view.findViewById(R.id.video);
//        this.lin.addView(this.mIjkplayerView);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startPlayWithListener(Environment.getExternalStorageDirectory().getPath() + "/video.mp4");
            }
        });


    }

    @Override
    public int mo20158r() {
        return R.layout.fragment_game;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }


    @Override // android.support.p001v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    public void startPlayWithListener(String str) {


        if (mIjkplayerView != null) {
//            mIjkplayerView.setOnPlayStateListener(this.onPlayStateListener);
//            Toast.makeText(mContext, TAG+"startPlayWithListener PlayManager播放地址："+str, Toast.LENGTH_SHORT).show();
//            Log.e(TAG,"startPlayWithListener PlayManager播放地址："+str);
            this.mIjkplayerView.setVideoPath(str);
            this.mIjkplayerView.start();
        }else {
            Toast.makeText(mContext, "startPlayWithListener ijkVideoView == null"+str, Toast.LENGTH_SHORT).show();
//            Log.e(TAG,"startPlayWithListener ijkVideoView == null");
        }
    }
//    private final IjkVideoView.OnPlayStateListener onPlayStateListener = new IjkVideoView.OnPlayStateListener() { // from class: com.slzhibo.library.utils.live.PlayManager.2
//        @Override // com.slzhibo.library.ui.view.ijkplayer.IjkVideoView.OnPlayStateListener, com.tomato.ijk.media.player.IMediaPlayer.OnInfoListener
//        public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
//            Log.i("debug_t", "ijk 拉流监听 :" + i + ",extra = " + i2);
//            LogManager.t("ijk 拉流监听 :" + i + ",extra = " + i2);
////            if (i == 3 || i == 10002) {
////                if (!PlayManager.this.ijkOnPlaySuccessFlag.get()) {
////                    PlayManager.this.ijkOnErrorCount.set(0);
////                    PlayManager.this.showPlayerView();
////                    if (PlayManager.this.isFromRecyclerView && PlayManager.this.ivCover != null) {
////                        AnimUtils.playHideAnimation(PlayManager.this.ivCover, 800L);
////                    }
////                    if (PlayManager.this.listener != null) {
////                        PlayManager.this.listener.onPlaySuccess();
////                    }
////                    PlayManager.this.ijkOnPlaySuccessFlag.set(true);
////                }
////            } else if (i == 701) {
////                if (PlayManager.this.isFromRecyclerView) {
////                    PlayManager.this.hidePlayerView();
////                }
////                if (PlayManager.this.listener != null) {
////                    PlayManager.this.listener.onStartBuffering();
////                }
////            } else if (i == 702) {
////                PlayManager.this.showPlayerView();
////                if (PlayManager.this.isFromRecyclerView && PlayManager.this.ivCover != null) {
////                    AnimUtils.playHideAnimation(PlayManager.this.ivCover, 800L);
////                }
////                if (PlayManager.this.listener != null) {
////                    PlayManager.this.listener.onEndBuffering();
////                }
////            }
//            return true;
//        }
//
//        @Override // com.slzhibo.library.ui.view.ijkplayer.IjkVideoView.OnPlayStateListener, com.tomato.ijk.media.player.IMediaPlayer.OnErrorListener
//        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
//            Log.i("debug_t", "ijk onError ===> what = " + i + ",extra = " + i2);
////            LogManager.t("ijk onError ===> what = " + i + ",extra = " + i2);
////            if (PlayManager.this.ijkOnErrorCount.get() > 3) {
////                if (PlayManager.this.listener != null) {
////                    PlayManager.this.listener.onNetError();
////                }
////            } else if (PlayManager.this.listener != null) {
////                PlayManager.this.listener.resetPlay();
////            }
////            PlayManager.this.ijkOnErrorCount.incrementAndGet();
//            return true;
//        }
//    };



}