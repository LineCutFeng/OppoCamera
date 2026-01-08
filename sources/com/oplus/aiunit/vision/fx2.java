package com.oplus.aiunit.vision;

import android.os.Handler;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CallbackReference.kt */
/* loaded from: classes4.dex */
public final class fx2<T> {

    /* renamed from: a  reason: collision with root package name */
    public T f4319a;
    public int d;
    public final Function1<? super T, Unit> b = null;
    public final Lazy c = LazyKt.lazy(ex2.INSTANCE);
    public final v92 e = new v92(this, 9);

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public fx2(Object obj) {
        this.f4319a = obj;
    }

    public final void a(Function1 function1, boolean z) {
        Intrinsics.checkNotNullParameter(function1, "block");
        synchronized (this) {
            if (this.d == 1) {
                this.d = 0;
                return;
            }
            this.d = 2;
            Unit unit = Unit.INSTANCE;
            if (this.b != null) {
                ((Handler) this.c.getValue()).removeCallbacks(this.e);
            }
            function1.invoke(this.f4319a);
            if (z) {
                this.f4319a = null;
            }
        }
    }
}
