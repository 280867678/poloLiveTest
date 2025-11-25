package com.slzhibo.library.ui.presenter;

import android.content.Context;
import android.util.Log;

import com.google.gson.Gson;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultModel;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.ZhuBorResultFunction;
import com.slzhibo.library.http.function.ZhuboResponseModel;
import com.slzhibo.library.model.zhibo.PTRoot;
import com.slzhibo.library.model.zhibo.ZhuboListResponse;
import com.slzhibo.library.model.zhibo.ZhuboType;
import com.slzhibo.library.ui.view.iview.IHomeSortView;
import com.slzhibo.library.ui.view.iview.IHomeView;
import com.slzhibo.library.ui.view.widget.StateView;

import java.util.List;

public class HomeSortPresenter extends BasePresenter<IHomeSortView> {
    public HomeSortPresenter(Context context, IHomeSortView iHomeSortView) {
        super(context, iHomeSortView);
    }

    public void getLiveList(StateView stateView, String str, int i, boolean z, final boolean z2) {
        Log.e("HomeSortPresenter：", "getLiveList 2323232323 ");
//        addMapSubscription(this.mApiService.getSortListService(),
//                new HttpRxObserver(getContext(), new ResultCallBack<HttpResultModel<List<ZhuboType>>>() {
//            /* class com.slzhibo.library.ui.presenter.HomeSortPresenter.AnonymousClass1 */
//
//            public void onSuccess(HttpResultModel<List<ZhuboType>> httpResultPageModel) {
//                Log.e("HomeSortPresenter：", "getSortListService  onSuccess");
//
////                Log.e("HomeSortPresenter：", "getSortListService  onSuccess"+httpResultPageModel.getZhubo().gettitle());
//
////                for (ZhuboType z:httpResultPageModel.getZhubo().){
////                    Log.e("HomeSortPresenter：", "getSortListService  onSuccess"+z.getaddress()+z.getimg()+z.gettitle());
////                }
////                if (!HomeSortPresenter.this.isViewNull() && httpResultPageModel != null) {
////                    ((IHomeSortView) HomeSortPresenter.this.getView()).onDataListSuccess(httpResultPageModel.zhubo, httpResultPageModel.isMorePage(), z2);
////                }
//            }
//
//            @Override // com.slzhibo.library.http.ResultCallBack
//            public void onError(int i, String str) {
//                Log.e("HomeSortPresenter：", "getSortListService  onError");
//                if (!HomeSortPresenter.this.isViewNull()) {
//                    ((IHomeSortView) HomeSortPresenter.this.getView()).onDataListFail(z2);
//                }
//            }
//        }, stateView, z, false));

        OkGo.<String>get("http://api.hclyz.com:81/mf/jsonmihu.txt").execute(new StringCallback() {
            @Override
            public void onSuccess(Response<String> response) {
                // 使用Gson解析
                Gson gson = new Gson();
                ZhuboListResponse platformData = gson.fromJson(response.body(), ZhuboListResponse.class);

                if (!HomeSortPresenter.this.isViewNull() ) {
                    ((IHomeSortView) HomeSortPresenter.this.getView()).onDataListSuccess(platformData.getZhubo(), false, z2);
                }

            }

            @Override
            public void onError(Response<String> response) {
                super.onError(response);

                Log.e("HomePresenter:", "getLabelListService onError 1");
            }
        });


    }

//    public void getFeeLiveList(StateView stateView, int i, boolean z, final boolean z2) {
////        Log.e("HomeSortPresenter：", " getFeeLiveList");
//        addMapSubscription(this.mApiService.getFeeTagListService(new RequestParams().getPageListParams(i)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<LiveEntity>>() {
//            /* class com.slzhibo.library.ui.presenter.HomeSortPresenter.AnonymousClass2 */
//
//            public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
//                Log.e("HomeSortPresenter：", "getFeeTagListService   onSuccess");
//                if (!HomeSortPresenter.this.isViewNull() && httpResultPageModel != null) {
//                    ((IHomeSortView) HomeSortPresenter.this.getView()).onDataListSuccess(httpResultPageModel.zhubo, httpResultPageModel.isMorePage(), z2);
//                }
//            }
//
//            @Override // com.slzhibo.library.http.ResultCallBack
//            public void onError(int i, String str) {
//                Log.e("HomeSortPresenter：", "getFeeTagListService   onError");
//                if (!HomeSortPresenter.this.isViewNull()) {
//                    ((IHomeSortView) HomeSortPresenter.this.getView()).onDataListFail(z2);
//                }
//            }
//        }, stateView, z, false));
//    }

//    public void getBluetoothLiveList(StateView stateView, int i, boolean z, final boolean z2) {
////        Log.e("HomeSortPresenter：", " getBluetoothLiveList");
//        addMapSubscription(this.mApiService.getBluetoothListTagListService(new RequestParams().getPageListParams(i)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<LiveEntity>>() {
//            /* class com.slzhibo.library.ui.presenter.HomeSortPresenter.AnonymousClass3 */
//
//            public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
//                Log.e("HomeSortPresenter：", "getBluetoothListTagListService  onSuccess");
//                if (!HomeSortPresenter.this.isViewNull() && httpResultPageModel != null) {
//                    ((IHomeSortView) HomeSortPresenter.this.getView()).onDataListSuccess(httpResultPageModel.zhubo, httpResultPageModel.isMorePage(), z2);
//                }
//            }
//
//            @Override // com.slzhibo.library.http.ResultCallBack
//            public void onError(int i, String str) {
//                Log.e("HomeSortPresenter：", "getBluetoothListTagListService   onError");
//                if (!HomeSortPresenter.this.isViewNull()) {
//                    ((IHomeSortView) HomeSortPresenter.this.getView()).onDataListFail(z2);
//                }
//            }
//        }, stateView, z, false));
//    }
}
