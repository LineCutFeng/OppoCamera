package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: WatermarkEditingVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkEditingVM$waitRemoveWatermark$1$1", f = "WatermarkEditingVM.kt", i = {0}, l = {513}, m = "invokeSuspend", n = {"isFinished"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class yqn extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ jqi $arg;
    final /* synthetic */ int $strategyID;
    final /* synthetic */ xpa $this_apply;
    Object L$0;
    int label;
    final /* synthetic */ qqn this$0;

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<dy6, Boolean> {
        final /* synthetic */ j9a $removeWatermarkObserver;

        /* compiled from: WatermarkEditingVM.kt */
        /* renamed from: com.oplus.aiunit.vision.yqn$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0588a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isConsume;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0588a(boolean z) {
                super(0);
                this.$isConsume = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[waitRemoveWatermark] subscribeUntilConsumed isConsume:" + this.$isConsume;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(j9a j9a) {
            super(1);
            this.$removeWatermarkObserver = j9a;
        }

        public final Boolean invoke(dy6 dy6) {
            Intrinsics.checkNotNullParameter(dy6, "it");
            boolean a2 = this.$removeWatermarkObserver.a(dy6);
            kg8.c("WatermarkEditingVM", 3, new C0588a(a2));
            return Boolean.valueOf(a2);
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<ioa, Boolean> {
        final /* synthetic */ jqi $arg;
        final /* synthetic */ Ref.BooleanRef $isFinished;
        final /* synthetic */ j9a $removeWatermarkObserver;
        final /* synthetic */ int $strategyID;

        /* compiled from: WatermarkEditingVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ ioa $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ioa ioa) {
                super(0);
                this.$it = ioa;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[waitRemoveWatermark] main texture changed,texture=" + this.$it;
            }
        }

        /* compiled from: WatermarkEditingVM.kt */
        /* renamed from: com.oplus.aiunit.vision.yqn$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0589b extends Lambda implements Function0<String> {
            public static final C0589b INSTANCE = new C0589b();

            public C0589b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[waitRemoveWatermark] finished when texture return.";
            }
        }

        /* compiled from: WatermarkEditingVM.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ int $strategyID;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i) {
                super(0);
                this.$strategyID = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[waitRemoveWatermark] not Remove Watermark,strategyID=" + this.$strategyID;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(j9a j9a, Ref.BooleanRef booleanRef, jqi jqi, int i) {
            super(1);
            this.$removeWatermarkObserver = j9a;
            this.$isFinished = booleanRef;
            this.$arg = jqi;
            this.$strategyID = i;
        }

        public final Boolean invoke(ioa ioa) {
            boolean z;
            Intrinsics.checkNotNullParameter(ioa, "it");
            kg8.c("WatermarkEditingVM", 3, new a(ioa));
            if (this.$removeWatermarkObserver.b(ioa)) {
                z = true;
                if (!this.$isFinished.element) {
                    kg8.c("WatermarkEditingVM", 3, C0589b.INSTANCE);
                    this.$arg.b.invoke();
                    this.$isFinished.element = true;
                }
            } else {
                kg8.c("WatermarkEditingVM", 3, new c(this.$strategyID));
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[waitRemoveWatermark] finished because hasSubmit is false.";
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[waitRemoveWatermark] finished when fool proofing triggered.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yqn(qqn qqn, xpa xpa, jqi jqi, int i, Continuation<? super yqn> continuation) {
        super(2, continuation);
        this.this$0 = qqn;
        this.$this_apply = xpa;
        this.$arg = jqi;
        this.$strategyID = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new yqn(this.this$0, this.$this_apply, this.$arg, this.$strategyID, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            nqi nqi = new nqi(this.this$0.c);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            han.m(this.$this_apply, "Pipeline/EffectRequest", false, new a(nqi));
            han.m(this.$this_apply, "Pipeline/MainTexture", false, new b(nqi, booleanRef2, this.$arg, this.$strategyID));
            if (!this.this$0.o(true)) {
                if (!booleanRef2.element) {
                    kg8.H("WatermarkEditingVM", 3, c.INSTANCE);
                    this.$arg.b.invoke();
                    booleanRef2.element = true;
                }
                return Unit.INSTANCE;
            }
            this.L$0 = booleanRef2;
            this.label = 1;
            if (DelayKt.delay(500, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            booleanRef = booleanRef2;
        } else if (i == 1) {
            booleanRef = (Ref.BooleanRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!booleanRef.element) {
            kg8.c("WatermarkEditingVM", 3, d.INSTANCE);
            this.$arg.b.invoke();
            booleanRef.element = true;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((yqn) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
