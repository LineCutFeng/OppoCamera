package com.heytap.usercenter.accountsdk;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import com.heytap.service.accountsdk.AccountService;
import com.heytap.service.accountsdk.IStatistics;
import com.heytap.usercenter.accountsdk.helper.AccountHelper;
import com.heytap.usercenter.accountsdk.helper.AccountPrefUtils;
import com.heytap.usercenter.accountsdk.helper.Constants;
import com.heytap.usercenter.accountsdk.http.AccountNameTask;
import com.heytap.usercenter.accountsdk.http.IAsyncTaskExecutor;
import com.heytap.usercenter.accountsdk.model.AccountEntity;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.heytap.usercenter.accountsdk.model.SignInAccount;
import com.heytap.usercenter.accountsdk.utils.StatusCodeUtil;
import com.nearme.aidl.UserEntity;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.ls;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.basic.core.mvvm.Resource;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;
import com.platform.usercenter.tools.ApkInfoHelper;
import com.platform.usercenter.tools.algorithm.MD5Util;
import com.platform.usercenter.tools.env.IEnvConstant;
import com.platform.usercenter.tools.log.UCLogUtil;

@Keep
/* loaded from: classes6.dex */
public class AccountAgentWrapper implements AccountAgentInterface {
    private static final String TAG = "AccountAgentWrapper ";
    private Handler mLocalReqHandlerRef;
    private int mVersionCode = -1;

