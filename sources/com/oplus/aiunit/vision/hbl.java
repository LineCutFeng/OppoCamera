package com.oplus.aiunit.vision;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.photoeditor.editingvvm.sticker.StickerUiEventId;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.photoeditor.editingvvm.sticker.ui.StickerView;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StickerUiBean.kt */
/* loaded from: classes10.dex */
public final class hbl {

    /* renamed from: a  reason: collision with root package name */
    public StickerUiEventId f5008a;
    public List<List<StickerItem>> b;
    public List<o9l> c;
    public int d;
    public Map<Integer, ? extends List<StickerItem>> e;
    public final StickerItem f;
    public final Drawable g;
    public final StickerView h;
    public final boolean i;

    public hbl() {
        this(null, 0, null, null, false, 511);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hbl)) {
            return false;
        }
        hbl hbl = (hbl) obj;
        if (this.f5008a == hbl.f5008a && Intrinsics.areEqual(this.b, hbl.b) && Intrinsics.areEqual(this.c, hbl.c) && this.d == hbl.d && Intrinsics.areEqual(this.e, hbl.e) && Intrinsics.areEqual(this.f, hbl.f) && Intrinsics.areEqual(this.g, hbl.g) && Intrinsics.areEqual(this.h, hbl.h) && this.i == hbl.i) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int hashCode = this.f5008a.hashCode() * 31;
        List<List<StickerItem>> list = this.b;
        int i6 = 0;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        int i7 = (hashCode + i) * 31;
        List<o9l> list2 = this.c;
        if (list2 == null) {
            i2 = 0;
        } else {
            i2 = list2.hashCode();
        }
        int a2 = l65.a(this.d, (i7 + i2) * 31, 31);
        Map<Integer, ? extends List<StickerItem>> map = this.e;
        if (map == null) {
            i3 = 0;
        } else {
            i3 = map.hashCode();
        }
        int i8 = (a2 + i3) * 31;
        StickerItem stickerItem = this.f;
        if (stickerItem == null) {
            i4 = 0;
        } else {
            i4 = stickerItem.hashCode();
        }
        int i9 = (i8 + i4) * 31;
        Drawable drawable = this.g;
        if (drawable == null) {
            i5 = 0;
        } else {
            i5 = drawable.hashCode();
        }
        int i10 = (i9 + i5) * 31;
        StickerView stickerView = this.h;
        if (stickerView != null) {
            i6 = stickerView.hashCode();
        }
        return Boolean.hashCode(this.i) + ((i10 + i6) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StickerUiBean(id=");
        sb.append(this.f5008a);
        sb.append(", stickerItemList=");
        sb.append(this.b);
        sb.append(", stickerCategoryList=");
        sb.append(this.c);
        sb.append(", viewPagerCurrentPos=");
        sb.append(this.d);
        sb.append(", currentStickerMaps=");
        sb.append(this.e);
        sb.append(", stickerItem=");
        sb.append(this.f);
        sb.append(", stickerDrawable=");
        sb.append(this.g);
        sb.append(", stickerView=");
        sb.append(this.h);
        sb.append(", isStickerManageState=");
        return lg2.c(sb, this.i, ')');
    }

    public hbl(StickerUiEventId stickerUiEventId, List<List<StickerItem>> list, List<o9l> list2, int i, Map<Integer, ? extends List<StickerItem>> map, StickerItem stickerItem, Drawable drawable, StickerView stickerView, boolean z) {
        Intrinsics.checkNotNullParameter(stickerUiEventId, "id");
        this.f5008a = stickerUiEventId;
        this.b = list;
        this.c = list2;
        this.d = i;
        this.e = map;
        this.f = stickerItem;
        this.g = drawable;
        this.h = stickerView;
        this.i = z;
    }

    public /* synthetic */ hbl(StickerUiEventId stickerUiEventId, int i, StickerItem stickerItem, BitmapDrawable bitmapDrawable, boolean z, int i2) {
        this((i2 & 1) != 0 ? StickerUiEventId.NONE : stickerUiEventId, null, null, (i2 & 8) != 0 ? 0 : i, null, (i2 & 32) != 0 ? null : stickerItem, (i2 & 64) != 0 ? null : bitmapDrawable, null, (i2 & 256) != 0 ? false : z);
    }
}
