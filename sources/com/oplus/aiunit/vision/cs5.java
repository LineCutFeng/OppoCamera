package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.preview.d;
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
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DoodleVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleVM$ensureAnimationEnd$2", f = "DoodleVM.kt", i = {0}, l = {374}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nDoodleVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DoodleVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/doodle/DoodleVM$ensureAnimationEnd$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,373:1\n314#2,11:374\n*S KotlinDebug\n*F\n+ 1 DoodleVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/doodle/DoodleVM$ensureAnimationEnd$2\n*L\n197#1:374,11\n*E\n"})
/* loaded from: classes10.dex */
public final class cs5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ur5 this$0;

    /* compiled from: DoodleVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<d, Boolean> {
        final /* synthetic */ CancellableContinuation<Unit> $continuation;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CancellableContinuation<? super Unit> cancellableContinuation) {
            super(1);
            this.$continuation = cancellableContinuation;
        }

        public final Boolean invoke(d dVar) {
            boolean z;
            Intrinsics.checkNotNullParameter(dVar, "it");
            if (Intrinsics.areEqual(dVar, d.a.f14998a)) {
                CancellableContinuation<Unit> cancellableContinuation = this.$continuation;
                Result.Companion companion = Result.Companion;
                cancellableContinuation.resumeWith(Result.m99constructorimpl(Unit.INSTANCE));
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cs5(ur5 ur5, Continuation<? super cs5> continuation) {
        super(2, continuation);
        this.this$0 = ur5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        cs5 cs5 = new cs5(this.this$0, continuation);
        cs5.L$0 = obj;
        return cs5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ur5 ur5 = this.this$0;
            this.L$0 = (CoroutineScope) this.L$0;
            this.L$1 = ur5;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            xpa xpa = ur5.c;
            if (xpa != null) {
                han.m(xpa, "PreviewVM/PreviewAnimationState", true, new a(cancellableContinuationImpl));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.l("DoodleVM", 3, "[ensureAnimationEnd] vmBus is null, check code", null);
                Result.Companion companion = Result.Companion;
                cancellableContinuationImpl.resumeWith(Result.m99constructorimpl(Unit.INSTANCE));
            }
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ur5 ur52 = (ur5) this.L$1;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((cs5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
