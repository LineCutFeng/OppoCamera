package com.oplus.dmp.sdk.aiask;

import android.os.Bundle;
import android.text.TextUtils;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.yn;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.dmp.sdk.common.CommConstants;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.connector.api.IResponse;
import com.oplus.dmp.sdk.connector.impl.AbsConnector;
import com.oplus.dmp.sdk.connector.impl.provider.ProviderBundleConnector;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: AIAskProxy.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0002\u0011\u0012B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0002J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/AIAskProxy;", "", "()V", "mConnectorImpl", "Lcom/oplus/dmp/sdk/connector/impl/AbsConnector;", "Landroid/os/Bundle;", "callWithState", "Lcom/oplus/dmp/sdk/aiask/AIAskProxy$StatedBundle;", "params", "getAIAskState", "", "getAIAskVersion", "", "isBundleOverrunError", "", "message", "", "Companion", "StatedBundle", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AIAskProxy {
    private static final String ARG_GET_AI_ASK_STATE = "getAIAskState";
    private static final String ARG_METHOD = "method";
    public static final Companion Companion = new Companion(null);
    private static final String METHOD_GET_AI_ASK_STATE = "getAIAskState";
    private static final String TAG = "AIAskProxy";
    private final AbsConnector<Bundle> mConnectorImpl = new ProviderBundleConnector(BusinessConstants.BUSINESS_PROVIDER_AUTH, "aiask");

    /* compiled from: AIAskProxy.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/AIAskProxy$Companion;", "", "()V", "ARG_GET_AI_ASK_STATE", "", "ARG_METHOD", "METHOD_GET_AI_ASK_STATE", "TAG", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: AIAskProxy.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/AIAskProxy$StatedBundle;", "", "mState", "", "message", "", "(ILjava/lang/String;)V", "data", "Landroid/os/Bundle;", "getData", "()Landroid/os/Bundle;", "setData", "(Landroid/os/Bundle;)V", "isBundleOverSize", "", "()Z", "isSuccess", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "Companion", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class StatedBundle {
        public static final int BUNDLE_OVER_SIZE = 3;
        public static final Companion Companion = new Companion(null);
        private static final int OTHERS = 1;
        public static final int REMOTE_EXCEPTION = 2;
        public static final int SUCCESS = 0;
        private static final String TAG = "AIAskProxy.StatedBundle";
        private Bundle data;
        private final int mState;
        private final String message;

        /* compiled from: AIAskProxy.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/AIAskProxy$StatedBundle$Companion;", "", "()V", "BUNDLE_OVER_SIZE", "", "OTHERS", "REMOTE_EXCEPTION", "SUCCESS", "TAG", "", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes5.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        public StatedBundle(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "message");
            this.mState = i;
            this.message = str;
            if (i != 0) {
                Logger.e(TAG, dl2.a("StatedBundle state:", i, ", msg:", str), new Object[0]);
            }
        }

        private final int component1() {
            return this.mState;
        }

        public static /* synthetic */ StatedBundle copy$default(StatedBundle statedBundle, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = statedBundle.mState;
            }
            if ((i2 & 2) != 0) {
                str = statedBundle.message;
            }
            return statedBundle.copy(i, str);
        }

        public final String component2() {
            return this.message;
        }

        public final StatedBundle copy(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "message");
            return new StatedBundle(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StatedBundle)) {
                return false;
            }
            StatedBundle statedBundle = (StatedBundle) obj;
            if (this.mState == statedBundle.mState && Intrinsics.areEqual(this.message, statedBundle.message)) {
                return true;
            }
            return false;
        }

        public final Bundle getData() {
            return this.data;
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode() + (Integer.hashCode(this.mState) * 31);
        }

        public final boolean isBundleOverSize() {
            if (this.mState == 3) {
                return true;
            }
            return false;
        }

        public final boolean isSuccess() {
            if (this.mState == 0) {
                return true;
            }
            return false;
        }

        public final void setData(Bundle bundle) {
            this.data = bundle;
        }

        public String toString() {
            int i = this.mState;
            String str = this.message;
            return "StatedBundle(mState=" + i + ", message=" + str + ")";
        }
    }

    private final StatedBundle callWithState(Bundle bundle) {
        Bundle bundle2 = null;
        IResponse<Bundle> requestWithStatus = this.mConnectorImpl.requestWithStatus(null, bundle);
        if (requestWithStatus.getBody() != null) {
            String message = requestWithStatus.getMessage();
            Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
            StatedBundle statedBundle = new StatedBundle(0, message);
            Bundle body = requestWithStatus.getBody();
            if (body != null) {
                bundle2 = body.getBundle("data");
            }
            statedBundle.setData(bundle2);
            return statedBundle;
        }
        String message2 = requestWithStatus.getMessage();
        Intrinsics.checkNotNullExpressionValue(message2, "getMessage(...)");
        if (isBundleOverrunError(message2)) {
            String message3 = requestWithStatus.getMessage();
            Intrinsics.checkNotNullExpressionValue(message3, "getMessage(...)");
            return new StatedBundle(3, message3);
        }
        String message4 = requestWithStatus.getMessage();
        Intrinsics.checkNotNullExpressionValue(message4, "getMessage(...)");
        return new StatedBundle(2, message4);
    }

    private final long getAIAskVersion() {
        Logger.i(TAG, "AI ASK version 1.1.8-betacf37202", new Object[0]);
        return Long.parseLong(BuildConfig.VERSION_CODE);
    }

    private final boolean isBundleOverrunError(String str) {
        if (TextUtils.isEmpty(str) || !(StringsKt__StringsKt.contains$default(str, CommConstants.BUNDLE_OVERRUN_ERROR_MSG, false, 2, (Object) null))) {
            return false;
        }
        return true;
    }

    public final int getAIAskState() {
        Bundle a2 = yn.a("method", "getAIAskState");
        a2.putLong(AIAskManager.KEY_AI_ASK_VERSION_CODE, getAIAskVersion());
        StatedBundle callWithState = callWithState(a2);
        if (callWithState.isSuccess()) {
            Bundle data = callWithState.getData();
            if (data != null) {
                return data.getInt("getAIAskState");
            }
            return NotSupportState.INSTANCE.stateCode();
        }
        Logger.e(TAG, lda.b("getAsrState failed: ", callWithState.getMessage()), new Object[0]);
        return NotSupportState.INSTANCE.stateCode();
    }
}
