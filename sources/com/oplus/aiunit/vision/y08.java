package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Lazy;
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

/* compiled from: FilterTracker.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.track.FilterTracker$trackFilterEvent$2", f = "FilterTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class y08 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $count;
    final /* synthetic */ int $opt;
    final /* synthetic */ String $param;
    int label;

    /* compiled from: FilterTracker.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ int $count;
        final /* synthetic */ int $opt;
        final /* synthetic */ String $param;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2, String str) {
            super(1);
            this.$count = i;
            this.$opt = i2;
            this.$param = str;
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
            singleTrack.putProperty(GalleryOpenProvider.COLUMN_COUNT, Integer.valueOf(this.$count));
            singleTrack.putProperty("opt", Integer.valueOf(this.$opt));
            singleTrack.putProperty("param", this.$param);
            singleTrack.save();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y08(int i, int i2, String str, Continuation<? super y08> continuation) {
        super(2, continuation);
        this.$count = i;
        this.$opt = i2;
        this.$param = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new y08(this.$count, this.$opt, this.$param, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = x08.f11920a;
            ynm.c(kom.b, "2006025021", "2006025", null, false, new a(this.$count, this.$opt, this.$param), 12);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((y08) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
