package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.ailogo.c;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AILogoVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.ailogo.AILogoVM$emitAILogoRecord$2$1", f = "AILogoVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class af extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Float $alpha;
    final /* synthetic */ Continuation<Unit> $continuation;
    final /* synthetic */ r52 $overlapTexture;
    int label;
    final /* synthetic */ c this$0;

    /* compiled from: AILogoVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Continuation<Unit> $continuation;
        final /* synthetic */ r52 $overlapTexture;
        final /* synthetic */ c this$0;

        /* compiled from: AILogoVM.kt */
        /* renamed from: com.oplus.aiunit.vision.af$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class RunnableC0090a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ r52 f1903a;

            public RunnableC0090a(r52 r52) {
                this.f1903a = r52;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f1903a.a();
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.coroutines.Continuation<? super kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, Continuation<? super Unit> continuation, r52 r52) {
            super(0);
            this.this$0 = cVar;
            this.$continuation = continuation;
            this.$overlapTexture = r52;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.f9810a.B(new RunnableC0090a(this.$overlapTexture));
            Continuation<Unit> continuation = this.$continuation;
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.m99constructorimpl(Unit.INSTANCE));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.coroutines.Continuation<? super kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public af(c cVar, r52 r52, Float f, Continuation<? super Unit> continuation, Continuation<? super af> continuation2) {
        super(2, continuation2);
        this.this$0 = cVar;
        this.$overlapTexture = r52;
        this.$alpha = f;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new af(this.this$0, this.$overlapTexture, this.$alpha, this.$continuation, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.d(new xe(this.$overlapTexture.getTextureId(), this.$alpha), OperatingType.RECORD_AND_EFFECT, null, new a(this.this$0, this.$continuation, this.$overlapTexture));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((af) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
