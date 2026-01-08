package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustBeanId;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdjustUIBean.kt */
/* loaded from: classes11.dex */
public final class jv {

    /* renamed from: a  reason: collision with root package name */
    public AdjustBeanId f6058a;
    public fv b;
    public int c;
    public final boolean d;
    public final int e;
    public sl6 f;
    public List<sl6> g;

    public jv() {
        this(null);
    }

    public final void a(AdjustBeanId adjustBeanId) {
        Intrinsics.checkNotNullParameter(adjustBeanId, "<set-?>");
        this.f6058a = adjustBeanId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jv)) {
            return false;
        }
        jv jvVar = (jv) obj;
        if (this.f6058a == jvVar.f6058a && Intrinsics.areEqual(this.b, jvVar.b) && this.c == jvVar.c && this.d == jvVar.d && this.e == jvVar.e && Intrinsics.areEqual(this.f, jvVar.f) && Intrinsics.areEqual(this.g, jvVar.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f6058a.hashCode() * 31;
        fv fvVar = this.b;
        int i2 = 0;
        if (fvVar == null) {
            i = 0;
        } else {
            i = fvVar.hashCode();
        }
        int a2 = l65.a(this.e, rd5.a(this.d, l65.a(this.c, (hashCode + i) * 31, 31), 31), 31);
        sl6 sl6 = this.f;
        if (sl6 != null) {
            i2 = sl6.hashCode();
        }
        return this.g.hashCode() + ((a2 + i2) * 31);
    }

    public final String toString() {
        return "AdjustUIBean: id = " + this.f6058a + ",\nadjustRecord = " + this.b;
    }

    public jv(Object obj) {
        AdjustBeanId adjustBeanId = AdjustBeanId.NONE;
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(adjustBeanId, "id");
        Intrinsics.checkNotNullParameter(arrayList, "menuItemListData");
        this.f6058a = adjustBeanId;
        this.b = null;
        this.c = 0;
        this.d = false;
        this.e = -1;
        this.f = null;
        this.g = arrayList;
    }
}
