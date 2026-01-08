package com.oplus.aiunit.meowai.client;

import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.meowai.client.PicGenieClient;
import com.oplus.aiunit.meowai.result.ImageSuggestionResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/oplus/aiunit/meowai/client/PicGenieClient$SuggestProcessAction$run$1", "Lcom/oplus/aiunit/core/callback/IAIMessenger$Stub;", "send", "", "framePackage", "Lcom/oplus/aiunit/core/FramePackage;", "Detector_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PicGenieClient$SuggestProcessAction$run$1 extends IAIMessenger.Stub {
    final /* synthetic */ PicGenieClient.SuggestProcessAction this$0;

    public PicGenieClient$SuggestProcessAction$run$1(PicGenieClient.SuggestProcessAction suggestProcessAction) {
        this.this$0 = suggestProcessAction;
    }

    @Override // com.oplus.aiunit.core.callback.IAIMessenger
    public int send(FramePackage framePackage) {
        Intrinsics.checkNotNullParameter(framePackage, "framePackage");
        PicGenieClient.SuggestCallback callback = this.this$0.getCallback();
        if (callback != null) {
            ImageSuggestionResult.Companion companion = ImageSuggestionResult.Companion;
            String paramStr = framePackage.getParamStr("package::json_result");
            Intrinsics.checkNotNullExpressionValue(paramStr, "framePackage.getParamStr…Package.JSON_RESULT_NAME)");
            callback.onComplete(0, companion.fromJson(paramStr));
        }
        return ErrorCode.kErrorNone.value();
    }
}
