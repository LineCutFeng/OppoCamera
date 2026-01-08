package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.gallerypaging.bean.LoadRequestState;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataResult.kt */
/* loaded from: classes9.dex */
public final class m55<KEY, DATA> {

    /* renamed from: a  reason: collision with root package name */
    public final usb<KEY> f7048a;
    public final int b;
    public final y55<DATA> c;
    public final li5 d;
    public final LoadRequestState e;

    public m55(usb<KEY> usb, int i, y55<DATA> y55, li5 li5, LoadRequestState loadRequestState) {
        Intrinsics.checkNotNullParameter(usb, "option");
        Intrinsics.checkNotNullParameter(y55, "dataSet");
        Intrinsics.checkNotNullParameter(loadRequestState, "loadRequestState");
        this.f7048a = usb;
        this.b = i;
        this.c = y55;
        this.d = li5;
        this.e = loadRequestState;
    }

    public final String a() {
        return "Result(set=" + this.c + ",diff=" + this.d + ",optId=" + this.f7048a.f10959a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m55)) {
            return false;
        }
        m55 m55 = (m55) obj;
        if (Intrinsics.areEqual(this.f7048a, m55.f7048a) && this.b == m55.b && Intrinsics.areEqual(this.c, m55.c) && Intrinsics.areEqual(this.d, m55.d) && Intrinsics.areEqual(this.e, m55.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = (this.c.hashCode() + l65.a(this.b, this.f7048a.hashCode() * 31, 31)) * 31;
        li5 li5 = this.d;
        if (li5 == null) {
            i = 0;
        } else {
            i = li5.hashCode();
        }
        return this.e.hashCode() + ((hashCode + i) * 31);
    }

    public final String toString() {
        return "DataResult(dataSet=" + this.c + ", diffResult=" + this.d + ", option=" + this.f7048a + ", loadRequestState=" + this.e.a() + ')';
    }
}
