package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DirectoryTrashedAbnormalProcessor.kt */
/* loaded from: classes10.dex */
public final class jk {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<String> f5926a;
    public final ArrayList<String> b;
    public final HashMap<String, String> c;
    public final HashMap<String, String> d;

    public jk() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jk)) {
            return false;
        }
        jk jkVar = (jk) obj;
        if (Intrinsics.areEqual(this.f5926a, jkVar.f5926a) && Intrinsics.areEqual(this.b, jkVar.b) && Intrinsics.areEqual(this.c, jkVar.c) && Intrinsics.areEqual(this.d, jkVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        return this.d.hashCode() + ((hashCode2 + ((hashCode + (this.f5926a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AbnormalRecycleData(redundantData=" + this.f5926a + ", noRecordedFile=" + this.b + ", unRestoredData=" + this.c + ", unRecycledData=" + this.d + ')';
    }

    public jk(Object obj) {
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        HashMap<String, String> hashMap = new HashMap<>();
        HashMap<String, String> hashMap2 = new HashMap<>();
        Intrinsics.checkNotNullParameter(arrayList, "redundantData");
        Intrinsics.checkNotNullParameter(arrayList2, "noRecordedFile");
        Intrinsics.checkNotNullParameter(hashMap, "unRestoredData");
        Intrinsics.checkNotNullParameter(hashMap2, "unRecycledData");
        this.f5926a = arrayList;
        this.b = arrayList2;
        this.c = hashMap;
        this.d = hashMap2;
    }
}
