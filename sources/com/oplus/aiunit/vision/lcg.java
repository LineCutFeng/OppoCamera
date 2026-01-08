package com.oplus.aiunit.vision;

import com.oplus.aiunit.eraser.BuildConfig;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuRecycleActionRule.kt */
/* loaded from: classes8.dex */
public final class lcg extends Lambda implements Function1<BottomMenuHelper.g, Unit> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ kcg this$0;

    /* compiled from: PhotoMenuRecycleActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ Function0<Unit> $onDone;
        final /* synthetic */ kcg this$0;

        /* compiled from: PhotoMenuRecycleActionRule.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuRecycleActionRule$execute$2$1$1", f = "PhotoMenuRecycleActionRule.kt", i = {}, l = {BuildConfig.API_LEVEL}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.lcg$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0310a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ qlc $mediaItem;
            int label;
            final /* synthetic */ kcg this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0310a(kcg kcg, qlc qlc, Continuation<? super C0310a> continuation) {
                super(2, continuation);
                this.this$0 = kcg;
                this.$mediaItem = qlc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0310a(this.this$0, this.$mediaItem, continuation);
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
                return ((C0310a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(kcg kcg, Function0<Unit> function0, qlc qlc) {
            super(0);
            this.this$0 = kcg;
            this.$onDone = function0;
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0.c, Dispatchers.getIO(), null, new C0310a(this.this$0, this.$mediaItem, null), 2, null);
            this.this$0.q = null;
            this.$onDone.invoke();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lcg(kcg kcg, Function0<Unit> function0, qlc qlc) {
        super(1);
        this.this$0 = kcg;
        this.$onDone = function0;
        this.$mediaItem = qlc;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BottomMenuHelper.g gVar) {
        invoke(gVar);
        return Unit.INSTANCE;
    }

    public final void invoke(BottomMenuHelper.g gVar) {
        kcg kcg = this.this$0;
        kcg.q = gVar;
        if (gVar != null) {
            gVar.a(new a(kcg, this.$onDone, this.$mediaItem));
        }
    }
}
