package com.slzhibo.library.utils.live;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseViewHolder;
import com.slzhibo.library.R;
import com.slzhibo.library.model.zhibo.ZhuboListResponse;
import com.slzhibo.library.model.zhibo.ZhuboType;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;

import java.util.List;

public class HomeLiveAdapterUtils {
    @SuppressLint("WrongConstant")
    public static void convert(Context context, BaseViewHolder baseViewHolder, ZhuboType liveEntity) {
        baseViewHolder.setText(R.id.tv_live_title, StringUtils.formatStrLen(liveEntity.getimg(), 15))
                .setText(R.id.tv_personal, liveEntity.gettitle())
                .setText(R.id.tv_nick_name, liveEntity.gettitle())
                .setText(R.id.tv_pre_notice, getPreNoticeStr(liveEntity))
                .setVisible(R.id.rl_live_status, !isLiving(liveEntity))
                .setGone(R.id.iv_live_dot, !false)
                .setVisible(R.id.rl_pre_notice_bg, isPreNotice(liveEntity))
                .setVisible(R.id.tv_ad, false)
                .setVisible(R.id.tv_personal, !false);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_pendant);
        String str = liveEntity.getimg();
        int i = 8;
        imageView.setVisibility(TextUtils.isEmpty(str) ? View.GONE : View.VISIBLE);
        if (!TextUtils.isEmpty(str)) {
            GlideUtils.loadImageNormal(context, imageView, str);
        }
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_label);
        String str2 = liveEntity.getimg();
        imageView2.setVisibility(TextUtils.isEmpty(str2) ? View.GONE : View.VISIBLE);
        if (!TextUtils.isEmpty(str2)) {
            GlideUtils.loadImageNormal(context, imageView2, str2);
        }
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_cover_identity);
        String coverIdentityUrl = liveEntity.getimg();
        if (!TextUtils.isEmpty(coverIdentityUrl)) {
            i = 0;
        }
        imageView3.setVisibility(i);
        if (!TextUtils.isEmpty(coverIdentityUrl)) {
            GlideUtils.loadImageNormal(context, imageView3, coverIdentityUrl);
        }


        Log.e("GlideUtils.loadAdBannerImageForRoundView::::",liveEntity.getimg());
        GlideUtils.loadAdBannerImageForRoundView(context, (ImageView) baseViewHolder.getView(R.id.iv_cover), TextUtils.isEmpty(liveEntity.getimg()) ? liveEntity.getimg() : liveEntity.getimg(), R.drawable.fq_ic_placeholder_corners);
//        Glide.with(context).load(liveEntity.getimg()).into((ImageView)baseViewHolder.getView(R.id.iv_cover));

        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_pay_ticket);
//        if (!liveEntity.isPayLiveTicket() || !isLiving(liveEntity) || liveEntity.isAd) {
            textView.setVisibility(View.INVISIBLE);
            return;
//        }
//        textView.setVisibility(View.VISIBLE);
//        textView.setText(context.getString(R.string.fq_pay_ticket_price));
    }

    public static boolean isPreNotice(ZhuboType liveEntity) {
        return false ;//!liveEntity.isAd && !TextUtils.isEmpty(liveEntity.herald) && !liveEntity.isOnLiving();
    }

    public static String getPreNoticeStr(ZhuboType liveEntity) {
//        if (liveEntity.isAd) {
//            return "";
//        }
        StringBuilder sb = new StringBuilder();
        sb.append(liveEntity.gettitle());
//        if (!TextUtils.isEmpty(liveEntity.publishTime)) {
//            sb.append("\n");
//            sb.append("(");
//            sb.append(DateUtils.getShortTime(NumberUtils.string2long(liveEntity.publishTime) * 1000));
//            sb.append(")");
//        }
        return sb.toString();
    }

    public static boolean isLiving(ZhuboType liveEntity) {
//        if (liveEntity.isAd) {
            return true;
//        }
//        return liveEntity.isOnLiving();
    }
}
