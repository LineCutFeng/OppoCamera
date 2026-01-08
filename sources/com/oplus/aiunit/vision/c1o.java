package com.oplus.aiunit.vision;

import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* compiled from: WatermarkVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkVM$notifyClickedPrivacyDialogPositiveBtn$2", f = "WatermarkVM.kt", i = {}, l = {1060}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class c1o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ z0o this$0;

    /* compiled from: WatermarkVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkVM$notifyClickedPrivacyDialogPositiveBtn$2$location$1", f = "WatermarkVM.kt", i = {}, l = {1058}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends con, ? extends String>>, Object> {
        int label;
        final /* synthetic */ z0o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(z0o z0o, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = z0o;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends con, ? extends String>> continuation) {
            return invoke(coroutineScope, (Continuation<? super Pair<? extends con, String>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            double[] dArr;
            opn opn;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                z0o z0o = this.this$0;
                this.label = 1;
                int i2 = z0o.D;
                z0o.getClass();
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                jsn jsn = z0o.g;
                if (jsn == null || (opn = jsn.e) == null || (dArr = opn.f) == null) {
                    dArr = new double[]{Double.NaN, Double.NaN};
                }
                if (ai8.e(dArr)) {
                    rx2.b(z0o.d, dArr, bq4.e("feature_is_camera_config_new_project", false, 6), new b1o(cancellableContinuationImpl));
                } else if (cancellableContinuationImpl.isActive()) {
                    Result.Companion companion = Result.Companion;
                    cancellableContinuationImpl.resumeWith(Result.m99constructorimpl(TuplesKt.to(null, "")));
                }
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends con, String>> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c1o(z0o z0o, Continuation<? super c1o> continuation) {
        super(2, continuation);
        this.this$0 = z0o;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        c1o c1o = new c1o(this.this$0, continuation);
        c1o.L$0 = obj;
        return c1o;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        z0o z0o;
        boolean z;
        jsn jsn;
        z86 z86;
        opn opn;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        jsn jsn2 = null;
        opn opn2 = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Deferred deferred = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new a(this.this$0, null), 3, null);
            z0o z0o2 = this.this$0;
            this.L$0 = z0o2;
            this.label = 1;
            obj2 = deferred.await(this);
            if (obj2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            z0o = z0o2;
        } else if (i == 1) {
            z0o = (z0o) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Pair pair = (Pair) obj2;
        int i2 = z0o.D;
        z0o.getClass();
        kg8.c("WatermarkVM", 3, new d1o(pair));
        if (pair == null || (str = (String) pair.getSecond()) == null || !(!StringsKt.isBlank(str))) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            jsn jsn3 = z0o.f;
            if (jsn3 != null) {
                opn opn3 = jsn3.e;
                if (opn3 != null) {
                    opn = opn.a(opn3, null, (String) pair.getSecond(), null, null, (con) pair.getFirst(), 59);
                } else {
                    opn = null;
                }
                jsn = jsn.a(jsn3, null, null, null, null, opn, null, null, null, null, null, null, false, 8175);
            } else {
                jsn = null;
            }
            z0o.f = jsn;
            xpa xpa = z0o.c;
            if (!(xpa == null || (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) == null)) {
                z86.b = z0o.f;
            }
            jsn jsn4 = z0o.g;
            if (jsn4 != null) {
                opn opn4 = jsn4.e;
                if (opn4 != null) {
                    opn2 = opn.a(opn4, null, (String) pair.getSecond(), null, null, (con) pair.getFirst(), 59);
                }
                jsn2 = jsn.a(jsn4, null, null, null, null, opn2, null, null, null, null, null, null, false, 8175);
            }
            z0o.g = jsn2;
        }
        this.this$0.z(true);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((c1o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
