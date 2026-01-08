package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuEncryptActionRule.kt */
/* loaded from: classes8.dex */
public final class b9g extends Lambda implements Function0<Unit> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ c9g this$0;

    /* compiled from: PhotoMenuEncryptActionRule.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuEncryptActionRule$execute$3$1", f = "PhotoMenuEncryptActionRule.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ qlc $mediaItem;
        int label;
        final /* synthetic */ c9g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(c9g c9g, qlc qlc, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = c9g;
            this.$mediaItem = qlc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$mediaItem, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                j H = this.this$0.c.H();
                qlc qlc = this.$mediaItem;
                this.label = 1;
                if (H.x(qlc) == coroutine_suspended) {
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
    public b9g(c9g c9g, qlc qlc, Function0<Unit> function0) {
        super(0);
        this.this$0 = c9g;
        this.$mediaItem = qlc;
        this.$onDone = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        c9g c9g = this.this$0;
        BottomMenuHelper bottomMenuHelper = c9g.m;
        Context context = c9g.l.getContext();
        Lifecycle lifecycle = this.this$0.l.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        qlc B = vlc.B(this.$mediaItem);
        BottomMenuHelper.C(bottomMenuHelper, context, lifecycle, B != null ? B.b : null, this.this$0.h(), null, 16);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0.c, Dispatchers.getIO(), null, new a(this.this$0, this.$mediaItem, null), 2, null);
        this.$onDone.invoke();
    }
}
