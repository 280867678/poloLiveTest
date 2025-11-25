package com.slzhibo.library.ui.presenter;


import android.content.Context;
import android.util.Log;

import com.google.gson.Gson;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.zhibo.PTRoot;
import com.slzhibo.library.model.zhibo.PingtaiType;
import com.slzhibo.library.model.zhibo.ZhuboListResponse;
import com.slzhibo.library.ui.view.iview.IHomeView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.iview.IHomeView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.schedulers.Schedulers;
import retrofit2.Call;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.presenter.HomePresenter */
/* loaded from: classes10.dex */
public class HomePresenter extends BasePresenter<IHomeView> {
    public HomePresenter(Context context, IHomeView iHomeView) {
        super(context, iHomeView);
    }

    public void sendInitRequest(StateView stateView, boolean z, LifecycleTransformer lifecycleTransformer) {
        sendInitRequest(true, stateView, z, lifecycleTransformer);
    }

    public void sendInitRequest(final boolean z, final StateView stateView, final boolean z2, final LifecycleTransformer lifecycleTransformer) {
        if (isApiService()) {
            Log.e("HomePresenter:", "getUpdateTokenService  onSubscribe");
            if (z2 && ( stateView) != null) {
                stateView.showLoading();
            }
            initRequest(z, stateView, false, lifecycleTransformer);

//            ApiRetrofit.getInstance().getApiService()
//                    .getUpdateTokenService()
//                    .map(new ServerResultFunction<PTRoot>() { })
//                    .onErrorResumeNext(new HttpResultFunction<PTRoot>() {  })
//                    .subscribeOn(Schedulers.computation())
//                    .observeOn(AndroidSchedulers.mainThread())
//                    .compose(lifecycleTransformer)
//                    .subscribe(new SimpleRxObserver<PTRoot>(getContext(), false) { // from class: com.slzhibo.library.ui.presenter.HomePresenter.1
//                @Override // com.slzhibo.library.utils.live.SimpleRxObserver, io.reactivex.Observer
//                public void onSubscribe(Disposable disposable) {
//                    StateView stateView2;
//                    super.onSubscribe(disposable);
//                    Log.e("HomePresenter:", "getUpdateTokenService  onSubscribe");
//                    if (z2 && (stateView2 = stateView) != null) {
//                        stateView2.showLoading();
//                    }
//                }
//
//                @Override
//                public void accept(PTRoot userEntity) {
//                    Log.e("HomePresenter:", "getUpdateTokenService accept 1");
//                    if (userEntity == null) {
//                        StateView stateView2 = stateView;
////                        Log.e("HomePresenter:", "sendInitRequest accept 2");
//                        if (stateView2 != null) {
//                            stateView2.showRetry();
////                            Log.e("HomePresenter:", "sendInitRequest accept 3");
//                            return;
//                        }
//                        return;
//                    }
////                    Log.e("HomePresenter:", "sendInitRequest accept getToken" + userEntity.getToken());
////                    UserInfoManager.getInstance().setToken(userEntity.getToken());
//                    HomePresenter.this.initRequest(z, stateView, false, lifecycleTransformer);
//                }
//
//                @Override // com.slzhibo.library.utils.live.SimpleRxObserver, io.reactivex.Observer
//                public void onError(Throwable th) {
//                    super.onError(th);
//                    Log.e("HomePresenter:", "getUpdateTokenService accept 4");
//                    HomePresenter.this.initRequest(z, stateView, false, lifecycleTransformer);
//                }
//            });
        } else if (stateView != null) {
            stateView.showRetry();
        }
    }

