package com.slzhibo.library.ui.view.custom;

import android.content.Context;

import android.util.AttributeSet;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;

import com.slzhibo.library.R;

public class SJMsgUnlockView extends LinearLayout {
    public SJMsgUnlockView(Context context) {
        super(context);
        initView(context);
    }

    public SJMsgUnlockView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        inflate(context, R.layout.fq_sj_layout_msg_unlock_view, this);
    }
}