    /* loaded from: classes6.dex */
    public class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Handler f1564a;
        final /* synthetic */ int b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Looper looper, Handler handler, int i) {
            super(looper);
            this.f1564a = handler;
            this.b = i;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f1564a != null) {
                Message obtain = Message.obtain((Handler) null, this.b);
                obtain.obj = message.obj;
                this.f1564a.sendMessage(obtain);
            }
        }
    }

    /* loaded from: classes6.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f1565a;
        final /* synthetic */ IAsyncTaskExecutor b;
        final /* synthetic */ AccountNameTask.onReqAccountCallback c;
        final /* synthetic */ Context d;
        final /* synthetic */ boolean e;

        /* loaded from: classes6.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ IpcAccountEntity f1566a;

            /* renamed from: com.heytap.usercenter.accountsdk.AccountAgentWrapper$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes6.dex */
            public class C0072a implements Observer<Resource<BasicUserInfo>> {
                public C0072a() {
                }

                /* renamed from: a */
                public void onChanged(Resource<BasicUserInfo> resource) {
                    a aVar = a.this;
                    b bVar = b.this;
                    AccountAgentWrapper.this.handleUserInfo(bVar.d, resource, aVar.f1566a, bVar.c);
                }
            }

            public a(IpcAccountEntity ipcAccountEntity) {
                this.f1566a = ipcAccountEntity;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f1566a == null) {
                    SignInAccount signInAccount = new SignInAccount();
                    signInAccount.isLogin = false;
                    signInAccount.resultCode = "1001";
                    signInAccount.resultMsg = StatusCodeUtil.matchResultMsg("1001");
                    b.this.c.onReqFinish(signInAccount);
                } else if (TextUtils.equals(AccountPrefUtils.getString(b.this.d, "invalid_token_md5_key"), MD5Util.md5Hex(this.f1566a.authToken))) {
                    UCLogUtil.e(AccountAgentWrapper.TAG, "authToken is invalid");
                    SignInAccount signInAccount2 = new SignInAccount();
                    signInAccount2.isLogin = true;
                    signInAccount2.token = this.f1566a.authToken;
                    signInAccount2.resultCode = StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID;
                    signInAccount2.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID);
                    b.this.c.onReqFinish(signInAccount2);
                } else {
                    com.accountbase.d.a().a(b.this.e, this.f1566a).observeForever(new C0072a());
                }
            }
        }

        public b(String str, IAsyncTaskExecutor iAsyncTaskExecutor, AccountNameTask.onReqAccountCallback onreqaccountcallback, Context context, boolean z) {
            this.f1565a = str;
            this.b = iAsyncTaskExecutor;
            this.c = onreqaccountcallback;
            this.d = context;
            this.e = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.runOnMainThread(new a(com.heytap.usercenter.accountsdk.agent.a.a().ipcEntity(this.f1565a)));
        }
    }

    /* loaded from: classes6.dex */
    public class c extends Handler {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f1568a;
        final /* synthetic */ String b;
        final /* synthetic */ AccountNameTask.onReqAccountCallback c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Looper looper, Context context, String str, AccountNameTask.onReqAccountCallback onreqaccountcallback) {
            super(looper);
            this.f1568a = context;
            this.b = str;
            this.c = onreqaccountcallback;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            AccountAgentWrapper.this.handleLoginMessage(this.f1568a, message, this.b, this.c);
        }
    }

    /* loaded from: classes6.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f1569a;
        final /* synthetic */ String b;
        final /* synthetic */ Handler c;

        public d(Context context, String str, Handler handler) {
            this.f1569a = context;
            this.b = str;
            this.c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AccountAgentWrapper.this.isLogin(this.f1569a, this.b)) {
                AccountAgentWrapper.this.reqReSignin(this.f1569a, this.c, this.b);
            } else {
                AccountAgentWrapper.this.realReqToken(this.f1569a, this.c, this.b);
            }
        }
    }

    /* loaded from: classes6.dex */
    public class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Handler f1570a;
        final /* synthetic */ Context b;
        final /* synthetic */ String c;

        public e(Handler handler, Context context, String str) {
            this.f1570a = handler;
            this.b = context;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AccountAgentWrapper.this.mLocalReqHandlerRef = this.f1570a;
                AccountHelper.startReqTokenActivity(this.b, this.c, false, AccountAgentWrapper.this.isShowLoginPage());
            } catch (ActivityNotFoundException unused) {
                UCLogUtil.w("userCenterIpc", "AccountAgentWrapper reqToken isSingleUserVersion isNotLogged ActivityNotFoundException");
                AccountAgentWrapper.this.sendUserMessage(this.f1570a, new UserEntity(Constants.REQ_USERCENTER_NOT_EXIST, "usercenter is not exist!", "", ""));
            }
        }
    }

    /* loaded from: classes6.dex */
    public class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f1571a;
        final /* synthetic */ IAsyncTaskExecutor b;
        final /* synthetic */ AccountNameTask.onReqAccountCallback c;
        final /* synthetic */ Context d;

        /* loaded from: classes6.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ IpcAccountEntity f1572a;

            /* renamed from: com.heytap.usercenter.accountsdk.AccountAgentWrapper$f$a$a  reason: collision with other inner class name */
            /* loaded from: classes6.dex */
            public class C0073a implements Observer<Resource<BasicUserInfo>> {
                public C0073a() {
                }

                /* renamed from: a */
                public void onChanged(Resource<BasicUserInfo> resource) {
                    a aVar = a.this;
                    f fVar = f.this;
                    AccountAgentWrapper.this.handleUserInfo(fVar.d, resource, aVar.f1572a, fVar.c);
                }
            }

            public a(IpcAccountEntity ipcAccountEntity) {
                this.f1572a = ipcAccountEntity;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f1572a == null) {
                    UCLogUtil.i("userCenterIpc", "AccountAgentWrapper IPC account is null");
                    SignInAccount signInAccount = new SignInAccount();
                    signInAccount.isLogin = false;
                    signInAccount.resultCode = StatusCodeUtil.ERROR_CODE_IPC;
                    signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_IPC);
                    f.this.c.onReqFinish(signInAccount);
                    return;
                }
                com.accountbase.d.a().a(false, this.f1572a).observeForever(new C0073a());
            }
        }

        public f(String str, IAsyncTaskExecutor iAsyncTaskExecutor, AccountNameTask.onReqAccountCallback onreqaccountcallback, Context context) {
            this.f1571a = str;
            this.b = iAsyncTaskExecutor;
            this.c = onreqaccountcallback;
            this.d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.runOnMainThread(new a(com.heytap.usercenter.accountsdk.agent.a.a().ipcEntity(this.f1571a)));
        }
    }

    /* access modifiers changed from: private */
    public void handleLoginMessage(Context context, Message message, String str, AccountNameTask.onReqAccountCallback<SignInAccount> onreqaccountcallback) {
        if (onreqaccountcallback == null) {
            UCLogUtil.e("userCenterIpc", "AccountAgentWrapper please handleLoginMessage set callback");
            return;
        }
        UserEntity userEntity = (UserEntity) message.obj;
        if (userEntity == null || userEntity.getResult() != 30001001) {
            UCLogUtil.i("userCenterIpc", "AccountAgentWrapper handleLoginMessage failure");
            SignInAccount signInAccount = new SignInAccount();
            signInAccount.isLogin = false;
            signInAccount.resultCode = StatusCodeUtil.ERROR_CODE_ACCOUNT_LOGIN_FAIL;
            signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_ACCOUNT_LOGIN_FAIL);
            onreqaccountcallback.onReqFinish(signInAccount);
            return;
        }
        UCLogUtil.i("userCenterIpc", "AccountAgentWrapper handleLoginMessage success");
        IAsyncTaskExecutor asyncTaskExecutor = UCDispatcherManager.getInstance().getAsyncTaskExecutor();
        asyncTaskExecutor.runOnAsyncExecutor(new f(str, asyncTaskExecutor, onreqaccountcallback, context));
    }

    /* access modifiers changed from: private */
    public void handleUserInfo(@NonNull Context context, @NonNull Resource<BasicUserInfo> resource, @NonNull IpcAccountEntity ipcAccountEntity, @NonNull AccountNameTask.onReqAccountCallback<SignInAccount> onreqaccountcallback) {
        boolean z;
        if (Resource.isLoading(resource.status)) {
            onreqaccountcallback.onReqStart();
            onreqaccountcallback.onReqLoading();
        } else if (Resource.isSuccessed(resource.status) && resource.data != null) {
            SignInAccount signInAccount = new SignInAccount();
            Log.i(TAG, "handleUserInfo account userInfo = success");
            signInAccount.isLogin = true;
            signInAccount.resultCode = "1000";
            signInAccount.resultMsg = StatusCodeUtil.matchResultMsg("1000");
            signInAccount.userInfo = resource.data;
            signInAccount.token = ipcAccountEntity.authToken;
            signInAccount.deviceId = ipcAccountEntity.deviceId;
            onreqaccountcallback.onReqFinish(signInAccount);
        } else if (Resource.isError(resource.status)) {
            StringBuilder sb = new StringBuilder("AccountAgentWrapper handleUserInfo account isLogin = ");
            if (resource.data != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" result = ");
            sb.append(resource.code);
            sb.append(resource.message);
            Log.i("userCenterIpc", sb.toString());
            if (StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID.equals("" + resource.code)) {
                UCLogUtil.e(TAG, "token invalid, cache authToken");
                AccountPrefUtils.setString(context, "invalid_token_md5_key", MD5Util.md5Hex(ipcAccountEntity.authToken));
            }
            if (resource.data != null) {
                SignInAccount signInAccount2 = new SignInAccount();
                signInAccount2.isLogin = true;
                signInAccount2.resultCode = StatusCodeUtil.SUCCESS_CODE_READ_CACHE;
                signInAccount2.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.SUCCESS_CODE_READ_CACHE);
                signInAccount2.userInfo = resource.data;
                signInAccount2.token = ipcAccountEntity.authToken;
                signInAccount2.deviceId = ipcAccountEntity.deviceId;
                onreqaccountcallback.onReqFinish(signInAccount2);
                return;
            }
            SignInAccount signInAccount3 = new SignInAccount();
            signInAccount3.isLogin = false;
            signInAccount3.resultCode = StatusCodeUtil.ERROR_CODE_NO_NETWORT_CONNECT;
            signInAccount3.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_NO_NETWORT_CONNECT);
            onreqaccountcallback.onReqFinish(signInAccount3);
        }
    }

    private boolean isMultiAccountVersion(Context context) {
        if (isSingleUserVersion(context) || ApkInfoHelper.getVersionCode(context, UCCommonXor8Provider.getUCServicePackageName()) <= 0 || getVersionCode(context) < 230) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public boolean isShowLoginPage() {
        if (AccountAgentClient.get().getConfig() != null) {
            return AccountAgentClient.get().getConfig().mExtension.isShowAcPage();
        }
        return true;
    }

    private void jumpToUserCenter(Context context, String str) {
        try {
            context.startActivity(AccountHelper.getUserCenterIntent(context));
        } catch (ActivityNotFoundException e2) {
            UCLogUtil.e(TAG, e2.toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$reqReSignin$0(Context context, String str) {
        AccountHelper.startReqSignInActivity(context, str, isShowLoginPage());
    }

    @SuppressLint({"HandlerLeak"})
    private static Handler provideHandler(Handler handler, int i) {
        return new a(Looper.getMainLooper(), handler, i);
    }

    /* access modifiers changed from: private */
    public void realReqToken(Context context, Handler handler, String str) {
        boolean z;
        Handler provideHandler = provideHandler(handler, 40001000);
        if (isSingleUserVersion(context)) {
            IpcAccountEntity ipcEntity = com.heytap.usercenter.accountsdk.agent.a.a().ipcEntity(str);
            StringBuilder sb = new StringBuilder("AccountAgentWrapper reqToken isSingleUserVersion true, ");
            if (ipcEntity != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            UCLogUtil.i("userCenterIpc", sb.toString());
            if (ipcEntity != null) {
                Message obtain = Message.obtain();
                obtain.obj = new UserEntity(30001001, "success", ipcEntity.accountName, ipcEntity.authToken);
                provideHandler.sendMessage(obtain);
                return;
            }
            provideHandler.post(new e(provideHandler, context, str));
            return;
        }
        UCLogUtil.i("userCenterIpc", "AccountAgentWrapper reqToken isNotSingleUserVersion");
        this.mLocalReqHandlerRef = null;
        AccountService.initAgent();
        AccountService.reqToken(context, provideHandler, str);
    }

    /* access modifiers changed from: private */
    public void sendUserMessage(Handler handler, UserEntity userEntity) {
        if (handler == null) {
            UCLogUtil.i("userCenterIpc", "AccountAgentWrapper sendUserMessage handler = null ");
            return;
        }
        UCLogUtil.i("userCenterIpc", "AccountAgentWrapper sendUserMessage success ");
        Message obtain = Message.obtain();
        obtain.obj = userEntity;
        handler.sendMessage(obtain);
        this.mLocalReqHandlerRef = null;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public AccountEntity getAccountEntity(Context context, String str) {
        IpcAccountEntity ipcEntity = com.heytap.usercenter.accountsdk.agent.a.a().ipcEntity(str);
        if (ipcEntity == null) {
            return null;
        }
        AccountEntity accountEntity = new AccountEntity();
        accountEntity.authToken = ipcEntity.authToken;
        accountEntity.accountName = ipcEntity.accountName;
        accountEntity.ssoid = ipcEntity.ssoid;
        accountEntity.deviceId = ipcEntity.deviceId;
        accountEntity.avatar = ipcEntity.avatar;
        return accountEntity;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public String getAccountName(Context context, String str) {
        return null;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public AccountResult getAccountResult(Context context, String str) {
        if (getVersionCode(context) >= 331) {
            IpcAccountEntity ipcEntity = com.heytap.usercenter.accountsdk.agent.a.a().ipcEntity(str);
            AccountResult accountResult = new AccountResult();
            if (ipcEntity != null) {
                accountResult.setCanJump2Bind(true);
                accountResult.setNeedBind(ipcEntity.isNeed2Bind);
                accountResult.setNameModified(ipcEntity.isNameModified);
                accountResult.setAccountName(ipcEntity.showUserName);
                accountResult.setOldUserName(ipcEntity.accountName);
                accountResult.setAvatar(ipcEntity.avatar);
                accountResult.setResultCode(30001001);
                accountResult.setResultMsg("success");
            } else {
                accountResult.setCanJump2Bind(false);
                accountResult.setOldUserName(null);
                accountResult.setResultCode(30003042);
                accountResult.setResultMsg("usercenter has none account");
            }
            return accountResult;
        }
        boolean isLogin = com.heytap.usercenter.accountsdk.agent.a.a().isLogin(str);
        AccountResult accountResult2 = new AccountResult();
        accountResult2.setCanJump2Bind(false);
        if (!isLogin) {
            accountResult2.setOldUserName(null);
            accountResult2.setResultCode(30003042);
            accountResult2.setResultMsg("usercenter has none account");
        } else {
            accountResult2.setOldUserName(getUserName(context, str));
            accountResult2.setResultCode(Constants.REQ_NO_SUPPORT_ACCOUNTNAME);
            accountResult2.setResultMsg("usercenter low version");
        }
        return accountResult2;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    @SuppressLint({"StaticFieldLeak"})
    public void getSignInAccount(Context context, String str, AccountNameTask.onReqAccountCallback<SignInAccount> onreqaccountcallback) {
        boolean z;
        if (onreqaccountcallback == null) {
            UCLogUtil.e("userCenterIpc", "AccountAgentWrapper please getSignInAccount set callback");
            return;
        }
        IAsyncTaskExecutor asyncTaskExecutor = UCDispatcherManager.getInstance().getAsyncTaskExecutor();
        if (AccountAgentClient.get().getConfig() != null) {
            z = AccountAgentClient.get().getConfig().mExtension.isForeground();
        } else {
            Log.w("userCenterIpc", "do not AccountAgentClient.get().init, use default");
            z = false;
        }
        StringBuilder a2 = ddo.a("AccountAgentWrapper getSignInAccount is foreground ", z, ",pkgName=");
        a2.append(context.getPackageName());
        a2.append(", getSignInAccount env:");
        a2.append(AccountSDKConfig.sEnv);
        UCLogUtil.e("userCenterIpc", a2.toString());
        asyncTaskExecutor.runOnAsyncExecutor(new b(str, asyncTaskExecutor, onreqaccountcallback, context, z));
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public String getToken(Context context, String str) {
        IpcAccountEntity ipcEntity = com.heytap.usercenter.accountsdk.agent.a.a().ipcEntity(str);
        if (ipcEntity != null) {
            return ipcEntity.authToken;
        }
        return null;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public String getUserName(Context context, String str) {
        IpcAccountEntity ipcEntity = com.heytap.usercenter.accountsdk.agent.a.a().ipcEntity(str);
        if (ipcEntity != null) {
            return ipcEntity.accountName;
        }
        return null;
    }

    public int getVersionCode(Context context) {
        if (this.mVersionCode < 0) {
            this.mVersionCode = AccountHelper.getUserCenterVersionCode(context);
        }
        return this.mVersionCode;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public boolean hasUserCenterApp(Context context) {
        if (getVersionCode(context) > 0) {
            return true;
        }
        return false;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public boolean isLogin(Context context, String str) {
        return com.heytap.usercenter.accountsdk.agent.a.a().isLogin(str);
    }

    public boolean isSingleUserVersion(Context context) {
        if (this.mVersionCode < 0) {
            this.mVersionCode = AccountHelper.getUserCenterVersionCode(context);
        }
        if (this.mVersionCode >= 300) {
            return true;
        }
        return false;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public boolean isSupportAccountCountry(Context context) {
        if (TextUtils.isEmpty(reqAccountCountry(context))) {
            return false;
        }
        return true;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public boolean isVersionUpV320(Context context) {
        if (this.mVersionCode < 0) {
            this.mVersionCode = AccountHelper.getUserCenterVersionCode(context);
        }
        if (this.mVersionCode >= 320) {
            return true;
        }
        return false;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public String reqAccountCountry(Context context) {
        IpcAccountEntity ipcEntity = com.heytap.usercenter.accountsdk.agent.a.a().ipcEntity("");
        if (ipcEntity != null) {
            return ipcEntity.country;
        }
        return null;
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public void reqLogout(Context context, String str) {
        if (isSingleUserVersion(context)) {
            jumpToUserCenter(context, str);
        } else {
            AccountService.jumpToFuc(context, str);
        }
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public void reqReSignin(Context context, Handler handler, String str) {
        Handler provideHandler = provideHandler(handler, Constants.MSG_WHAT_UC_OPERATE_REFRESH);
        if (isSingleUserVersion(context)) {
            UCLogUtil.i("userCenterIpc", "AccountAgentWrapper reqReSignin isSingleUserVersion");
            try {
                this.mLocalReqHandlerRef = provideHandler;
                provideHandler.post(new ls(0, this, context, str));
            } catch (ActivityNotFoundException unused) {
                UCLogUtil.w("userCenterIpc", "AccountAgentWrapper reqReSignin isSingleUserVersion ActivityNotFoundException");
                sendUserMessage(provideHandler, new UserEntity(Constants.REQ_USERCENTER_NOT_EXIST, "usercenter is not exist!", "", ""));
            }
        } else {
            UCLogUtil.i("userCenterIpc", "AccountAgentWrapper reqReSignin isNotSingleUserVersion");
            AccountService.reqReSignin(context, provideHandler, str);
        }
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    @SuppressLint({"HandlerLeak"})
    public void reqSignInAccount(Context context, String str, AccountNameTask.onReqAccountCallback<SignInAccount> onreqaccountcallback) {
        if (onreqaccountcallback != null) {
            UCLogUtil.i(TAG, "reqSignInAccount start pkgName = " + context.getPackageName());
            onreqaccountcallback.onReqStart();
            onreqaccountcallback.onReqLoading();
            UCDispatcherManager.getInstance().getAsyncTaskExecutor().runOnAsyncExecutor(new d(context, str, new c(Looper.getMainLooper(), context, str, onreqaccountcallback)));
            return;
        }
        throw new RuntimeException("please reqSignInAccount set callback");
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public void reqToken(Context context, Handler handler, String str) {
        if (handler != null) {
            realReqToken(context, handler, str);
            return;
        }
        throw new RuntimeException("reqToken method please set handler");
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public void sendSingleReqMessage(UserEntity userEntity) {
        UCLogUtil.i("userCenterIpc", "AccountAgentWrapper sendSingleReqMessage");
        Handler handler = this.mLocalReqHandlerRef;
        if (handler != null) {
            sendUserMessage(handler, userEntity);
        }
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public void startAccountSettingActivity(Context context, String str) {
        if (isSingleUserVersion(context)) {
            jumpToUserCenter(context, str);
        } else {
            AccountService.jumpToFuc(context, "");
        }
    }

    @Override // com.heytap.usercenter.accountsdk.AccountAgentInterface
    public void init(Context context, IStatistics iStatistics, IEnvConstant iEnvConstant) {
    }
}
