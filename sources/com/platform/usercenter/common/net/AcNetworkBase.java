package com.platform.usercenter.common.net;

import android.content.Context;
import com.google.gson.JsonSyntaxException;
import com.oplus.aiunit.vision.ax2;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.nyi;
import com.oplus.aiunit.vision.oid;
import com.oplus.aiunit.vision.u4j;
import com.oplus.aiunit.vision.xv2;
import com.platform.account.net.NetRequestManager;
import com.platform.account.net.app.AppConfig;
import com.platform.account.net.app.AppEnv;
import com.platform.account.net.log.CloudLogLevel;
import com.platform.account.net.netrequest.uc.CoreResponse;
import com.platform.usercenter.ac.env.AccountUrlProvider;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.trace.AcChainManager;
import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import com.platform.usercenter.account.ams.trace.AcTraceHelper;
import com.platform.usercenter.common.util.AcLogUtil;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Objects;
import retrofit2.HttpException;

/* loaded from: classes4.dex */
public abstract class AcNetworkBase {
    private static final String TAG = "AcNetworkBase";
    protected Context mContext;
    private u4j mRetrofit;
    private AccountUrlProvider mUrlProvider;

    /* loaded from: classes4.dex */
    public interface RequestCallBack<T> {
        void call(AcApiResponse<T> acApiResponse);
    }

    public AcNetworkBase(Context context) {
        init(context);
    }

    /* access modifiers changed from: private */
    public <T> AcApiResponse<T> handleRetrofitError(Throwable th, xv2<CoreResponse<T>> xv2, String str) {
        int i;
        long currentTimeMillis = System.currentTimeMillis();
        if (th instanceof JsonSyntaxException) {
            if (th.getCause() instanceof NumberFormatException) {
                i = -1000;
            } else {
                i = -1004;
            }
        } else if (th instanceof HttpException) {
            i = ((HttpException) th).code();
        } else if (th instanceof SocketTimeoutException) {
            i = -1002;
        } else if (th instanceof ConnectException) {
            i = -1003;
        } else if (th instanceof UnknownHostException) {
            i = -1005;
        } else {
            i = -1001;
        }
        String message = th.getMessage();
        AcLogUtil.e(TAG, "RetrofitCall onFailure code=" + i + " msg=" + message);
        AcChainManager.addChainNode(str, this.mContext, AcTraceHelper.mapOfNetResponse(xv2.request().url().host(), i, message), currentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_NETWORK_RESPONSE, null, null, null, null);
        return new AcApiResponse<>(i, message, null);
    }

    /* access modifiers changed from: private */
    public <T> AcApiResponse<T> handleRetrofitResponse(nyi<CoreResponse<T>> nyi, xv2<CoreResponse<T>> xv2, String str) {
        int code;
        String remark;
        CoreResponse.ErrorResp errorResp;
        Object obj;
        String str2;
        CoreResponse<T> coreResponse = nyi.b;
        long currentTimeMillis = System.currentTimeMillis();
        if (coreResponse == null || !coreResponse.isSuccess() || coreResponse.data == null) {
            if (!nyi.b()) {
                code = nyi.a();
                remark = nyi.c();
            } else if (coreResponse != null && (errorResp = coreResponse.error) != null) {
                code = errorResp.code;
                remark = errorResp.message;
            } else if (coreResponse == null || coreResponse.data != null) {
                ResponseEnum responseEnum = ResponseEnum.NETWORK_UNKNOWN_ERROR;
                code = responseEnum.getCode();
                remark = responseEnum.getRemark();
            } else {
                ResponseEnum responseEnum2 = ResponseEnum.NETWORK_DATA_NULL;
                code = responseEnum2.getCode();
                remark = responseEnum2.getRemark();
            }
            StringBuilder a2 = be8.a("RetrofitCall onResponse failed: code = ", code, ", bizCode: ");
            if (coreResponse == null) {
                obj = "null";
            } else {
                obj = Integer.valueOf(coreResponse.code);
            }
            a2.append(obj);
            a2.append(", msg=");
            a2.append(remark);
            AcLogUtil.i(TAG, a2.toString());
            AcChainManager.addChainNode(str, this.mContext, AcTraceHelper.mapOfNetResponse(xv2.request().url().host(), code, remark), currentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_NETWORK_RESPONSE, null, null, null, null);
            return new AcApiResponse<>(code, remark, null);
        }
        AcLogUtil.i(TAG, "RetrofitCall onResponse Success, code: " + nyi.a() + ", bizCode: " + coreResponse.code);
        String host = xv2.request().url().host();
        if (coreResponse.data != null) {
            str2 = "not empty";
        } else {
            str2 = "empty";
        }
        AcChainManager.addChainNode(str, this.mContext, AcTraceHelper.mapOfNetResponse(host, coreResponse.code, coreResponse.message), currentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_NETWORK_RESPONSE, null, null, str2, null);
        ResponseEnum responseEnum3 = ResponseEnum.SUCCESS;
        return new AcApiResponse<>(responseEnum3.getCode(), responseEnum3.getRemark(), coreResponse.data);
    }

