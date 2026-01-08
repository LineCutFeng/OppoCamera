package com.oplus.tbluniformeditor.plugins.transformcpu.engine;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TransformEngine.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.transformcpu.engine.TransformEngine$performTransform$1$1", f = "TransformEngine.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_AC3}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class TransformEngine$performTransform$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Paint $paint;
    final /* synthetic */ TransformSource $source;
    final /* synthetic */ Canvas $this_withClip;
    int label;
    final /* synthetic */ TransformEngine this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TransformEngine$performTransform$1$1(TransformEngine transformEngine, Canvas canvas, TransformSource transformSource, Paint paint, Continuation<? super TransformEngine$performTransform$1$1> continuation) {
        super(2, continuation);
        this.this$0 = transformEngine;
        this.$this_withClip = canvas;
        this.$source = transformSource;
        this.$paint = paint;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransformEngine$performTransform$1$1(this.this$0, this.$this_withClip, this.$source, this.$paint, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TransformEngine transformEngine = this.this$0;
            Canvas canvas = this.$this_withClip;
            Bitmap image = this.$source.getImage();
            Paint paint = this.$paint;
            this.label = 1;
            if (TransformEngine.access$drawBitmapInTiles(transformEngine, canvas, image, paint, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TransformEngine$performTransform$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
