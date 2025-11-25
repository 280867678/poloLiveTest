package com.blmvl.blvl.activity;

import android.os.Bundle;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TableLayout;

import com.blmvl.blvl.R;
import com.blmvl.blvl.ijkplayer.IjkMediaPlayer;
import com.blmvl.blvl.ijkplayer.application.Settings;
import com.blmvl.blvl.ijkplayer.widget.media.AndroidMediaController;
import com.blmvl.blvl.ijkplayer.widget.media.IjkVideoView;
import com.slzhibo.library.API;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.zhibo.ZhuboType;
import com.slzhibo.library.utils.live.LiveManagerUtils;

public class LivePlayActivity extends AppCompatActivity {
    private ZhuboType liveInfoItem;
    private IjkVideoView mVideoView;
    private Settings mSettings;
    private AndroidMediaController mMediaController;
    private TableLayout mHudView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_live_play);

        this.liveInfoItem = LiveManagerUtils.getInstance().getCurrentLiveItem();
        ActionBar actionBar = getSupportActionBar();
//        mMediaController = new AndroidMediaController(this, false);
//        mMediaController.setSupportActionBar(actionBar);
        mHudView = (TableLayout) findViewById(R.id.hud_view);

        Log.e("LivePlayActivity：",API.URL);

        IjkMediaPlayer.loadLibrariesOnce(null);
        IjkMediaPlayer.native_profileBegin("libfqplayer.so");
//        this.mIjkplayerView = findViewById(R.id.video);
//        this.mIjkplayerView.setVideoPath(liveInfoItem.getDefPullStreamUrlStr());
//        this.mIjkplayerView.start();
        mVideoView = (IjkVideoView) findViewById(R.id.video_view);
//        mVideoView.setMediaController(mMediaController);
        mVideoView.setHudView(mHudView);
        mVideoView.setVideoPath(API.URL);
        mVideoView.start();

    }
}