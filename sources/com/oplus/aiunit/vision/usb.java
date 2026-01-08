package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoadOption.kt */
/* loaded from: classes9.dex */
public final class usb<KEY> {

    /* renamed from: a  reason: collision with root package name */
    public final long f10959a;
    public final long b;
    public final KEY c;
    public final boolean d;
    public final boolean e;

    public usb() {
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.oplus.gallery.photo_page.viewmodel.dataloading.j$c */
    /* JADX WARN: Multi-variable type inference failed */
    public usb(long j, j.c cVar, boolean z) {
        this.f10959a = System.currentTimeMillis();
        this.b = j;
        this.c = cVar;
        this.d = false;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof usb)) {
            return false;
        }
        usb usb = (usb) obj;
        if (this.f10959a == usb.f10959a && this.b == usb.b && Intrinsics.areEqual(this.c, usb.c) && this.d == usb.d && this.e == usb.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = u8b.a(this.b, Long.hashCode(this.f10959a) * 31, 31);
        KEY key = this.c;
        if (key == null) {
            i = 0;
        } else {
            i = key.hashCode();
        }
        return Boolean.hashCode(this.e) + rd5.a(this.d, (a2 + i) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoadOption(id=");
        sb.append(this.f10959a);
        sb.append(", version=");
        sb.append(this.b);
        sb.append(", key=");
        sb.append(this.c);
        sb.append(", shouldSkipDiff=");
        sb.append(this.d);
        sb.append(", singleSegment=");
        return lg2.c(sb, this.e, ')');
    }
}
