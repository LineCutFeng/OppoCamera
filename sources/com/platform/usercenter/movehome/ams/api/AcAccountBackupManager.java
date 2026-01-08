package com.platform.usercenter.movehome.ams.api;

import android.content.Context;
import android.text.TextUtils;
import com.accountservice.f0;
import com.accountservice.l0;
import com.accountservice.z;
import com.oplus.aiunit.vision.qok;
import com.platform.usercenter.account.ams.AcAccountConfig;
import com.platform.usercenter.account.ams.AcAccountManager;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.apis.beans.FileConstants;
import com.platform.usercenter.account.ams.bean.AcEncryptGuidResponse;
import com.platform.usercenter.account.ams.bean.AcSaveTicketRequestBean;
import com.platform.usercenter.account.ams.bean.AcSaveTicketResponse;
import com.platform.usercenter.account.ams.bean.AcTicketLoginResponse;
import com.platform.usercenter.account.ams.ipc.AuthResponse;
import com.platform.usercenter.account.ams.ipc.IpcRequest;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcEnvUtil;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcRequestHelper;
import com.platform.usercenter.common.util.AcThreadPoolUtils;
import com.platform.usercenter.movehome.ams.api.bean.AcGetTicketBean;
import com.platform.usercenter.tools.json.JsonUtil;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes4.dex */
public class AcAccountBackupManager {
    private static final String TAG;
    private static Context mContext;

    /* loaded from: classes4.dex */
    public class a implements AcCallback<AcApiResponse<AcEncryptGuidResponse>> {

        /* renamed from: a */
        public final /* synthetic */ AcCallback f16314a;

        public a(AcCallback acCallback) {
            this.f16314a = acCallback;
        }

