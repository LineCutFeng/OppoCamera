package com.oplus.aiunit.vision;

import com.oplus.supertext.core.data.LinkType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LinkTextData.kt */
/* loaded from: classes5.dex */
public final class snb {

    /* renamed from: a  reason: collision with root package name */
    public final int f10004a;
    public final int b;
    public final LinkType c;

    public snb(int i, int i2, LinkType linkType) {
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        this.f10004a = i;
        this.b = i2;
        this.c = linkType;
    }

    public final boolean equals(Object obj) {
        snb snb;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof snb) && this.f10004a == (snb = (snb) obj).f10004a && this.b == snb.b && this.c == snb.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + l65.a(this.b, Integer.hashCode(this.f10004a) * 31, 31);
    }

    public final String toString() {
        return "LinkTextData(startIndex=" + this.f10004a + ", endIndex=" + this.b + ", linkType=" + this.c + ')';
    }
}
