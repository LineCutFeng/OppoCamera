package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hd4;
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

/* compiled from: CollagePopoutDisturbanceAnimation.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.popout.animation.CollagePopoutDisturbanceAnimation$loadEngineAsync$2", f = "CollagePopoutDisturbanceAnimation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class kd4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ hd4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kd4(hd4 hd4, Continuation<? super kd4> continuation) {
        super(2, continuation);
        this.this$0 = hd4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new kd4(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            hd4 hd4 = this.this$0;
            si2 si2 = hd4.b;
            a aVar = new a(hd4);
            si2.getClass();
            Intrinsics.checkNotNullParameter(aVar, "listener");
            si2.h = aVar;
            si2.e();
            b5a b5a = si2.h;
            if (b5a != null) {
                b5a.onInit();
            }
            this.this$0.b.a(true, false);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((kd4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: CollagePopoutDisturbanceAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class a implements b5a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hd4 f6266a;

        /* compiled from: CollagePopoutDisturbanceAnimation.kt */
        /* renamed from: com.oplus.aiunit.vision.kd4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0290a extends Lambda implements Function0<String> {
            final /* synthetic */ hd4 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0290a(hd4 hd4) {
                super(0);
                this.this$0 = hd4;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[loadEngine.onLoaded] engine=" + this.this$0.b;
            }
        }

        /* compiled from: CollagePopoutDisturbanceAnimation.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.popout.animation.CollagePopoutDisturbanceAnimation$loadEngineAsync$2$1$onLoaded$2", f = "CollagePopoutDisturbanceAnimation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ hd4 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(hd4 hd4, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = hd4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.c("loadEngine.onLoaded");
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public a(hd4 hd4) {
            this.f6266a = hd4;
        }

        @Override // com.oplus.aiunit.vision.b5a
        public final void a() {
            hd4 hd4 = this.f6266a;
            kg8.c("CollagePopoutDisturbanceAnimation", 3, new C0290a(hd4));
            hd4.g.set(hd4.a.LOADED);
            Job unused = BuildersKt__Builders_commonKt.launch$default(hd4.f5024a, Dispatchers.getMain().getImmediate(), null, new b(hd4, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.b5a
        public final void b() {
        }

        @Override // com.oplus.aiunit.vision.b5a
        public final void c() {
        }

        @Override // com.oplus.aiunit.vision.b5a
        public final void onInit() {
        }

        @Override // com.oplus.aiunit.vision.b5a
        public final void onRenderQuit() {
        }

        @Override // com.oplus.aiunit.vision.b5a
        public final void onRenderStart() {
        }

        @Override // com.oplus.aiunit.vision.b5a
        public final void onStart() {
        }
    }
}
