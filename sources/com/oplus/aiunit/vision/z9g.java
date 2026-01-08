package com.oplus.aiunit.vision;

import androidx.lifecycle.ViewModelKt;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuGifActionRule.kt */
/* loaded from: classes8.dex */
public final class z9g extends Lambda implements Function0<Unit> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ gag this$0;

    /* compiled from: PhotoMenuGifActionRule.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuGifActionRule$doGifSynthesisEdit$2$1", f = "PhotoMenuGifActionRule.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ Function0<Unit> $onDone;
        int label;
        final /* synthetic */ gag this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gag gag, qlc qlc, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = gag;
            this.$mediaItem = qlc;
            this.$onDone = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$mediaItem, this.$onDone, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                gag gag = this.this$0;
                qlc qlc = this.$mediaItem;
                this.label = 1;
                obj = gag.s(gag, qlc, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gag.r((Map) obj, this.$onDone, this.this$0);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z9g(gag gag, qlc qlc, Function0<Unit> function0) {
        super(0);
        this.this$0 = gag;
        this.$mediaItem = qlc;
        this.$onDone = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.this$0.c), tfj.i(Dispatchers.INSTANCE), null, new a(this.this$0, this.$mediaItem, this.$onDone, null), 2, null);
    }
}
