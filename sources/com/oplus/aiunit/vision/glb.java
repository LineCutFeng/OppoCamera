package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LayoutConfig.kt */
/* loaded from: classes8.dex */
public final class glb {

    /* renamed from: a  reason: collision with root package name */
    public final String f4628a;
    public int b;
    public final int c;
    public final int d;
    public final TimeNodeType e;
    public int f;
    public int g;
    public float h;
    public int i;
    public int j;
    public int k;
    public int l;
    public final ExtraMap m;

    public glb(String str, int i, int i2, int i3, TimeNodeType timeNodeType) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(timeNodeType, "nodeType");
        this.f4628a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = timeNodeType;
        this.m = new ExtraMap();
    }

    public final String a() {
        StringBuilder sb = new StringBuilder("LayoutConfig(type='");
        sb.append(this.f4628a);
        sb.append("', columnOfBlock=");
        sb.append(this.b);
        sb.append(", rowOfBlock=");
        int i = this.c;
        sb.append(i);
        sb.append(", pageCount=");
        sb.append(this.d);
        sb.append(", nodeType=");
        sb.append(this.e);
        sb.append(", hGap=");
        sb.append(this.f);
        sb.append(", vGap=");
        sb.append(this.g);
        sb.append(", titleRegionHeight=");
        sb.append(this.i);
        sb.append(", timeNodeBottomMargin=");
        sb.append(this.k);
        sb.append(", maxSlotCount=");
        sb.append(this.b * i);
        sb.append(", listStartEndMargin=");
        return kj1.a(sb, this.l, ')');
    }

    public final String toString() {
        return this.f4628a;
    }

    public /* synthetic */ glb() {
        this("INVALID", 0, 0, 0, TimeNodeType.DAY);
    }
}
