package com.platform.usercenter.account.ams.trace;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.vision.mdo;
import com.oplus.aiunit.vision.s13;
import com.oplus.dmp.sdk.BusinessConstants;
import com.platform.usercenter.account.ams.AcAccountManager;
import com.platform.usercenter.account.ams.ITraceUploader;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.apis.beans.AcRefreshTokenResponse;
import com.platform.usercenter.account.ams.ipc.AuthResponse;
import com.platform.usercenter.account.oauth.beans.AcOAuthResult;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcDateUtils;
import com.platform.usercenter.common.util.AcEnvUtil;
import com.platform.usercenter.common.util.AcLogUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcTraceHelper.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JF\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004J\b\u0010\u0017\u001a\u00020\u0004H\u0007J\u001c\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u001c\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001dJ\"\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u001f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004J4\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u001f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004J,\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00192\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010\u0004J,\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u001f2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004J*\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u001f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004J.\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u001f2\u0006\u0010'\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0007J\u001c\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u001f2\u0006\u0010*\u001a\u00020+H\u0007J8\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u001f2\u0006\u0010*\u001a\u00020+2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030-H\u0007J\"\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020/0-H\u0007J\u001e\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00192\b\u0010\u001a\u001a\u0004\u0018\u000101J$\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00192\u0006\u00103\u001a\u0002042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004J`\u00105\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/platform/usercenter/account/ams/trace/AcTraceHelper;", "", "()V", "AUTH_EVENT_ID", "", "AUTH_LOG_TAG", "TAG", "TECH_LOG_TAG", "TRACE_SYSTEM_ID", "TRACE_SYSTEM_KEY", "TRACE_SYSTEM_SECRET", "binderDepthTrace", "", "bizAppId", "bizAppKey", "pkgName", "pkgVersion", "timeStamp", "", "code", "", "message", "traceId", "createTraceId", "mapOfAccountToken", "", "response", "Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;", "mapOfAuthResponse", "Lcom/platform/usercenter/account/ams/ipc/AuthResponse;", "mapOfBizRequest", "", "mapOfBizResponse", "mapOfIpcRequest", BusinessConstants.REQUEST_TYPE, "basicInfo", "paramsJson", "mapOfIpcResponse", "mapOfNetRequest", "host", "mapOfNetResponse", "mapOfOAuthRequest", "context", "Landroid/content/Context;", "mapOfOAuthResponse", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "mapOfOAuthResult", "Lcom/platform/usercenter/account/oauth/beans/AcOAuthResult;", "mapOfRefreshResponse", "Lcom/platform/usercenter/account/ams/apis/beans/AcRefreshTokenResponse;", "mapOfRequireBinder", "isSuccess", "", "networkErrorTrace", "methodId", "params", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcTraceHelper {
    private static final String AUTH_EVENT_ID = "100000";
    private static final String AUTH_LOG_TAG = "100";
    public static final AcTraceHelper INSTANCE = new AcTraceHelper();
    private static final String TAG = "TraceHelper";
    private static final String TECH_LOG_TAG = "106";
    public static final String TRACE_SYSTEM_ID = "3012";
    public static final String TRACE_SYSTEM_KEY = "2130";
    public static final String TRACE_SYSTEM_SECRET = "bA4TOkY627fBCfrmlPpDqeynToZdEo4B";

    private AcTraceHelper() {
    }

    @JvmStatic
    public static final String createTraceId() {
        String uuid = AcAppHelper.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid()");
        return uuid;
    }

    @JvmStatic
    public static final Map<String, Object> mapOfNetResponse(String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(str, "host");
        Map<String, Object> mutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("host", str), TuplesKt.to("code", String.valueOf(i)));
        if (str2 != null) {
            mutableMapOf.put("message", str2);
        }
        return mutableMapOf;
    }

    @JvmStatic
    public static final Map<String, Object> mapOfOAuthRequest(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return MapsKt.mutableMapOf(TuplesKt.to("threadId", Long.valueOf(Thread.currentThread().getId())), TuplesKt.to("pkgName", AcEnvUtil.getPkgName(context)), TuplesKt.to(RequestParamConstant.PARAM_KEY_APP_VERSION, AcEnvUtil.getPkgVersion(context)), TuplesKt.to("sdkVersion", AcAppHelper.getSdkVersionName()));
    }

    @JvmStatic
    public static final Map<String, Object> mapOfOAuthResponse(Context context, String str, String str2, AcApiResponse<?> acApiResponse) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "bizAppId");
        Intrinsics.checkNotNullParameter(str2, "bizAppKey");
        Intrinsics.checkNotNullParameter(acApiResponse, "response");
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("bizAppId", str);
        pairArr[1] = TuplesKt.to("bizAppKey", str2);
        pairArr[2] = TuplesKt.to("threadId", Long.valueOf(Thread.currentThread().getId()));
        pairArr[3] = TuplesKt.to("pkgName", AcEnvUtil.getPkgName(context));
        pairArr[4] = TuplesKt.to("code", Integer.valueOf(acApiResponse.getCode()));
        String msg = acApiResponse.getMsg();
        if (msg == null) {
            msg = "";
        }
        pairArr[5] = TuplesKt.to(NotificationCompat.CATEGORY_MESSAGE, msg);
        return MapsKt.mutableMapOf(pairArr);
    }

    @JvmStatic
    public static final Map<String, Object> mapOfOAuthResult(AcApiResponse<AcOAuthResult> acApiResponse) {
        Intrinsics.checkNotNullParameter(acApiResponse, "response");
        if (acApiResponse.getData() != null) {
            return MapsKt.mapOf(TuplesKt.to("ac", acApiResponse.getData().getAuthCode()));
        }
        return MapsKt.emptyMap();
    }

    @JvmStatic
    public static final void networkErrorTrace(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i, String str8, String str9) {
        Intrinsics.checkNotNullParameter(str, "bizAppId");
        Intrinsics.checkNotNullParameter(str2, "bizAppKey");
        Intrinsics.checkNotNullParameter(str3, "methodId");
        Intrinsics.checkNotNullParameter(str4, "params");
        Intrinsics.checkNotNullParameter(str5, "host");
        Intrinsics.checkNotNullParameter(str6, "pkgName");
        Intrinsics.checkNotNullParameter(str7, "pkgVersion");
        Intrinsics.checkNotNullParameter(str8, "message");
        Intrinsics.checkNotNullParameter(str9, "traceId");
        try {
            ITraceUploader traceUploader = AcAccountManager.getTraceUploader();
            if (traceUploader == null) {
                AcLogUtil.e(TAG, "networkErrorTrace fail! uploader is null, code: " + i + ", message: " + str8 + ", traceId: " + str9);
                return;
            }
            traceUploader.upload("3012", "106", "AccountSdk_network", MapsKt.mutableMapOf(TuplesKt.to("bizAppId", str), TuplesKt.to("bizAppKey", str2), TuplesKt.to("method_id", str3), TuplesKt.to("params", str4), TuplesKt.to("host", str5), TuplesKt.to("pkgName", str6), TuplesKt.to("pkgVersion", str7), TuplesKt.to("sdkVersion", AcAppHelper.getSdkVersionName()), TuplesKt.to("timeStamp", AcDateUtils.INSTANCE.toDateString(j)), TuplesKt.to("code", String.valueOf(i)), TuplesKt.to("message", str8), TuplesKt.to(ITraceUploader.SDK_TRACE_ID, str9)));
            AcLogUtil.i(TAG, "networkErrorTrace upload, code: " + i + ", message: " + str8 + ", traceId: " + str9);
        } catch (Exception unused) {
            AcLogUtil.e(TAG, "networkErrorTrace upload failed, traceId: " + str9);
        }
    }

    public final void binderDepthTrace(String str, String str2, String str3, String str4, long j, int i, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "bizAppId");
        Intrinsics.checkNotNullParameter(str2, "bizAppKey");
        Intrinsics.checkNotNullParameter(str3, "pkgName");
        Intrinsics.checkNotNullParameter(str4, "pkgVersion");
        Intrinsics.checkNotNullParameter(str5, "message");
        Intrinsics.checkNotNullParameter(str6, "traceId");
        ITraceUploader traceUploader = AcAccountManager.getTraceUploader();
        if (traceUploader == null) {
            StringBuilder b = s13.b("binderDepthTrace fail! uploader is null, code: ", i, ", message: ", str5, ", traceId: ");
            b.append(str6);
            AcLogUtil.e(TAG, b.toString());
            return;
        }
        traceUploader.upload("3012", AUTH_LOG_TAG, AUTH_EVENT_ID, MapsKt.mutableMapOf(TuplesKt.to("bizAppId", str), TuplesKt.to("bizAppKey", str2), TuplesKt.to("method_id", "binder_depth"), TuplesKt.to("pkgName", str3), TuplesKt.to("pkgVersion", str4), TuplesKt.to("sdkVersion", AcAppHelper.getSdkVersionName()), TuplesKt.to("timeStamp", AcDateUtils.INSTANCE.toDateString(j)), TuplesKt.to("code", String.valueOf(i)), TuplesKt.to("message", str5), TuplesKt.to(ITraceUploader.SDK_TRACE_ID, str6)));
        mdo.a(s13.b("binderDepthTrace upload, code: ", i, ", message: ", str5, ", traceId: "), str6, TAG);
    }

    public final Map<String, String> mapOfAccountToken(AcAccountToken acAccountToken) {
        if (acAccountToken != null) {
            return MapsKt.mutableMapOf(TuplesKt.to("at", acAccountToken.getAccessToken()), TuplesKt.to("dd", acAccountToken.getDeviceId()));
        }
        return MapsKt.emptyMap();
    }

    public final Map<String, String> mapOfAuthResponse(AuthResponse authResponse) {
        if (authResponse != null) {
            return MapsKt.mutableMapOf(TuplesKt.to("it", authResponse.getIdToken()), TuplesKt.to("at", authResponse.getAccessToken()), TuplesKt.to("rt", authResponse.getRefreshToken()), TuplesKt.to("ps", authResponse.getPkgSign()), TuplesKt.to("dd", authResponse.getDeviceId()), TuplesKt.to("ht", authResponse.getHost()), TuplesKt.to("rfe", String.valueOf(authResponse.getRefreshTokenExp())), TuplesKt.to("rfad", String.valueOf(authResponse.getRefreshTokenRfAdv())), TuplesKt.to("ace", String.valueOf(authResponse.getAccessTokenExp())), TuplesKt.to("acad", String.valueOf(authResponse.getAccessTokenRfAdv())));
        }
        return MapsKt.emptyMap();
    }

    public final Map<String, Object> mapOfBizRequest(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "bizAppId");
        Intrinsics.checkNotNullParameter(str2, "bizAppKey");
        return MapsKt.mutableMapOf(TuplesKt.to("bizAppId", str), TuplesKt.to("bizAppKey", str2), TuplesKt.to("threadId", Long.valueOf(Thread.currentThread().getId())));
    }

    public final Map<String, Object> mapOfBizResponse(String str, String str2, int i, String str3) {
        Intrinsics.checkNotNullParameter(str, "bizAppId");
        Intrinsics.checkNotNullParameter(str2, "bizAppKey");
        Map<String, Object> mutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("bizAppId", str), TuplesKt.to("bizAppKey", str2), TuplesKt.to("threadId", Long.valueOf(Thread.currentThread().getId())), TuplesKt.to("code", Integer.valueOf(i)));
        if (str3 != null) {
            mutableMapOf.put("message", str3);
        }
        return mutableMapOf;
    }

    public final Map<String, String> mapOfIpcRequest(int i, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(str, "basicInfo");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to(BusinessConstants.REQUEST_TYPE, String.valueOf(i));
        pairArr[1] = TuplesKt.to("basicInfo", str);
        if (str2 == null) {
            str3 = "empty";
        } else {
            str3 = "not empty";
        }
        pairArr[2] = TuplesKt.to("paramsJson", str3);
        return MapsKt.mutableMapOf(pairArr);
    }

    public final Map<String, Object> mapOfIpcResponse(int i, int i2, String str) {
        Map<String, Object> mutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(BusinessConstants.REQUEST_TYPE, String.valueOf(i)), TuplesKt.to("code", String.valueOf(i2)));
        if (str != null) {
            mutableMapOf.put("message", str);
        }
        return mutableMapOf;
    }

    public final Map<String, Object> mapOfNetRequest(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "bizAppId");
        Intrinsics.checkNotNullParameter(str2, "bizAppKey");
        Intrinsics.checkNotNullParameter(str3, "host");
        return MapsKt.mutableMapOf(TuplesKt.to("bizAppId", str), TuplesKt.to("bizAppKey", str2), TuplesKt.to("host", str3));
    }

    public final Map<String, String> mapOfRefreshResponse(AcRefreshTokenResponse acRefreshTokenResponse) {
        if (acRefreshTokenResponse == null) {
            return MapsKt.emptyMap();
        }
        if (acRefreshTokenResponse.getV3TokenResp() == null) {
            return MapsKt.mutableMapOf(TuplesKt.to("token", "empty"));
        }
        Pair[] pairArr = new Pair[3];
        String idToken = acRefreshTokenResponse.getV3TokenResp().getIdToken();
        if (idToken == null) {
            idToken = "";
        }
        pairArr[0] = TuplesKt.to("it", idToken);
        pairArr[1] = TuplesKt.to("at", acRefreshTokenResponse.getV3TokenResp().getAccessToken());
        pairArr[2] = TuplesKt.to("rt", acRefreshTokenResponse.getV3TokenResp().getRefreshToken());
        return MapsKt.mutableMapOf(pairArr);
    }

    public final Map<String, String> mapOfRequireBinder(boolean z, String str) {
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("isSuccess", String.valueOf(z));
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("message", str);
        return MapsKt.mutableMapOf(pairArr);
    }
}
