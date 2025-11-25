package com.slzhibo.library.ui.activity.live;

import android.os.Bundle;

import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.blankj.utilcode.util.SPUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.SimpleTarget;
import com.google.gson.Gson;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.zhibo.ZhuboListResponse;
import com.slzhibo.library.model.zhibo.ZhuboType;
import com.slzhibo.library.ui.activity.live.SLLiveFragment;
import com.slzhibo.library.ui.view.widget.CustomVerticalViewPager;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.LiveManagerUtils;
import com.slzhibo.library.utils.permission.PermissionX;
import com.slzhibo.library.utils.permission.callback.RequestCallback;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class SLLiveActivity extends BaseActivity<BasePresenter> implements SLLiveFragment.OnFragmentInteractionListener {
    private String liveEnterWay;
    private ZhuboType liveInfoItem;
    private FrameLayout mFragmentContainer;
    private FragmentManager mFragmentManager;
    private boolean mIsFirstLoading = false;
    private List<ZhuboType> mLiveList;
    private int mLiveListPosition = -1;
    private MyPagerAdapter mPagerAdapter;
    private RelativeLayout mRoomContainer;
    private SLLiveFragment mSlLiveFragment;
    private CustomVerticalViewPager mViewPager;
    private int mViewPagerCurrentPosition;
    private int mViewPagerLastPosition = -1;
    private String uploadDataEnterSource;

    /* Return type fixed from 'com.slzhibo.library.ui.presenter.SLLivePresenter' to match base method */
    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public BasePresenter createPresenter() {
        return null;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_activity_sl_live;
    }

    @Override // android.support.v4.app.SupportActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, com.slzhibo.library.base.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity
    public void onCreate(@Nullable Bundle bundle) {
        this.mLiveList = LiveManagerUtils.getInstance().getLiveList();
        this.liveInfoItem = LiveManagerUtils.getInstance().getCurrentLiveItem();
        this.mLiveListPosition = LiveManagerUtils.getInstance().getCurrentLivePosition();
        this.liveEnterWay = getIntent().getStringExtra(ConstantUtils.RESULT_FLAG);
        this.uploadDataEnterSource = getIntent().getStringExtra(ConstantUtils.RESULT_ENTER_SOURCE);
        super.onCreate(bundle);
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setTitle(getString(R.string.fq_title_user_watch_live));
        this.mRoomContainer = (RelativeLayout) LayoutInflater.from(this).inflate(R.layout.fq_view_room_container, (ViewGroup) null);
        this.mFragmentContainer = (FrameLayout) this.mRoomContainer.findViewById(R.id.fragment_container);
        this.mViewPager = (CustomVerticalViewPager) findViewById(R.id.view_pager);
        this.mSlLiveFragment = SLLiveFragment.newInstance(this.liveInfoItem, this.liveEnterWay );
        this.mFragmentManager = getSupportFragmentManager();
        this.mPagerAdapter = new MyPagerAdapter();
        this.mViewPager.setOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() {
            /* class com.slzhibo.library.ui.activity.live.SLLiveActivity.AnonymousClass1 */

            @Override // android.support.v4.view.ViewPager.SimpleOnPageChangeListener, android.support.v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
                SLLiveActivity.this.mViewPagerCurrentPosition = i;
            }
        });
        this.mViewPager.setPageTransformer(false, new ViewPager.PageTransformer() {
            /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveActivity$q6Tlr0LAZ7LPSOedGhXaU64hT8 */

            @Override // android.support.v4.view.ViewPager.PageTransformer
            public final void transformPage(View view, float f) {
                SLLiveActivity.this.lambda$initView$0$SLLiveActivity(view, f);
            }
        });
        this.mViewPager.setAdapter(this.mPagerAdapter);
        if (this.mLiveList.size() > 1) {
            this.mViewPager.setCurrentItem((this.mLiveList.size() * 1000) + this.mLiveListPosition);
        }
        initPermission();
    }

    public /* synthetic */ void lambda$initView$0$SLLiveActivity(View view, float f) {
        View findViewById;
        ViewGroup viewGroup = (ViewGroup) view;
        if (!(f >= 0.0f || viewGroup.getId() == this.mViewPagerCurrentPosition || (findViewById = viewGroup.findViewById(R.id.room_container)) == null || findViewById.getParent() == null || !(findViewById.getParent() instanceof ViewGroup))) {
            SLLiveFragment sLLiveFragment = this.mSlLiveFragment;
            if (sLLiveFragment != null && sLLiveFragment.isAdded()) {
                this.mSlLiveFragment.onFragmentPageChangeListener();
            }
            ((ViewGroup) findViewById.getParent()).removeView(findViewById);
        }
        int id = viewGroup.getId();
        int i = this.mViewPagerCurrentPosition;
        if (id == i && f == 0.0f && i != this.mViewPagerLastPosition) {
            if (this.mRoomContainer.getParent() != null && (this.mRoomContainer.getParent() instanceof ViewGroup)) {
                ((ViewGroup) this.mRoomContainer.getParent()).removeView(this.mRoomContainer);
            }
            loadVideoAndChatRoom(viewGroup, this.mViewPagerCurrentPosition);
        }
    }

    private void loadVideoAndChatRoom(ViewGroup viewGroup, int i) {
        if (!this.mIsFirstLoading) {
            this.mFragmentManager.beginTransaction().add(this.mFragmentContainer.getId(), this.mSlLiveFragment).commitAllowingStateLoss();
            this.mIsFirstLoading = true;
        } else if (this.mLiveList.size() > 0) {
            this.mSlLiveFragment.resetLiveRoom(getCurrentItem(i), "1");
        }
        viewGroup.addView(this.mRoomContainer);
        this.mViewPagerLastPosition = i;
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.service.NetworkChangeReceiver.NetChangeListener
    public void onNetChangeListener(int i) {
        if (i != -1) {
            if (i == 0) {
                try {
                    showMobileNetDialog();
                } catch (Exception unused) {
                }
            }
        } else if (this.mSlLiveFragment != null && this.mSlLiveFragment.isAdded()) {
            this.mSlLiveFragment.onNetNone();
        }
    }

    private void showMobileNetDialog() {
        if (!SPUtils.getInstance().getBoolean(ConstantUtils.SHOW_MOBIE_TIP, false)) {
            SLLiveFragment sLLiveFragment = this.mSlLiveFragment;
            if (sLLiveFragment != null && sLLiveFragment.isAdded()) {
//                this.mSlLiveFragment.on4G();
            }
        } else if (!hasRemindTraffic) {
            hasRemindTraffic = true;
            showToast(R.string.fq_mobile_tip);
        }
    }

    private int formatLiveListPosition(int i) {
        if (i < 0 || i >= this.mLiveList.size()) {
            return 0;
        }
        return i;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private ZhuboType getCurrentItem(int i) {
        List<ZhuboType> arrayList = this.mLiveList;
        return arrayList.get(formatLiveListPosition(i % arrayList.size()));
    }

    private void initPermission() {
        PermissionX.init(this).permissions("android.permission.RECORD_AUDIO").request(new RequestCallback() {
            /* class com.slzhibo.library.ui.activity.live.SLLiveActivity.AnonymousClass2 */

            @Override // com.slzhibo.library.utils.permission.callback.RequestCallback
            public void onResult(boolean z, List<String> list, List<String> list2) {
            }
        });
    }

    @Override // com.slzhibo.library.ui.activity.live.SLLiveFragment.OnFragmentInteractionListener
    public void setViewPagerScroll(boolean z) {
        this.mViewPager.setScroll(z);
    }

    @Override // com.slzhibo.library.ui.activity.live.SLLiveFragment.OnFragmentInteractionListener
    public void updateLiveRoomInfo() {
//        SLLiveSDK.getSingleton().onAllLiveListUpdate(bindToLifecycle(), new ResultCallBack<List<LiveEntity>>() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveActivity.AnonymousClass3 */
//
//            @Override // com.slzhibo.library.http.ResultCallBack
//            public void onError(int i, String str) {
//            }
//
//            public void onSuccess(List<LiveEntity> list) {
//                SLLiveActivity.this.mLiveList = new ArrayList(list);
//                SLLiveActivity.this.mPagerAdapter.notifyDataSetChanged();
//            }
//        });



        OkGo.<String>get("http://api.hclyz.com:81/mf/jsonmihu.txt").execute(new StringCallback() {
            @Override
            public void onSuccess(Response<String> response) {
                // 使用Gson解析
                Gson gson = new Gson();
                ZhuboListResponse platformData = gson.fromJson(response.body(), ZhuboListResponse.class);
                SLLiveActivity.this.mLiveList = new ArrayList(platformData.getZhubo());
                SLLiveActivity.this.mPagerAdapter.notifyDataSetChanged();
//                if (!HomeSortPresenter.this.isViewNull() ) {
//                    ((IHomeSortView) HomeSortPresenter.this.getView()).onDataListSuccess(platformData.getZhubo(), false, z2);
//                }

            }

            @Override
            public void onError(Response<String> response) {
                super.onError(response);

                Log.e("HomePresenter:", "getLabelListService onError 1");
            }
        });



    }

    /* access modifiers changed from: private */
    public class MyPagerAdapter extends PagerAdapter {
        @Override // android.support.v4.view.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        private MyPagerAdapter() {
        }

        @Override // android.support.v4.view.PagerAdapter
        public int getCount() {
            return (SLLiveActivity.this.mLiveList.isEmpty() || SLLiveActivity.this.mLiveList.size() == 1) ? 1 : Integer.MAX_VALUE;
        }

        @Override // android.support.v4.view.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.fq_view_room_item, (ViewGroup) null);
            inflate.setId(i);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.anchor_img);
            if (SLLiveActivity.this.mLiveList.size() > 0) {
                ZhuboType currentItem = SLLiveActivity.this.getCurrentItem(i);


                Log.e("SLLiveActivity:", "MyPagerAdapter  instantiateItem");

                if (currentItem != null) {
//                    Glide.with(SLLiveActivity.this.mContext).load(currentItem.getimg()).into( imageView);
                    GlideUtils.loadImageBlur(SLLiveActivity.this.mContext, imageView, TextUtils.isEmpty(currentItem.getimg()) ? currentItem.gettitle() : currentItem.getimg(), R.drawable.fq_shape_default_cover_bg);
                } else {
                    GlideUtils.loadImageBlur(SLLiveActivity.this.mContext, imageView, null, R.drawable.fq_shape_default_cover_bg);
                }
            }
            viewGroup.addView(inflate);
            return inflate;
        }

        @Override // android.support.v4.view.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView(viewGroup.findViewById(i));
        }
    }
}























