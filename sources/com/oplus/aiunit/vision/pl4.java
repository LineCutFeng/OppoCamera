package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CombineEntity.kt */
/* loaded from: classes7.dex */
public final class pl4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f8549a;
    public final ht0 b;
    public final List<ht0> c;
    public final boolean d;

    public pl4(String str, ht0 ht0, ArrayList arrayList, boolean z) {
        Intrinsics.checkNotNullParameter(str, "word");
        Intrinsics.checkNotNullParameter(ht0, "entities");
        Intrinsics.checkNotNullParameter(arrayList, "orExpression");
        this.f8549a = str;
        this.b = ht0;
        this.c = arrayList;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pl4)) {
            return false;
        }
        pl4 pl4 = (pl4) obj;
        if (Intrinsics.areEqual(this.f8549a, pl4.f8549a) && Intrinsics.areEqual(this.b, pl4.b) && Intrinsics.areEqual(this.c, pl4.c) && this.d == pl4.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return Boolean.hashCode(this.d) + ra3.a(this.c, (hashCode + (this.f8549a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "CombineEntity(word=" + this.f8549a + ", entities=" + this.b + ", orExpression=" + this.c + ", isKeepOriginEntity=" + this.d + ")";
    }
}
