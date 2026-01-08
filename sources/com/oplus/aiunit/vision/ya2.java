package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.api.ICloudSyncPageDM;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BottomMenuHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.helper.BottomMenuHelper$showSafeBoxConfirmDialog$1", f = "BottomMenuHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ya2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IntentSenderNotifier $intentSenderNotifier;
    final /* synthetic */ Function0<Unit> $onConfirmAction;
    final /* synthetic */ List<fue> $pathList;
    int label;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> $onConfirmAction;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0) {
            super(0);
            this.$onConfirmAction = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$onConfirmAction.invoke();
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Function0<Unit> $onConfirmAction;
        final /* synthetic */ List<fue> $pathList;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Function0<Unit> $onConfirmAction;
            final /* synthetic */ List<fue> $pathList;
            final /* synthetic */ BottomMenuHelper this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BottomMenuHelper bottomMenuHelper, List<fue> list, Function0<Unit> function0) {
                super(0);
                this.this$0 = bottomMenuHelper;
                this.$pathList = list;
                this.$onConfirmAction = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                BottomMenuHelper bottomMenuHelper = this.this$0;
                List<fue> list = this.$pathList;
                Function0<Unit> function0 = this.$onConfirmAction;
                Lazy<Integer> lazy = BottomMenuHelper.o;
                bottomMenuHelper.h0(list, function0);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BottomMenuHelper bottomMenuHelper, List<fue> list, Function0<Unit> function0) {
            super(1);
            this.this$0 = bottomMenuHelper;
            this.$pathList = list;
            this.$onConfirmAction = function0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            if (!z) {
                fw4.b(y41.f12395a, new a(this.this$0, this.$pathList, this.$onConfirmAction));
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ya2(BottomMenuHelper bottomMenuHelper, List<fue> list, IntentSenderNotifier intentSenderNotifier, Function0<Unit> function0, Continuation<? super ya2> continuation) {
        super(2, continuation);
        this.this$0 = bottomMenuHelper;
        this.$pathList = list;
        this.$intentSenderNotifier = intentSenderNotifier;
        this.$onConfirmAction = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ya2(this.this$0, this.$pathList, this.$intentSenderNotifier, this.$onConfirmAction, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList d = BottomMenuHelper.d(this.this$0, this.$pathList);
            ICloudSyncPageDM d2 = e01.d();
            IntentSenderNotifier intentSenderNotifier = this.$intentSenderNotifier;
            this.this$0.getClass();
            d2.a(intentSenderNotifier, BottomMenuHelper.g0(d), new a(this.$onConfirmAction), new b(this.this$0, this.$pathList, this.$onConfirmAction));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ya2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
