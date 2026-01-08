package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ParsingRecords.kt */
/* loaded from: classes8.dex */
public final class bo4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f2450a;
    public final co4<?> b;
    public final List<pan> c;
    public yn4<?> d;

    public bo4() {
        throw null;
    }

    public bo4(String str, co4 co4) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(co4, "componentType");
        Intrinsics.checkNotNullParameter(arrayList, "properties");
        this.f2450a = str;
        this.b = co4;
        this.c = arrayList;
        this.d = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bo4)) {
            return false;
        }
        bo4 bo4 = (bo4) obj;
        if (Intrinsics.areEqual(this.f2450a, bo4.f2450a) && Intrinsics.areEqual(this.b, bo4.b) && Intrinsics.areEqual(this.c, bo4.c) && Intrinsics.areEqual(this.d, bo4.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.b.hashCode();
        int a2 = ra3.a(this.c, (hashCode + (this.f2450a.hashCode() * 31)) * 31, 31);
        yn4<?> yn4 = this.d;
        if (yn4 == null) {
            i = 0;
        } else {
            i = yn4.hashCode();
        }
        return a2 + i;
    }

    public final String toString() {
        yn4<?> yn4 = this.d;
        return "ComponentRecord(type=" + this.f2450a + ", componentType=" + this.b + ", properties=" + this.c + ", parser=" + yn4 + ")";
    }
}
