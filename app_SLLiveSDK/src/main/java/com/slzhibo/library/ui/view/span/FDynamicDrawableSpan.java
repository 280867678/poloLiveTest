package com.slzhibo.library.ui.view.span;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import android.view.View;
import com.slzhibo.library.ui.view.span.ImageSpanHelper;
import java.lang.ref.WeakReference;

public abstract class FDynamicDrawableSpan extends DynamicDrawableSpan implements ImageSpanHelper {
    private SimpleImageSpanHelper mImageSpanHelper;
    private final WeakReference<View> mView;

    /* access modifiers changed from: protected */
    public abstract int getDefaultDrawableResId();

    /* access modifiers changed from: protected */
    public abstract Bitmap onGetBitmap();

    /* access modifiers changed from: protected */
    public abstract Drawable onGetDrawable();

    public FDynamicDrawableSpan(View view) {
        this.mView = new WeakReference<>(view);
    }

    public void updateCacheDrawable() {
        this.mImageSpanHelper.updateCacheDrawable();
    }

    public View getView() {
        return this.mView.get();
    }

    public Context getContext() {
        View view = getView();
        if (view == null) {
            return null;
        }
        return view.getContext();
    }

    private SimpleImageSpanHelper getImageSpanHelper() {
        if (this.mImageSpanHelper == null) {
            this.mImageSpanHelper = new SimpleImageSpanHelper(this);
        }
        return this.mImageSpanHelper;
    }

    public Drawable getDrawable() {
        Drawable onGetDrawable = onGetDrawable();
        int defaultDrawableResId = getDefaultDrawableResId();
        if (onGetDrawable == null) {
            try {
                onGetDrawable = new BitmapDrawable(getContext().getResources(), getContext().getResources().openRawResource(defaultDrawableResId));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        onGetDrawable.setBounds(0, 0, onGetDrawable.getIntrinsicWidth(), onGetDrawable.getIntrinsicHeight());
        getImageSpanHelper().processDrawable(onGetDrawable);
        return onGetDrawable;
    }

    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        getImageSpanHelper().draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
    }

    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return getImageSpanHelper().getSize(paint, charSequence, i, i2, fontMetricsInt);
    }

    @Override // com.slzhibo.library.ui.view.span.ImageSpanHelper
    public void setWidth(int i) {
        getImageSpanHelper().setWidth(i);
    }

    @Override // com.slzhibo.library.ui.view.span.ImageSpanHelper
    public void setHeight(int i) {
        getImageSpanHelper().setHeight(i);
    }

    @Override // com.slzhibo.library.ui.view.span.ImageSpanHelper
    public void setMarginLeft(int i) {
        getImageSpanHelper().setMarginLeft(i);
    }

    @Override // com.slzhibo.library.ui.view.span.ImageSpanHelper
    public void setMarginRight(int i) {
        getImageSpanHelper().setMarginRight(i);
    }

    @Override // com.slzhibo.library.ui.view.span.ImageSpanHelper
    public void setMarginBottom(int i) {
        getImageSpanHelper().setMarginBottom(i);
    }

    @Override // com.slzhibo.library.ui.view.span.ImageSpanHelper
    public void setVerticalAlignType(ImageSpanHelper.VerticalAlignType verticalAlignType) {
        getImageSpanHelper().setVerticalAlignType(verticalAlignType);
    }
}
