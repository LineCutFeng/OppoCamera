package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.hdr.g;
import com.oplus.gallery.framework.abilities.hardware.localhdr.LocalHdrDecision;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MultiBrightenAreaScheduler.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaScheduler$destroyDecision$1", f = "MultiBrightenAreaScheduler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class zad extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ g this$0;

    /* compiled from: MultiBrightenAreaScheduler.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "destroyDecision";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zad(g gVar, Continuation<? super zad> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new zad(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("MultiBrightenAreaScheduler.destroyDecision");
            g gVar = this.this$0;
            gVar.getClass();
            kg8.i("MultiBrightenAreaScheduler", new abd(gVar), 2);
            if (gVar.d.size() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kg8.i("MultiBrightenAreaScheduler", a.INSTANCE, 2);
                ((LocalHdrDecision) this.this$0.g.getValue()).b();
            }
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((zad) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
