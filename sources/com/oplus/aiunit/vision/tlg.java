package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoPageTransitionAdapter.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.transition.adapter.PhotoPageTransitionAdapter$createTransitionThumbnailAdapter$1$3", f = "PhotoPageTransitionAdapter.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class tlg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ o6f $adapter;
    final /* synthetic */ Rect $focusItemRect;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ plg this$0;

    /* compiled from: PhotoPageTransitionAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CoroutineScope f10405a;
        public final /* synthetic */ plg b;
        public final /* synthetic */ Rect c;
        public final /* synthetic */ o6f d;

        public a(CoroutineScope coroutineScope, plg plg, Rect rect, o6f o6f) {
            this.f10405a = coroutineScope;
            this.b = plg;
            this.c = rect;
            this.d = o6f;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            jj5 jj5 = (jj5) obj;
            qi8.c(rlg.INSTANCE, new slg(this.b, this.c, this.d));
            CoroutineScopeKt.cancel$default(this.f10405a, null, 1, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tlg(plg plg, Rect rect, o6f o6f, Continuation<? super tlg> continuation) {
        super(2, continuation);
        this.this$0 = plg;
        this.$focusItemRect = rect;
        this.$adapter = o6f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        tlg tlg = new tlg(this.this$0, this.$focusItemRect, this.$adapter, continuation);
        tlg.L$0 = obj;
        return tlg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<jj5> mutableStateFlow = this.this$0.E().H().f;
            a aVar = new a((CoroutineScope) this.L$0, this.this$0, this.$focusItemRect, this.$adapter);
            this.label = 1;
            if (u38.b(mutableStateFlow, aVar, this) == coroutine_suspended) {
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
        return ((tlg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
