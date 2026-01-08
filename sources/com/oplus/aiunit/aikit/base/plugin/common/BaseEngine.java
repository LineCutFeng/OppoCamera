package com.oplus.aiunit.aikit.base.plugin.common;

import android.content.Context;
import com.oplus.aiunit.aikit.base.constants.RequestParamConstant;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.plugin.base.util.PluginLog;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class BaseEngine implements BaseEngineInterface {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "BaseEngine";
    public static final int UN_HANDLE_CODE = -9999;
    private final String bizKey;
    private final Lazy cancelRequestSet$delegate = LazyKt.lazy(BaseEngine$cancelRequestSet$2.INSTANCE);
    private final Context context;

    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BaseEngine(Context context, String str) {
        Intrinsics.checkNotNullParameter(str, "bizKey");
        this.context = context;
        this.bizKey = str;
    }

    public boolean cancelRequest(String str) {
        Intrinsics.checkNotNullParameter(str, "requestId");
        return false;
    }

    public final String getBizKey() {
        return this.bizKey;
    }

    public final Set<String> getCancelRequestSet$aiunit_sdk_base_release() {
        return (Set) this.cancelRequestSet$delegate.getValue();
    }

    public final FramePackage getSendFramePackage(FramePackage framePackage) {
        Intrinsics.checkNotNullParameter(framePackage, "framePackage");
        return new FramePackage(framePackage.getParamStr("package::config_uuid"));
    }

    public final boolean isRequestCanceled(String str) {
        Intrinsics.checkNotNullParameter(str, "requestId");
        return getCancelRequestSet$aiunit_sdk_base_release().contains(str);
    }

    public final void saveCancelRequest$aiunit_sdk_base_release(String str) {
        Intrinsics.checkNotNullParameter(str, "requestId");
        getCancelRequestSet$aiunit_sdk_base_release().add(str);
    }

    public final void send(FramePackage framePackage, IAIMessenger iAIMessenger) {
        Object obj;
        Intrinsics.checkNotNullParameter(framePackage, "framePackage");
        PluginLog.d(TAG, "start send");
        try {
            Result.Companion companion = Result.Companion;
            if (iAIMessenger != null) {
                iAIMessenger.send(framePackage);
            }
            PluginLog.d(TAG, "send end");
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            PluginLog.e(TAG, "send, error", r1);
        }
    }

    public final void sendCallbackMessage(FramePackage framePackage, IAIMessenger iAIMessenger, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(framePackage, "framePackage");
        Intrinsics.checkNotNullParameter(str, "methodType");
        Intrinsics.checkNotNullParameter(str2, "callbackType");
        framePackage.setParam(RequestParamConstant.KEY_METHOD_NAME, str);
        framePackage.setParam(RequestParamConstant.KEY_CALL_BACK_TYPE, str2);
        if (str3 != null) {
            framePackage.setParam("package::json_result", str3);
        }
        send(framePackage, iAIMessenger);
    }
}
