package com.oplus.aiunit.vision;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Call;
import okhttp3.ResponseBody;

/* compiled from: HttpServiceMethod.java */
/* loaded from: classes3.dex */
public abstract class i1a<ResponseT, ReturnT> extends izj<ReturnT> {

    /* renamed from: a  reason: collision with root package name */
    public final avi f5317a;
    public final Call.Factory b;
    public final iu4<ResponseBody, ResponseT> c;

    /* compiled from: HttpServiceMethod.java */
    /* loaded from: classes3.dex */
    public static final class a<ResponseT, ReturnT> extends i1a<ResponseT, ReturnT> {
        public final yv2<ResponseT, ReturnT> d;

        public a(avi avi, Call.Factory factory, iu4<ResponseBody, ResponseT> iu4, yv2<ResponseT, ReturnT> yv2) {
            super(avi, factory, iu4);
            this.d = yv2;
        }

        @Override // com.oplus.aiunit.vision.i1a
        public final Object c(pvd pvd, Object[] objArr) {
            return this.d.adapt(pvd);
        }
    }

    /* compiled from: HttpServiceMethod.java */
    /* loaded from: classes3.dex */
    public static final class b<ResponseT> extends i1a<ResponseT, Object> {
        public final yv2<ResponseT, xv2<ResponseT>> d;
        public final boolean e = false;

        public b(avi avi, Call.Factory factory, iu4 iu4, yv2 yv2) {
            super(avi, factory, iu4);
            this.d = yv2;
        }

        @Override // com.oplus.aiunit.vision.i1a
        public final Object c(pvd pvd, Object[] objArr) {
            Object obj;
            xv2<ResponseT> adapt = this.d.adapt(pvd);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                if (this.e) {
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
                    cancellableContinuationImpl.invokeOnCancellation(new bgb(adapt));
                    adapt.W7(new dgb(cancellableContinuationImpl));
                    obj = cancellableContinuationImpl.getResult();
                    if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(continuation);
                    }
                } else {
                    CancellableContinuationImpl cancellableContinuationImpl2 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
                    cancellableContinuationImpl2.invokeOnCancellation(new agb(adapt));
                    adapt.W7(new cgb(cancellableContinuationImpl2));
                    obj = cancellableContinuationImpl2.getResult();
                    if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(continuation);
                    }
                }
                return obj;
            } catch (Exception e) {
                return ggb.a(e, continuation);
            }
        }
    }

    /* compiled from: HttpServiceMethod.java */
    /* loaded from: classes3.dex */
    public static final class c<ResponseT> extends i1a<ResponseT, Object> {
        public final yv2<ResponseT, xv2<ResponseT>> d;

        public c(avi avi, Call.Factory factory, iu4<ResponseBody, ResponseT> iu4, yv2<ResponseT, xv2<ResponseT>> yv2) {
            super(avi, factory, iu4);
            this.d = yv2;
        }

        @Override // com.oplus.aiunit.vision.i1a
        public final Object c(pvd pvd, Object[] objArr) {
            xv2<ResponseT> adapt = this.d.adapt(pvd);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
                cancellableContinuationImpl.invokeOnCancellation(new egb(adapt));
                adapt.W7(new fgb(cancellableContinuationImpl));
                Object result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return result;
            } catch (Exception e) {
                return ggb.a(e, continuation);
            }
        }
    }

    public i1a(avi avi, Call.Factory factory, iu4<ResponseBody, ResponseT> iu4) {
        this.f5317a = avi;
        this.b = factory;
        this.c = iu4;
    }

    @Override // com.oplus.aiunit.vision.izj
    public final ReturnT a(Object[] objArr) {
        return (ReturnT) c(new pvd(this.f5317a, objArr, this.b, this.c), objArr);
    }

    public abstract Object c(pvd pvd, Object[] objArr);
}
