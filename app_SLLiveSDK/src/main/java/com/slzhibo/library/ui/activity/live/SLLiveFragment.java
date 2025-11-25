package com.slzhibo.library.ui.activity.live;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ImageUtils;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.gyf.immersionbar.ImmersionBar;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BackpackItemEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.BaseGiftBackpackEntity;
import com.slzhibo.library.model.BoomStatusEntity;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.model.CheckTicketEntity;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.model.GiftBatchItemEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftIndexEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.LYModelDataEntity;
import com.slzhibo.library.model.LiveEndEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveInitInfoEntity;
import com.slzhibo.library.model.LiveItemEntity;
import com.slzhibo.library.model.LotteryBoomDetailEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.model.OnLineUsersEntity;
import com.slzhibo.library.model.PKRecordEntity;
import com.slzhibo.library.model.PropConfigEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.model.SJAnchorCardInfoEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.model.TrumpetStatusEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.UserPrivateMessageEntity;
import com.slzhibo.library.model.WSAddressEntity;
import com.slzhibo.library.model.WatermarkConfigEntity;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.model.YYNoticeEntity;
import com.slzhibo.library.model.YYRTCEntity;
import com.slzhibo.library.model.db.ActivityDBEntity;
import com.slzhibo.library.model.db.GiftBoxEntity;
import com.slzhibo.library.model.db.LiveDataEntity;
import com.slzhibo.library.model.db.MsgDetailListEntity;
import com.slzhibo.library.model.db.MsgListEntity;
import com.slzhibo.library.model.db.MsgStatusEntity;
import com.slzhibo.library.model.db.WatchRecordEntity;
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.model.event.LiveTopAttentionEvent;
import com.slzhibo.library.model.event.LoginEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.model.event.UpdateBalanceEvent;
import com.slzhibo.library.model.zhibo.ZhuboType;
import com.slzhibo.library.service.KickDialogService;
import com.slzhibo.library.service.TokenDialogService;
import com.slzhibo.library.ui.activity.live.SLLiveFragment;
//import com.slzhibo.library.ui.adapter.ChatMsgListAdapter;
//import com.slzhibo.library.ui.interfaces.OnLineChangeCallback;
import com.slzhibo.library.ui.interfaces.OnLiveFloatingWindowCallback;
import com.slzhibo.library.ui.interfaces.OnLotteryBoomCallback;
import com.slzhibo.library.ui.interfaces.OnPkViewListener;
import com.slzhibo.library.ui.interfaces.RTCCallBack;
//import com.slzhibo.library.ui.interfaces.SJCommonCallback;
import com.slzhibo.library.ui.interfaces.WebViewJSCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener;
import com.slzhibo.library.ui.interfaces.impl.SimpleHdLotteryCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleOnHJProductCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleOnLYDeviceCallback;
import com.slzhibo.library.ui.interfaces.impl.SimplePayLiveCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleQMInteractCallback;
//import com.slzhibo.library.ui.interfaces.impl.SimpleSJCommonCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleSVGACallBack;
import com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleYYLinkCallback;
import com.slzhibo.library.ui.presenter.SLLivePresenter;
import com.slzhibo.library.ui.view.custom.ComponentsView;
import com.slzhibo.library.ui.view.custom.GiftBoxView;
//import com.slzhibo.library.ui.view.custom.HdLotteryWindowView;
//import com.slzhibo.library.ui.view.custom.LYCommandView;
import com.slzhibo.library.ui.view.custom.LYControlWindowView;
//import com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView;
import com.slzhibo.library.ui.view.custom.LiveAnimationView;
//import com.slzhibo.library.ui.view.custom.LiveChatMsgView;
//import com.slzhibo.library.ui.view.custom.LiveEndInfoView;
//import com.slzhibo.library.ui.view.custom.LiveLoadingView;
import com.slzhibo.library.ui.view.custom.LiveLoadingView;
import com.slzhibo.library.ui.view.custom.LivePayEnterView;
import com.slzhibo.library.ui.view.custom.LivePusherInfoView;
//import com.slzhibo.library.ui.view.custom.LiveVoiceTranslationView;
//import com.slzhibo.library.ui.view.custom.PKInfoView;
//import com.slzhibo.library.ui.view.custom.TaskBoxView;
//import com.slzhibo.library.ui.view.custom.YYLikeSeatView;
import com.slzhibo.library.ui.view.custom.YYLinkSeatListView;
//import com.slzhibo.library.ui.view.dialog.BottomDialogUtils;
//import com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog;
//import com.slzhibo.library.ui.view.dialog.ComponentsDialog;
//import com.slzhibo.library.ui.view.dialog.ComponentsWebViewDialog;
//import com.slzhibo.library.ui.view.dialog.GiftBackpackDialog;
import com.slzhibo.library.ui.view.dialog.GiftBagWebViewDialog;
//import com.slzhibo.library.ui.view.dialog.GiftBoxPresenterDialog;
//import com.slzhibo.library.ui.view.dialog.GiftWallDialog;
//import com.slzhibo.library.ui.view.dialog.GuardListDialog;
//import com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog;
//import com.slzhibo.library.ui.view.dialog.GuardOpenTipsDialog;
//import com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog;
//import com.slzhibo.library.ui.view.dialog.HdLotteryDrawingDialog;
//import com.slzhibo.library.ui.view.dialog.InputTextMsgForAudienceDialog;
//import com.slzhibo.library.ui.view.dialog.LYControlWindowDialog;
//import com.slzhibo.library.ui.view.dialog.LYSendGiftTipsDialog;
//import com.slzhibo.library.ui.view.dialog.LineChangeDialog;
//import com.slzhibo.library.ui.view.dialog.LiveActionBottomDialog;
//import com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog;
//import com.slzhibo.library.ui.view.dialog.LiveMoreDialog;
import com.slzhibo.library.ui.view.dialog.LoadingDialog;
//import com.slzhibo.library.ui.view.dialog.LotteryDialog;
import com.slzhibo.library.ui.view.dialog.NobilityOpenTipsDialog;
//import com.slzhibo.library.ui.view.dialog.PKRankDialog;
//import com.slzhibo.library.ui.view.dialog.PayLiveTipsDialog;
//import com.slzhibo.library.ui.view.dialog.PrivateMsgDialog;
//import com.slzhibo.library.ui.view.dialog.QMInteractUserDialog;
//import com.slzhibo.library.ui.view.dialog.QMTaskListUserDialog;
//import com.slzhibo.library.ui.view.dialog.SJAnchorCardLiveDialog;
//import com.slzhibo.library.ui.view.dialog.SJAnchorCardMoreDialog;
//import com.slzhibo.library.ui.view.dialog.TaskBottomDialog;
//import com.slzhibo.library.ui.view.dialog.UserAchieveDialog;
//import com.slzhibo.library.ui.view.dialog.UserGuardAvatarDialog;
//import com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog;
//import com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog;
//import com.slzhibo.library.ui.view.dialog.UserSuperAvatarDialog;
//import com.slzhibo.library.ui.view.dialog.WebViewDialog;
//import com.slzhibo.library.ui.view.dialog.WeekStarRankingDialog;
//import com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog;
//import com.slzhibo.library.ui.view.dialog.YYLinkAnchorInviteDialog;
//import com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog;
//import com.slzhibo.library.ui.view.dialog.YYNoticeManageDialog;
//import com.slzhibo.library.ui.view.dialog.alert.ChatTipDialog;
import com.slzhibo.library.ui.view.dialog.alert.ComposeDialog;
//import com.slzhibo.library.ui.view.dialog.alert.ComposeSuccessDialog;
//import com.slzhibo.library.ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
//import com.slzhibo.library.ui.view.dialog.confirm.NetworkPromptDialog;
//import com.slzhibo.library.ui.view.dialog.confirm.PermissionDialog;
//import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
//import com.slzhibo.library.ui.view.dialog.confirm.TransDialog;
import com.slzhibo.library.ui.view.gift.GiftAnimModel;
import com.slzhibo.library.ui.view.gift.GiftFrameLayout;
import com.slzhibo.library.ui.view.iview.ISLLiveView;
//import com.slzhibo.library.ui.view.task.TaskBoxUtils;
//import com.slzhibo.library.ui.view.widget.QMNoticeAnimView;
import com.slzhibo.library.ui.view.widget.QMNoticeWindow;
import com.slzhibo.library.ui.view.widget.badgeView.QBadgeView;
//import com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils;
//import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuFactory;
import com.slzhibo.library.utils.AnimUtils;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.FileUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.HandlerUtils;
import com.slzhibo.library.utils.LogConstants;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.MD5Utils;
import com.slzhibo.library.utils.NetUtils;
import com.slzhibo.library.utils.NumberUtils;
//import com.slzhibo.library.utils.ReSizeUtils;
import com.slzhibo.library.utils.RxTimerUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.SwipeAnimationController;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.SystemUtils;
//import com.slzhibo.library.utils.TranslationUtils;
import com.slzhibo.library.utils.UserInfoManager;
//import com.slzhibo.library.utils.immersionbar.ImmersionBar;
import com.slzhibo.library.utils.live.LiveManagerUtils;
import com.slzhibo.library.utils.live.PlayManager;
//import com.slzhibo.library.utils.live.RTCController;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.picker.ImageSet;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
//import com.slzhibo.library.websocket.interfaces.BackgroundSocketCallBack;
//import com.slzhibo.library.websocket.interfaces.OnWebSocketStatusListener;
//import com.slzhibo.library.websocket.nvwebsocket.ConnectSocketParams;
//import com.slzhibo.library.websocket.nvwebsocket.MessageHelper;
//import com.slzhibo.library.websocket.nvwebsocket.WsManager;
//import com.slzhibo.library.websocket.nvwebsocket.WsStatus;
//import com.tomato.ijk.media.player.IMediaPlayer;
//import io.agora.rtc.RtcEngine;
//import io.agora.rtc.video.VideoCanvas;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.text.Typography;
import org.greenrobot.eventbus.EventBus;
//import org.objectweb.asm.signature.SignatureVisitor;

public class SLLiveFragment extends BaseFragment<SLLivePresenter> implements ISLLiveView, GiftFrameLayout.BarrageEndAnimationListener {
    private static final long DURATION_GET_MESSAGE = 1000;
    private static final String LIVE_ITEM = "LIVE_ITEM";
    private static final int MAX_GET_ITEM_NUM_ONCE = 5;
    private static final int POST_INTERVAL_BASE = 3;
    private final int CONTENT_TYPE_LIVE = 256;
    private final int CONTENT_TYPE_LIVE_END = 257;
    private final int CONTENT_TYPE_LIVE_PAY = 259;
    private final int CONTENT_TYPE_LIVE_RESET = 258;
    private String anchorAppId;

    private String anchorId;
    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> anchorInfoNoticeQueue = new ConcurrentLinkedQueue<>();
    private AnchorEntity anchorItemEntity;

    private volatile boolean asleep = true;
    private String banPostTimeLeft;
    private Bundle bundleArgs;
    private ComponentsEntity cacheRecommendComponents;
    private AtomicBoolean canShowAnchorInfoNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowEnterMsg = new AtomicBoolean(true);
    private AtomicBoolean canShowGameNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowGiftNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowGuardEnterMsg = new AtomicBoolean(true);
    private AtomicBoolean canShowIntimateNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowLuckNotice = new AtomicBoolean(true);
    private AtomicBoolean canShowPrivateMsg = new AtomicBoolean(true);
    private AtomicBoolean canShowSysNotice = new AtomicBoolean(true);
    private AtomicBoolean carFullAnimFinish = new AtomicBoolean(true);
    private Disposable cdDisposable;
    private String chargeType = "0";
    private String chatContent;
    private AtomicInteger clickCount = new AtomicInteger(0);

    private volatile long countDownTime = ((long) (this.postIntervalTimes * 3));
//    private SocketMessageEvent.ResultData curAnchorInfoNoticeEntity;
    private String curBigAnimSendUserId;
    private String curGameNoticeId = null;
    private AtomicInteger curTrumpetCount = new AtomicInteger(0);
//    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> enterMsgQueue = new ConcurrentLinkedQueue<>();
//    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> gameNoticeQueue = new ConcurrentLinkedQueue<>();
    private volatile boolean getUserBalanceFail;

