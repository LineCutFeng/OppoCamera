package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* compiled from: ExtendFunction.kt */
/* loaded from: classes10.dex */
public final class dw4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f3443a;
    public final CoroutineDispatcher b;

    public dw4(String str, CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(str, "coroutineName");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.f3443a = str;
        this.b = coroutineDispatcher;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dw4)) {
            return false;
        }
        dw4 dw4 = (dw4) obj;
        if (Intrinsics.areEqual(this.f3443a, dw4.f3443a) && Intrinsics.areEqual(this.b, dw4.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f3443a.hashCode() * 31);
    }

    public final String toString() {
        return "CoroutineParameter(coroutineName=" + this.f3443a + ", coroutineDispatcher=" + this.b + ')';
    }

    public dw4() {
        this("requestDecodeAllSelectionPhoto", Dispatchers.getIO());
    }
}
