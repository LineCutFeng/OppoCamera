package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.d2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DiffedPhotoViewDataSet.kt */
/* loaded from: classes7.dex */
public final class lj5 {

    /* renamed from: a  reason: collision with root package name */
    public final long f6796a;
    public final d2 b;
    public final v2h c;

    public lj5(long j, d2 d2Var, v2h v2h) {
        Intrinsics.checkNotNullParameter(v2h, "newDataSet");
        this.f6796a = j;
        this.b = d2Var;
        this.c = v2h;
    }

    public final boolean a() {
        boolean z;
        if (this.f6796a != -1) {
            return false;
        }
        d2 d2Var = this.b;
        if (d2Var == null || d2Var.c.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lj5)) {
            return false;
        }
        lj5 lj5 = (lj5) obj;
        if (this.f6796a == lj5.f6796a && Intrinsics.areEqual(this.b, lj5.b) && Intrinsics.areEqual(this.c, lj5.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Long.hashCode(this.f6796a) * 31;
        d2 d2Var = this.b;
        if (d2Var == null) {
            i = 0;
        } else {
            i = d2Var.hashCode();
        }
        return this.c.hashCode() + ((hashCode + i) * 31);
    }

    public final String toString() {
        return "DiffedPhotoViewDataSet(oldVersion=" + this.f6796a + ", diffResult=" + this.b + ", newDataSet=" + this.c + ')';
    }
}
