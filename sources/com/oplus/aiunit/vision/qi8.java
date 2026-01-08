package com.oplus.aiunit.vision;

import kotlin.collections.ArraysKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GTrace.kt */
/* loaded from: classes9.dex */
public final class qi8 {

    /* renamed from: a  reason: collision with root package name */
    public static final qi8 f9002a = new qi8();

    /* compiled from: GTrace.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.util.debug.GTrace", f = "GTrace.kt", i = {}, l = {52}, m = "traceSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a<T> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ qi8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qi8 qi8, Continuation<? super a> continuation) {
            super(continuation);
            this.this$0 = qi8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.h(null, null, this);
        }
    }

    @JvmStatic
    public static final String a(int i, Exception exc) {
        StackTraceElement[] stackTraceElementArr;
        boolean z;
        String valueOf = String.valueOf(exc);
        if (exc != null) {
            stackTraceElementArr = exc.getStackTrace();
        } else {
            stackTraceElementArr = null;
        }
        if (stackTraceElementArr != null) {
            if (stackTraceElementArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z && i > 0) {
                StringBuilder sb = new StringBuilder(valueOf);
                for (IndexedValue indexedValue : ArraysKt.withIndex(stackTraceElementArr)) {
                    int component1 = indexedValue.component1();
                    sb.append("\n");
                    sb.append((StackTraceElement) indexedValue.component2());
                    if (component1 + 1 >= i) {
                        break;
                    }
                }
                return sb.toString();
            }
        }
        return "";
    }

    @JvmStatic
    public static final <T> T b(String str, Function0<? extends T> function0) {
        Intrinsics.checkNotNullParameter(function0, "func");
        try {
            d(str);
            return (T) function0.invoke();
        } finally {
            g();
        }
    }

    @JvmStatic
    public static final <T> T c(Function0<String> function0, Function0<? extends T> function02) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        Intrinsics.checkNotNullParameter(function02, "func");
        if (!bi8.f2380a && !bi8.Z()) {
            return (T) function02.invoke();
        }
        try {
            d(function0.invoke());
            return (T) function02.invoke();
        } finally {
            g();
        }
    }

    @JvmStatic
    public static final void d(String str) {
        if (bi8.f2380a || bi8.Z()) {
            f(str);
        }
    }

    @JvmStatic
    public static final void e(Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        if (bi8.f2380a || bi8.Z()) {
            f(function0.invoke());
        }
    }

    @JvmStatic
    public static final void f(String str) {
        try {
            blm.a(str);
        } catch (Exception e) {
            kg8.o("GTrace", "traceBegin, e:", e);
        }
    }

    @JvmStatic
    public static final void g() {
        if (bi8.f2380a || bi8.Z()) {
            try {
                blm.b();
            } catch (Exception e) {
                kg8.o("GTrace", "traceEnd, e:", e);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <T> java.lang.Object h(java.lang.String r5, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r6, kotlin.coroutines.Continuation<? super T> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.oplus.aiunit.vision.qi8.a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.oplus.aiunit.vision.qi8$a r0 = (com.oplus.aiunit.vision.qi8.a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.qi8$a r0 = new com.oplus.aiunit.vision.qi8$a
            r0.<init>(r4, r7)
        L_0x0018:
            java.lang.Object r4 = r0.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L_0x0031
            if (r1 != r2) goto L_0x0029
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: all -> 0x0044
            goto L_0x0040
        L_0x0029:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0031:
            kotlin.ResultKt.throwOnFailure(r4)
            d(r5)     // Catch: all -> 0x0044
            r0.label = r2     // Catch: all -> 0x0044
            java.lang.Object r4 = r6.invoke(r0)     // Catch: all -> 0x0044
            if (r4 != r7) goto L_0x0040
            return r7
        L_0x0040:
            g()
            return r4
        L_0x0044:
            r4 = move-exception
            g()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qi8.h(java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