    private View giftButton;
    private String giftNoticeLiveId = "";
//    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> giftNoticeQueue = new ConcurrentLinkedQueue<>();

//    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> guardEnterMsgQueue = new ConcurrentLinkedQueue<>();
    private GuardItemEntity guardItemEntity;

//    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> intimateTaskQueue = new ConcurrentLinkedQueue<>();
    private volatile boolean isAllBan;
    private boolean isAutoGiftDialogFromWeekStar = true;
    private volatile boolean isBanGroup = false;
    private volatile boolean isBuyTicket = false;
    private volatile boolean isConnectingChatService = true;
    private boolean isContinueCombo;
    private volatile boolean isEnableAnchorCard = false;
    private boolean isEnablePK = false;
    private volatile boolean isFirstGetMyBalanceGift = true;
    private volatile boolean isFirstGetMyBalanceLottery = true;
    private boolean isFirstInitPlayManager = false;
    private volatile boolean isFirstLoadTask = true;
    private volatile boolean isGetGiftListFail;
    private boolean isGiftListUpdating;
    private boolean isLastVoiceStatusOpen;
    private boolean isLiveEnd = false;
    private volatile boolean isLoginRequest = false;
    private volatile boolean isLotteryBoomStatus = false;
    private boolean isLotteryDialogFlag = false;
    private volatile boolean isNormalBan;
    private AtomicBoolean isOperationActivityAdDialog = new AtomicBoolean(false);
    private boolean isPausing;
    private volatile boolean isPayLive = false;
    private volatile boolean isPayLiveTipsDialog = false;
    private boolean isRTCStream;
    private volatile boolean isSocketClose = true;
    private volatile boolean isSocketError = true;
    private volatile boolean isSocketReConn;
    private boolean isStartGetAnchorInfo;
    private volatile boolean isSuperBan;
    private volatile boolean isTaskSocket = false;
    private boolean isTranOpen;
    private ImageView ivClosed;
//    private ComponentsView ivComponentsView;
//    private ImageView ivMore;
//    private ComponentsView ivRecommendComponents;
//    private ImageView ivWatermarkLogo;
//    private ImageView ivYYLink;
//    private ImageView ivYYLinkBgCover;
    private LiveEndEntity lastLiveEndEntity;
    private String lastMsg;

    private AtomicInteger linkMicPKType = new AtomicInteger(288);

    private LiveAnimationView liveAnimationView;
    private String liveCount;

    private String liveEnterWay = "2";
    private String liveId;
    private LiveItemEntity liveItemEntity;
    private ZhuboType liveListItemEntity;

    private LivePayEnterView livePayEnterView = null;
    private String liveRecommendGameId;
    private boolean liveStatus = false;
    private int liveType = 1;

    private long livingEndTime = 0;
    private long livingStartTime = 0;
    private LoadingDialog loadingDialog;
    private String luckNoticeLiveId;
//    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> luckNoticeQueue = new ConcurrentLinkedQueue<>();

//    private ViewStub lyCommandWindowViewStub;

//    private LYControlWindowView lyControlWindowView = null;
//    private ViewStub lyControlWindowViewStub;

    private ImageView mAnchorCoverImg;
//    private GiftBoxView mGiftBoxView;

    private RelativeLayout mLiveBgView;

    private View mLiveGuideView = null;
    private ViewStub mLiveGuideViewVs;
    private LiveLoadingView mLiveLoadingView;
//    private LivePusherInfoView mLivePusherInfoView;

    private Disposable mPKTimerDisposable;
    private RelativeLayout mRlControllerView;

    private Disposable mThermometerDisposable;

    private Handler mainHandler;
    private Map<String, GiftIndexEntity> myGiftIndexMap = new HashMap(8);
    private int myNobilityType;
    private double myPriceBalance = 0.0d;
    private Map<String, GiftIndexEntity> myPropIndexMap = new HashMap(8);
    private double myScoreBalance = 0.0d;
    private UserEntity myUserInfoEntity;
    private String myWeekStar;
//    private SocketMessageEvent myselfEnterMessageEvent;
    private long nobilityPlayPeriod = 6000;
    private int nobilityTypeThresholdForHasPreventBanned = 7;

    private OnFragmentInteractionListener onFragmentInteractionListener;
    private AtomicLong onLineCount = new AtomicLong(0);

    private PlayManager playManager;
    private int postIntervalTimes = 1;

//    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> privateMsgQueue = new ConcurrentLinkedQueue<>();

    private String pullStreamUrl;
    private List<String> pullStreamUrlList = new ArrayList(3);
    private Disposable pullTimeOutTimer;
    private QBadgeView qBadgeView;

    private volatile boolean reConnectCountOver;
//    private Map<String, Map<String, GiftIndexEntity>> receiveGiftMap = new HashMap(128);
    private ConcurrentLinkedQueue<ChatEntity> receiveMsgQueue = new ConcurrentLinkedQueue<>();
//    private Map<String, Map<String, GiftIndexEntity>> receivePropMap = new HashMap(128);
//    private TextureView remoteRTCView;
    private RelativeLayout rlWatermarkShadowBg;
    private FrameLayout rootView;

    private volatile List<String> shieldedList = new ArrayList();
    private volatile boolean showGuideRating = true;

    private String socketEncryptionKey;
    private String socketUrl;
    private String speakLevel = "1";
    private AtomicLong speakTotalCount = new AtomicLong(0);
    private boolean startGetGiftListInfo;
    private SwipeAnimationController swipeAnimationController;
    Object synchronizedObj = new Object();
//    private ConcurrentLinkedQueue<SocketMessageEvent.ResultData> sysNoticeQueue = new ConcurrentLinkedQueue<>();
//    private SocketMessageEvent.ResultData tempSysNoticeResultData;
    private String ticketPrice = "0";
    private View titleTopView;

    private long trumpetPlayPeriod = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
    private boolean trumpetStatus;
    private TextView tvInput;
    private TextView tvWatermarkRoom;
    private TextView tvWatermarkTitle;
    private TextView tvWatermarkUrl;
    private String uploadDataEnterSource;

//    private AtomicInteger voiceRoomLikeCount = new AtomicInteger(0);
//    private ViewStub vsLiveEndInfoView;
//    private ViewStub vsLivePayEnterView;
//    private ViewStub vsPKInfoView;

//    private Handler.Callback workCallBack = new Handler.Callback() {
//        /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$QMhHaJqn53LIiZBaMqZaNCV5cdA */
//
//        public final boolean handleMessage(Message message) {
//            return SLLiveFragment.this.lambda$new$61$SLLiveFragment(message);
//        }
//    };
//    private Handler workHandler;

//    private YYLinkSeatListView yyLinkSeatListView;

    public interface OnFragmentInteractionListener {
        void setViewPagerScroll(boolean z);

        void updateLiveRoomInfo();
    }




    @Override // com.slzhibo.library.base.BaseView
    public void onResultError(int i) {
    }

    @Override // com.slzhibo.library.ui.view.gift.GiftFrameLayout.BarrageEndAnimationListener
    public void onStartAnimation(GiftAnimModel giftAnimModel) {
    }



