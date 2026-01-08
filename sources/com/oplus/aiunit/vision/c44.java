package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.l0l;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: SolutionManager.kt */
@DebugMetadata(c = "com.oplus.gallery.cobox.solutions.CoBoxSolutionManager$applySolution$1$1", f = "SolutionManager.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class c44 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ szk $mightDecodedSolution;
    int label;
    final /* synthetic */ g44 this$0;

    /* compiled from: SolutionManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.cobox.solutions.CoBoxSolutionManager$applySolution$1$1$2", f = "SolutionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ szk $mightDecodedSolution;
        int label;
        final /* synthetic */ g44 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(g44 g44, szk szk, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = g44;
            this.$mightDecodedSolution = szk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$mightDecodedSolution, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                m44 m44 = this.this$0.c;
                szk szk = this.$mightDecodedSolution;
                m44.getClass();
                Intrinsics.checkNotNullParameter(szk, "solution");
                m44.c.invoke(szk);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c44(szk szk, g44 g44, Continuation<? super c44> continuation) {
        super(2, continuation);
        this.$mightDecodedSolution = szk;
        this.this$0 = g44;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c44(this.$mightDecodedSolution, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            szk szk = this.$mightDecodedSolution;
            if (szk instanceof ugl) {
                Map<l0l.a, Function0<e0l>> map = i0l.f5310a;
                Context context = this.this$0.f4410a.getContext();
                szk szk2 = this.$mightDecodedSolution;
                Uri uri = ((ugl) szk2).f10803a;
                Uri a2 = szk2.a();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uri, "workspace");
                Intrinsics.checkNotNullParameter(a2, "uri");
                szk szk3 = (szk) new l0l().a(context, a2, new g0l(uri));
                szk szk4 = this.$mightDecodedSolution;
                g44 g44 = this.this$0;
                if (szk3 instanceof nhi) {
                    ugl ugl = (ugl) szk4;
                    df5 df5 = new df5(ugl, (nhi) szk3);
                    h44 h44 = g44.b;
                    h44.getClass();
                    Intrinsics.checkNotNullParameter(ugl, "summarySolution");
                    Intrinsics.checkNotNullParameter(df5, "detailSolution");
                    synchronized (h44.e) {
                        h44.e.put(ugl, df5);
                        Unit unit = Unit.INSTANCE;
                    }
                    m44 m44 = g44.c;
                    m44.getClass();
                    Intrinsics.checkNotNullParameter(df5, "solution");
                    m44.c.invoke(df5);
                } else {
                    throw new RuntimeException("The output MUST be a RecordsSolution from SolutionsFactory.decodeSolution(), check the implementation of the Solution Decoder");
                }
            } else if (szk instanceof df5) {
                MainCoroutineDispatcher B = this.this$0.d.B();
                a aVar = new a(this.this$0, this.$mightDecodedSolution, null);
                this.label = 1;
                if (BuildersKt.withContext(B, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((c44) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
