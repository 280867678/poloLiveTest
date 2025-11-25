package com.slzhibo.library.ui.view.ijkplayer;


import android.view.View;

import androidx.annotation.NonNull;

import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.slzhibo.library.ui.view.ijkplayer.IRenderView */
public interface IRenderView {

    /* renamed from: com.slzhibo.library.ui.view.ijkplayer.IRenderView$IRenderCallback */
    public interface IRenderCallback {
        void onSurfaceChanged(@NonNull ISurfaceHolder iSurfaceHolder, int i, int i2, int i3);

        void onSurfaceCreated(@NonNull ISurfaceHolder iSurfaceHolder, int i, int i2);

        void onSurfaceDestroyed(@NonNull ISurfaceHolder iSurfaceHolder);
    }

    /* renamed from: com.slzhibo.library.ui.view.ijkplayer.IRenderView$ISurfaceHolder */
    public interface ISurfaceHolder {
        void bindToMediaPlayer(IMediaPlayer iMediaPlayer);

        @NonNull
        IRenderView getRenderView();
    }

    void addRenderCallback(@NonNull IRenderCallback iRenderCallback);

    View getView();

    void removeRenderCallback(@NonNull IRenderCallback iRenderCallback);

    void setAspectRatio(int i);

    void setVideoRotation(int i);

    void setVideoSampleAspectRatio(int i, int i2);

    void setVideoSize(int i, int i2);

    boolean shouldWaitForResize();
}
