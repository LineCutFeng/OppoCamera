package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CommonEditorTracker.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.track.CommonEditorTracker$trackExitEvent$1", f = "CommonEditorTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class em4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ tm4 $commonTrackInfo;
    int label;

    /* compiled from: CommonEditorTracker.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ tm4 $commonTrackInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(tm4 tm4) {
            super(1);
            this.$commonTrackInfo = tm4;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
            invoke(singleTrack);
            return Unit.INSTANCE;
        }

        public final void invoke(SingleTrack singleTrack) {
            Intrinsics.checkNotNullParameter(singleTrack, "singleTrack");
            singleTrack.putProperty("path", this.$commonTrackInfo.f10415a);
            singleTrack.putProperty("type", Integer.valueOf(this.$commonTrackInfo.b));
            singleTrack.putProperty("time", this.$commonTrackInfo.c);
            singleTrack.putProperty("wh", this.$commonTrackInfo.d);
            singleTrack.putProperty("adjust", this.$commonTrackInfo.e);
            singleTrack.putProperty("stack", this.$commonTrackInfo.f);
            singleTrack.putProperty("consume", this.$commonTrackInfo.g);
            singleTrack.putProperty("exit", Integer.valueOf(this.$commonTrackInfo.h));
            singleTrack.putProperty("entrance", gm4.f4647a);
            singleTrack.putProperty("label", this.$commonTrackInfo.i);
            singleTrack.putProperty("secFuncSave", this.$commonTrackInfo.j);
            singleTrack.save();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public em4(tm4 tm4, Continuation<? super em4> continuation) {
        super(2, continuation);
        this.$commonTrackInfo = tm4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new em4(this.$commonTrackInfo, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ynm.c(kom.b, "2006025001", "2006025", null, false, new a(this.$commonTrackInfo), 12);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((em4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
