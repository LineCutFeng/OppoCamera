package com.oplus.dmp.sdk.aiask;

import android.os.Bundle;
import com.oplus.dmp.sdk.aiask.data.Reference;
import com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DmpCheckStateResponseCallback.kt */
@Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005H\u0016J\u001e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J \u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J\u001e\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0016¨\u0006\u0016"}, d2 = {"com/oplus/dmp/sdk/aiask/DmpCheckStateResponseCallback$dummyDmpAIAskCallback$1", "Lcom/oplus/dmp/sdk/aiask/interfaces/DmpAIAskCallback;", "onAIAskStateChanged", "", "state", "Lcom/oplus/dmp/sdk/aiask/AIAskState;", "onReferenceResponse", AIAskManager.KEY_AI_SEARCH_QUERY_ID, "", "references", "", "Lcom/oplus/dmp/sdk/aiask/data/Reference;", "onResultResponse", "content", AIAskManager.KEY_AI_SEARCH_IS_COMPLETED, "", "onSnifferAiAskResult", "result", "Landroid/os/Bundle;", "needAiAsk", "onSuggestQueryResponse", "queries", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DmpCheckStateResponseCallback$dummyDmpAIAskCallback$1 implements DmpAIAskCallback {
    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback
    public void onAIAskStateChanged(AIAskState<?, ?> aIAskState) {
        Intrinsics.checkNotNullParameter(aIAskState, "state");
        Logger.d(DmpCheckStateResponseCallback.TAG, "dummy->onAIAskStateChanged:" + aIAskState, new Object[0]);
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback
    public void onReferenceResponse(String str, List<? extends Reference> list) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID);
        Intrinsics.checkNotNullParameter(list, "references");
        Logger.d(DmpCheckStateResponseCallback.TAG, "dummy->onReferenceResponse:" + str + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + list, new Object[0]);
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback
    public void onResultResponse(String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID);
        Intrinsics.checkNotNullParameter(str2, "content");
        Logger.d(DmpCheckStateResponseCallback.TAG, "dummy->onResultResponse:" + str + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + str2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + z, new Object[0]);
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback
    public void onSnifferAiAskResult(String str, Bundle bundle, boolean z) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID);
        Intrinsics.checkNotNullParameter(bundle, "result");
        Logger.d(DmpCheckStateResponseCallback.TAG, "dummy->onSuggestQueryResponse:" + bundle + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + z, new Object[0]);
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback
    public void onSuggestQueryResponse(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID);
        Intrinsics.checkNotNullParameter(list, "queries");
        Logger.d(DmpCheckStateResponseCallback.TAG, "dummy->onSuggestQueryResponse:" + str + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + list, new Object[0]);
    }
}
