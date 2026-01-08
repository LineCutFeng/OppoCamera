package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OliveSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection$setVideoBitmap$1", f = "OliveSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nOliveSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveSection$setVideoBitmap$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1906:1\n1#2:1907\n*E\n"})
/* loaded from: classes10.dex */
public final class e2e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $timeMs;
    int label;
    final /* synthetic */ OliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e2e(long j, OliveSection oliveSection, Continuation<? super e2e> continuation) {
        super(2, continuation);
        this.$timeMs = j;
        this.this$0 = oliveSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e2e(this.$timeMs, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Long boxLong = Boxing.boxLong(this.$timeMs);
            long j = this.$timeMs;
            boxLong.longValue();
            if (j >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                boxLong = null;
            }
            if (boxLong != null) {
                OliveSection oliveSection = this.this$0;
                long j2 = this.$timeMs;
                long longValue = boxLong.longValue();
                oliveSection.D = true;
                long b = oliveSection.B0().b(longValue, oliveSection.E);
                if (b != j2) {
                    han.e(oliveSection.j, "OliveVM/UpdateFixedSlidingTimeStamp", Boxing.boxLong(b));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((e2e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
