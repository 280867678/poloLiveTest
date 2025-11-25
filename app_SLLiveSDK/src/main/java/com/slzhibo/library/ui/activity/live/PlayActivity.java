package com.slzhibo.library.ui.activity.live;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.slzhibo.library.R;
//import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.zhibo.ZhuboType;
import com.slzhibo.library.ui.view.ijkplayer.IjkVideoView;
import com.slzhibo.library.ui.view.widget.CustomVerticalViewPager;
import com.slzhibo.library.ui.view.widget.RoundRelativeLayout;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.live.LiveManagerUtils;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class PlayActivity extends AppCompatActivity {
    private SLLiveFragment SLLiveFragment;
    private String liveEnterWay;
    private ZhuboType liveInfoItem;
    private FrameLayout mFragmentContainer;
    private FragmentManager mFragmentManager;
    private ArrayList<ZhuboType> mLiveList;
    private SLLiveActivity.MyPagerAdapter mPagerAdapter;
    private RelativeLayout mRoomContainer;
    private CustomVerticalViewPager mViewPager;
    private int mViewPagerCurrentPosition;
    private boolean mIsFirstLoading = false;
    private int mViewPagerLastPosition = -1;
    private int mLiveListPosition = -1;
    private IjkVideoView mIjkplayerView;
    TextView textView9;


    private boolean isFromRecyclerView;
    private ImageView ivCover;
    private OnPlayListener listener;
    public interface OnPlayListener {
        void onEndBuffering();

        void onNetError();

        void onPlaySuccess();

        void onScreenshot(Bitmap bitmap);

        void onStartBuffering();

        void resetPlay();
    }
    private Context mContext;
    private RoundRelativeLayout mCurrentPlayView;

    private RecyclerView recyclerView;
    private ArrayList<Integer> videoPositionList = new ArrayList<>();
    private int[] childLocal = new int[2];
    private int[] parentLocal = new int[2];
    private int currentPlayIndex = 0;
    private int playPosition = -1;
    private AtomicInteger ijkOnErrorCount = new AtomicInteger(0);
    private AtomicBoolean ijkOnPlaySuccessFlag = new AtomicBoolean(false);

    private IjkVideoView.OnPlayStateListener onPlayStateListener = new IjkVideoView.OnPlayStateListener() { // from class: com.slzhibo.library.utils.live.PlayManager.2
//        @Override // com.slzhibo.library.ui.view.ijkplayer.IjkVideoView.OnPlayStateListener, com.tomato.ijk.media.player.IMediaPlayer.OnInfoListener
//        public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
//            LogManager.m1188t("ijk 拉流监听 :" + i + ",extra = " + i2);
//            if (i == 3 || i == 10002) {
//                if (!ijkOnPlaySuccessFlag.get()) {
//                    ijkOnErrorCount.set(0);
//                    showPlayerView();
//                    if (isFromRecyclerView && ivCover != null) {
//                        AnimUtils.playHideAnimation(ivCover, 800L);
//                    }
//                    if (listener != null) {
//                        listener.onPlaySuccess();
//                    }
//                    ijkOnPlaySuccessFlag.set(true);
//                }
//            } else if (i == 701) {
//                if (isFromRecyclerView) {
//                    hidePlayerView();
//                }
//                if (listener != null) {
//                    listener.onStartBuffering();
//                }
//            } else if (i == 702) {
//                showPlayerView();
//                if (isFromRecyclerView && ivCover != null) {
//                    AnimUtils.playHideAnimation(ivCover, 800L);
//                }
//                if (listener != null) {
//                    listener.onEndBuffering();
//                }
//            }
//            return true;
//        }
//
//        @Override // com.slzhibo.library.ui.view.ijkplayer.IjkVideoView.OnPlayStateListener, com.tomato.ijk.media.player.IMediaPlayer.OnErrorListener
//        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
//            LogManager.m1188t("ijk onError ===> what = " + i + ",extra = " + i2);
//            if (ijkOnErrorCount.get() > 3) {
//                if (listener != null) {
//                    listener.onNetError();
//                }
//            } else if (listener != null) {
//                listener.resetPlay();
//            }
//            ijkOnErrorCount.incrementAndGet();
//            return true;
//        }
    };
    public void showPlayerView() {
        IjkVideoView ijkVideoView = this.mIjkplayerView;
        if (ijkVideoView != null) {
            ijkVideoView.setVisibility(View.VISIBLE);
        }
    }
    public void hidePlayerView() {
        ImageView imageView;
        if (this.isFromRecyclerView && (imageView = this.ivCover) != null) {
            clearAnimationAndSetVisible(imageView);
        }
        IjkVideoView ijkVideoView = this.mIjkplayerView;
        if (ijkVideoView != null) {
            ijkVideoView.setVisibility(View.INVISIBLE);
        }
    }
    private void clearAnimationAndSetVisible(View view) {
        if (view != null) {
            if (view.getAnimation() != null) {
                view.getAnimation().setAnimationListener(null);
            }
            view.clearAnimation();
            view.setVisibility(View.VISIBLE);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_play);
        this.mLiveList = LiveManagerUtils.getInstance().getLiveList();
        this.liveInfoItem = LiveManagerUtils.getInstance().getCurrentLiveItem();
        this.mLiveListPosition = LiveManagerUtils.getInstance().getCurrentLivePosition();
        this.liveEnterWay = getIntent().getStringExtra(ConstantUtils.RESULT_FLAG);
        textView9 = findViewById(R.id.textView9);
        textView9.setText(liveInfoItem.getaddress());
        Log.e("PlayActivity：", String.valueOf(this.mLiveList.size()));
        Log.e("PlayActivity：",this.liveInfoItem.getaddress()+"  **  "+this.liveInfoItem.getaddress());
        Log.e("PlayActivity：", String.valueOf(this.mLiveListPosition));
        Log.e("PlayActivity：",this.liveEnterWay);

//        initIjkVideoView();



        IjkMediaPlayer.loadLibrariesOnce(null);
        IjkMediaPlayer.native_profileBegin("libfqplayer.so");
        this.mIjkplayerView = findViewById(R.id.video);
        this.mIjkplayerView.setVideoPath(liveInfoItem.getaddress());
        this.mIjkplayerView.start();


    }

    private void initIjkVideoView() {
        IjkMediaPlayer.loadLibrariesOnce(null);
        IjkMediaPlayer.native_profileBegin("libfqplayer.so");
        this.mIjkplayerView = findViewById(R.id.video);

        mIjkplayerView.setMute(true);
        startPlayWithListener(liveInfoItem.getaddress());

    }

    private void startPlayWithListener(String defPullStreamUrlStr) {
        IjkVideoView ijkVideoView = this.mIjkplayerView;
        ijkVideoView.setOnPlayStateListener(this.onPlayStateListener);
        textView9.setText(defPullStreamUrlStr);
        this.mIjkplayerView.setVideoPath(defPullStreamUrlStr);
        this.mIjkplayerView.start();

    }
}