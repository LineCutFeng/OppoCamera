package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.preview.d;
import com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AiLightingVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.ailighting.AiLightingVM$ensurePreviewAnimationEnd$2", f = "AiLightingVM.kt", i = {0}, l = {Const.CODE_LOAD_LIBRARY_FAIL}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nAiLightingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiLightingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailighting/AiLightingVM$ensurePreviewAnimationEnd$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,721:1\n314#2,11:722\n*S KotlinDebug\n*F\n+ 1 AiLightingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailighting/AiLightingVM$ensurePreviewAnimationEnd$2\n*L\n685#1:722,11\n*E\n"})
/* loaded from: classes10.dex */
public final class l80 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ d80 this$0;

    /* compiled from: AiLightingVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.ailighting.AiLightingVM$ensurePreviewAnimationEnd$2$1$1", f = "AiLightingVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CancellableContinuation<Unit> $continuation;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ d80 this$0;

        /* compiled from: AiLightingVM.kt */
        /* renamed from: com.oplus.aiunit.vision.l80$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0303a extends Lambda implements Function1<d, Boolean> {
            final /* synthetic */ CancellableContinuation<Unit> $continuation;
            final /* synthetic */ d80 this$0;

            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0303a(d80 d80, CancellableContinuation<? super Unit> cancellableContinuation) {
                super(1);
                this.this$0 = d80;
                this.$continuation = cancellableContinuation;
            }

            public final Boolean invoke(d dVar) {
                Intrinsics.checkNotNullParameter(dVar, "it");
                boolean z = true;
                if (this.this$0.f == 0 || !Intrinsics.areEqual(dVar, d.a.f14998a)) {
                    this.this$0.f++;
                    z = false;
                } else {
                    CancellableContinuation<Unit> cancellableContinuation = this.$continuation;
                    Result.Companion companion = Result.Companion;
                    cancellableContinuation.resumeWith(Result.m99constructorimpl(Unit.INSTANCE));
                }
                return Boolean.valueOf(z);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(d80 d80, CancellableContinuation<? super Unit> cancellableContinuation, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = d80;
            this.$continuation = cancellableContinuation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.this$0, this.$continuation, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Unit unit;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                d80 d80 = this.this$0;
                xpa xpa = d80.c;
                if (xpa != null) {
                    han.m(xpa, "PreviewVM/PreviewAnimationState", true, new C0303a(d80, this.$continuation));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    CancellableContinuation<Unit> cancellableContinuation = this.$continuation;
                    kg8.l("AiLightingVM", 3, "[ensureAnimationEnd] vmBus is null, check code", null);
                    Result.Companion companion = Result.Companion;
                    cancellableContinuation.resumeWith(Result.m99constructorimpl(Unit.INSTANCE));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l80(d80 d80, Continuation<? super l80> continuation) {
        super(2, continuation);
        this.this$0 = d80;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        l80 l80 = new l80(this.this$0, continuation);
        l80.L$0 = obj;
        return l80;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            d80 d80 = this.this$0;
            this.L$0 = coroutineScope;
            this.L$1 = d80;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new a(d80, cancellableContinuationImpl, null), 2, null);
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            d80 d802 = (d80) this.L$1;
            CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((l80) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
