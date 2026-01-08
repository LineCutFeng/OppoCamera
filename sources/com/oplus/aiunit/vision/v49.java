package com.oplus.aiunit.vision;

import android.content.Context;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsSize;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifSynthesisSpecificationChecker.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker$checkOliveVideo$checkOliveVideoCost$1$videoInfo$1", f = "GifSynthesisSpecificationChecker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class v49 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ tt7 $tmpFile;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v49(Context context, tt7 tt7, Continuation<? super v49> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$tmpFile = tt7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new v49(this.$context, this.$tmpFile, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            GifSynthesisSpecificationChecker gifSynthesisSpecificationChecker = GifSynthesisSpecificationChecker.f13557a;
            Context context = this.$context;
            String f = this.$tmpFile.f();
            Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
            gifSynthesisSpecificationChecker.getClass();
            rpc rpc = rpc.f9565a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            NvsStreamingContext a2 = rpc.a(applicationContext, "GifSynthesisSpecificationChecker");
            if (a2 == null) {
                return "[initVideoEngine] nvsContext create failed.";
            }
            try {
                NvsAVFileInfo aVFileInfo = a2.getAVFileInfo(f, 1);
                if (aVFileInfo == null) {
                    str = "getVideoInfo failed from: " + f;
                } else if (aVFileInfo.getDuration() <= 0) {
                    str = "invalid video duration: " + aVFileInfo.getDuration();
                } else if (aVFileInfo.getVideoStreamCount() <= 0) {
                    str = "invalid video stream count: " + aVFileInfo.getVideoStreamCount();
                } else {
                    NvsSize videoStreamDimension = aVFileInfo.getVideoStreamDimension(0);
                    if (videoStreamDimension == null || videoStreamDimension.width <= 0 || videoStreamDimension.height <= 0) {
                        str = "invalid video size: " + videoStreamDimension;
                    } else {
                        rpc.b("GifSynthesisSpecificationChecker");
                        return null;
                    }
                }
                rpc.b("GifSynthesisSpecificationChecker");
                return str;
            } catch (Throwable th) {
                rpc.f9565a.b("GifSynthesisSpecificationChecker");
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((v49) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
