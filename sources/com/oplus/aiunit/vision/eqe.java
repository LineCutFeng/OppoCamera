package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.pi;
import com.oplus.gallery.sharepage.sendbyapp.PagerSendByAppsFragment;
import com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PagerSendByAppsFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyapp.PagerSendByAppsFragment$initAIWidgets$1", f = "PagerSendByAppsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class eqe extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PagerSendByAppsFragment this$0;

    /* compiled from: PagerSendByAppsFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a implements pi.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PagerSendByAppsFragment f3803a;

        public a(PagerSendByAppsFragment pagerSendByAppsFragment) {
            this.f3803a = pagerSendByAppsFragment;
        }

        @Override // com.oplus.aiunit.vision.pi.a
        public final void a() {
            SendByAppsFragment.N2(this.f3803a);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eqe(PagerSendByAppsFragment pagerSendByAppsFragment, Continuation<? super eqe> continuation) {
        super(2, continuation);
        this.this$0 = pagerSendByAppsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new eqe(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!pi.b()) {
                return Unit.INSTANCE;
            }
            Context context = this.this$0.getContext();
            if (context != null) {
                PagerSendByAppsFragment pagerSendByAppsFragment = this.this$0;
                pi.c(context, pagerSendByAppsFragment.F, new a(pagerSendByAppsFragment));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((eqe) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
