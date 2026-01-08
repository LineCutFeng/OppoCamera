package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.sticker.StickerSelectionBeanId;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StickerSelectionBean.kt */
/* loaded from: classes10.dex */
public final class zal {

    /* renamed from: a  reason: collision with root package name */
    public StickerSelectionBeanId f12912a;
    public final List<StickerItem> b;
    public final List<StickerItem> c;
    public StickerItem d;
    public boolean e;
    public int f;
    public final boolean g;
    public final int h;

    public zal() {
        this(null, null, null, 255);
    }

    public final void a(StickerSelectionBeanId stickerSelectionBeanId) {
        Intrinsics.checkNotNullParameter(stickerSelectionBeanId, "<set-?>");
        this.f12912a = stickerSelectionBeanId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zal)) {
            return false;
        }
        zal zal = (zal) obj;
        if (this.f12912a == zal.f12912a && Intrinsics.areEqual(this.b, zal.b) && Intrinsics.areEqual(this.c, zal.c) && Intrinsics.areEqual(this.d, zal.d) && this.e == zal.e && this.f == zal.f && this.g == zal.g && this.h == zal.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int hashCode = this.f12912a.hashCode() * 31;
        int i3 = 0;
        List<StickerItem> list = this.b;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        int i4 = (hashCode + i) * 31;
        List<StickerItem> list2 = this.c;
        if (list2 == null) {
            i2 = 0;
        } else {
            i2 = list2.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        StickerItem stickerItem = this.d;
        if (stickerItem != null) {
            i3 = stickerItem.hashCode();
        }
        return Integer.hashCode(this.h) + rd5.a(this.g, l65.a(this.f, rd5.a(this.e, (i5 + i3) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StickerSelectionBean(id=");
        sb.append(this.f12912a);
        sb.append(", recentStickerItems=");
        sb.append(this.b);
        sb.append(", customStickerItems=");
        sb.append(this.c);
        sb.append(", deletingStickerItem=");
        sb.append(this.d);
        sb.append(", isRecentSelectAll=");
        sb.append(this.e);
        sb.append(", recentStickerSingleIndex=");
        sb.append(this.f);
        sb.append(", isCustomSelectAll=");
        sb.append(this.g);
        sb.append(", customSickerSingleIndex=");
        return kj1.a(sb, this.h, ')');
    }

    public zal(StickerSelectionBeanId stickerSelectionBeanId, List list, List list2, int i) {
        stickerSelectionBeanId = (i & 1) != 0 ? StickerSelectionBeanId.NONE : stickerSelectionBeanId;
        list = (i & 2) != 0 ? null : list;
        list2 = (i & 4) != 0 ? null : list2;
        Intrinsics.checkNotNullParameter(stickerSelectionBeanId, "id");
        this.f12912a = stickerSelectionBeanId;
        this.b = list;
        this.c = list2;
        this.d = null;
        this.e = false;
        this.f = 0;
        this.g = false;
        this.h = 0;
    }
}