        @Override // com.platform.usercenter.account.ams.apis.AcCallback
        public void call(AcApiResponse<AcEncryptGuidResponse> acApiResponse) {
            AcApiResponse<AcEncryptGuidResponse> acApiResponse2 = acApiResponse;
            AcLogUtil.i(AcAccountBackupManager.TAG, "requestEncryptGuid: " + acApiResponse2.getMsg());
            if (!acApiResponse2.isSuccess() || acApiResponse2.getData() == null) {
                this.f16314a.call(new AcApiResponse(acApiResponse2.getCode(), acApiResponse2.getMsg(), null));
            } else {
                this.f16314a.call(new AcApiResponse(acApiResponse2.getCode(), acApiResponse2.getMsg(), acApiResponse2.getData().encryptGuid));
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ AcCallback f16315a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ String g;

        public b(AcCallback acCallback, Context context, String str, String str2, String str3, boolean z, String str4) {
            this.f16315a = acCallback;
            this.b = context;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = z;
            this.g = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            if (this.f16315a == null) {
                AcLogUtil.i(AcAccountBackupManager.TAG, "callback can't be null");
            } else if (this.b == null) {
                AcLogUtil.i(AcAccountBackupManager.TAG, "context can't be null");
                AcCallback acCallback = this.f16315a;
                ResponseEnum responseEnum = ResponseEnum.BACKUP_CONTEXT_IS_NULL;
                acCallback.call(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null));
            } else if (TextUtils.isEmpty(this.c)) {
                AcLogUtil.i(AcAccountBackupManager.TAG, "guid can't be null");
                AcCallback acCallback2 = this.f16315a;
                ResponseEnum responseEnum2 = ResponseEnum.BACKUP_GUID_IS_NULL;
                acCallback2.call(new AcApiResponse(responseEnum2.getCode(), responseEnum2.getRemark(), null));
            } else if (TextUtils.isEmpty(this.d)) {
                AcLogUtil.i(AcAccountBackupManager.TAG, "token can't be null");
                AcCallback acCallback3 = this.f16315a;
                ResponseEnum responseEnum3 = ResponseEnum.BACKUP_TOKEN_IS_NULL;
                acCallback3.call(new AcApiResponse(responseEnum3.getCode(), responseEnum3.getRemark(), null));
            } else if (TextUtils.isEmpty(this.e)) {
                AcLogUtil.i(AcAccountBackupManager.TAG, "appid can't be null");
                AcCallback acCallback4 = this.f16315a;
                ResponseEnum responseEnum4 = ResponseEnum.BACKUP_APPID_IS_NULL;
                acCallback4.call(new AcApiResponse(responseEnum4.getCode(), responseEnum4.getRemark(), null));
            } else if (!this.f) {
                AcLogUtil.i(AcAccountBackupManager.TAG, "Password verify failed");
                AcCallback acCallback5 = this.f16315a;
                ResponseEnum responseEnum5 = ResponseEnum.BACKUP_PASSWORD_VERIFY_FAIL;
                acCallback5.call(new AcApiResponse(responseEnum5.getCode(), responseEnum5.getRemark(), null));
            } else {
                AcLogUtil.i(AcAccountBackupManager.TAG, "isPasswordVerified : " + this.f + " appid: " + this.e);
                Context context = AcAccountBackupManager.mContext;
                String str2 = this.e;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(str2, "appId");
                AuthResponse authResponse = (AuthResponse) AcRequestHelper.a(context, FileConstants.AUTH_SP_NAME, str2, AuthResponse.class, false, 16);
                String str3 = "";
                if (authResponse == null || authResponse.getPkgSign() == null) {
                    str = str3;
                } else {
                    str = authResponse.getPkgSign();
                }
                AcAccountConfig config = AcAccountManager.getConfig(this.e);
                if (config != null) {
                    str3 = config.getAppKey();
                }
                AcAccountBackupManager.requestServiceTicket(this.b, authResponse.getHost(), new AcGetTicketBean.Request(this.d, this.c, AcEnvUtil.INSTANCE.getEnvInfo(this.b, this.e, str3, str, this.g), str3, f0.a(this.b).a()), this.f16315a);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements AcCallback<AcApiResponse<AcSaveTicketResponse>> {

        /* renamed from: a */
        public final /* synthetic */ AcCallback f16316a;

        public c(AcCallback acCallback) {
            this.f16316a = acCallback;
        }

        @Override // com.platform.usercenter.account.ams.apis.AcCallback
        public void call(AcApiResponse<AcSaveTicketResponse> acApiResponse) {
            AcApiResponse<AcSaveTicketResponse> acApiResponse2 = acApiResponse;
            AcLogUtil.i(AcAccountBackupManager.TAG, "loginByTicket : code= " + acApiResponse2.getCode() + " msg= " + acApiResponse2.getMsg());
            this.f16316a.call(new AcApiResponse(acApiResponse2.getCode(), acApiResponse2.getMsg(), null));
        }
    }

    /* loaded from: classes4.dex */
    public class d implements AcCallback<AcApiResponse<AcTicketLoginResponse>> {

        /* renamed from: a */
        public final /* synthetic */ AcCallback f16317a;

        public d(AcCallback acCallback) {
            this.f16317a = acCallback;
        }

        @Override // com.platform.usercenter.account.ams.apis.AcCallback
        public void call(AcApiResponse<AcTicketLoginResponse> acApiResponse) {
            AcApiResponse<AcTicketLoginResponse> acApiResponse2 = acApiResponse;
            AcLogUtil.i(AcAccountBackupManager.TAG, "loginByTicket : code= " + acApiResponse2.getCode() + " msg= " + acApiResponse2.getMsg());
            this.f16317a.call(new AcApiResponse(acApiResponse2.getCode(), acApiResponse2.getMsg(), null));
        }
    }

    public static void init(Context context) {
        AcAppHelper.init(context);
        mContext = context.getApplicationContext();
    }

    public static /* synthetic */ void lambda$requestServiceTicket$0(AcCallback acCallback, AcApiResponse acApiResponse) {
        if (!acApiResponse.isSuccess() || acApiResponse.getData() == null) {
            acCallback.call(new AcApiResponse(acApiResponse.getCode(), acApiResponse.getMsg(), null));
            return;
        }
        ResponseEnum responseEnum = ResponseEnum.SUCCESS;
        acCallback.call(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), (AcGetTicketBean.Response) acApiResponse.getData()));
    }

    public static void loginByTicket(AcCallback<AcApiResponse<Object>> acCallback) {
        if (acCallback == null) {
            AcLogUtil.i(TAG, "ticket and callback can't be null");
            return;
        }
        IpcRequest ipcRequest = new IpcRequest();
        ipcRequest.setRequestType(-1005);
        Context context = mContext;
        AcRequestHelper.a(false, context, ipcRequest, AcEnvUtil.getBasicInfo(context), AcTicketLoginResponse.class, "", false, new d(acCallback));
    }

    public static void requestEncryptGuid(AcCallback<AcApiResponse<String>> acCallback) {
        if (acCallback == null) {
            AcLogUtil.i(TAG, "callback can't be null");
            return;
        }
        IpcRequest ipcRequest = new IpcRequest();
        ipcRequest.setRequestType(-1006);
        AcRequestHelper.a(false, mContext, ipcRequest, AcEnvUtil.getBasicInfo(mContext), AcEncryptGuidResponse.class, "", false, new a(acCallback));
    }

    public static void requestServiceTicket(Context context, String str, AcGetTicketBean.Request request, AcCallback<AcApiResponse<AcGetTicketBean.Response>> acCallback) {
        z.a(context).handleRetrofitCall(((l0) z.a(context).getRetrofitApi(str, l0.class)).a(request), null, new qok(acCallback, 8));
    }

    public static void requestTicket(Context context, String str, String str2, boolean z, String str3, String str4, AcCallback<AcApiResponse<AcGetTicketBean.Response>> acCallback) {
        AcThreadPoolUtils.runOnWorkerThread(new b(acCallback, context, str, str3, str4, z, str2));
    }

    public static void saveTicket(String str, boolean z, AcCallback<AcApiResponse<Object>> acCallback) {
        if (acCallback == null) {
            AcLogUtil.i(TAG, "callback can't be null");
        } else if (TextUtils.isEmpty(str)) {
            AcLogUtil.i(TAG, "ticket can't be empty");
            ResponseEnum responseEnum = ResponseEnum.BACKUP_TICKET_IS_NULL;
            acCallback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null));
        } else {
            AcLogUtil.i(TAG, "needCta: " + z);
            String json = JsonUtil.toJson(new AcSaveTicketRequestBean(str, z));
            IpcRequest ipcRequest = new IpcRequest();
            ipcRequest.setRequestType(-1004);
            ipcRequest.setParamsJson(json);
            Context context = mContext;
            AcRequestHelper.a(false, context, ipcRequest, AcEnvUtil.getBasicInfo(context), AcSaveTicketResponse.class, "", false, new c(acCallback));
        }
    }
}
