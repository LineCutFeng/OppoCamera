package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.hdr.g;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MultiBrightenAreaScheduler.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaScheduler$assignSessionIndexWhenSessionOpen$2", f = "MultiBrightenAreaScheduler.kt", i = {}, l = {666}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class vad extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ xe2 $session;
    int label;
    final /* synthetic */ g this$0;

    /* compiled from: MultiBrightenAreaScheduler.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11166a;

        static {
            int[] iArr = new int[IBrightenSession.ChannelState.values().length];
            try {
                iArr[IBrightenSession.ChannelState.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f11166a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vad(g gVar, xe2 xe2, Function0<Unit> function0, Continuation<? super vad> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
        this.$session = xe2;
        this.$callback = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new vad(this.this$0, this.$session, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("MultiBrightenAreaScheduler.assignSessionIndexWhenSessionOpen.LHDR_PHOTO_PAGE");
            IBrightenSession.ChannelState a2 = this.this$0.a(this.$session);
            if (a.f11166a[a2.ordinal()] == 1) {
                kg8.e("MultiBrightenAreaScheduler", "Session " + this.$session + " current channel state is " + a2 + " when assign index.", null);
                ze2 ze2 = this.this$0.e;
                int i2 = this.$session.h;
                this.label = 1;
                obj = ze2.c(i2, true, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                kg8.A("MultiBrightenAreaScheduler", "Current state is " + a2 + ", will assign index when session presented.");
                this.$callback.invoke();
                qi8.g();
                return Unit.INSTANCE;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.$session.e = ((Number) obj).intValue();
        this.$callback.invoke();
        qi8.g();
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((vad) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
