package com.slzhibo.library.ui.adapter;

//import android.support.v4.app.Fragment;
import androidx.fragment.app.Fragment;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.slzhibo.library.model.zhibo.ZhuboListResponse;
import com.slzhibo.library.model.zhibo.ZhuboType;
import com.slzhibo.library.utils.live.HomeLiveAdapterUtils;

import java.util.List;

public class HomeLiveAdapter extends BaseQuickAdapter<ZhuboType, BaseViewHolder> {
    public HomeLiveAdapter(int i) {
        super(i);
    }

    public HomeLiveAdapter(Fragment fragment, int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, ZhuboType liveEntity) {

        HomeLiveAdapterUtils.convert(this.mContext, baseViewHolder, liveEntity);
    }
}
