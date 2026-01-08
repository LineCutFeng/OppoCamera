package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoFuncViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.funcRecommend.PhotoFuncViewModel$checkShowOliveSlowMotionRecommend$isSlowMotion$1", f = "PhotoFuncViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class usf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ qlc $mediaItem;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public usf(qlc qlc, Continuation<? super usf> continuation) {
        super(2, continuation);
        this.$mediaItem = qlc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new usf(this.$mediaItem, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Pair pair;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String w = this.$mediaItem.w();
            Uri f = vlc.f(this.$mediaItem);
            if (w != null) {
                Intrinsics.checkNotNullParameter(w, "filePath");
                npd b = new xod(new tv7(w)).b();
                if (b != null) {
                    i0d i0d = b.h;
                    if (i0d == null || (pair = TuplesKt.to(Long.valueOf(i0d.b), Long.valueOf(i0d.c))) == null) {
                        pair = new Pair(null, null);
                    }
                    z = Intrinsics.areEqual(lie.a(emc.a(f, (Long) pair.component1(), (Long) pair.component2())).get("com.oplus.variable_speed_video"), "1");
                    return Boxing.boxBoolean(z);
                }
            }
            z = false;
            return Boxing.boxBoolean(z);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((usf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