    public synchronized u4j getRetrofit(String str) {
        if (str == null) {
            u4j u4j = this.mRetrofit;
            if (u4j != null) {
                str = u4j.c.host();
            } else {
                str = getUrlByEnvironment();
            }
        }
        u4j u4j2 = this.mRetrofit;
        if (u4j2 == null || !Objects.equals(u4j2.c.host(), str)) {
            oid.a aVar = new oid.a(str);
            AccountUrlProvider.isDebug();
            oid.a networkBuilder = setNetworkBuilder(str, aVar);
            networkBuilder.getClass();
            this.mRetrofit = new oid(networkBuilder).a();
            AcLogUtil.i(TAG, "getNetworkModule baseUrl: " + str);
            return this.mRetrofit;
        }
        return this.mRetrofit;
    }

    public <T> T getRetrofitApi(String str, Class<T> cls) {
        return (T) getRetrofit(str).b(cls);
    }

    public String getUrlByEnvironment() {
        return this.mUrlProvider.getServerUrl();
    }

    public String getUrlByH5() {
        return this.mUrlProvider.getH5StaticUrl();
    }

    public <T> void handleRetrofitCall(xv2<CoreResponse<T>> xv2, final String str, final RequestCallBack<T> requestCallBack) {
        xv2.W7(new ax2<CoreResponse<T>>() { // from class: com.platform.usercenter.common.net.AcNetworkBase.1
            @Override // com.oplus.aiunit.vision.ax2
            public void onFailure(xv2<CoreResponse<T>> xv22, Throwable th) {
                requestCallBack.call(AcNetworkBase.this.handleRetrofitError(th, xv22, str));
            }

            @Override // com.oplus.aiunit.vision.ax2
            public void onResponse(xv2<CoreResponse<T>> xv22, nyi<CoreResponse<T>> nyi) {
                requestCallBack.call(AcNetworkBase.this.handleRetrofitResponse(nyi, xv22, str));
            }
        });
    }

    public void init(Context context) {
        AcLogUtil.i(TAG, "init start");
        long currentTimeMillis = System.currentTimeMillis();
        this.mRetrofit = null;
        AppEnv appEnv = AppEnv.RELEASE;
        CloudLogLevel cloudLogLevel = CloudLogLevel.LEVEL_NONE;
        if (AccountUrlProvider.isDebug()) {
            appEnv = AppEnv.TEST;
            cloudLogLevel = CloudLogLevel.LEVEL_VERBOSE;
        }
        this.mContext = context.getApplicationContext();
        NetRequestManager.getInstance().init(this.mContext, setNetConfig(new AppConfig.Builder().setAppEnv(appEnv).setLogLevel(cloudLogLevel)).build());
        this.mUrlProvider = new AccountUrlProvider.Builder().opUrl(isOverseaOnePlus()).create();
        AcLogUtil.i(TAG, "init NetRequestManager finish, cost time = " + (System.currentTimeMillis() - currentTimeMillis));
    }

    public abstract boolean isOpen();

    public abstract boolean isOverseaOnePlus();

    public void reset() {
        this.mRetrofit = null;
    }

    public <T> AcApiResponse<T> retrofitCallSync(xv2<CoreResponse<T>> xv2, String str) {
        try {
            return handleRetrofitResponse(xv2.execute(), xv2, str);
        } catch (Throwable th) {
            return this.handleRetrofitError(th, xv2, str);
        }
    }

    public void setDefaultEnv(boolean z) {
        AcLogUtil.i(TAG, "setDefaultEnv op " + z);
        init(this.mContext);
        this.mUrlProvider = new AccountUrlProvider.Builder().opUrl(z).create();
    }

    public <T> T getRetrofitApi(Class<T> cls) {
        return (T) getRetrofit(getUrlByEnvironment()).b(cls);
    }

    public AppConfig.Builder setNetConfig(AppConfig.Builder builder) {
        return builder;
    }

    public oid.a setNetworkBuilder(String str, oid.a aVar) {
        return aVar;
    }
}
