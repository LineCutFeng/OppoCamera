package com.oplus.tbluniformeditor.plugins.aicomposition;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.eraser.client.AICompositionCallback;
import com.oplus.aiunit.eraser.client.AICompositionClient;
import com.oplus.aiunit.eraser.data.AICompositionResult;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.t6d;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.utils.Constants;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiCompositionAlgoImpl.kt */
@Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"com/oplus/tbluniformeditor/plugins/aicomposition/AiCompositionAlgoImpl$algoClientWrapper$1", "", "aiCompositionClient", "Lcom/oplus/aiunit/eraser/client/AICompositionClient;", "process", "", "bitmap", "Landroid/graphics/Bitmap;", "tiltVersion", "", "tiltXEnable", "tiltYEnable", Constants.METHOD_CALLBACK, "Lcom/oplus/aiunit/eraser/client/AICompositionCallback;", Action.LIFE_CIRCLE_VALUE_STOP, "", "libaicompositionplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class AiCompositionAlgoImpl$algoClientWrapper$1 {
    private final AICompositionClient aiCompositionClient;
    final /* synthetic */ AiCompositionAlgoImpl this$0;

    public AiCompositionAlgoImpl$algoClientWrapper$1(AiCompositionAlgoImpl aiCompositionAlgoImpl) {
        this.this$0 = aiCompositionAlgoImpl;
        this.aiCompositionClient = new AICompositionClient(aiCompositionAlgoImpl.mContext.getContext());
    }

    public static final void process$lambda$1$lambda$0(AtomicBoolean atomicBoolean, AICompositionCallback aICompositionCallback, AICompositionResult aICompositionResult) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "$resultCallBackCalled");
        if (!atomicBoolean.getAndSet(true)) {
            String str = AiCompositionAlgoImpl.TAG;
            cj0.c(str, "process.onComposeResult.2 = " + aICompositionResult);
            if (aICompositionCallback != null) {
                aICompositionCallback.onComposeResult(aICompositionResult);
                return;
            }
            return;
        }
        String str2 = AiCompositionAlgoImpl.TAG;
        cj0.m(str2, "process.onComposeResult pass duplicated callback!! result = " + aICompositionResult, null);
    }

    public final boolean process(Bitmap bitmap, int i, boolean z, boolean z2, AICompositionCallback aICompositionCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        try {
            Result.Companion companion = Result.Companion;
            ErrorCode process = this.aiCompositionClient.process(bitmap, new t6d(atomicBoolean, aICompositionCallback), i, z, z2);
            Intrinsics.checkNotNullExpressionValue(process, "aiCompositionClient.proc…YEnable\n                )");
            String str = AiCompositionAlgoImpl.TAG;
            cj0.c(str, "process.ret.errorCode = " + process);
            if (ErrorCode.kErrorNone == process) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Object r0 = Result.m99constructorimpl(ResultKt.createFailure(th));
            AiCompositionAlgoImpl aiCompositionAlgoImpl = this.this$0;
            Throwable r02 = Result.m102exceptionOrNullimpl(r0);
            if (r02 != null) {
                String str2 = AiCompositionAlgoImpl.TAG;
                cj0.f(str2, "process.Exception! = " + r02, r02);
                if (!atomicBoolean.getAndSet(true) && aICompositionCallback != null) {
                    aICompositionCallback.onComposeResult(aiCompositionAlgoImpl.newAiCompositionResult(ErrorCode.UNKNOWN));
                }
            }
            return false;
        }
    }

    public final void stop() {
        this.aiCompositionClient.stop();
    }
}
