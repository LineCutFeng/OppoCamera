package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShortcutAlbumSetSortData.kt */
/* loaded from: classes8.dex */
public final class dkk {

    /* renamed from: a  reason: collision with root package name */
    public final int f3315a;
    public final String b;
    public final int c;
    public int d;
    public final int e;

    public dkk(int i, int i2, String str, int i3, int i4) {
        Intrinsics.checkNotNullParameter(str, SmartOpenProvider.COLUMN_ALBUM_NAME);
        this.f3315a = i;
        this.b = str;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (Intrinsics.areEqual(dkk.class, cls) && (obj instanceof dkk) && this.f3315a == ((dkk) obj).f3315a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3315a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShortcutAlbumSetSortData(albumId=");
        sb.append(this.f3315a);
        sb.append(", albumName=");
        sb.append(this.b);
        sb.append(", flag=");
        sb.append(this.c);
        sb.append(", sort=");
        sb.append(this.d);
        sb.append(", count=");
        return kj1.a(sb, this.e, ')');
    }
}
