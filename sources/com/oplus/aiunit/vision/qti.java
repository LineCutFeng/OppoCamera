package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.photoeditor.editingvvm.repair.RepairBeanId;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RepairUiBean.kt */
/* loaded from: classes10.dex */
public final class qti {

    /* renamed from: a  reason: collision with root package name */
    public RepairBeanId f9161a;
    public RectF b;
    public boolean c;
    public final Drawable d;
    public final int e;
    public int f;
    public int g;

    public qti() {
        this(null, false, null, 0, 127);
    }

    public final void a(RepairBeanId repairBeanId) {
        Intrinsics.checkNotNullParameter(repairBeanId, "<set-?>");
        this.f9161a = repairBeanId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qti)) {
            return false;
        }
        qti qti = (qti) obj;
        if (this.f9161a == qti.f9161a && Intrinsics.areEqual(this.b, qti.b) && this.c == qti.c && Intrinsics.areEqual(this.d, qti.d) && this.e == qti.e && this.f == qti.f && this.g == qti.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f9161a.hashCode() * 31;
        RectF rectF = this.b;
        int i2 = 0;
        if (rectF == null) {
            i = 0;
        } else {
            i = rectF.hashCode();
        }
        int a2 = rd5.a(this.c, (hashCode + i) * 31, 31);
        Drawable drawable = this.d;
        if (drawable != null) {
            i2 = drawable.hashCode();
        }
        return Integer.hashCode(this.g) + l65.a(this.f, l65.a(this.e, (a2 + i2) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RepairUIBean(id=");
        sb.append(this.f9161a);
        sb.append(", imageRectF=");
        sb.append(this.b);
        sb.append(", needUpdate=");
        sb.append(this.c);
        sb.append(", refreshDrawable=");
        sb.append(this.d);
        sb.append(", repairStatus=");
        sb.append(this.e);
        sb.append(", animationStatus=");
        sb.append(this.f);
        sb.append(", dialogType=");
        return kj1.a(sb, this.g, ')');
    }

    public qti(RepairBeanId repairBeanId, boolean z, Drawable drawable, int i, int i2) {
        repairBeanId = (i2 & 1) != 0 ? RepairBeanId.NONE : repairBeanId;
        z = (i2 & 4) != 0 ? false : z;
        drawable = (i2 & 8) != 0 ? null : drawable;
        i = (i2 & 16) != 0 ? 1 : i;
        Intrinsics.checkNotNullParameter(repairBeanId, "id");
        this.f9161a = repairBeanId;
        this.b = null;
        this.c = z;
        this.d = drawable;
        this.e = i;
        this.f = 0;
        this.g = 0;
    }
}