    public static SLLiveFragment newInstance(ZhuboType liveEntity, String str ) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(LIVE_ITEM, liveEntity);
        bundle.putString(ConstantUtils.RESULT_FLAG, str);
//        bundle.putString(ConstantUtils.RESULT_ENTER_SOURCE, str2);
        SLLiveFragment sLLiveFragment = new SLLiveFragment();
        sLLiveFragment.setArguments(bundle);
        return sLLiveFragment;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onAttachToContext(Context context) {
        super.onAttachToContext(context);
        if (context instanceof OnFragmentInteractionListener) {
            this.onFragmentInteractionListener = (OnFragmentInteractionListener) context;
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveListItemEntity = (ZhuboType) getArguments().getParcelable(LIVE_ITEM);
        this.liveEnterWay = bundle.getString(ConstantUtils.RESULT_FLAG, "2");
        this.uploadDataEnterSource = bundle.getString(ConstantUtils.RESULT_ENTER_SOURCE, getString(R.string.fq_hot_list));
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseFragment
    public SLLivePresenter createPresenter() {
        return new SLLivePresenter(this.mContext, this);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R.layout.fq_fragment_sl_live;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
//        this.workHandler = HandlerUtils.getInstance().startIOThread(getClass().getName(), this.workCallBack);
        this.mainHandler = new MainHandler(Looper.getMainLooper());
        this.playManager = new PlayManager(this.mContext);
        this.shieldedList = DBUtils.getShieldList();
//        ((SLLivePresenter) this.mPresenter).initLocalComponentsCache();
        CacheUtils.updateCacheVersion();
        SPUtils.getInstance().put(ConstantUtils.MUTE_KEY, false);
        initControlView(view);
//        initGiftDownloadData();
        if (this.liveListItemEntity != null) {
            this.isFirstInitPlayManager = true;
            initSendLiveInitInfoRequest();
            return;
        }
        showToast(R.string.fq_yh_enter_live_fail_tips);
    }

    public void resetLiveRoom(ZhuboType liveEntity, String str) {
        this.uploadDataEnterSource = getString(R.string.fq_hot_list);
        releasePlay();
//        onReleaseViewData();
//        initGiftDownloadData();
//        this.workHandler = HandlerUtils.getInstance().startIOThread(getClass().getName(), this.workCallBack);
        this.mainHandler = new MainHandler(Looper.getMainLooper());
        this.liveEnterWay = str;
        this.liveListItemEntity = liveEntity;
        if (this.liveListItemEntity != null) {
            this.isFirstInitPlayManager = false;
            initSendLiveInitInfoRequest();
        } else {
            showToast(R.string.fq_yh_enter_live_fail_tips);
        }
        initListener(this.mFragmentRootView);
    }

    private void initSendLiveInitInfoRequest() {
        SPUtils.getInstance().put(ConstantUtils.IS_CLOSE_QM_WINDOW, false);
//        this.liveId = this.liveListItemEntity.liveId;
//        this.liveCount = this.liveListItemEntity.liveCount;
        this.liveStatus = true;//this.liveListItemEntity.isOnLiving();
        this.anchorItemEntity = getAnchorEntityInfo(this.liveListItemEntity);
        setAnchorCoverImg();
        if (this.isFirstInitPlayManager) {
//            if (isPayLiveTicket()) {
//                this.pullStreamUrl = null;
//            } else {
                updatePullStreamUrlByEntity(this.liveListItemEntity.getaddress(), this.liveListItemEntity.getaddress());
//            }
            this.playManager.initRoomPlayManager(this.rootView, this.liveListItemEntity.getaddress());
        }
//        if (TextUtils.equals("2", this.liveEnterWay)) {
////            ((SLLivePresenter) this.mPresenter).onUserCheckTicket(this.liveId, true);
//        } else if (DBUtils.isPayLiveValidState(this.liveId, this.liveCount)) {
            sendLiveInitInfoRequest(false, true, false);
//        } else {
////            ((SLLivePresenter) this.mPresenter).onUserCheckTicket(this.liveId, false);
//        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendLiveInitInfoRequest(String str) {
        updatePullStreamUrlByEntity(liveListItemEntity.getaddress(), liveListItemEntity.getaddress());

//        updatePullStreamUrl(liveItemEntity4.getDefPullStreamUrlStr(liveItemEntity4.getPullStreamUrlListByH264()), this.liveItemEntity.getPullStreamUrlListByH264());


        if (!this.isFirstInitPlayManager ) {
            switchStream();
        }
        showContentView(256, true);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendLiveInitInfoRequest(boolean z, boolean z2, boolean z3) {
        this.isPayLive = z2;
        this.isBuyTicket = z3;

        updatePullStreamUrlByEntity(this.liveListItemEntity.getaddress(), this.liveListItemEntity.getaddress());

        List<String> list = new ArrayList<>();
        list.add(liveListItemEntity.getaddress());
        updatePullStreamUrl(liveListItemEntity.getaddress(), list);


        if (!this.isFirstInitPlayManager ) {
            switchStream();
        }
        showContentView(256, true);


//        ((SLLivePresenter) this.mPresenter).getLiveInitInfo(this.liveId, this.liveEnterWay, z, z2, z3, this.isLoginRequest);
    }

    @Override // com.slzhibo.library.ui.view.iview.ISLLiveView
    public void onLiveInitInfoSuccess(String str, String str2, LiveInitInfoEntity liveInitInfoEntity, boolean z, boolean z2) {
        CharSequence charSequence;
        if (liveInitInfoEntity == null || !TextUtils.equals(this.liveId, str)) {
            showToast(R.string.fq_room_info_fail);
            onFinishActivity();
            return;
        }
        this.socketEncryptionKey = liveInitInfoEntity.k;
        this.liveItemEntity = liveInitInfoEntity.liveDto;
        this.myUserInfoEntity = liveInitInfoEntity.myUserDto;
        this.myUserInfoEntity.setUserId(UserInfoManager.getInstance().getUserId());
        if (TextUtils.equals(str2, "2")) {
            AnchorEntity anchorEntity = liveInitInfoEntity.anchorDto;
            this.anchorItemEntity.userId = anchorEntity.userId;
            this.anchorItemEntity.appId = anchorEntity.appId;
            this.anchorItemEntity.openId = anchorEntity.openId;
            this.anchorItemEntity.tag = anchorEntity.tag;
            this.anchorItemEntity.avatar = anchorEntity.avatar;
            this.anchorItemEntity.sex = anchorEntity.sex;
            this.anchorItemEntity.nickname = anchorEntity.nickname;
            this.anchorItemEntity.expGrade = anchorEntity.expGrade;
            this.anchorId = this.anchorItemEntity.userId;
            this.anchorAppId = this.anchorItemEntity.appId;
        }
        this.liveStatus = liveInitInfoEntity.isLiving();
        this.liveCount = this.liveItemEntity.liveCount;
        AnchorEntity anchorEntity2 = this.anchorItemEntity;
        anchorEntity2.liveCount = this.liveCount;
        anchorEntity2.topic = this.liveItemEntity.topic;
        this.ticketPrice = this.liveItemEntity.ticketPrice;
        this.liveType = NumberUtils.string2int(this.liveItemEntity.liveType);
        this.liveRecommendGameId = this.liveItemEntity.gameId;
        this.speakLevel = this.liveItemEntity.speakLevel;
        this.isBanGroup = UserInfoManager.getInstance().isInBanGroup();
        if (TextUtils.equals(this.myUserInfoEntity.getUserId(), this.anchorItemEntity.userId)) {
            this.myUserInfoEntity.setRole("1");
        }
        this.isAllBan = this.liveItemEntity.isBanAll();
        this.isSuperBan = this.myUserInfoEntity.isSuperBanPost();

        this.nobilityTypeThresholdForHasPreventBanned = AppUtils.getNobilityTypeThresholdForHasPreventBanned();
        this.guardItemEntity = formatAnchorGuardInfo(liveInitInfoEntity.guardDto);
//        this.myselfEnterMessageEvent = liveInitInfoEntity.formatMyselfEnterMessageEvent();
        int string2int = NumberUtils.string2int(this.liveItemEntity.postIntervalTimes);
        if (string2int >= 0) {
            this.postIntervalTimes = string2int;
        }

        this.onLineCount.set(NumberUtils.string2long(this.liveItemEntity.onlineUserCount));

        if (AppUtils.isNobilityUser()) {
//            ((SLLivePresenter) this.mPresenter).getTrumpetStatus();
        }
        if (this.liveItemEntity.isEnableHdLottery()) {
            charSequence = "2";
//            loadHdLotteryDrawInfo(this.liveItemEntity.liveDrawRecordId, this.liveItemEntity.prizeName, this.liveItemEntity.prizeNum, this.liveItemEntity.liveDrawScope, this.liveItemEntity.giftMarkId, this.liveItemEntity.joinNum, this.liveItemEntity.giftName, this.liveItemEntity.giftPrice, this.liveItemEntity.giftImg, NumberUtils.string2long(this.liveItemEntity.liveDrawTimeRemain), this.liveItemEntity.drawStatus);
        } else {
            charSequence = "2";
        }
        updatePullStreamUrlByEntity(this.liveItemEntity.pullStreamUrl, this.liveItemEntity.pullStreamUrlH265);
        if (!this.isFirstInitPlayManager || TextUtils.equals(charSequence, this.liveEnterWay) || z2 || z) {
            switchStream();
        }
        showContentView(256, true);
//        if (isPayLiveNeedBuyTicket() && !DBUtils.isPayLiveValidState(str, this.liveCount)) {
//            long string2long = NumberUtils.string2long(this.liveItemEntity.anchorContribution, -1);
//            if (string2long != -1) {
//                long longValue = string2long + new Double(AppUtils.getFormatVirtualGold(this.ticketPrice)).longValue();
//                this.liveItemEntity.anchorContribution = String.valueOf(longValue);
//            }
//        }
//        this.mLivePusherInfoView.initData(this.liveItemEntity, this.anchorItemEntity, this.guardItemEntity);
        if (z && isLiving()) {

            LivePayEnterView livePayEnterView2 = this.livePayEnterView;
            if (livePayEnterView2 != null) {
                livePayEnterView2.onRelease();
            }
            if (this.isBuyTicket) {
                DBUtils.savePayLiveInfo(str, this.liveCount, String.valueOf(System.currentTimeMillis()));
            }
            showToast(R.string.fq_pay_live_ticket_verification_toast);
        }
        if (z2) {

            this.socketUrl = AppUtils.formatLiveSocketUrl(this.liveItemEntity.wsAddress, str, this.liveCount, this.myUserInfoEntity.getUserId(), "2", this.socketEncryptionKey);

        } else if (!this.isSocketReConn) {
            initRoomInfo(liveInitInfoEntity);
        }
    }




    public void onFragmentPageChangeListener() {
//        WsManager wsManager2 = this.wsManager;
//        if (wsManager2 != null) {
//            wsManager2.clearAnimQueue();
//        }
    }


    private void initRoomInfo(LiveInitInfoEntity liveInitInfoEntity) {

        if (isLiving() || this.isSocketReConn) {
            this.livingStartTime = System.currentTimeMillis();
//            LogEventUtils.startLiveDataTimerTask(LogConstants.LEAVE_ROOM_EVENT_NAME, new Runnable() {
//                /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass1 */
//
//                public void run() {
//                    SLLiveFragment.this.saveLiveUploadData();
//                }
//            }, 60000, 10000);
            if (isLiving() && !TextUtils.equals(this.myUserInfoEntity.getUserId(), this.anchorItemEntity.userId) && this.isFirstLoadTask) {
                this.isFirstLoadTask = false;
//                initTaskDialog();
            }
            goToLive();
        } else {
            this.lastLiveEndEntity = liveInitInfoEntity.lastLiveData == null ? new LiveEndEntity() : liveInitInfoEntity.lastLiveData;
            this.lastLiveEndEntity.liveId = this.anchorItemEntity.liveId;
            this.lastLiveEndEntity.userId = this.anchorItemEntity.userId;
            this.lastLiveEndEntity.avatar = this.anchorItemEntity.avatar;
            this.lastLiveEndEntity.sex = this.anchorItemEntity.sex;
            this.lastLiveEndEntity.nickname = this.anchorItemEntity.nickname;
            this.lastLiveEndEntity.expGrade = this.anchorItemEntity.expGrade;
            goToEnd();
        }
        LogEventUtils.uploadInRoom(this.anchorItemEntity, this.liveId, this.myUserInfoEntity.expGrade, this.uploadDataEnterSource);
        WatchRecordEntity watchRecordEntity = new WatchRecordEntity();
        watchRecordEntity.userId = this.myUserInfoEntity.getUserId();
        watchRecordEntity.liveId = this.anchorItemEntity.liveId;
        watchRecordEntity.coverUrl = this.anchorItemEntity.liveCoverUrl;
        watchRecordEntity.label = this.anchorItemEntity.tag;
        watchRecordEntity.title = this.liveItemEntity.topic;
        watchRecordEntity.anchorNickname = this.anchorItemEntity.nickname;
        watchRecordEntity.liveTime = System.currentTimeMillis();
        DBUtils.saveOrUpdateWatchRecord(watchRecordEntity);
    }

    private void initControlView(View view) {
        int i = 0;
        try {
            this.mImmersionBar = ImmersionBar.with(this.mActivity);
            this.mImmersionBar.transparentStatusBar().statusBarView(view.findViewById(R.id.title_top_view)).statusBarDarkFont(false).init();
        } catch (Exception unused) {
        }
        this.rootView = (FrameLayout) view.findViewById(R.id.rl_play_root);
        this.mLiveBgView = (RelativeLayout) view.findViewById(R.id.rl_live_bg);
//        this.ivMore = (ImageView) view.findViewById(R.id.iv_private_message);
        this.tvInput = (TextView) view.findViewById(R.id.iv_input);
//        this.mLivePusherInfoView = (LivePusherInfoView) view.findViewById(R.id.ll_pusher_info);
        this.mRlControllerView = (RelativeLayout) view.findViewById(R.id.rl_control_layout);
        this.mAnchorCoverImg = (ImageView) view.findViewById(R.id.iv_anchor_cover);
        this.mLiveLoadingView = (LiveLoadingView) view.findViewById(R.id.live_loading_view);
//        this.vsLiveEndInfoView = (ViewStub) view.findViewById(R.id.live_end_view);
        this.liveAnimationView = (LiveAnimationView) view.findViewById(R.id.live_anim_view);
//        this.mLiveChatMsgView = (LiveChatMsgView) view.findViewById(R.id.live_chat_msg_view);
        this.giftButton = view.findViewById(R.id.iv_gift);
        this.ivClosed = (ImageView) view.findViewById(R.id.iv_closed);
        this.mLiveGuideViewVs = (ViewStub) view.findViewById(R.id.live_guide_view);
//        this.ivComponentsView = (ComponentsView) view.findViewById(R.id.iv_components);
//        this.mLiveAdBannerBottomView = (LiveAdBannerBottomView) view.findViewById(R.id.live_bottom_banner_view);
//        this.ivRecommendComponents = (ComponentsView) view.findViewById(R.id.iv_recommend_components);
//        this.mGiftBoxView = (GiftBoxView) this.mLivePusherInfoView.findViewById(R.id.gift_box_view);
//        this.vsLivePayEnterView = (ViewStub) view.findViewById(R.id.pay_enter_view);
//        this.vsPKInfoView = (ViewStub) view.findViewById(R.id.fq_pk_info_view);
        this.titleTopView = view.findViewById(R.id.title_top_view);
        this.rlWatermarkShadowBg = (RelativeLayout) view.findViewById(R.id.rl_watermark_shadow_bg);
        this.tvWatermarkTitle = (TextView) view.findViewById(R.id.tv_watermark_title);
        this.tvWatermarkRoom = (TextView) view.findViewById(R.id.tv_watermark_room);
        this.tvWatermarkUrl = (TextView) view.findViewById(R.id.tv_watermark_url);
//        this.ivWatermarkLogo = (ImageView) view.findViewById(R.id.iv_watermark_logo);
//        this.ivYYLink = (ImageView) view.findViewById(R.id.iv_yy_link);
//        this.ivYYLinkBgCover = (ImageView) view.findViewById(R.id.iv_link_cover);
//        this.yyLinkSeatListView = (YYLinkSeatListView) this.mLivePusherInfoView.findViewById(R.id.seat_list_view);
//        this.lyControlWindowViewStub = (ViewStub) view.findViewById(R.id.vs_ly_control_view);
//        this.lyCommandWindowViewStub = (ViewStub) view.findViewById(R.id.vs_ly_command_view);
//        this.liveVoiceTranslationView = (LiveVoiceTranslationView) view.findViewById(R.id.live_voice_translation);
        this.swipeAnimationController = new SwipeAnimationController(this.mContext, this.mRlControllerView);
        this.loadingDialog = new LoadingDialog(this.mContext);
//        ComponentsView componentsView = this.ivComponentsView;
        if (!AppUtils.isEnableComponents()) {
            i = 8;
        }
//        componentsView.setVisibility(i);
//        this.ivComponentsView.initCoverDrawableRes(R.drawable.fq_ic_live_game);
        if (AppUtils.isEnablePrivateMsg() || AppUtils.isEnableQMInteract()) {
//            this.qBadgeView = new QBadgeView(this.mContext);
//            this.qBadgeView.bindTarget(this.ivMore).setBadgeTextColor(-1).setBadgePadding(1.0f, true).isNoNumber(true).setBadgeGravity(8388661).setBadgeBackgroundColor(ContextCompat.getColor(this.mContext, R.color.fq_colorRed)).stroke(-1, 1.0f, true);

        }

    }




    private void showLoadingAnim() {
        showLiveLoadingView(0);
        this.mLiveLoadingView.showLoadingView();
    }






    public void onDestroyViewData() {
        onDestroyPlay();

        LiveLoadingView liveLoadingView = this.mLiveLoadingView;
        if (liveLoadingView != null) {
            liveLoadingView.onDestroy();
        }
        SwipeAnimationController swipeAnimationController2 = this.swipeAnimationController;
        if (swipeAnimationController2 != null) {
            swipeAnimationController2.onDestroy();
        }

    }
    private void onDestroyPlay() {
        PlayManager playManager2 = this.playManager;
        if (playManager2 != null) {
            playManager2.onDestroyPlay();
        }
    }


//    @Override // com.slzhibo.library.base.BaseFragment
//    public void initListener(View view) {
//        this.playManager.setOnPlayListener(new PlayManager.OnPlayListener() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass4 */
//
//            @Override // com.slzhibo.library.utils.live.PlayManager.OnPlayListener
//            public void onStartBuffering() {
//                Log.e("initListener:", "onStartBuffering");
////                if (SLLiveFragment.this.isVideoRoomType()) {
//                    SLLiveFragment.this.showLoadingAnim();
////                }
//                SLLiveFragment.this.startPullTimeOut();
//            }
//
//            @Override // com.slzhibo.library.utils.live.PlayManager.OnPlayListener
//            public void onEndBuffering() {
//                Log.e("initListener:", "onEndBuffering");
//                SLLiveFragment.this.showLiveLoadingView(4);
//            }
//
//            @Override // com.slzhibo.library.utils.live.PlayManager.OnPlayListener
//            public void onPlaySuccess() {
//                Log.e("initListener:", "onPlaySuccess");
//                SLLiveFragment.this.showLiveLoadingView(4);
//                AnimUtils.playHideAnimation(SLLiveFragment.this.mAnchorCoverImg);
//            }
//
//
//
//            @Override // com.slzhibo.library.utils.live.PlayManager.OnPlayListener
//            public void onNetError() {
//                Log.e("initListener:", "onNetError");
////                SLLiveFragment.this.dealPlayError();
//            }
//
//            @Override // com.slzhibo.library.utils.live.PlayManager.OnPlayListener
//            public void onScreenshot(Bitmap bitmap) {
//                Log.e("initListener:", "onScreenshot   ");
//                Observable.just(AppUtils.getViewBitmap(SLLiveFragment.this.mActivity, SLLiveFragment.this.mLiveBgView)).flatMap(new Function() {
//                    /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$4$Rk99oG2Fthwh2QjNQFEyumkCxzo */
////                    private final /* synthetic */ Bitmap f$0;
////
////                    {
////                        this.f$0 = r1;
////                    }
//
//                    @Override // io.reactivex.functions.Function
//                    public final Object apply(Object obj) {
//                        try {
//                            Log.e("initListener:", "onScreenshot  apply");
//                            return lambda$onScreenshot$0(bitmap, (Bitmap) obj);
//                        } catch (Exception e) {
//                            e.printStackTrace();
//                        }
//                        return null;
//                    }
//                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(SLLiveFragment.this.bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<Bitmap>() {
//                    /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass4.AnonymousClass1 */
//
//                    @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
//                    public void onSubscribe(Disposable disposable) {
//                        super.onSubscribe(disposable);
//                        Log.e("initListener:", "onScreenshot  onSubscribe");
//                        ((SLLivePresenter) SLLiveFragment.this.mPresenter).compositeDisposableAdd(disposable);
//                        if (SLLiveFragment.this.loadingDialog != null) {
//                            SLLiveFragment.this.loadingDialog.show();
//                        }
//                    }
//
//                    public void accept(Bitmap bitmap) {
//                        Log.e("initListener:", "onScreenshot  accept");
//                        ImageUtils.save(bitmap, AppUtils.getScreenshotPath(), Bitmap.CompressFormat.PNG, true);
//                    }
//
//                    @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
//                    public void onComplete() {
//                        super.onComplete();
//                        Log.e("initListener:", "onScreenshot  onComplete");
//                        if (SLLiveFragment.this.loadingDialog != null && SLLiveFragment.this.loadingDialog.isShowing()) {
//                            SLLiveFragment.this.loadingDialog.dismiss();
//                        }
//                        Intent intent = new Intent(SLLiveFragment.this.mContext, PlayActivity.class);
//                        intent.putExtra(ConstantUtils.RESULT_ITEM, SLLiveFragment.this.anchorItemEntity);
//                        SLLiveFragment.this.startActivity(intent);
//                    }
//
//                    @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
//                    public void onError(Throwable th) {
//                        super.onError(th);
//                        Log.e("initListener:", "onScreenshot  onError");
//                        if (SLLiveFragment.this.loadingDialog != null && SLLiveFragment.this.loadingDialog.isShowing()) {
//                            SLLiveFragment.this.loadingDialog.dismiss();
//                        }
//                    }
//                });
//            }
//
//            /* synthetic */ ObservableSource lambda$onScreenshot$0(Bitmap bitmap, Bitmap bitmap2) throws Exception {
//                Log.e("initListener:", "onScreenshot  lambda$onScreenshot$0");
//                if (bitmap == null) {
//                    return Observable.just(bitmap2);
//                }
//                ImageUtils.save(bitmap2, AppUtils.getScreenshotPath(), Bitmap.CompressFormat.PNG, true);
//                return Observable.just(AppUtils.toConformBitmap(bitmap, ImageUtils.getBitmap(AppUtils.getScreenshotPath())));
//            }
//
//            @Override // com.slzhibo.library.utils.live.PlayManager.OnPlayListener
//            public void resetPlay() {
//                Log.e("initListener:", "onScreenshot  resetPlay");
//                SLLiveFragment.this.switchStream();
//            }
//        });
//
//        if(mContext == null){
//            Log.e("SLLiveFragment:"," mContent is null 896");
//        }
//        if(mRlControllerView == null){
//            Log.e("SLLiveFragment:"," mRlControllerView is null 896");
//        }
//        if(swipeAnimationController == null){
//            Log.e("SLLiveFragment:"," swipeAnimationController is null 896");
//        }
//        if(rootView == null){
//            Log.e("SLLiveFragment:"," rootView is null 896");
//        }
////        if(mLivePusherInfoView == null){
////            Log.e("SLLiveFragment:"," mLivePusherInfoView is null 896");
////        }
////        this.mLivePusherInfoView.setRootView(this.rootView, this.swipeAnimationController);
////
////        this.mLivePusherInfoView.setCharmAnimListener(new SimpleAnimatorListener() {
////            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass6 */
////
////            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
////            public void onAnimationStart(Animator animator) {
////                SLLiveFragment.this.canShowAnchorInfoNotice.set(false);
////            }
////
////            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
////            public void onAnimationEnd(Animator animator) {
////                SLLiveFragment.this.canShowAnchorInfoNotice.set(true);
////                if (SLLiveFragment.this.anchorInfoNoticeQueue == null) {
////                    return;
////                }
////                if (SLLiveFragment.this.anchorInfoNoticeQueue.isEmpty()) {
////                    SLLiveFragment.this.mLivePusherInfoView.hideCharmNoticeView();
////                } else {
//////                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.ANCHOR_INFO_NOTICE);
////                }
////            }
////
////            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
////            public void onAnimationCancel(Animator animator) {
////                SLLiveFragment.this.canShowAnchorInfoNotice.set(true);
////                if (SLLiveFragment.this.anchorInfoNoticeQueue == null) {
////                    return;
////                }
////                if (SLLiveFragment.this.anchorInfoNoticeQueue.isEmpty()) {
////                    SLLiveFragment.this.mLivePusherInfoView.hideCharmNoticeView();
////                } else {
//////                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.ANCHOR_INFO_NOTICE);
////                }
////            }
////        });
//
//        this.mLiveLoadingView.setOnLiveLoadingListener(new LiveLoadingView.OnLiveLoadingListener() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass12 */
//
//            @Override // com.slzhibo.library.ui.view.custom.LiveLoadingView.OnLiveLoadingListener
//            public void onReloadClickListener(int i) {
//                if (i != 1) {
//                    if (i == 2) {
//                        SLLiveFragment.this.changeLineReloadLoading(0);
//                    }
//                } else if (NetUtils.getNetWorkState() == -1) {
//                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
//                    sLLiveFragment.showToast(sLLiveFragment.getResources().getString(R.string.fq_text_no_network));
//                } else {
////                    if (SLLiveFragment.this.isVideoRoomType()) {
//                        SLLiveFragment.this.showLoadingAnim();
////                    }
////                    SLLiveFragment.this.pullStreamUrl = "";
//                    SLLiveFragment.this.sendLiveInitInfoRequest(liveListItemEntity.getaddress());
//                }
//            }
//
//            @Override // com.slzhibo.library.ui.view.custom.LiveLoadingView.OnLiveLoadingListener
//            public void onChangeLineClickListener(int i) {
//                if (i == 1) {
//                    SLLiveFragment.this.changeLineReloadLoading(0);
//                } else if (i == 2) {
//                    SLLiveFragment.this.changeLineReloadLoading(1);
//                } else if (i == 3) {
//                    SLLiveFragment.this.changeLineReloadLoading(2);
//                }
//            }
//        });
//        this.liveAnimationView.setAnimationCallback(new SimpleSVGACallBack() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass13 */
//
//            @Override // com.slzhibo.library.ui.view.widget.svga.SVGACallback, com.slzhibo.library.ui.interfaces.impl.SimpleSVGACallBack
//            public void onFinished() {
//                super.onFinished();
//                SLLiveFragment.this.liveAnimationView.setGiftAnimViewVisibility(4);
////                SLLiveFragment.this.wsManagerNotifyBigAnim();
//            }
//        }, new SimpleSVGACallBack() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass14 */
//
//            @Override // com.slzhibo.library.ui.view.widget.svga.SVGACallback, com.slzhibo.library.ui.interfaces.impl.SimpleSVGACallBack
//            public void onFinished() {
//                super.onFinished();
//                SLLiveFragment.this.liveAnimationView.setGuardEnterAnimViewVisibility(4);
//                SLLiveFragment.this.canShowGuardEnterMsg.set(true);
//            }
//        }, new LiveAnimationView.OnLeftGiftCallback() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass15 */
//
//            @Override // com.slzhibo.library.ui.view.custom.LiveAnimationView.OnLeftGiftCallback
//            public void onLeftGiftDeleteListener(GiftAnimModel giftAnimModel) {
//                if (!TextUtils.equals(giftAnimModel.getSendUserId(), SLLiveFragment.this.myUserInfoEntity.getUserId())) {
//                    return;
//                }
//                if (giftAnimModel.isProp) {
//                    ((GiftIndexEntity) SLLiveFragment.this.myPropIndexMap.get(giftAnimModel.getGiftId())).countDownStartTime = System.currentTimeMillis();
//                    return;
//                }
//                ((GiftIndexEntity) SLLiveFragment.this.myGiftIndexMap.get(giftAnimModel.getGiftId())).countDownStartTime = System.currentTimeMillis();
//            }
//
//            @Override // com.slzhibo.library.ui.view.custom.LiveAnimationView.OnLeftGiftCallback
//            public void onLeftGiftClickListener(GiftAnimModel giftAnimModel) {
////                SLLiveFragment.this.showUserCard(AppUtils.formatUserEntity(giftAnimModel));
//            }
//        }, new SimpleSVGACallBack() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass16 */
//
//            @Override // com.slzhibo.library.ui.view.widget.svga.SVGACallback, com.slzhibo.library.ui.interfaces.impl.SimpleSVGACallBack
//            public void onFinished() {
//                super.onFinished();
//                SLLiveFragment.this.carFullAnimFinish.set(true);
//            }
//        });
//
//
//        RxViewUtils.getInstance().throttleFirst(this.ivClosed, 500, new RxViewUtils.RxViewAction() {
//            /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$_43jFcvUsjtj8sLBCY7XB32d9Q0 */
//
//            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
//            public final void action(Object obj) {
////                SLLiveFragment.this.lambda$initListener$3$SLLiveFragment(obj);
//            }
//        });
//
//        RxViewUtils.getInstance().throttleFirst(this.tvInput, 500, new RxViewUtils.RxViewAction() {
//            /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$19JSnVxlNAvJO7617E1qVacT1ds */
//
//            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
//            public final void action(Object obj) {
//                SLLiveFragment.this.lambda$initListener$6$SLLiveFragment(obj);
//            }
//        });
//        RxViewUtils.getInstance().throttleFirst(this.ivRecommendComponents, 500, new RxViewUtils.RxViewAction() {
//            /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$UePPWI6PS8tZfXHOgDNU3jxMkk */
//
//            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
//            public final void action(Object obj) {
//                SLLiveFragment.this.lambda$initListener$4$SLLiveFragment(obj);
//            }
//        });
//
//
//    }



    private void changeLineReloadLoading(int i) {
        if (i != -1) {
            String pullStreamUrl2 = getPullStreamUrl(i);
            if (!TextUtils.isEmpty(pullStreamUrl2)) {
                this.pullStreamUrl = pullStreamUrl2;
            }
        }
        if (NetUtils.getNetWorkState() == -1) {
            showToast(getResources().getString(R.string.fq_text_no_network));
        } else {
            switchStream();
        }
    }

    private String getPullStreamUrl(int i) {
        try {
            return this.pullStreamUrlList.get(i);
        } catch (Exception unused) {
            return "";
        }
    }

    private void startPullTimeOut() {
        cancelPullTimeOut();
        this.pullTimeOutTimer = Observable.timer(10, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new Consumer() {
            /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$PtGLHhIBiPRnSAvVmMTEPwpAJSQ */

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                try {
                    SLLiveFragment.this.lambda$startPullTimeOut$15$SLLiveFragment((Long) obj);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }




    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void goToLive() {
        boolean z;
        if (SysConfigInfoManager.getInstance().isEnableLiveGuide()) {
            this.showGuideRating = false;
            setViewPagerScrollEnable(false);
            if (this.mLiveGuideView == null) {
                this.mLiveGuideView = this.mLiveGuideViewVs.inflate();
            }
            this.mLiveGuideView.findViewById(R.id.iv_know).setOnClickListener(new View.OnClickListener() {
                /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$Whqzsfo8BM1AOXdlNpOTEJJvl2M */

                public final void onClick(View view) {
                    SLLiveFragment.this.lambda$goToLive$12$SLLiveFragment(view);
                }
            });
        } else {
            setViewPagerScrollEnable(true);
        }
//        initWatermarkConfig();
        if (this.liveItemEntity.isVoiceRoomType()) {


            setViewPagerScrollEnable(false);

//            this.mLivePusherInfoView.setLiveAdBannerViewVisibility(false);
            initSeatData();
//            ((SLLivePresenter) this.mPresenter).onSendLinkNoticeRequest(1, this.liveId, new ResultCallBack<YYNoticeEntity>() {
//                /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass23 */
//
//                @Override // com.slzhibo.library.http.ResultCallBack
//                public void onError(int i, String str) {
//                }
//
//                public void onSuccess(YYNoticeEntity yYNoticeEntity) {
//                    SLLiveFragment.this.mLivePusherInfoView.setLinkNoticeContent(true, yYNoticeEntity == null ? null : yYNoticeEntity.content);
//                }
//            });
        } else {

            setViewPagerScrollEnable(true);
//            this.mLivePusherInfoView.setLiveAdBannerViewVisibility(true);
//            ((SLLivePresenter) this.mPresenter).onSendVideoLinkDetailRequest(3, this.liveId, this.liveCount, new ResultCallBack<YYLinkApplyEntity>() {
//                /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass24 */
//
//                @Override // com.slzhibo.library.http.ResultCallBack
//                public void onError(int i, String str) {
//                }
//
//                public void onSuccess(YYLinkApplyEntity yYLinkApplyEntity) {
//                    if (yYLinkApplyEntity != null && !TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
//                        yYLinkApplyEntity.status = "1";
//
//                    }
//                }
//            });
        }
//        if (this.liveItemEntity.isPKLiveRoom()) {
//            GlideUtils.loadImage(this.mContext, this.mAnchorCoverImg, R.drawable.fq_ic_pk_main_bottom_bg);
//            z = false;
////            showLinkPKLayoutView(this.liveId, this.anchorItemEntity.nickname, this.anchorItemEntity.avatar, this.liveItemEntity.lianmaiTargetAnchorId, this.liveItemEntity.lianmaiTargetLiveId, this.liveItemEntity.lianmaiTargetAnchorAvatar, this.liveItemEntity.lianmaiTargetAnchorName, NumberUtils.string2long(this.liveItemEntity.pkTimeRemain), NumberUtils.string2long(this.liveItemEntity.pkPunishTime), this.liveItemEntity.isPKStart(), true);
//            if (this.liveItemEntity.isPKStart()) {
////                ((SLLivePresenter) this.mPresenter).onGetFP(this.liveId, this.liveItemEntity.isPKEnd(), false);
//            }
//        } else {
//            z = false;
//        }
//        showRecommendComponentsView();
//        this.socketUrl = AppUtils.formatLiveSocketUrl(this.liveItemEntity.wsAddress, this.liveId, this.liveCount, this.myUserInfoEntity.getUserId(), "2", this.socketEncryptionKey);
//        initSocket();
//        ((SLLivePresenter) this.mPresenter).getCurrentOnlineUserList(this.liveId, AppUtils.getOnlineCountSynInterval());
//        ((SLLivePresenter) this.mPresenter).getLivePopularity(this.liveId, this.anchorAppId);
//        ((SLLivePresenter) this.mPresenter).getGiftBoxList(5, this.liveId);
//        sendAdImageRequest();
//        ((SLLivePresenter) this.mPresenter).setEnterOrLeaveLiveRoomMsg(ConstantUtils.ENTER_TYPE);
//        ((SLLivePresenter) this.mPresenter).sendUserShowTaskListRequest(5, this.liveId);
//        if (AppUtils.isEnableTurntable()) {
//            ((SLLivePresenter) this.mPresenter).getBoomStatus(this.liveId);
//        }


    }

    @SuppressLint("WrongConstant")
    public /* synthetic */ void lambda$goToLive$12$SLLiveFragment(View view) {
        this.mLiveGuideView.setVisibility(8);
        SysConfigInfoManager.getInstance().setEnableLiveGuide(false);
        setViewPagerScrollEnable(true);
        this.showGuideRating = true;
        if (SysConfigInfoManager.getInstance().isEnableRatingGuide() && this.isPayLive) {
//            this.mLivePusherInfoView.showGuideRating(this.mActivity);
        }
    }

    private void initSeatData() {

    }

    private void goToEnd() {
        stopPlay();
        this.isLiveEnd = true;
        this.liveStatus = false;

    }








    private void hideLoadingAnim() {

    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showLiveLoadingView(int i) {

        if (i == 4 || i == 8) {
            hideLoadingAnim();
            cancelPullTimeOut();
        }
    }

    @SuppressLint("WrongConstant")
    private void setAnchorCoverImg() {
        if (this.mAnchorCoverImg.getVisibility() != 0) {
            this.mAnchorCoverImg.setVisibility(0);
        }
        GlideUtils.loadImageBlur(this.mContext, this.mAnchorCoverImg, this.anchorItemEntity.liveCoverUrl, R.drawable.fq_shape_default_cover_bg);
    }





    @Override // com.slzhibo.library.ui.view.iview.ISLLiveView
    public void onAnchorInfoSuccess(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            anchorEntity.userRole = "1";
            anchorEntity.role = "1";

            this.isStartGetAnchorInfo = false;
        }
    }











    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment, com.slzhibo.library.base.BaseFragment
    public void onResume() {
        super.onResume();
        resumePlay();
//        LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
//        if (livePusherInfoView != null) {
//            livePusherInfoView.onResume();
//        }
        if (this.livePayEnterView != null ) {
            this.livePayEnterView.onResume();
        }


    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment, com.slzhibo.library.base.BaseFragment
    public void onPause() {
        super.onPause();
        pausePlay();
//        LivePusherInfoView livePusherInfoView = this.mLivePusherInfoView;
//        if (livePusherInfoView != null) {
//            livePusherInfoView.onPause();
//        }
        if (this.livePayEnterView != null ) {
            this.livePayEnterView.onPause();
        }
        if (SystemUtils.isApplicationInBackground(this.mContext)) {

        }
    }

//    /* access modifiers changed from: private */
//    /* access modifiers changed from: public */
//    private void changeLineReloadLoading(int i) {
//        if (i != -1) {
//            String pullStreamUrl2 = getPullStreamUrl(i);
//            if (!TextUtils.isEmpty(pullStreamUrl2)) {
//                this.pullStreamUrl = pullStreamUrl2;
//            }
//        }
//        if (NetUtils.getNetWorkState() == -1) {
//            showToast(getResources().getString(R.string.fq_text_no_network));
//        } else {
//            switchStream();
//        }
//    }

//    private String getPullStreamUrl(int i) {
//        try {
//            return this.pullStreamUrlList.get(i);
//        } catch (Exception unused) {
//            return "";
//        }
//    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void switchStream() {
        if (!isLiving()) {
            return;
        }
//        if (this.isRTCStream) {
//
//            showLiveLoadingView(4);
//            return;
//        }

//        if (isVideoRoomType()) {
            showLoadingAnim();
//        }
        PlayManager playManager2 = this.playManager;
        if (playManager2 != null) {
            playManager2.switchStream(this.pullStreamUrl);
        }
    }

    private void resumePlay() {
        PlayManager playManager2;
//        boolean z = !isEnableBackgroundPlay();

//        if (!this.isRTCStream && !isLiveEnd() && (playManager2 = this.playManager) != null) {
//            if (z) {
        playManager.resumePlay(this.isPausing);
//            }
//            this.isPausing = false;
//        }
    }

    private void pausePlay() {
//        PlayManager playManager2;
//        boolean z = !isEnableBackgroundPlay();
//
//        if (!this.isRTCStream && !isLiveEnd() && (playManager2 = this.playManager) != null) {
//            if (z) {
        playManager.pausePlay();
//            }
//            this.isPausing = true;
//        }
    }

    private void stopPlay() {
        PlayManager playManager2 = this.playManager;
        if (playManager2 != null) {

        }
    }

    private void releasePlay() {
        PlayManager playManager2 = this.playManager;
        if (playManager2 != null) {
            playManager2.releaseLivePlay();
        }
    }




    public /* synthetic */ void lambda$startPullTimeOut$15$SLLiveFragment(Long l) throws Exception {
        if (this.pullTimeOutTimer != null && this.playManager.getListener() != null) {
            this.playManager.getListener().onNetError();
        }
    }

    private void cancelPullTimeOut() {
        Disposable disposable = this.pullTimeOutTimer;
        if (disposable != null && !disposable.isDisposed()) {
            this.pullTimeOutTimer.dispose();
            this.pullTimeOutTimer = null;
        }
    }


    @Override // com.slzhibo.library.ui.view.gift.GiftFrameLayout.BarrageEndAnimationListener
    public void onEndAnimation(GiftAnimModel giftAnimModel) {
        if (this.myUserInfoEntity != null && TextUtils.equals(giftAnimModel.getSendUserId(), this.myUserInfoEntity.getUserId())) {
            if (giftAnimModel.isProp) {
                this.myPropIndexMap.get(giftAnimModel.getGiftId()).countDownStartTime = System.currentTimeMillis();
                return;
            }
            this.myGiftIndexMap.get(giftAnimModel.getGiftId()).countDownStartTime = System.currentTimeMillis();
        }
    }





    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment, com.slzhibo.library.base.BaseFragment
    public void onDestroy() {
        onDestroyViewData();
        super.onDestroy();
    }





    private GuardItemEntity formatAnchorGuardInfo(GuardItemEntity guardItemEntity2) {
        if (guardItemEntity2 == null) {
            GuardItemEntity guardItemEntity3 = new GuardItemEntity();
            guardItemEntity3.anchorId = this.anchorItemEntity.userId;
            guardItemEntity3.anchorName = this.anchorItemEntity.nickname;
            guardItemEntity3.expGrade = this.myUserInfoEntity.getExpGrade();
            guardItemEntity3.anchorGuardCount = this.liveItemEntity.anchorGuardCount;
            guardItemEntity3.liveCount = this.liveCount;
            return guardItemEntity3;
        }
        guardItemEntity2.anchorId = this.anchorItemEntity.userId;
        guardItemEntity2.anchorName = this.anchorItemEntity.nickname;
        guardItemEntity2.expGrade = this.myUserInfoEntity.getExpGrade();
        guardItemEntity2.anchorGuardCount = this.liveItemEntity.anchorGuardCount;
        guardItemEntity2.liveCount = this.liveCount;
        return guardItemEntity2;
    }

    private AnchorEntity getAnchorEntityInfo(ZhuboType liveEntity) {
        AnchorEntity anchorEntity = new AnchorEntity();
//        anchorEntity.appId = liveEntity.appId;
//        anchorEntity.openId = liveEntity.openId;
//        anchorEntity.liveId = liveEntity.liveId;
//        anchorEntity.liveCount = liveEntity.liveCount;
        anchorEntity.tag = liveEntity.gettitle();
//        anchorEntity.userId = TextUtils.isEmpty(liveEntity.anchorId) ? liveEntity.userId : liveEntity.anchorId;
        anchorEntity.avatar = liveEntity.gettitle();
//        anchorEntity.sex = liveEntity.sex;
        anchorEntity.nickname = liveEntity.gettitle();
        anchorEntity.expGrade = liveEntity.gettitle();
        anchorEntity.liveCoverUrl = TextUtils.isEmpty(liveEntity.getimg()) ? liveEntity.getimg() : liveEntity.getimg();
        this.anchorId = anchorEntity.userId;
        this.anchorAppId = anchorEntity.appId;
        return anchorEntity;
    }










    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean isLiving() {
        return this.liveStatus;
    }



    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void onFinishActivity() {
        try {

            this.mActivity.onBackPressed();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void showContentView(int i, boolean z) {
        int i2 = 0;
        this.ivClosed.setVisibility(z ? 0 : 4);
        this.mRlControllerView.setVisibility(i == 256 ? 0 : 4);
        this.rlWatermarkShadowBg.setVisibility(i == 256 ? 0 : 4);
        LivePayEnterView livePayEnterView2 = this.livePayEnterView;
        if (livePayEnterView2 != null) {
            livePayEnterView2.setVisibility(i == 259 ? 0 : 4);
        }

    }


    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setViewPagerScrollEnable(boolean z) {
        OnFragmentInteractionListener onFragmentInteractionListener2 = this.onFragmentInteractionListener;
        if (onFragmentInteractionListener2 != null) {
            onFragmentInteractionListener2.setViewPagerScroll(z);
        }
    }





    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void updatePullStreamUrl(String str, List<String> list) {
        this.pullStreamUrl = str;
        this.pullStreamUrlList.clear();
        this.pullStreamUrlList.addAll(list);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void updatePullStreamUrlByEntity(String str, String str2) {
        if (this.liveItemEntity == null) {
            this.liveItemEntity = new LiveItemEntity();
        }
        LiveItemEntity liveItemEntity2 = this.liveItemEntity;
        liveItemEntity2.pullStreamUrl = str;
        liveItemEntity2.pullStreamUrlH265 = str2;
        if (SysConfigInfoManager.getInstance().isPlayH265Video()) {
            LiveItemEntity liveItemEntity3 = this.liveItemEntity;
            updatePullStreamUrl(liveItemEntity3.getDefPullStreamUrlStr(liveItemEntity3.getPullStreamUrlListByH265()), this.liveItemEntity.getPullStreamUrlListByH265());
            return;
        }
        LiveItemEntity liveItemEntity4 = this.liveItemEntity;
        updatePullStreamUrl(liveItemEntity4.getDefPullStreamUrlStr(liveItemEntity4.getPullStreamUrlListByH264()), this.liveItemEntity.getPullStreamUrlListByH264());
    }





    @Override // com.slzhibo.library.base.BaseFragment
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof LoginEvent) {
            this.isLoginRequest = true;
//            ((SLLivePresenter) this.mPresenter).getUserOver();
//            if (isPayLiveNeedBuyTicket()) {
//                ((SLLivePresenter) this.mPresenter).onUserCheckTicket(this.liveId, false);
//            } else {
                sendLiveInitInfoRequest(this.liveListItemEntity.getaddress());
//            }
        } else {
            if (baseEvent instanceof UpdateBalanceEvent) {
//                ((SLLivePresenter) this.mPresenter).getUserOver();
            }
            if (baseEvent instanceof NobilityOpenEvent) {
                NobilityOpenEvent nobilityOpenEvent = (NobilityOpenEvent) baseEvent;
                if (nobilityOpenEvent.isOpenSuccess) {
                    showToast(nobilityOpenEvent.toastTips);
//                    updateUserBalance(nobilityOpenEvent.accountBalance);
                }
            }
        }
    }

    public void onNetNone() {
        RxTimerUtils.getInstance().timerBindDestroyFragment(getLifecycleProvider(), 2, TimeUnit.SECONDS, new RxTimerUtils.RxTimerAction() {
            /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$xsAxpuUdqjdF3CKKuQeXsjdLuY */

            @Override // com.slzhibo.library.utils.RxTimerUtils.RxTimerAction
            public final void action(long j) {
                SLLiveFragment.this.lambda$onNetNone$79$SLLiveFragment(j);
            }
        });
    }

    public /* synthetic */ void lambda$onNetNone$79$SLLiveFragment(long j) {
        if (!NetUtils.isNetworkAvailable()) {
            showToast(R.string.fq_text_no_network);
        }
    }






    /* access modifiers changed from: private */
    public class MainHandler extends Handler {
        public MainHandler(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            super.handleMessage(message);
        }
    }
    private void dealPlayError() {
        cancelPullTimeOut();
//        if (!isLiveEnd()) {
            this.isAutoGiftDialogFromWeekStar = false;
            showReloadButton();
//        }
    }
    private void showReloadButton() {
        showLiveLoadingView(0);
        this.mLiveLoadingView.showReloadView(2);
//        dismissDialogs();
    }


    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        this.playManager.setOnPlayListener(new PlayManager.OnPlayListener() {
            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass4 */

            @Override // com.slzhibo.library.utils.live.PlayManager.OnPlayListener
            public void onStartBuffering() {
//                if (SLLiveFragment.this.isVideoRoomType()) {
                    SLLiveFragment.this.showLoadingAnim();
//                }
                SLLiveFragment.this.startPullTimeOut();
            }

            @Override // com.slzhibo.library.utils.live.PlayManager.OnPlayListener
            public void onEndBuffering() {
                SLLiveFragment.this.showLiveLoadingView(4);
            }

            @Override // com.slzhibo.library.utils.live.PlayManager.OnPlayListener
            public void onPlaySuccess() {
                SLLiveFragment.this.showLiveLoadingView(4);
                AnimUtils.playHideAnimation(SLLiveFragment.this.mAnchorCoverImg);
            }

//            @Override // com.slzhibo.library.utils.live.PlayManager.OnPlayListener
//            public void onPlayError() {
//                SLLiveFragment.this.dealPlayError();
//            }

            @Override // com.slzhibo.library.utils.live.PlayManager.OnPlayListener
            public void onNetError() {
                SLLiveFragment.this.dealPlayError();
            }

            @Override // com.slzhibo.library.utils.live.PlayManager.OnPlayListener
            public void onScreenshot(Bitmap bitmap) {
                Observable.just(AppUtils.getViewBitmap(SLLiveFragment.this.mActivity, SLLiveFragment.this.mLiveBgView)).flatMap(new Function() {
                    /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$4$Rk99oG2Fthwh2QjNQFEyumkCxzo */



                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj) {
                        try {
                            return lambda$onScreenshot$0(bitmap, (Bitmap) obj);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        return null;
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(SLLiveFragment.this.bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<Bitmap>() {
                    /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass4.AnonymousClass1 */

                    @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                    public void onSubscribe(Disposable disposable) {
                        super.onSubscribe(disposable);
                        ((SLLivePresenter) SLLiveFragment.this.mPresenter).compositeDisposableAdd(disposable);
                        if (SLLiveFragment.this.loadingDialog != null) {
                            SLLiveFragment.this.loadingDialog.show();
                        }
                    }

                    public void accept(Bitmap bitmap) {
                        ImageUtils.save(bitmap, AppUtils.getScreenshotPath(), Bitmap.CompressFormat.PNG, true);
                    }

                    @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                    public void onComplete() {
                        super.onComplete();
                        if (SLLiveFragment.this.loadingDialog != null && SLLiveFragment.this.loadingDialog.isShowing()) {
                            SLLiveFragment.this.loadingDialog.dismiss();
                        }
                        Intent intent = new Intent(SLLiveFragment.this.mContext, ReportLiveActivity.class);
                        intent.putExtra(ConstantUtils.RESULT_ITEM, SLLiveFragment.this.anchorItemEntity);
                        SLLiveFragment.this.startActivity(intent);
                    }

                    @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                    public void onError(Throwable th) {
                        super.onError(th);
                        if (SLLiveFragment.this.loadingDialog != null && SLLiveFragment.this.loadingDialog.isShowing()) {
                            SLLiveFragment.this.loadingDialog.dismiss();
                        }
                    }
                });
            }

            /* synthetic */ ObservableSource lambda$onScreenshot$0(Bitmap bitmap, Bitmap bitmap2) throws Exception {
                if (bitmap == null) {
                    return Observable.just(bitmap2);
                }
                ImageUtils.save(bitmap2, AppUtils.getScreenshotPath(), Bitmap.CompressFormat.PNG, true);
                return Observable.just(AppUtils.toConformBitmap(bitmap, ImageUtils.getBitmap(AppUtils.getScreenshotPath())));
            }

            @Override // com.slzhibo.library.utils.live.PlayManager.OnPlayListener
            public void resetPlay() {
                SLLiveFragment.this.switchStream();
            }
        });
//        this.mLivePusherInfoView.setRootView(this.rootView, this.swipeAnimationController);
//        this.mLivePusherInfoView.setGiftAnimListener(new SimpleAnimatorListener() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass5 */
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
//            public void onAnimationStart(Animator animator) {
//                SLLiveFragment.this.canShowGiftNotice.set(false);
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
//            public void onAnimationEnd(Animator animator) {
//                SLLiveFragment.this.canShowGiftNotice.set(true);
//                if (SLLiveFragment.this.giftNoticeQueue == null) {
//                    return;
//                }
//                if (SLLiveFragment.this.giftNoticeQueue.isEmpty()) {
//                    SLLiveFragment.this.mLivePusherInfoView.hideGiftNoticeView();
//                } else {
//                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(10004);
//                }
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
//            public void onAnimationCancel(Animator animator) {
//                SLLiveFragment.this.canShowGiftNotice.set(true);
//                if (SLLiveFragment.this.giftNoticeQueue == null) {
//                    return;
//                }
//                if (SLLiveFragment.this.giftNoticeQueue.isEmpty()) {
//                    SLLiveFragment.this.mLivePusherInfoView.hideGiftNoticeView();
//                } else {
//                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(10004);
//                }
//            }
//        });
//        this.mLivePusherInfoView.setCharmAnimListener(new SimpleAnimatorListener() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass6 */
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
//            public void onAnimationStart(Animator animator) {
//                SLLiveFragment.this.canShowAnchorInfoNotice.set(false);
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
//            public void onAnimationEnd(Animator animator) {
//                SLLiveFragment.this.canShowAnchorInfoNotice.set(true);
//                if (SLLiveFragment.this.anchorInfoNoticeQueue == null) {
//                    return;
//                }
//                if (SLLiveFragment.this.anchorInfoNoticeQueue.isEmpty()) {
//                    SLLiveFragment.this.mLivePusherInfoView.hideCharmNoticeView();
//                } else {
//                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.ANCHOR_INFO_NOTICE);
//                }
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
//            public void onAnimationCancel(Animator animator) {
//                SLLiveFragment.this.canShowAnchorInfoNotice.set(true);
//                if (SLLiveFragment.this.anchorInfoNoticeQueue == null) {
//                    return;
//                }
//                if (SLLiveFragment.this.anchorInfoNoticeQueue.isEmpty()) {
//                    SLLiveFragment.this.mLivePusherInfoView.hideCharmNoticeView();
//                } else {
//                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.ANCHOR_INFO_NOTICE);
//                }
//            }
//        });
//        this.mLivePusherInfoView.setSysNoticeAnimListener(new SimpleAnimatorListener() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass7 */
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
//            public void onAnimationStart(Animator animator) {
//                SLLiveFragment.this.canShowSysNotice.set(false);
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
//            public void onAnimationEnd(Animator animator) {
//                SLLiveFragment.this.canShowSysNotice.set(true);
//                if (SLLiveFragment.this.sysNoticeQueue == null) {
//                    return;
//                }
//                if (SLLiveFragment.this.sysNoticeQueue.isEmpty()) {
//                    SLLiveFragment.this.mLivePusherInfoView.hideSysNoticeView();
//                } else {
//                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(10005);
//                }
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
//            public void onAnimationCancel(Animator animator) {
//                SLLiveFragment.this.canShowSysNotice.set(true);
//                if (SLLiveFragment.this.sysNoticeQueue == null) {
//                    return;
//                }
//                if (SLLiveFragment.this.sysNoticeQueue.isEmpty()) {
//                    SLLiveFragment.this.mLivePusherInfoView.hideSysNoticeView();
//                } else {
//                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(10005);
//                }
//            }
//        });
//        this.mLivePusherInfoView.setLuckNoticeAnimListener(new SimpleAnimatorListener() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass8 */
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
//            public void onAnimationStart(Animator animator) {
//                SLLiveFragment.this.canShowLuckNotice.set(false);
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
//            public void onAnimationEnd(Animator animator) {
//                SLLiveFragment.this.canShowLuckNotice.set(true);
//                if (SLLiveFragment.this.luckNoticeQueue == null) {
//                    return;
//                }
//                if (SLLiveFragment.this.luckNoticeQueue.isEmpty()) {
//                    SLLiveFragment.this.mLivePusherInfoView.hideLuckNoticeView();
//                } else {
//                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.SYS_LUCK_HIT);
//                }
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
//            public void onAnimationCancel(Animator animator) {
//                SLLiveFragment.this.canShowLuckNotice.set(true);
//                if (SLLiveFragment.this.luckNoticeQueue == null) {
//                    return;
//                }
//                if (SLLiveFragment.this.luckNoticeQueue.isEmpty()) {
//                    SLLiveFragment.this.mLivePusherInfoView.hideLuckNoticeView();
//                } else {
//                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.SYS_LUCK_HIT);
//                }
//            }
//        });
//        this.mLivePusherInfoView.setGameNoticeAnimListener(new SimpleAnimatorListener() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass9 */
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
//            public void onAnimationStart(Animator animator) {
//                SLLiveFragment.this.canShowGameNotice.set(false);
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
//            public void onAnimationEnd(Animator animator) {
//                SLLiveFragment.this.canShowGameNotice.set(true);
//                if (SLLiveFragment.this.gameNoticeQueue == null) {
//                    return;
//                }
//                if (SLLiveFragment.this.gameNoticeQueue.isEmpty()) {
//                    SLLiveFragment.this.mLivePusherInfoView.hideGameNoticeView();
//                } else {
//                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.GAME_NOTICE);
//                }
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener
//            public void onAnimationCancel(Animator animator) {
//                SLLiveFragment.this.canShowGameNotice.set(true);
//                if (SLLiveFragment.this.gameNoticeQueue == null) {
//                    return;
//                }
//                if (SLLiveFragment.this.gameNoticeQueue.isEmpty()) {
//                    SLLiveFragment.this.mLivePusherInfoView.hideGameNoticeView();
//                } else {
//                    SLLiveFragment.this.sendWorkHandlerEmptyMessage(ConstantUtils.GAME_NOTICE);
//                }
//            }
//        });
//        this.mLivePusherInfoView.initLivePusherInfoCallback(2, getChildFragmentManager(), new SimpleLivePusherInfoCallback() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass10 */
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback
//            public void onClickAnchorAvatarListener(View view) {
//                if (!SLLiveFragment.this.isStartGetAnchorInfo) {
//                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).getAnchorInfo(SLLiveFragment.this.anchorId);
//                    SLLiveFragment.this.isStartGetAnchorInfo = true;
//                }
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback
//            public void onClickGiftNoticeListener(View view) {
//                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
//                sLLiveFragment.startActivityById(sLLiveFragment.giftNoticeLiveId);
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback
//            public void onClickAnchorInfoNoticeListener(View view) {
//                if (SLLiveFragment.this.curAnchorInfoNoticeEntity != null) {
//                    if (TextUtils.equals(SLLiveFragment.this.curAnchorInfoNoticeEntity.type, ConnectSocketParams.RESULT_DATA_ANCHOR_OPEN)) {
//                        ((SLLivePresenter) SLLiveFragment.this.mPresenter).updateStartLiveNoticeCount(SLLiveFragment.this.curAnchorInfoNoticeEntity.forwardLiveId);
//                    }
//                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
//                    sLLiveFragment.startActivityById(sLLiveFragment.curAnchorInfoNoticeEntity.forwardLiveId);
//                }
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback
//            public void onClickSysNoticeListener(View view) {
//                if (SLLiveFragment.this.tempSysNoticeResultData != null) {
//                    String str = SLLiveFragment.this.tempSysNoticeResultData.sysNoticeType;
//                    char c = 65535;
//                    switch (str.hashCode()) {
//                        case -1603387347:
//                            if (str.equals(ConnectSocketParams.MESSAGE_OPEN_NOBILITY_BROADCAST_TYPE)) {
//                                c = 2;
//                                break;
//                            }
//                            break;
//                        case -941691210:
//                            if (str.equals(ConnectSocketParams.MESSAGE_UNIVERSAL_BROADCAST_TYPE)) {
//                                c = 1;
//                                break;
//                            }
//                            break;
//                        case -370196576:
//                            if (str.equals(ConnectSocketParams.MESSAGE_GENERAL_FLUTTERSCREEN_BROADCAST_TYPE)) {
//                                c = 3;
//                                break;
//                            }
//                            break;
//                        case 395254178:
//                            if (str.equals(ConnectSocketParams.MESSAGE_NOBILITY_TRUMPET_BROADCAST_TYPE)) {
//                                c = 0;
//                                break;
//                            }
//                            break;
//                    }
//                    if (c == 0) {
//                        SLLiveFragment.this.trumpetNoticeClick();
//                    } else if (c == 1) {
//                        SLLiveFragment.this.sysNoticeClick();
//                    } else if (c == 2) {
//                        SLLiveFragment.this.nobilityNoticeClick();
//                    } else if (c == 3) {
//                        SLLiveFragment.this.generalNoticeClick();
//                    }
//                }
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback
//            public void onClickLuckNoticeListener(View view) {
//                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
//                sLLiveFragment.startActivityById(sLLiveFragment.luckNoticeLiveId);
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback
//            public void onClickGameNoticeListener(View view) {
//                ComponentsEntity localCacheComponentsByGameId;
//                if (!TextUtils.isEmpty(SLLiveFragment.this.curGameNoticeId) && (localCacheComponentsByGameId = CacheUtils.getLocalCacheComponentsByGameId(SLLiveFragment.this.curGameNoticeId)) != null) {
//                    SLLiveFragment.this.showComponentsWebViewDialog(true, localCacheComponentsByGameId);
//                }
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback
//            public void onFollowAnchorListener(View view) {
//                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
//                sLLiveFragment.attentionAnchorAction((SLLiveFragment) view, (View) sLLiveFragment.anchorId);
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback
//            public void onClickUserAvatarListener(UserEntity userEntity) {
//                SLLiveFragment.this.showUserCard(userEntity);
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback
//            public void onClickAdBannerListener(BannerEntity bannerEntity) {
//                SLLiveFragment.this.onAdBannerClick(bannerEntity);
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback
//            public void onNobilityOpenListener() {
//                SLLiveFragment.this.toNobilityOpenActivity();
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback
//            public void onClickGuardListener(GuardItemEntity guardItemEntity) {
//                super.onClickGuardListener(guardItemEntity);
//                SLLiveFragment.this.showGuardListDialog(guardItemEntity);
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback
//            public void onClickAudienceListener(View view) {
//                super.onClickAudienceListener(view);
//                SLLiveFragment.this.showPayLiveEvaluationDialog();
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback
//            public void onClickNoticeListener(View view) {
//                super.onClickNoticeListener(view);
//                SLLiveFragment.this.showLinkNoticeManageDialog();
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleLivePusherInfoCallback, com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback
//            public void onAnchorCardClickCListener() {
//                SLLiveFragment.this.showAnchorCardDialog(false);
//            }
//        });
//        RxViewUtils.getInstance().throttleFirst(this.ivMore, 500, new RxViewUtils.RxViewAction() {
//            /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$tg0TTMpyCpPb_KQZi6ChmxhlKVY */
//
//            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
//            public final void action(Object obj) {
//                SLLiveFragment.this.lambda$initListener$1$SLLiveFragment(obj);
//            }
//        });
//        RxViewUtils.getInstance().throttleFirst(this.giftButton, 500, new RxViewUtils.RxViewAction() {
//            /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$Of6lfJM8iIP0D0HiDeEbqMhyJn4 */
//
//            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
//            public final void action(Object obj) {
//                SLLiveFragment.this.lambda$initListener$2$SLLiveFragment(obj);
//            }
//        });
//        RxViewUtils.getInstance().throttleFirst(this.ivClosed, 500, new RxViewUtils.RxViewAction() {
//            /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$_43jFcvUsjtj8sLBCY7XB32d9Q0 */
//
//            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
//            public final void action(Object obj) {
//                SLLiveFragment.this.lambda$initListener$3$SLLiveFragment(obj);
//            }
//        });
//        RxViewUtils.getInstance().throttleFirst(this.ivRecommendComponents, 500, new RxViewUtils.RxViewAction() {
//            /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$UePPWI6PS8tZfXHOgDNU3jxMkk */
//
//            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
//            public final void action(Object obj) {
//                SLLiveFragment.this.lambda$initListener$4$SLLiveFragment(obj);
//            }
//        });
//        RxViewUtils.getInstance().throttleFirst(this.ivComponentsView, 500, new RxViewUtils.RxViewAction() {
//            /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$UilcSAzExYxd0A0lO4mSoSWw8vg */
//
//            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
//            public final void action(Object obj) {
//                SLLiveFragment.this.lambda$initListener$5$SLLiveFragment(obj);
//            }
//        });
//        RxViewUtils.getInstance().throttleFirst(this.tvInput, 500, new RxViewUtils.RxViewAction() {
//            /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$19JSnVxlNAvJO7617E1qVacT1ds */
//
//            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
//            public final void action(Object obj) {
//                SLLiveFragment.this.lambda$initListener$6$SLLiveFragment(obj);
//            }
//        });
//        this.mInputTextMsgDialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
//            /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$TXWURD5vJScNamWC44JpXalE5BQ */
//
//            public final void onDismiss(DialogInterface dialogInterface) {
//                SLLiveFragment.this.lambda$initListener$7$SLLiveFragment(dialogInterface);
//            }
//        });
//        this.mLiveLoadingView.setOnLiveLoadingListener(new LiveLoadingView.OnLiveLoadingListener() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass12 */
//
//            @Override // com.slzhibo.library.ui.view.custom.LiveLoadingView.OnLiveLoadingListener
//            public void onReloadClickListener(int i) {
//                if (i != 1) {
//                    if (i == 2) {
//                        SLLiveFragment.this.changeLineReloadLoading(0);
//                    }
//                } else if (NetUtils.getNetWorkState() == -1) {
//                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
//                    sLLiveFragment.showToast(sLLiveFragment.getResources().getString(R.string.fq_text_no_network));
//                } else {
////                    if (SLLiveFragment.this.isVideoRoomType()) {
//                        SLLiveFragment.this.showLoadingAnim();
////                    }
////                    SLLiveFragment.this.pullStreamUrl = "";
//                    SLLiveFragment.this.sendLiveInitInfoRequest();
//                }
//            }
//
//            @Override // com.slzhibo.library.ui.view.custom.LiveLoadingView.OnLiveLoadingListener
//            public void onChangeLineClickListener(int i) {
//                if (i == 1) {
//                    SLLiveFragment.this.changeLineReloadLoading(0);
//                } else if (i == 2) {
//                    SLLiveFragment.this.changeLineReloadLoading(1);
//                } else if (i == 3) {
//                    SLLiveFragment.this.changeLineReloadLoading(2);
//                }
//            }
//        });
//        this.liveAnimationView.setAnimationCallback(new SimpleSVGACallBack() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass13 */
//
//            @Override // com.slzhibo.library.ui.view.widget.svga.SVGACallback, com.slzhibo.library.ui.interfaces.impl.SimpleSVGACallBack
//            public void onFinished() {
//                super.onFinished();
//                SLLiveFragment.this.liveAnimationView.setGiftAnimViewVisibility(4);
//                SLLiveFragment.this.wsManagerNotifyBigAnim();
//            }
//        }, new SimpleSVGACallBack() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass14 */
//
//            @Override // com.slzhibo.library.ui.view.widget.svga.SVGACallback, com.slzhibo.library.ui.interfaces.impl.SimpleSVGACallBack
//            public void onFinished() {
//                super.onFinished();
//                SLLiveFragment.this.liveAnimationView.setGuardEnterAnimViewVisibility(4);
//                SLLiveFragment.this.canShowGuardEnterMsg.set(true);
//            }
//        }, new LiveAnimationView.OnLeftGiftCallback() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass15 */
//
//            @Override // com.slzhibo.library.ui.view.custom.LiveAnimationView.OnLeftGiftCallback
//            public void onLeftGiftDeleteListener(GiftAnimModel giftAnimModel) {
//                if (!TextUtils.equals(giftAnimModel.getSendUserId(), SLLiveFragment.this.myUserInfoEntity.getUserId())) {
//                    return;
//                }
//                if (giftAnimModel.isProp) {
//                    ((GiftIndexEntity) SLLiveFragment.this.myPropIndexMap.get(giftAnimModel.getGiftId())).countDownStartTime = System.currentTimeMillis();
//                    return;
//                }
//                ((GiftIndexEntity) SLLiveFragment.this.myGiftIndexMap.get(giftAnimModel.getGiftId())).countDownStartTime = System.currentTimeMillis();
//            }
//
//            @Override // com.slzhibo.library.ui.view.custom.LiveAnimationView.OnLeftGiftCallback
//            public void onLeftGiftClickListener(GiftAnimModel giftAnimModel) {
//                SLLiveFragment.this.showUserCard(AppUtils.formatUserEntity(giftAnimModel));
//            }
//        }, new SimpleSVGACallBack() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass16 */
//
//            @Override // com.slzhibo.library.ui.view.widget.svga.SVGACallback, com.slzhibo.library.ui.interfaces.impl.SimpleSVGACallBack
//            public void onFinished() {
//                super.onFinished();
//                SLLiveFragment.this.carFullAnimFinish.set(true);
//            }
//        });
//        this.mLiveChatMsgView.setOnChatMsgItemClickListener(new ChatMsgListAdapter.OnItemClickListener() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass17 */
//
//            @Override // com.slzhibo.library.ui.adapter.ChatMsgListAdapter.OnItemClickListener
//            public void onItemTextClick(ChatEntity chatEntity, Object obj) {
//            }
//
//            @Override // com.slzhibo.library.ui.adapter.ChatMsgListAdapter.OnItemClickListener
//            public void onItemClick(ChatEntity chatEntity) {
//                if (AppUtils.isShowUserAvatarDialog(chatEntity)) {
//                    SLLiveFragment.this.showUserCard(AppUtils.formatUserEntity(chatEntity));
//                    return;
//                }
//                switch (chatEntity.getMsgType()) {
//                    case 16:
//                        SLLiveFragment.this.showComponentsWebViewDialog(true, CacheUtils.getLocalCacheComponentsByGameId(chatEntity.getPropId()));
//                        return;
//                    case 17:
//                        SLLiveFragment.this.toNobilityOpenActivity();
//                        return;
//                    case 18:
//                        if (!AppUtils.isAttentionAnchor(SLLiveFragment.this.anchorId)) {
//                            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
//                            sLLiveFragment.attentionAnchorAction((SLLiveFragment) true, (boolean) sLLiveFragment.anchorId);
//                            return;
//                        }
//                        return;
//                    case 19:
//                        SLLiveFragment.this.showLotteryDialog();
//                        return;
//                    case 20:
//                        SLLiveFragment.this.trumpetNoticeClick();
//                        return;
//                    case 21:
//                        SLLiveFragment.this.sysNoticeClick();
//                        return;
//                    case 22:
//                        SLLiveFragment.this.showProductRecommendDialog(null);
//                        return;
//                    case 23:
//                        if (TextUtils.equals(chatEntity.getTargetId(), String.valueOf(1)) || TextUtils.equals(chatEntity.getTargetId(), String.valueOf(2))) {
//                            SLLiveFragment.this.showLYControlWindowDialog(0);
//                            return;
//                        } else {
//                            SLLiveFragment.this.showLYControlWindowViewStub(true);
//                            return;
//                        }
//                    case 24:
//                        SLLiveFragment.this.showAnchorCardDialog(false);
//                        return;
//                    default:
//                        return;
//                }
//            }
//        });
//        this.mGiftBoxView.setOnSendGiftBoxMsgListener(new GiftBoxView.OnSendGiftBoxMsgListener() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass18 */
//
//            @Override // com.slzhibo.library.ui.view.custom.GiftBoxView.OnSendGiftBoxMsgListener
//            public void onSendGiftBoxMsg(GiftBoxEntity giftBoxEntity) {
//                if (SLLiveFragment.this.wsManager != null && SLLiveFragment.this.wsManager.getSocketStatus() == WsStatus.CONNECT_SUCCESS) {
//                    SLLiveFragment.this.wsManager.sendGrabGiftBoxMessage(MessageHelper.convertToGrabGiftBoxMsg(giftBoxEntity.giftBoxUniqueCode));
//                }
//            }
//
//            @Override // com.slzhibo.library.ui.view.custom.GiftBoxView.OnSendGiftBoxMsgListener
//            public void onShowDialog(GiftBoxEntity giftBoxEntity) {
//                GiftBoxPresenterDialog.newInstance(giftBoxEntity.presenterAvatar, giftBoxEntity.presenterName).show(SLLiveFragment.this.getChildFragmentManager());
//            }
//        });
//        this.mLiveAdBannerBottomView.setOnRefreshTaskListener(new TaskBoxView.OnRefreshTaskListener() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass19 */
//
//            @Override // com.slzhibo.library.ui.view.custom.TaskBoxView.OnRefreshTaskListener
//            public void onRefreshTask(TaskBoxEntity taskBoxEntity) {
//                SLLiveFragment.this.mTaskBottomDialog.updateSingleData(taskBoxEntity);
//            }
//
//            @Override // com.slzhibo.library.ui.view.custom.TaskBoxView.OnRefreshTaskListener
//            public void onShowDialog() {
//                if (SLLiveFragment.this.isConsumptionPermissionUserToLogin() && SLLiveFragment.this.mTaskBottomDialog != null && !SLLiveFragment.this.mTaskBottomDialog.isAdded()) {
//                    SLLiveFragment.this.mTaskBottomDialog.show(SLLiveFragment.this.getChildFragmentManager());
//                }
//            }
//
//            @Override // com.slzhibo.library.ui.view.custom.TaskBoxView.OnRefreshTaskListener
//            public void onTaskComplete(TaskBoxEntity taskBoxEntity) {
//                if (SLLiveFragment.this.isSocketError) {
//                    SLLiveFragment.this.mLiveAdBannerBottomView.releaseForTaskBox();
//                    SLLiveFragment.this.isTaskSocket = true;
//                    return;
//                }
//                SLLiveFragment.this.isTaskSocket = false;
//                if (SLLiveFragment.this.isLiving()) {
//                    ((SLLivePresenter) SLLiveFragment.this.mPresenter).changeTaskState(taskBoxEntity);
//                }
//            }
//        });
//        GiftBackpackDialog giftBackpackDialog = this.giftBottomDialog;
//        if (giftBackpackDialog != null) {
//            giftBackpackDialog.setOnDismissListener(new BaseRxDialogFragment.DialogDismissListener() {
//                /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$dChWuuvcwwvasvujbmUx7WKjW8w */
//
//                @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment.DialogDismissListener
//                public final void onDialogDismiss(BaseRxDialogFragment baseRxDialogFragment) {
//                    SLLiveFragment.this.lambda$initListener$8$SLLiveFragment(baseRxDialogFragment);
//                }
//            });
//        }
//        this.ivComponentsView.setOnLotteryBoomEndCallback(new OnLotteryBoomCallback() {
//            /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$iqarpKoVitq4_VIVERsSlWoSc */
//
//            @Override // com.slzhibo.library.ui.interfaces.OnLotteryBoomCallback
//            public final void onBoomCountDownEnd() {
//                SLLiveFragment.this.lambda$initListener$9$SLLiveFragment();
//            }
//        });
//        this.ivRecommendComponents.setOnLotteryBoomEndCallback(new OnLotteryBoomCallback() {
//            /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$eByodGHnwTeGk0J0cZ49BdcZQs */
//
//            @Override // com.slzhibo.library.ui.interfaces.OnLotteryBoomCallback
//            public final void onBoomCountDownEnd() {
//                SLLiveFragment.this.lambda$initListener$10$SLLiveFragment();
//            }
//        });
//        this.mLiveAdBannerBottomView.setOnAdBannerClickListener(new OnLiveFloatingWindowCallback() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass20 */
//
//            @Override // com.slzhibo.library.ui.interfaces.OnLiveFloatingWindowCallback
//            public /* synthetic */ void onAnchorCardClickCListener() {
//                OnLiveFloatingWindowCallback.CC.$default$onAnchorCardClickCListener(this);
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.OnLiveFloatingWindowCallback
//            public void onAdBannerClickListener(BannerEntity bannerEntity) {
//                SLLiveFragment.this.onAdBannerClick(bannerEntity);
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.OnLiveFloatingWindowCallback
//            public void onYYLinkWindowClickListener(YYLinkApplyEntity yYLinkApplyEntity) {
//                if (yYLinkApplyEntity != null && AppUtils.isCurrentLoginUser(yYLinkApplyEntity.userId)) {
//                    SLLiveFragment.this.showLinkVoiceApplyDetailDialog(false);
//                }
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.OnLiveFloatingWindowCallback
//            public void onHJProductWindowClickListener(boolean z, HJProductEntity hJProductEntity) {
//                if (hJProductEntity != null) {
//                    hJProductEntity.setHotFlag(z);
//                }
//                SLLiveFragment.this.showProductRecommendDialog(hJProductEntity);
//            }
//
//            @Override // com.slzhibo.library.ui.interfaces.OnLiveFloatingWindowCallback
//            public void onLYBluetoothWindowClickListener() {
//                SLLiveFragment.this.showLYControlWindowViewStub(true);
//            }
//        });
//        this.mLiveAdBannerBottomView.setOnInteractWindowClickListener(new TopBannerUtils.InteractWindowListener() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass21 */
//
//            @Override // com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils.InteractWindowListener
//            public void onClick(View view) {
//                if (view instanceof HdLotteryWindowView) {
//                    SLLiveFragment.this.showHdLotteryDrawDialog();
//                }
//                if (view instanceof QMNoticeWindow) {
//                    SLLiveFragment.this.mLiveAdBannerBottomView.hideRedPoint();
//                    SLLiveFragment.this.showQMInteractTaskListDialog(null);
//                }
//            }
//
//            @Override // com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils.InteractWindowListener
//            public void onDelete(View view) {
//                if (view instanceof HdLotteryWindowView) {
//                    if (SLLiveFragment.this.hdLotteryDrawingDialog != null) {
//                        SLLiveFragment.this.hdLotteryDrawingDialog.onReleaseData();
//                    }
//                    SLLiveFragment.this.mLiveAdBannerBottomView.onDeleteHdLotteryWindowView();
//                }
//            }
//        });
//        RxViewUtils.getInstance().throttleFirst(this.ivYYLink, 500, new RxViewUtils.RxViewAction() {
//            /* class com.slzhibo.library.ui.activity.live.$$Lambda$SLLiveFragment$o8gLPOcG5811zv2d7ORkBCMRzUQ */
//
//            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
//            public final void action(Object obj) {
//                SLLiveFragment.this.lambda$initListener$11$SLLiveFragment(obj);
//            }
//        });
//        this.yyLinkSeatListView.setLinkCallback(new SimpleYYLinkCallback() {
//            /* class com.slzhibo.library.ui.activity.live.SLLiveFragment.AnonymousClass22 */
//
//            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleYYLinkCallback, com.slzhibo.library.ui.interfaces.YYLinkCallback
//            public void onClickLinkRTCUserListener(int i, YYLinkApplyEntity yYLinkApplyEntity) {
//                super.onClickLinkRTCUserListener(i, yYLinkApplyEntity);
//                if (i != 4) {
//                    SLLiveFragment.this.showLinkActionMenuDialog(yYLinkApplyEntity);
//                }
//            }
//        });



    }









}






