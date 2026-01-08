package com.oplus.dmp.sdk.connector;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.yn;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.common.CommConstants;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.connector.api.IResponse;
import com.oplus.dmp.sdk.connector.impl.AbsConnector;
import com.oplus.dmp.sdk.connector.impl.provider.ProviderBundleConnector;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: AIServiceProxy.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\fJ\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0002J\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\fJ\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0012H\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006R\u0011\u0010\b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u001f"}, d2 = {"Lcom/oplus/dmp/sdk/connector/AIServiceProxy;", "", "()V", "indexAvailable", "", "getIndexAvailable", "()Z", "isAiSearchSupported", "isModelDownloading", "isNeedDownloadModel", "mConnectorImpl", "Lcom/oplus/dmp/sdk/connector/impl/AbsConnector;", "Landroid/os/Bundle;", AIServiceProxy.METHOD_STOP_AT_SEARCH, "getStopAiSearch", AIServiceProxy.METHOD_AISEARCH_SATISFACTION, "", AIAskManager.KEY_AI_SEARCH_QUERY_ID, "", "like", "", NotificationCompat.CATEGORY_CALL, "params", "callWithState", "Lcom/oplus/dmp/sdk/connector/AIServiceProxy$StatedBundle;", AIServiceProxy.METHOD_INIT_AISEARCH, "bundle", "isBundleOverrunError", "message", "Companion", "StatedBundle", "common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AIServiceProxy {
    public static final String ARG_AISEARCH_SATISFACTION_LIKE = "aiSearchSatisfactionQueryLike";
    public static final String ARG_AISEARCH_SATISFACTION_QUERYID = "aiSearchSatisfactionQueryID";
    public static final String ARG_DATA = "data";
    public static final String ARG_INIT_AI_PARAMS = "initAiSearchParams";
    public static final String ARG_IS_AI_SEARCH_ALLOWED = "isAiSearchAllowed";
    public static final String ARG_IS_INDEX_AVAILABLE = "isIndexAvailable";
    public static final String ARG_IS_MODEL_DOWNLOADING = "isModelDownloading";
    public static final String ARG_IS_NEED_DOWNLOADMODEL = "isNeedDownloadModel";
    public static final String ARG_METHOD = "method";
    public static final String ARG_STOP_AI_SEARCH_RESULT = "stopAiSearchResult";
    public static final Companion Companion = new Companion(null);
    public static final String METHOD_AISEARCH_SATISFACTION = "aiSearchSatisfaction";
    public static final String METHOD_CHECK_INDEX_AVAILABLE = "checkIndexAvailable";
    public static final String METHOD_INIT_AISEARCH = "initAiSearch";
    public static final String METHOD_IS_AI_SEARCH_ALLOWED = "isAiSearchAllowed";
    public static final String METHOD_IS_MODEL_DOWNLOADING = "isModelDownloading";
    public static final String METHOD_IS_NEED_DOWNLOADMODEL = "isNeedDownloadModel";
    public static final String METHOD_STOP_AT_SEARCH = "stopAiSearch";
    private static final String TAG = "AIServiceProxy";
    private final AbsConnector<Bundle> mConnectorImpl = new ProviderBundleConnector(BusinessConstants.BUSINESS_PROVIDER_AUTH, BusinessConstants.CALL_METHOD_AISEARCH);

    /* compiled from: AIServiceProxy.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/oplus/dmp/sdk/connector/AIServiceProxy$Companion;", "", "()V", "ARG_AISEARCH_SATISFACTION_LIKE", "", "ARG_AISEARCH_SATISFACTION_QUERYID", "ARG_DATA", "ARG_INIT_AI_PARAMS", "ARG_IS_AI_SEARCH_ALLOWED", "ARG_IS_INDEX_AVAILABLE", "ARG_IS_MODEL_DOWNLOADING", "ARG_IS_NEED_DOWNLOADMODEL", "ARG_METHOD", "ARG_STOP_AI_SEARCH_RESULT", "METHOD_AISEARCH_SATISFACTION", "METHOD_CHECK_INDEX_AVAILABLE", "METHOD_INIT_AISEARCH", "METHOD_IS_AI_SEARCH_ALLOWED", "METHOD_IS_MODEL_DOWNLOADING", "METHOD_IS_NEED_DOWNLOADMODEL", "METHOD_STOP_AT_SEARCH", "TAG", "common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: AIServiceProxy.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0013\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/oplus/dmp/sdk/connector/AIServiceProxy$StatedBundle;", "", "mState", "", "message", "", "(ILjava/lang/String;)V", "data", "Landroid/os/Bundle;", "getData", "()Landroid/os/Bundle;", "setData", "(Landroid/os/Bundle;)V", "isBundleOverSize", "", "()Z", "isSuccess", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "Companion", "common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class StatedBundle {
        public static final int BUNDLE_OVER_SIZE = 3;
        public static final Companion Companion = new Companion(null);
        private static final int OTHERS = 1;
        public static final int REMOTE_EXCEPTION = 2;
        public static final int SUCCESS = 0;
        private static final String TAG = "RusServiceProxy.StatedBundle";
        private Bundle data;
        private final int mState;
        private final String message;

        /* compiled from: AIServiceProxy.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/dmp/sdk/connector/AIServiceProxy$StatedBundle$Companion;", "", "()V", "BUNDLE_OVER_SIZE", "", "OTHERS", "REMOTE_EXCEPTION", "SUCCESS", "TAG", "", "common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
        IResponse<Bundle> requestWithStatus = this.mConnectorImpl.requestWithStatus(null, bundle);
        if (requestWithStatus.getBody() != null) {
            String message = requestWithStatus.getMessage();
            Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
            StatedBundle statedBundle = new StatedBundle(0, message);
            Bundle body = requestWithStatus.getBody();
            Intrinsics.checkNotNull(body);
            statedBundle.setData(body.getBundle("data"));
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

    private final boolean isBundleOverrunError(String str) {
        if (TextUtils.isEmpty(str) || !(StringsKt__StringsKt.contains$default(str, CommConstants.BUNDLE_OVERRUN_ERROR_MSG, false, 2, (Object) null))) {
            return false;
        }
        return true;
    }

    public final void aiSearchSatisfaction(String str, int i) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID);
        Bundle bundle = new Bundle();
        bundle.putString("method", METHOD_AISEARCH_SATISFACTION);
        bundle.putString(ARG_AISEARCH_SATISFACTION_QUERYID, str);
        bundle.putInt(ARG_AISEARCH_SATISFACTION_LIKE, i);
        callWithState(bundle);
    }

    public final Bundle call(Bundle bundle) {
        return this.mConnectorImpl.request(null, bundle);
    }

    public final boolean getIndexAvailable() {
        StatedBundle callWithState = callWithState(yn.a("method", METHOD_CHECK_INDEX_AVAILABLE));
        if (callWithState.isSuccess()) {
            Bundle data = callWithState.getData();
            Intrinsics.checkNotNull(data);
            return data.getBoolean(ARG_IS_INDEX_AVAILABLE);
        }
        Logger.e(TAG, lda.b("indexAvailable failed: ", callWithState.getMessage()), new Object[0]);
        return false;
    }

    public final boolean getStopAiSearch() {
        StatedBundle callWithState = callWithState(yn.a("method", METHOD_STOP_AT_SEARCH));
        if (callWithState.isSuccess()) {
            Bundle data = callWithState.getData();
            Intrinsics.checkNotNull(data);
            return data.getBoolean(ARG_STOP_AI_SEARCH_RESULT);
        }
        Logger.e(TAG, lda.b("stopAiSearch failed: ", callWithState.getMessage()), new Object[0]);
        return false;
    }

    public final void initAiSearch(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Bundle bundle2 = new Bundle();
        bundle2.putString("method", METHOD_INIT_AISEARCH);
        bundle2.putBundle(ARG_INIT_AI_PARAMS, bundle);
        callWithState(bundle2);
    }

    public final boolean isAiSearchSupported() {
        StatedBundle callWithState = callWithState(yn.a("method", "isAiSearchAllowed"));
        if (callWithState.isSuccess()) {
            Bundle data = callWithState.getData();
            Intrinsics.checkNotNull(data);
            return data.getBoolean("isAiSearchAllowed");
        }
        Logger.e(TAG, lda.b("isAiSearchSupported failed: ", callWithState.getMessage()), new Object[0]);
        return false;
    }

    public final boolean isModelDownloading() {
        StatedBundle callWithState = callWithState(yn.a("method", "isModelDownloading"));
        if (callWithState.isSuccess()) {
            Bundle data = callWithState.getData();
            Intrinsics.checkNotNull(data);
            return data.getBoolean("isModelDownloading");
        }
        Logger.e(TAG, lda.b("isModelDownloading failed: ", callWithState.getMessage()), new Object[0]);
        return false;
    }

    public final boolean isNeedDownloadModel() {
        StatedBundle callWithState = callWithState(yn.a("method", "isNeedDownloadModel"));
        if (callWithState.isSuccess()) {
            Bundle data = callWithState.getData();
            Intrinsics.checkNotNull(data);
            return data.getBoolean("isNeedDownloadModel");
        }
        Logger.e(TAG, lda.b("isAiSearchSupported failed: ", callWithState.getMessage()), new Object[0]);
        return false;
    }
}
