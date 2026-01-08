package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.border.BorderUiBeanId;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BorderUiBean.kt */
/* loaded from: classes10.dex */
public final class r92 {

    /* renamed from: a  reason: collision with root package name */
    public BorderUiBeanId f9335a;
    public List<sl6> b;
    public List<sl6> c;
    public h92 d;
    public final Bitmap e;

    public r92() {
        this(null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r92)) {
            return false;
        }
        r92 r92 = (r92) obj;
        if (this.f9335a == r92.f9335a && Intrinsics.areEqual(this.b, r92.b) && Intrinsics.areEqual(this.c, r92.c) && Intrinsics.areEqual(this.d, r92.d) && Intrinsics.areEqual(this.e, r92.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int hashCode = this.f9335a.hashCode() * 31;
        List<sl6> list = this.b;
        int i4 = 0;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        int i5 = (hashCode + i) * 31;
        List<sl6> list2 = this.c;
        if (list2 == null) {
            i2 = 0;
        } else {
            i2 = list2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        h92 h92 = this.d;
        if (h92 == null) {
            i3 = 0;
        } else {
            i3 = h92.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        Bitmap bitmap = this.e;
        if (bitmap != null) {
            i4 = bitmap.hashCode();
        }
        return i7 + i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BorderUiBean(id=");
        sb.append(this.f9335a);
        sb.append(", borderTypeList=");
        sb.append(this.b);
        sb.append(", displayInfoMenuData=");
        sb.append(this.c);
        sb.append(", captionConfig=");
        sb.append(this.d);
        sb.append(", srcBitmap=");
        return lg2.b(sb, this.e, ')');
    }

    public r92(BorderUiBeanId borderUiBeanId, Bitmap bitmap, int i) {
        borderUiBeanId = (i & 1) != 0 ? BorderUiBeanId.NONE : borderUiBeanId;
        bitmap = (i & 16) != 0 ? null : bitmap;
        Intrinsics.checkNotNullParameter(borderUiBeanId, "id");
        this.f9335a = borderUiBeanId;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = bitmap;
    }
}