    public void getTagList(final StateView stateView, final boolean z, LifecycleTransformer lifecycleTransformer) {
//        if (z && (stateView2 = stateView) != null) {
////                    Log.e("HomePresenter:", "getTagList onSubscribe 2");
//            stateView2.showLoading();
//        }

        OkGo.<String>get("http://api.hclyz.com:81/mf/json.txt").execute(new StringCallback() {
            @Override
            public void onSuccess(Response<String> response) {
                // 使用Gson解析
                Gson gson = new Gson();
                PTRoot platformData = gson.fromJson(response.body(), PTRoot.class);
                                if (stateView != null) {
//                    Log.e("HomePresenter:", "getTagList accept 2");
                    stateView.showContent();
                }
                if (!HomePresenter.this.isViewNull()) {
//                    Log.e("HomePresenter:", "getTagList accept 3");
                    ((IHomeView) HomePresenter.this.getView()).onTagListSuccess(platformData.getpingtai());
                }

            }

            @Override
            public void onError(Response<String> response) {
                super.onError(response);

                Log.e("HomePresenter:", "getLabelListService onError 1");
            }
        });




//        ApiRetrofit.getInstance().getApiService().getLabelListService()
//                .map(new ServerResultFunction<List<PingtaiType>>() { })
//                .onErrorResumeNext(new HttpResultFunction<List<PingtaiType>>() {  })
//                .subscribeOn(Schedulers.computation())
//                .observeOn(AndroidSchedulers.mainThread())
//                .compose(lifecycleTransformer).subscribe(new SimpleRxObserver<List<PingtaiType>>(getContext(), false) { // from class: com.slzhibo.library.ui.presenter.HomePresenter.4
//            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, io.reactivex.Observer
//            public void onSubscribe(Disposable disposable) {
//                Log.e("HomePresenter:", "getLabelListService onSubscribe 1");
//                StateView stateView2;
//                super.onSubscribe(disposable);
//                if (z && (stateView2 = stateView) != null) {
////                    Log.e("HomePresenter:", "getTagList onSubscribe 2");
//                    stateView2.showLoading();
//                }
//            }
//
//            @Override
//            public void accept(List<PingtaiType> list) {
//                StateView stateView2 = stateView;
//                Log.e("HomePresenter:", "getLabelListService accept 1");
//                if (stateView2 != null) {
////                    Log.e("HomePresenter:", "getTagList accept 2");
//                    stateView2.showContent();
//                }
//                if (!HomePresenter.this.isViewNull()) {
////                    Log.e("HomePresenter:", "getTagList accept 3");
//                    ((IHomeView) HomePresenter.this.getView()).onTagListSuccess(list);
//                }
//            }
//
//            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, io.reactivex.Observer
//            public void onError(Throwable th) {
//                super.onError(th);
//                StateView stateView2 = stateView;
//                Log.e("HomePresenter:", "getLabelListService onError 1");
//                if (stateView2 != null) {
//                    stateView2.showContent();
////                    Log.e("HomePresenter:", "getTagList onError 2");
//                }
//                if (!HomePresenter.this.isViewNull()) {
////                    Log.e("HomePresenter:", "getTagList onError 3");
//                    ((IHomeView) HomePresenter.this.getView()).onTagListFail();
//                }
//            }
//        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initRequest(boolean z, StateView stateView, boolean z2, LifecycleTransformer lifecycleTransformer) {
//        SLLiveSDK.getSingleton().initSysConfig();
//        SLLiveSDK.getSingleton().onSendMLCallUrlRequest();

//        Log.e("HomePresenter:", "sendInitRequest accept initRequest");
        if (z) {
//            Log.e("HomePresenter:", "sendInitRequest accept getTagList");
            getTagList(stateView, z2, lifecycleTransformer);
            return;
        }
        if (stateView != null) {
            stateView.showContent();
        }
        if (!isViewNull()) {
            getView().onTagListSuccess(new ArrayList());
        }
    }

    public final void m3983b(StateView stateView, boolean z, LifecycleTransformer lifecycleTransformer) {
//        SLLiveSDK.getSingleton().initSysConfig();
        getTagList(stateView, z, lifecycleTransformer);
    }

//    public void m3986a(StateView stateView, boolean z, LifecycleTransformer lifecycleTransformer) {
//        ApiRetrofit.getInstance().getApiService().getLabelListService(new RequestParams().getDefaultParams()).m484c(new C5343f(this)).m479d(new C5342e(this)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) lifecycleTransformer).mo118a((Observer) new C5341d(m4432c(), false, z, stateView));
//    }























































    /* renamed from: c */
//    public void m3981c(StateView stateView, boolean z, LifecycleTransformer lifecycleTransformer) {
//        if (isApiService()) {
//            ApiRetrofit.getInstance().getApiService().getUpdateTokenService(new RequestParams().getDefaultParams()).map(new C5340c(this)).onErrorResumeNext(new C5339b(this)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).compose( lifecycleTransformer).subscribe( new C5338a(getContext(), false, z, stateView, lifecycleTransformer));
//        } else if (stateView != null) {
//            stateView.showRetry();
//        }
//    }
//
//
//    public class C5340c extends ServerResultFunction<UserEntity> {
//        public C5340c(HomePresenter d0Var) {
//        }
//    }
//
//    public class C5339b extends HttpResultFunction<UserEntity> {
//        public C5339b(HomePresenter d0Var) {
//        }
//    }
//
//    public class C5338a extends SimpleRxObserver<UserEntity> {
//
//        /* renamed from: b */
//        public final /* synthetic */ boolean f18246b;
//
//        /* renamed from: c */
//        public final /* synthetic */ StateView f18247c;
//
//        /* renamed from: d */
//        public final /* synthetic */ LifecycleTransformer f18248d;
//
//        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
//        public C5338a(Context context, boolean z, boolean z2, StateView stateView, LifecycleTransformer lifecycleTransformer) {
//            super(context, z);
//            this.f18246b = z2;
//            this.f18247c = stateView;
//            this.f18248d = lifecycleTransformer;
//        }
//
//        /* renamed from: a */
//        public void accept(UserEntity userEntity) {
//            if (userEntity != null) {
//                UserInfoManager.getInstance().setToken(userEntity.getToken());
//                HomePresenter.this.initRequest(this.f18247c, false, this.f18248d);
//            }
//        }
//
//        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
//        public void onError(Throwable th) {
//            super.onError(th);
//            HomePresenter.this.initRequest(this.f18247c, false, this.f18248d);
//        }
//
//        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
//        public void onSubscribe(Disposable bVar) {
//            StateView stateView;
//            super.onSubscribe(bVar);
//            if (this.f18246b && (stateView = this.f18247c) != null) {
//                stateView.showLoading();
//            }
//        }
//    }


}