//package com.slzhibo.library.ui.activity.live;
//
//import android.os.Bundle;
//
////package com.slzhibo.library.ui.activity.live;
//
////import android.support.annotation.Nullable;
////import android.support.v4.app.FragmentManager;
////import android.support.v4.view.ViewPager;
//import android.text.TextUtils;
//import android.util.Log;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.FrameLayout;
//import android.widget.ImageView;
//import android.widget.RelativeLayout;
//
//import androidx.annotation.Nullable;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.fragment.app.FragmentManager;
//import androidx.viewpager.widget.PagerAdapter;
//import androidx.viewpager.widget.ViewPager;
//
//import com.blankj.utilcode.util.SPUtils;
//
//import com.google.gson.Gson;
//import com.lzy.okgo.OkGo;
//import com.lzy.okgo.callback.StringCallback;
//import com.lzy.okgo.model.Response;
//import com.slzhibo.library.R;
//import com.slzhibo.library.SLLiveSDK;
//import com.slzhibo.library.base.BaseActivity;
//import com.slzhibo.library.base.BasePresenter;
//import com.slzhibo.library.http.ResultCallBack;
//import com.slzhibo.library.model.LiveEntity;
//import com.slzhibo.library.model.zhibo.ZhuboListResponse;
//import com.slzhibo.library.model.zhibo.ZhuboType;
//import com.slzhibo.library.ui.activity.live.SLLiveFragment;
//import com.slzhibo.library.ui.presenter.HomeSortPresenter;
//import com.slzhibo.library.ui.view.iview.IHomeSortView;
//import com.slzhibo.library.ui.view.widget.CustomVerticalViewPager;
//import com.slzhibo.library.utils.ConstantUtils;
//import com.slzhibo.library.utils.GlideUtils;
//import com.slzhibo.library.utils.live.LiveManagerUtils;
//import com.slzhibo.library.utils.permission.PermissionX;
//import com.slzhibo.library.utils.permission.callback.RequestCallback;
//import java.util.ArrayList;
//import java.util.List;
//
//
//
//
///* loaded from: classes3.dex */
//public class SLLiveActivity extends BaseActivity<BasePresenter> implements SLLiveFragment.OnFragmentInteractionListener {
//    private SLLiveFragment SLLiveFragment;
//    private String liveEnterWay;
//    private ZhuboType liveInfoItem;
//    private FrameLayout mFragmentContainer;
//    private FragmentManager mFragmentManager;
//    private ArrayList<ZhuboType> mLiveList;
//    private MyPagerAdapter mPagerAdapter;
//    private RelativeLayout mRoomContainer;
//    private CustomVerticalViewPager mViewPager;
//    private int mViewPagerCurrentPosition;
//    private boolean mIsFirstLoading = false;
//    private int mViewPagerLastPosition = -1;
//    private int mLiveListPosition = -1;
//
//    @Override // com.slzhibo.library.base.BaseActivity
//    public BasePresenter createPresenter() {
//        return null;
//    }
//
//    @Override // com.slzhibo.library.base.BaseActivity
//    protected int getLayoutId() {
//        return R.layout.fq_activity_sl_live;
//    }
//
//    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
//    public void onCreate(@Nullable Bundle bundle) {
//        this.mLiveList = LiveManagerUtils.getInstance().getLiveList();
//        this.liveInfoItem = LiveManagerUtils.getInstance().getCurrentLiveItem();
//        this.mLiveListPosition = LiveManagerUtils.getInstance().getCurrentLivePosition();
//        this.liveEnterWay = getIntent().getStringExtra(ConstantUtils.RESULT_FLAG);
//        super.onCreate(bundle);
//    }
//
//    @Override // android.app.Activity
//    protected void onRestoreInstanceState(Bundle bundle) {
//        super.onRestoreInstanceState(bundle);
//    }
//
//    @Override // com.slzhibo.library.base.BaseActivity
//    public void initView(Bundle bundle) {
//        setTitle(getString(R.string.fq_title_user_watch_live));
//        this.mRoomContainer = (RelativeLayout) LayoutInflater.from(this).inflate(R.layout.fq_view_room_container, (ViewGroup) null);
//        this.mFragmentContainer = (FrameLayout) this.mRoomContainer.findViewById(R.id.fragment_container);
//        this.mViewPager = (CustomVerticalViewPager) findViewById(R.id.view_pager);
//        this.SLLiveFragment = SLLiveFragment.newInstance(this.liveInfoItem, this.liveEnterWay);
//        this.mFragmentManager = getSupportFragmentManager();
//        this.mPagerAdapter = new MyPagerAdapter();
//        this.mViewPager.setOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.slzhibo.library.ui.activity.live.SLLiveActivity.1
//            @Override // android.support.v4.view.ViewPager.SimpleOnPageChangeListener, android.support.v4.view.ViewPager.OnPageChangeListener
//            public void onPageScrolled(int i, float f, int i2) {
//                SLLiveActivity.this.mViewPagerCurrentPosition = i;
//            }
//        });
//        this.mViewPager.setPageTransformer(false, new ViewPager.PageTransformer() { // from class: com.slzhibo.library.ui.activity.live.-$$Lambda$SLLiveActivity$q6Tlr0LAZ7LPSOedGhXaU6-4hT8
//            @Override // android.support.v4.view.ViewPager.PageTransformer
//            public final void transformPage(View view, float f) {
//                SLLiveActivity.this.lambda$initView$0$SLLiveActivity(view, f);
//            }
//        });
//        this.mViewPager.setAdapter(this.mPagerAdapter);
//        if (this.mLiveList.size() > 1) {
//            this.mViewPager.setCurrentItem((this.mLiveList.size() * 1000) + this.mLiveListPosition);
//        }
//        initPermission();
//    }
//
//    public /* synthetic */ void lambda$initView$0$SLLiveActivity(View view, float f) {
//        View findViewById;
//        ViewGroup viewGroup = (ViewGroup) view;
//        if (!(f >= 0.0f || viewGroup.getId() == this.mViewPagerCurrentPosition || (findViewById = viewGroup.findViewById(R.id.room_container)) == null || findViewById.getParent() == null || !(findViewById.getParent() instanceof ViewGroup))) {
//            SLLiveFragment sLLiveFragment = this.SLLiveFragment;
//            if (sLLiveFragment != null && sLLiveFragment.isAdded()) {
//                this.SLLiveFragment.onFragmentPageChangeListener();
//            }
//            ((ViewGroup) findViewById.getParent()).removeView(findViewById);
//        }
//        int id = viewGroup.getId();
//        int i = this.mViewPagerCurrentPosition;
//        if (id == i && f == 0.0f && i != this.mViewPagerLastPosition) {
//            if (this.mRoomContainer.getParent() != null && (this.mRoomContainer.getParent() instanceof ViewGroup)) {
//                ((ViewGroup) this.mRoomContainer.getParent()).removeView(this.mRoomContainer);
//            }
//            loadVideoAndChatRoom(viewGroup, this.mViewPagerCurrentPosition);
//        }
//    }
//
//    private void loadVideoAndChatRoom(ViewGroup viewGroup, int i) {
//        if (!this.mIsFirstLoading) {
//            this.mFragmentManager.beginTransaction().add(this.mFragmentContainer.getId(), this.SLLiveFragment).commitAllowingStateLoss();
//            this.mIsFirstLoading = true;
//        } else if (this.mLiveList.size() > 0) {
//            this.SLLiveFragment.resetLiveRoom(getCurrentItem(i), "1");
//        }
//        viewGroup.addView(this.mRoomContainer);
//        this.mViewPagerLastPosition = i;
//    }
//
//    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.service.NetworkChangeReceiver.NetChangeListener
//    public void onNetChangeListener(int i) {
//        try {
//            if (i != -1) {
//                if (i == 0) {
//                    showMobileNetDialog();
//                }
//            } else if (this.SLLiveFragment != null && this.SLLiveFragment.isAdded()) {
//                this.SLLiveFragment.onNetNone();
//            }
//        } catch (Exception unused) {
//        }
//    }
//
//    private void showMobileNetDialog() {
//        if (!SPUtils.getInstance().getBoolean(ConstantUtils.SHOW_MOBIE_TIP, false)) {
//            SLLiveFragment sLLiveFragment = this.SLLiveFragment;
//            if (sLLiveFragment != null && sLLiveFragment.isAdded()) {
//                this.SLLiveFragment.on4G();
//            }
//        } else if (!BaseActivity.hasRemindTraffic) {
//            BaseActivity.hasRemindTraffic = true;
//            showToast(R.string.fq_mobile_tip);
//        }
//    }
//
//    private int formatLiveListPosition(int i) {
//        if (i < 0 || i >= this.mLiveList.size()) {
//            return 0;
//        }
//        return i;
//    }
//
//    public ZhuboType getCurrentItem(int i) {
//        ArrayList<ZhuboType> arrayList = this.mLiveList;
//        return arrayList.get(formatLiveListPosition(i % arrayList.size()));
//    }
//
//    private void initPermission() {
//        PermissionX.init(this).permissions("android.permission.RECORD_AUDIO").request(new RequestCallback() { // from class: com.slzhibo.library.ui.activity.live.SLLiveActivity.2
//            @Override // com.slzhibo.library.utils.permission.callback.RequestCallback
//            public void onResult(boolean z, List<String> list, List<String> list2) {
//            }
//        });
//    }
//
//    @Override // com.slzhibo.library.ui.activity.live.SLLiveFragment.OnFragmentInteractionListener
//    public void setViewPagerScroll(boolean z) {
//        this.mViewPager.setScroll(z);
//    }
//
//    @Override // com.slzhibo.library.ui.activity.live.SLLiveFragment.OnFragmentInteractionListener
//    public void updateLiveRoomInfo() {
////        SLLiveSDK.getSingleton().onAllLiveListUpdate(bindToLifecycle(), new ResultCallBack<List<ZhuboType>>() { // from class: com.slzhibo.library.ui.activity.live.SLLiveActivity.3
////            @Override // com.slzhibo.library.http.ResultCallBack
////            public void onError(int i, String str) {
////            }
////
////            public void onSuccess(List<ZhuboType> list) {
////                SLLiveActivity.this.mLiveList = new ArrayList(list);
////                SLLiveActivity.this.mPagerAdapter.notifyDataSetChanged();
////            }
////        });
//
//        OkGo.<String>get("http://api.hclyz.com:81/mf/jsonmihu.txt").execute(new StringCallback() {
//            @Override
//            public void onSuccess(Response<String> response) {
//                // 使用Gson解析
//                Gson gson = new Gson();
//                ZhuboListResponse platformData = gson.fromJson(response.body(), ZhuboListResponse.class);
//                SLLiveActivity.this.mLiveList = new ArrayList(platformData.getZhubo());
//                SLLiveActivity.this.mPagerAdapter.notifyDataSetChanged();
////                if (!HomeSortPresenter.this.isViewNull() ) {
////                    ((IHomeSortView) HomeSortPresenter.this.getView()).onDataListSuccess(platformData.getZhubo(), false, z2);
////                }
//
//            }
//
//            @Override
//            public void onError(Response<String> response) {
//                super.onError(response);
//
//                Log.e("HomePresenter:", "getLabelListService onError 1");
//            }
//        });
//
//
//
//    }
//
//    /* loaded from: classes3.dex */
//    public class MyPagerAdapter extends PagerAdapter {
//        @Override // android.support.v4.view.PagerAdapter
//        public boolean isViewFromObject(View view, Object obj) {
//            return view == obj;
//        }
//
//        private MyPagerAdapter() {
////            SLLiveActivity.this = r1;
//        }
//
//        @Override // android.support.v4.view.PagerAdapter
//        public int getCount() {
//            return (SLLiveActivity.this.mLiveList.isEmpty() || SLLiveActivity.this.mLiveList.size() == 1) ? 1 : Integer.MAX_VALUE;
//        }
//
//        @Override // android.support.v4.view.PagerAdapter
//        public Object instantiateItem(ViewGroup viewGroup, int i) {
//            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.fq_view_room_item, (ViewGroup) null);
//            inflate.setId(i);
//            ImageView imageView = (ImageView) inflate.findViewById(R.id.anchor_img);
//            if (SLLiveActivity.this.mLiveList.size() > 0) {
//                ZhuboType currentItem = SLLiveActivity.this.getCurrentItem(i);
////                if (currentItem != null) {
////                    GlideUtils.loadImageBlur(( SLLiveActivity.this).mContext, imageView, TextUtils.isEmpty(currentItem.getimg()) ? currentItem.getimg() : currentItem.getimg(), R.drawable.fq_shape_default_cover_bg);
////                } else {
////                    GlideUtils.loadImageBlur(( SLLiveActivity.this).mContext, imageView, null, R.drawable.fq_shape_default_cover_bg);
////                }
//            }
//            viewGroup.addView(inflate);
//            return inflate;
//        }
//
//        @Override // android.support.v4.view.PagerAdapter
//        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
//            viewGroup.removeView(viewGroup.findViewById(i));
//        }
//    }
//}
