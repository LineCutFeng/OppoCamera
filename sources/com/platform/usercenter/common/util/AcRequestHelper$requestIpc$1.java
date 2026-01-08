package com.platform.usercenter.common.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import androidx.core.app.NotificationCompat;
import com.accountservice.d0;
import com.accountservice.j0;
import com.accountservice.k0;
import com.oplus.aiunit.vision.mdo;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.AcInnerCallbackWrapper;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.helper.AcProcessForegroundMonitor;
import com.platform.usercenter.account.ams.ipc.IpcRequest;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.ipc.ResultHelper;
import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import com.platform.usercenter.account.ams.trace.AcTraceHelper;
import com.platform.usercenter.account.ams.trace.Chain;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.tools.json.JsonUtil;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AcRequestHelper.kt */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014¨\u0006\b"}, d2 = {"com/platform/usercenter/common/util/AcRequestHelper$requestIpc$1", "Landroid/os/ResultReceiver;", "onReceiveResult", "", AIAskManager.TRACE_EVENT_KEY_RESULT_CODE, "", "resultData", "Landroid/os/Bundle;", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcRequestHelper$requestIpc$1 extends ResultReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f16313a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Chain c;
    public final /* synthetic */ IpcRequest d;
    public final /* synthetic */ AcInnerCallbackWrapper e;
    public final /* synthetic */ Class<R> f;
    public final /* synthetic */ String g;
    public final /* synthetic */ AcCallback<AcApiResponse<R>> h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ WeakReference<Context> j;

    /* compiled from: AcRequestHelper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "R", "data", "Landroid/os/Bundle;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class a extends Lambda implements Function1<Bundle, Unit> {
        public final /* synthetic */ AcCallback<AcApiResponse<R>> $callback;
        public final /* synthetic */ AcInnerCallbackWrapper $callbackWrapper;
        public final /* synthetic */ Class<R> $clazz;
        public final /* synthetic */ String $responseJson;
        public final /* synthetic */ int $resultCode;
        public final /* synthetic */ String $traceId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AcInnerCallbackWrapper acInnerCallbackWrapper, String str, Class<R> cls, int i, String str2, AcCallback<AcApiResponse<R>> acCallback) {
            super(1);
            this.$callbackWrapper = acInnerCallbackWrapper;
            this.$responseJson = str;
            this.$clazz = cls;
            this.$resultCode = i;
            this.$traceId = str2;
            this.$callback = acCallback;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "data");
            d0.f424a.a(this.$callbackWrapper);
            Object stringToClass = JsonUtil.stringToClass(this.$responseJson, this.$clazz);
            StringBuilder sb = new StringBuilder("onReceiveResult ");
            sb.append(this.$resultCode);
            sb.append(", data is null? ");
            sb.append(stringToClass == null);
            sb.append(", traceId: ");
            mdo.a(sb, this.$traceId, "AcRequestHelper");
            if (stringToClass == null) {
                AcCallback<AcApiResponse<R>> acCallback = this.$callback;
                ResponseEnum responseEnum = ResponseEnum.REMOTE_DATA_NULL;
                acCallback.call(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
                return;
            }
            this.$callback.call(new AcApiResponse(ResponseEnum.SUCCESS.getCode(), null, stringToClass, 2, null));
        }
    }

    /* compiled from: AcRequestHelper.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "R", "code", "", NotificationCompat.CATEGORY_MESSAGE, "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class b extends Lambda implements Function2<Integer, String, Unit> {
        public final /* synthetic */ AcCallback<AcApiResponse<R>> $callback;
        public final /* synthetic */ AcInnerCallbackWrapper $callbackWrapper;
        public final /* synthetic */ WeakReference<Context> $contextRef;
        public final /* synthetic */ boolean $needJump;
        public final /* synthetic */ Bundle $resultData;
        public final /* synthetic */ String $traceId;
        public final /* synthetic */ AcRequestHelper$requestIpc$1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, AcInnerCallbackWrapper acInnerCallbackWrapper, Bundle bundle, boolean z, WeakReference<Context> weakReference, AcRequestHelper$requestIpc$1 acRequestHelper$requestIpc$1, AcCallback<AcApiResponse<R>> acCallback) {
            super(2);
            this.$traceId = str;
            this.$callbackWrapper = acInnerCallbackWrapper;
            this.$resultData = bundle;
            this.$needJump = z;
            this.$contextRef = weakReference;
            this.this$0 = acRequestHelper$requestIpc$1;
            this.$callback = acCallback;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            invoke(num.intValue(), str);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            AcLogUtil.e("AcRequestHelper", "onReceiveResult error: code " + i + ", msg " + str + ", traceId: " + this.$traceId);
            d0.f424a.a(this.$callbackWrapper);
            if (i == -32001) {
                Intent jumpAction = ResultHelper.INSTANCE.getJumpAction(this.$resultData);
                if (this.$needJump) {
                    WeakReference<Context> weakReference = this.$contextRef;
                    AcRequestHelper$requestIpc$1 acRequestHelper$requestIpc$1 = this.this$0;
                    AcCallback<AcApiResponse<R>> acCallback = this.$callback;
                    if (jumpAction == null) {
                        AcLogUtil.e("AcRequestHelper", "jumpIntent failed: intent is null");
                        ResponseEnum responseEnum = ResponseEnum.ERROR_JUMP_INTENT_NULL;
                        acCallback.call(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
                        return;
                    }
                    Context context = weakReference != null ? weakReference.get() : null;
                    if (context == null) {
                        AcLogUtil.e("AcRequestHelper", "jumpIntent failed:context is null");
                        ResponseEnum responseEnum2 = ResponseEnum.ERROR_JUMP_CONTEXT_ERROR;
                        acCallback.call(new AcApiResponse(responseEnum2.getCode(), responseEnum2.getRemark(), null, 4, null));
                    } else if (context instanceof Activity) {
                        boolean isForeground = AcProcessForegroundMonitor.getInstance().isForeground();
                        AcLogUtil.i("AcRequestHelper", "jumpIntent isForeground: " + isForeground);
                        if (isForeground) {
                            Parcel obtain = Parcel.obtain();
                            Intrinsics.checkNotNullExpressionValue(obtain, "obtain()");
                            acRequestHelper$requestIpc$1.writeToParcel(obtain, 0);
                            obtain.setDataPosition(0);
                            ResultReceiver resultReceiver = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(obtain);
                            obtain.recycle();
                            Intrinsics.checkNotNullExpressionValue(resultReceiver, "receiverForSending");
                            jumpAction.putExtra(ResultHelper.KEY_RESULT_RECEIVER, resultReceiver);
                            try {
                                ((Activity) context).startActivity(jumpAction);
                            } catch (Throwable th) {
                                AcLogUtil.e("AcRequestHelper", "jumpIntent error", th);
                                ResponseEnum responseEnum3 = ResponseEnum.ERROR_JUMP_UNKNOWN;
                                acCallback.call(new AcApiResponse(responseEnum3.getCode(), responseEnum3.getRemark(), null, 4, null));
                            }
                        } else {
                            ResponseEnum responseEnum4 = ResponseEnum.ERROR_JUMP_IN_BACKGROUND;
                            acCallback.call(new AcApiResponse(responseEnum4.getCode(), responseEnum4.getRemark(), null, 4, null));
                        }
                    } else {
                        AcLogUtil.e("AcRequestHelper", "jumpIntent in newTask: context is not Activity");
                        jumpAction.addFlags(268435456);
                        Parcel obtain2 = Parcel.obtain();
                        Intrinsics.checkNotNullExpressionValue(obtain2, "obtain()");
                        acRequestHelper$requestIpc$1.writeToParcel(obtain2, 0);
                        obtain2.setDataPosition(0);
                        ResultReceiver resultReceiver2 = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(obtain2);
                        obtain2.recycle();
                        Intrinsics.checkNotNullExpressionValue(resultReceiver2, "receiverForSending");
                        jumpAction.putExtra(ResultHelper.KEY_RESULT_RECEIVER, resultReceiver2);
                        try {
                            context.startActivity(jumpAction);
                        } catch (Throwable th2) {
                            AcLogUtil.e("AcRequestHelper", "jumpIntent error", th2);
                            acCallback.call(new AcApiResponse(ResponseEnum.ERROR_JUMP_UNKNOWN.getCode(), ResponseEnum.ERROR_JUMP_UNKNOWN.getRemark(), null, 4, null));
                        }
                    }
                } else {
                    AcLogUtil.e("AcRequestHelper", "jumpIntent failed: needJump is false");
                    AcCallback<AcApiResponse<R>> acCallback2 = this.$callback;
                    ResponseEnum responseEnum5 = ResponseEnum.ERROR_JUMP_CONTEXT_ERROR;
                    acCallback2.call(new AcApiResponse(responseEnum5.getCode(), responseEnum5.getRemark(), null, 4, null));
                }
            } else {
                this.$callback.call(new AcApiResponse(i, str, null, 4, null));
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AcRequestHelper$requestIpc$1(Context context, boolean z, Chain chain, IpcRequest ipcRequest, AcInnerCallbackWrapper acInnerCallbackWrapper, Class<R> cls, String str, AcCallback<AcApiResponse<R>> acCallback, boolean z2, WeakReference<Context> weakReference) {
        super(null);
        this.f16313a = context;
        this.b = z;
        this.c = chain;
        this.d = ipcRequest;
        this.e = acInnerCallbackWrapper;
        this.f = cls;
        this.g = str;
        this.h = acCallback;
        this.i = z2;
        this.j = weakReference;
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i, Bundle bundle) {
        boolean z;
        Chain chain;
        String str;
        Intrinsics.checkNotNullParameter(bundle, "resultData");
        Context context = this.f16313a;
        Intrinsics.checkNotNullExpressionValue(context, "applicationContext");
        String string = bundle.getString(ResultHelper.KEY_SDK_CONFIG, "");
        if (string == null || string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AcLogUtil.e("AcRequestHelper", "no sdk config");
        } else {
            j0 a2 = k0.a(context);
            Intrinsics.checkNotNullExpressionValue(string, "configJson");
            a2.b(AcConstants.SP_KEY_SDK_CONFIG, string);
        }
        String string2 = bundle.getString(ResultHelper.KEY_RESULT);
        String string3 = bundle.getString(ResultHelper.KEY_MSG);
        if (this.b && (chain = this.c) != null) {
            Context context2 = this.f16313a;
            Intrinsics.checkNotNullExpressionValue(context2, "applicationContext");
            Map<String, Object> mapOfIpcResponse = AcTraceHelper.INSTANCE.mapOfIpcResponse(this.d.getRequestType(), i, string3);
            long currentTimeMillis = System.currentTimeMillis();
            long currentTimeMillis2 = System.currentTimeMillis();
            if (string2 == null) {
                str = "empty";
            } else {
                str = "not empty";
            }
            Chain.add$default(chain, context2, mapOfIpcResponse, currentTimeMillis, currentTimeMillis2, AcTraceConstant.METHOD_ID_IPC_RESPONSE, null, null, str, null, 256, null);
        }
        ResultHelper.INSTANCE.analyzeResult(i, bundle, new a(this.e, string2, this.f, i, this.g, this.h), new b(this.g, this.e, bundle, this.i, this.j, this, this.h));
    }
}
