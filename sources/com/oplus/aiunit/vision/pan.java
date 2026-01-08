package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ParsingRecords.kt */
/* loaded from: classes8.dex */
public final class pan {

    /* renamed from: a  reason: collision with root package name */
    public final String f8408a;
    public final boolean b;
    public final List<b2n> c;

    public pan() {
        throw null;
    }

    public pan(String str) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(arrayList, "values");
        this.f8408a = str;
        this.b = false;
        this.c = arrayList;
    }

    public final b2n a() {
        return (b2n) CollectionsKt.first((List<? extends Object>) this.c);
    }

    public final void b(b2n b2n) {
        Intrinsics.checkNotNullParameter(b2n, "value");
        List<b2n> list = this.c;
        if (list.isEmpty()) {
            list.add(b2n);
        } else {
            list.set(0, b2n);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pan)) {
            return false;
        }
        pan pan = (pan) obj;
        if (Intrinsics.areEqual(this.f8408a, pan.f8408a) && this.b == pan.b && Intrinsics.areEqual(this.c, pan.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + rd5.a(this.b, this.f8408a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ValueRecord(name=" + this.f8408a + ", isArray=" + this.b + ", values=" + this.c + ")";
    }
}
