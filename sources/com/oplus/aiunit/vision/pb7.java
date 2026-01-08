package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ParsingRecords.kt */
/* loaded from: classes8.dex */
public final class pb7 {

    /* renamed from: a  reason: collision with root package name */
    public String f8414a;
    public String b;
    public final List<bo4> c;

    public pb7() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pb7)) {
            return false;
        }
        pb7 pb7 = (pb7) obj;
        if (Intrinsics.areEqual(this.f8414a, pb7.f8414a) && Intrinsics.areEqual(this.b, pb7.b) && Intrinsics.areEqual(this.c, pb7.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + nl.b(this.b, this.f8414a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder a2 = xdo.a("EntityRecord(id=", this.f8414a, ", parent=", this.b, ", components=");
        a2.append(this.c);
        a2.append(")");
        return a2.toString();
    }

    public pb7(Object obj) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter("", "id");
        Intrinsics.checkNotNullParameter("", "parent");
        Intrinsics.checkNotNullParameter(arrayList, "components");
        this.f8414a = "";
        this.b = "";
        this.c = arrayList;
    }
}
