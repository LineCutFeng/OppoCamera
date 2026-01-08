package com.oplus.gallery.business_lib.onetouchshare;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.hga;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nna;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OneTouchShareController.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController$registerShareEventOverLimit$1", f = "OneTouchShareController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $number;
    int label;
    final /* synthetic */ OneTouchShareController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(OneTouchShareController oneTouchShareController, int i, Continuation<? super a> continuation) {
        super(2, continuation);
        this.this$0 = oneTouchShareController;
        this.$number = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(this.this$0, this.$number, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Lifecycle.State state;
        Lifecycle.State state2;
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            OneTouchShareController oneTouchShareController = this.this$0;
            oneTouchShareController.j = null;
            int i = this.$number;
            OneTouchShareController.d dVar = oneTouchShareController.o;
            dVar.f13597a = 0;
            dVar.b = i;
            dVar.c = oneTouchShareController.i;
            Lifecycle f = oneTouchShareController.f();
            if (f != null) {
                state = f.getCurrentState();
            } else {
                state = null;
            }
            if (state != Lifecycle.State.RESUMED) {
                StringBuilder sb = new StringBuilder("[registerShareEventOverLimit] current=");
                Lifecycle f2 = this.this$0.f();
                if (f2 != null) {
                    state2 = f2.getCurrentState();
                } else {
                    state2 = null;
                }
                sb.append(state2);
                sb.append(' ');
                LifecycleOwner lifecycleOwner = this.this$0.f13595a;
                if (lifecycleOwner != null) {
                    str = lifecycleOwner.getClass().getSimpleName();
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(" is not RESUMED state, ignored!");
                kg8.K("OneTouchShareController", sb.toString(), null);
                return Unit.INSTANCE;
            }
            if (csd.b(37)) {
                OneTouchShareController oneTouchShareController2 = this.this$0;
                nna nna = oneTouchShareController2.h;
                if (nna != null) {
                    nna.C(oneTouchShareController2.o);
                }
            } else {
                OneTouchShareController oneTouchShareController3 = this.this$0;
                hga hga = oneTouchShareController3.f;
                if (hga != null) {
                    hga.C(oneTouchShareController3.o);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
