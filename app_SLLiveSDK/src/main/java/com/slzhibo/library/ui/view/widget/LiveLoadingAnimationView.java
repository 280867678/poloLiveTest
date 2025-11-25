package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;

import android.util.AttributeSet;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;

import com.slzhibo.library.R;

public class LiveLoadingAnimationView extends AppCompatImageView {
    private AnimationDrawable frameAnimation;

    public LiveLoadingAnimationView(Context context) {
        super(context);
        initView(context);
    }

    public LiveLoadingAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        setImageDrawable(ContextCompat.getDrawable(context, R.drawable.fq_live_loading_animation_circle));
        this.frameAnimation = (AnimationDrawable) getDrawable();
    }

    public void showLoading() {
        post(new Runnable() {
            /* class com.slzhibo.library.ui.view.widget.$$Lambda$LiveLoadingAnimationView$YFP_ZPdix6skdfyJtEQXkOTFA */

            public final void run() {
                LiveLoadingAnimationView.this.lambda$showLoading$0$LiveLoadingAnimationView();
            }
        });
    }

    public /* synthetic */ void lambda$showLoading$0$LiveLoadingAnimationView() {
        AnimationDrawable animationDrawable = this.frameAnimation;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
    }

    public void stopLoading() {
        AnimationDrawable animationDrawable = this.frameAnimation;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.frameAnimation.stop();
        }
    }

    public void release() {
        AnimationDrawable animationDrawable = this.frameAnimation;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.frameAnimation.stop();
        }
        this.frameAnimation = null;
        setImageDrawable(null);
    }
}
