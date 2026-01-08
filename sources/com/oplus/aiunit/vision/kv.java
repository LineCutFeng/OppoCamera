package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustBeanId;
import com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdjustUIBean.kt */
/* loaded from: classes10.dex */
public final class kv {

    /* renamed from: a  reason: collision with root package name */
    public AdjustBeanId f6477a;
    public AdjustEntry b;
    public int c;
    public final int d;
    public int e;
    public final int f;
    public final int g;
    public boolean h;
    public int i;
    public final sl6 j;
    public final sl6 k;
    public List<sl6> l;
    public HashMap<Integer, AdjustEntry> m;
    public final boolean n;

    public kv() {
        this(null, 0, 0, 0, 0, null, false, 16383);
    }

    public final void a(AdjustBeanId adjustBeanId) {
        Intrinsics.checkNotNullParameter(adjustBeanId, "<set-?>");
        this.f6477a = adjustBeanId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kv)) {
            return false;
        }
        kv kvVar = (kv) obj;
        if (this.f6477a == kvVar.f6477a && Intrinsics.areEqual(this.b, kvVar.b) && this.c == kvVar.c && this.d == kvVar.d && this.e == kvVar.e && this.f == kvVar.f && this.g == kvVar.g && this.h == kvVar.h && this.i == kvVar.i && Intrinsics.areEqual(this.j, kvVar.j) && Intrinsics.areEqual(this.k, kvVar.k) && Intrinsics.areEqual(this.l, kvVar.l) && Intrinsics.areEqual(this.m, kvVar.m) && this.n == kvVar.n) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int hashCode = this.f6477a.hashCode() * 31;
        AdjustEntry adjustEntry = this.b;
        int i3 = 0;
        if (adjustEntry == null) {
            i = 0;
        } else {
            i = adjustEntry.hashCode();
        }
        int a2 = l65.a(this.i, rd5.a(this.h, l65.a(this.g, l65.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, (hashCode + i) * 31, 31), 31), 31), 31), 31), 31), 31);
        sl6 sl6 = this.j;
        if (sl6 == null) {
            i2 = 0;
        } else {
            i2 = sl6.hashCode();
        }
        int i4 = (a2 + i2) * 31;
        sl6 sl62 = this.k;
        if (sl62 != null) {
            i3 = sl62.hashCode();
        }
        return Boolean.hashCode(this.n) + ((this.m.hashCode() + ra3.a(this.l, (i4 + i3) * 31, 31)) * 31);
    }

    public final String toString() {
        return "AdjustUIBean: id = " + this.f6477a + ",\ncurrentEntry = " + this.b;
    }

    public kv(AdjustBeanId adjustBeanId, int i, int i2, int i3, int i4, sl6 sl6, boolean z, int i5) {
        adjustBeanId = (i5 & 1) != 0 ? AdjustBeanId.NONE : adjustBeanId;
        i = (i5 & 8) != 0 ? 0 : i;
        i2 = (i5 & 16) != 0 ? 0 : i2;
        i3 = (i5 & 32) != 0 ? 0 : i3;
        i4 = (i5 & 256) != 0 ? -1 : i4;
        sl6 = (i5 & 512) != 0 ? null : sl6;
        ArrayList arrayList = (i5 & 2048) != 0 ? new ArrayList() : null;
        HashMap<Integer, AdjustEntry> hashMap = (i5 & 4096) != 0 ? new HashMap<>() : null;
        z = (i5 & 8192) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(adjustBeanId, "id");
        Intrinsics.checkNotNullParameter(arrayList, "menuItemListData");
        Intrinsics.checkNotNullParameter(hashMap, "configMap");
        this.f6477a = adjustBeanId;
        this.b = null;
        this.c = 0;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = 0;
        this.h = false;
        this.i = i4;
        this.j = sl6;
        this.k = null;
        this.l = arrayList;
        this.m = hashMap;
        this.n = z;
    }
}
