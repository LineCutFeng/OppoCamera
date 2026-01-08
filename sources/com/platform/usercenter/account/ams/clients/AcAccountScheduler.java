package com.platform.usercenter.account.ams.clients;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.i40;
import com.oplus.aiunit.vision.inj;
import com.oplus.aiunit.vision.mdo;
import com.oplus.aiunit.vision.uz4;
import com.oplus.aiunit.vision.vn1;
import com.oplus.aiunit.vision.yxh;
import com.oplus.channel.client.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.platform.usercenter.account.ams.AcAccountConfig;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.AcInnerCallbackWrapper;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcThreadPoolUtils;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AcAccountScheduler.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J&\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0002JL\u0010\u001c\u001a\u00020\u0018\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001d0\u001e0\u000f2\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000f\u0012\u0004\u0012\u00020\u00180 H\u0016JL\u0010!\u001a\u00020\u0018\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001d0\u001e0\u000f2\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000f\u0012\u0004\u0012\u00020\u00180 H\u0016J\u0010\u0010\"\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u0003H\u0002J\u0010\u0010$\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0003H\u0002J \u0010%\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0001H\u0002J\u0018\u0010'\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0001H\u0002R\u000e\u0010\u0004\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000RJ\u0010\u0006\u001a>\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n0\u0007j\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n`\u000bX\u0004¢\u0006\u0002\n\u0000R*\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\u0007j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r`\u000bX\u0004¢\u0006\u0002\n\u0000R6\u0010\u000e\u001a*\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000f0\u0007j\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000f`\u000bX\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006("}, d2 = {"Lcom/platform/usercenter/account/ams/clients/AcAccountScheduler;", "", TriggerEvent.NOTIFICATION_TAG, "", "baseAppId", "(Ljava/lang/String;Ljava/lang/String;)V", "callbackMap", "Ljava/util/HashMap;", "Ljava/util/ArrayList;", "Lcom/platform/usercenter/account/ams/apis/AcInnerCallbackWrapper;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/HashMap;", "executeTime", "", "innerCallbackMap", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "getTag", "()Ljava/lang/String;", RequestParamConstant.PARAM_KEY_TIME_OUT, "getTimeout", "()J", "setTimeout", "(J)V", "addCallback", "", "methodId", "traceId", Constants.METHOD_CALLBACK, "executeAsync", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "run", "Lkotlin/Function1;", "executeAsyncImpl", "isExecuting", "", "onAsyncTimeout", "requestFinish", "response", "requestFinishImpl", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAcAccountScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AcAccountScheduler.kt\ncom/platform/usercenter/account/ams/clients/AcAccountScheduler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,191:1\n1855#2,2:192\n*S KotlinDebug\n*F\n+ 1 AcAccountScheduler.kt\ncom/platform/usercenter/account/ams/clients/AcAccountScheduler\n*L\n176#1:192,2\n*E\n"})
/* loaded from: classes4.dex */
public final class AcAccountScheduler {
    private final String baseAppId;
    private final String tag;
    private long timeout = AcAccountConfig.DEFAULT_REQ_TIMEOUT;
    private final HashMap<String, Long> executeTime = new HashMap<>();
    private final HashMap<String, ArrayList<AcInnerCallbackWrapper>> callbackMap = new HashMap<>();
    private final HashMap<String, AcCallback<Object>> innerCallbackMap = new HashMap<>();

    public AcAccountScheduler(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "baseAppId");
        this.tag = str;
        this.baseAppId = str2;
    }

    private final void addCallback(String str, String str2, AcCallback<Object> acCallback) {
        AcInnerCallbackWrapper acInnerCallbackWrapper = new AcInnerCallbackWrapper(str2, acCallback);
        ArrayList<AcInnerCallbackWrapper> arrayList = this.callbackMap.get(str);
        if (arrayList != null) {
            arrayList.add(acInnerCallbackWrapper);
            return;
        }
        ArrayList<AcInnerCallbackWrapper> arrayList2 = new ArrayList<>();
        this.callbackMap.put(str, arrayList2);
        arrayList2.add(acInnerCallbackWrapper);
    }

    /* access modifiers changed from: private */
    public static final void executeAsync$lambda$0(AcAccountScheduler acAccountScheduler, String str, String str2, AcCallback acCallback, Function1 function1) {
        Intrinsics.checkNotNullParameter(acAccountScheduler, "this$0");
        Intrinsics.checkNotNullParameter(str, "$methodId");
        Intrinsics.checkNotNullParameter(str2, "$traceId");
        Intrinsics.checkNotNullParameter(acCallback, "$callback");
        Intrinsics.checkNotNullParameter(function1, "$run");
        acAccountScheduler.executeAsyncImpl(str, str2, acCallback, function1);
    }

    /* access modifiers changed from: private */
    public static final void executeAsyncImpl$lambda$1(AcAccountScheduler acAccountScheduler, String str, Function1 function1, AcAccountScheduler$executeAsyncImpl$innerCallback$1 acAccountScheduler$executeAsyncImpl$innerCallback$1) {
        Intrinsics.checkNotNullParameter(acAccountScheduler, "this$0");
        Intrinsics.checkNotNullParameter(str, "$methodId");
        Intrinsics.checkNotNullParameter(function1, "$run");
        Intrinsics.checkNotNullParameter(acAccountScheduler$executeAsyncImpl$innerCallback$1, "$innerCallback");
        String str2 = acAccountScheduler.tag;
        StringBuilder a2 = yxh.a("executeAsyncImpl ", str, " on ");
        a2.append(Thread.currentThread().getId());
        a2.append(", appId: ");
        a2.append(acAccountScheduler.baseAppId);
        AcLogUtil.i(str2, a2.toString());
        function1.invoke(acAccountScheduler$executeAsyncImpl$innerCallback$1);
    }

    private final boolean isExecuting(String str) {
        long j;
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        if (this.executeTime.get(str) == null) {
            this.executeTime.put(str, Long.valueOf(currentTimeMillis));
            j = 0;
        } else {
            Long l = this.executeTime.get(str);
            if (l == null) {
                l = 0L;
            }
            j = l.longValue();
        }
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i <= 0 || (currentTimeMillis - j <= this.timeout && j <= currentTimeMillis)) {
            z = false;
        } else {
            onAsyncTimeout(str);
            this.executeTime.put(str, Long.valueOf(currentTimeMillis));
            z = true;
        }
        if (z || i <= 0) {
            return false;
        }
        return true;
    }

    private final void onAsyncTimeout(String str) {
        String str2 = this.tag;
        StringBuilder a2 = yxh.a("onAsyncTimeout, methodId: ", str, ", appId: ");
        a2.append(this.baseAppId);
        AcLogUtil.e(str2, a2.toString());
        this.innerCallbackMap.remove(str);
        ResponseEnum responseEnum = ResponseEnum.ERROR_REQUEST_TIMEOUT;
        requestFinishImpl(str, new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
    }

    /* access modifiers changed from: private */
    public final void requestFinish(String str, String str2, Object obj) {
        String str3 = this.tag;
        AcLogUtil.i(str3, "requestFinish response traceId:" + str + ' ' + str2 + " on " + Thread.currentThread().getId() + ",appId: " + this.baseAppId + '}');
        AcThreadPoolUtils.Companion.runOnSchedulerThread(new uz4(this, str2, obj));
    }

    /* access modifiers changed from: private */
    public static final void requestFinish$lambda$3(AcAccountScheduler acAccountScheduler, String str, Object obj) {
        Intrinsics.checkNotNullParameter(acAccountScheduler, "this$0");
        Intrinsics.checkNotNullParameter(str, "$methodId");
        Intrinsics.checkNotNullParameter(obj, "$response");
        acAccountScheduler.requestFinishImpl(str, obj);
    }

    private final void requestFinishImpl(String str, Object obj) {
        Integer num;
        String str2;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.platform.usercenter.account.ams.apis.beans.AcApiResponse<kotlin.Any>");
        String str3 = this.tag;
        StringBuilder a2 = yxh.a("requestFinishImpl response ", str, " on ");
        a2.append(Thread.currentThread().getId());
        a2.append(", code: ");
        a2.append(((AcApiResponse) obj).getCode());
        a2.append(", appId: ");
        a2.append(this.baseAppId);
        a2.append(", size: ");
        ArrayList<AcInnerCallbackWrapper> arrayList = this.callbackMap.get(str);
        if (arrayList != null) {
            num = Integer.valueOf(arrayList.size());
        } else {
            num = null;
        }
        a2.append(num);
        AcLogUtil.i(str3, a2.toString());
        ArrayList<AcInnerCallbackWrapper> remove = this.callbackMap.remove(str);
        if (remove != null) {
            for (AcInnerCallbackWrapper acInnerCallbackWrapper : remove) {
                String str4 = this.tag;
                StringBuilder sb = new StringBuilder("requestFinishImpl callback traceId: ");
                if (acInnerCallbackWrapper != null) {
                    str2 = acInnerCallbackWrapper.getTraceId();
                } else {
                    str2 = null;
                }
                mdo.a(sb, str2, str4);
                AcThreadPoolUtils.Companion.runOnSchedulerCallBackThread(new i40(2, this, acInnerCallbackWrapper, obj));
            }
        }
        this.innerCallbackMap.remove(str);
        this.executeTime.remove(str);
    }

    /* access modifiers changed from: private */
    public static final void requestFinishImpl$lambda$5$lambda$4(AcAccountScheduler acAccountScheduler, AcInnerCallbackWrapper acInnerCallbackWrapper, Object obj) {
        Intrinsics.checkNotNullParameter(acAccountScheduler, "this$0");
        Intrinsics.checkNotNullParameter(acInnerCallbackWrapper, "$it");
        Intrinsics.checkNotNullParameter(obj, "$response");
        String str = acAccountScheduler.tag;
        AcLogUtil.i(str, "runOnSchedulerCallBackThread callback call traceId: " + acInnerCallbackWrapper.getTraceId());
        acInnerCallbackWrapper.getCallback().call(obj);
        String str2 = acAccountScheduler.tag;
        AcLogUtil.i(str2, "runOnSchedulerCallBackThread callback finish traceId: " + acInnerCallbackWrapper.getTraceId());
    }

    public <T> void executeAsync(String str, String str2, AcCallback<AcApiResponse<T>> acCallback, Function1<? super AcCallback<Object>, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "methodId");
        Intrinsics.checkNotNullParameter(str2, "traceId");
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        Intrinsics.checkNotNullParameter(function1, "run");
        String str3 = this.tag;
        StringBuilder a2 = yxh.a("executeAsync ", str, " , appId: ");
        a2.append(this.baseAppId);
        a2.append(", traceId: ");
        a2.append(str2);
        AcLogUtil.i(str3, a2.toString());
        AcThreadPoolUtils.Companion.runOnSchedulerThread(new vn1(this, str, str2, acCallback, function1));
    }

    public <T> void executeAsyncImpl(String str, String str2, AcCallback<AcApiResponse<T>> acCallback, Function1<? super AcCallback<Object>, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "methodId");
        Intrinsics.checkNotNullParameter(str2, "traceId");
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        Intrinsics.checkNotNullParameter(function1, "run");
        boolean isExecuting = isExecuting(str);
        String str3 = this.tag;
        AcLogUtil.i(str3, "executeAsyncImpl " + str + " , isExecuting: " + isExecuting + ", appId: " + this.baseAppId + ", traceId: " + str2);
        addCallback(str, str2, acCallback);
        if (!isExecuting) {
            AcAccountScheduler$executeAsyncImpl$innerCallback$1 acAccountScheduler$executeAsyncImpl$innerCallback$1 = new AcAccountScheduler$executeAsyncImpl$innerCallback$1(this, str2, str);
            this.innerCallbackMap.put(str, acAccountScheduler$executeAsyncImpl$innerCallback$1);
            AcThreadPoolUtils.Companion.runOnWorkerThread(new inj(2, this, str, function1, acAccountScheduler$executeAsyncImpl$innerCallback$1));
        }
    }

    public final String getTag() {
        return this.tag;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public final void setTimeout(long j) {
        this.timeout = j;
    }
}
