package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class nak extends Lambda implements Function1<Pair<? extends Intent, ? extends Bundle>, Unit> {
    final /* synthetic */ BaseActivity $activity;
    final /* synthetic */ ShareViewBinding this$0;

    /* compiled from: ShareViewBinding.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharepage.view.ShareViewBinding$initShareUIEventObserve$1$11$1", f = "ShareViewBinding.kt", i = {}, l = {448}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseActivity $activity;
        final /* synthetic */ Pair<Intent, Bundle> $it;
        int label;
        final /* synthetic */ ShareViewBinding this$0;

        /* compiled from: ShareViewBinding.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharepage.view.ShareViewBinding$initShareUIEventObserve$1$11$1$1", f = "ShareViewBinding.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.nak$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0348a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ BaseActivity $activity;
            int label;
            final /* synthetic */ ShareViewBinding this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0348a(ShareViewBinding shareViewBinding, BaseActivity baseActivity, Continuation<? super C0348a> continuation) {
                super(2, continuation);
                this.this$0 = shareViewBinding;
                this.$activity = baseActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0348a(this.this$0, this.$activity, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    ShareViewBinding.c(this.this$0, this.$activity);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0348a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.Pair<? extends android.content.Intent, android.os.Bundle> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseActivity baseActivity, Pair<? extends Intent, Bundle> pair, ShareViewBinding shareViewBinding, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$activity = baseActivity;
            this.$it = pair;
            this.this$0 = shareViewBinding;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$activity, this.$it, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                yt4.e(this.$activity, this.$it.getFirst(), this.$it.getSecond());
                MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                C0348a aVar = new C0348a(this.this$0, this.$activity, null);
                this.label = 1;
                if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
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
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nak(BaseActivity baseActivity, ShareViewBinding shareViewBinding) {
        super(1);
        this.$activity = baseActivity;
        this.this$0 = shareViewBinding;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Intent, ? extends Bundle> pair) {
        invoke((Pair<? extends Intent, Bundle>) pair);
        return Unit.INSTANCE;
    }

    public final void invoke(Pair<? extends Intent, Bundle> pair) {
        if (!yt4.a(this.$activity)) {
            if (bi8.i0() || bi8.h0()) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.$activity), tfj.f(Dispatchers.INSTANCE), null, new a(this.$activity, pair, this.this$0, null), 2, null);
                return;
            }
            yt4.e(this.$activity, (Intent) pair.getFirst(), pair.getSecond());
            ShareViewBinding.c(this.this$0, this.$activity);
        }
    }
}
