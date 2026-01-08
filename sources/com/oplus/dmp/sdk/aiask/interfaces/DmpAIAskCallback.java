package com.oplus.dmp.sdk.aiask.interfaces;

import android.os.Bundle;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.aiask.AIAskState;
import com.oplus.dmp.sdk.aiask.data.Reference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DmpAIAskCallback.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005H\u0016J\u001e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J \u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J\u001e\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0016¨\u0006\u0016"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/interfaces/DmpAIAskCallback;", "", "onAIAskStateChanged", "", "state", "Lcom/oplus/dmp/sdk/aiask/AIAskState;", "onReferenceResponse", AIAskManager.KEY_AI_SEARCH_QUERY_ID, "", "references", "", "Lcom/oplus/dmp/sdk/aiask/data/Reference;", "onResultResponse", "content", AIAskManager.KEY_AI_SEARCH_IS_COMPLETED, "", "onSnifferAiAskResult", "result", "Landroid/os/Bundle;", "needAiAsk", "onSuggestQueryResponse", "queries", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface DmpAIAskCallback {

    /* compiled from: DmpAIAskCallback.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static void onAIAskStateChanged(DmpAIAskCallback dmpAIAskCallback, AIAskState<?, ?> aIAskState) {
            Intrinsics.checkNotNullParameter(aIAskState, "state");
        }

        public static void onReferenceResponse(DmpAIAskCallback dmpAIAskCallback, String str, List<? extends Reference> list) {
            Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID);
            Intrinsics.checkNotNullParameter(list, "references");
        }

        public static void onResultResponse(DmpAIAskCallback dmpAIAskCallback, String str, String str2, boolean z) {
            Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID);
            Intrinsics.checkNotNullParameter(str2, "content");
        }

        public static void onSnifferAiAskResult(DmpAIAskCallback dmpAIAskCallback, String str, Bundle bundle, boolean z) {
            Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID);
            Intrinsics.checkNotNullParameter(bundle, "result");
        }

        public static void onSuggestQueryResponse(DmpAIAskCallback dmpAIAskCallback, String str, List<String> list) {
            Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID);
            Intrinsics.checkNotNullParameter(list, "queries");
        }
    }

    void onAIAskStateChanged(AIAskState<?, ?> aIAskState);

    void onReferenceResponse(String str, List<? extends Reference> list);

    void onResultResponse(String str, String str2, boolean z);

    void onSnifferAiAskResult(String str, Bundle bundle, boolean z);

    void onSuggestQueryResponse(String str, List<String> list);
}
