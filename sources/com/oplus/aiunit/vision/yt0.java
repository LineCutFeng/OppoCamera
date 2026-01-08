package com.oplus.aiunit.vision;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AndesMemoriesAlbumEntry.kt */
/* loaded from: classes7.dex */
public final class yt0 {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public int f12704a;
    @JvmField
    public int b;
    @JvmField
    public String c;
    @JvmField
    public String d = "";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(yt0.class, obj.getClass())) {
            return false;
        }
        yt0 yt0 = (yt0) obj;
        if (this.f12704a == yt0.f12704a && this.b == yt0.b && Intrinsics.areEqual(this.c, yt0.c)) {
            return Intrinsics.areEqual(this.d, yt0.d);
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = ((this.f12704a * 31) + this.b) * 31;
        String str = this.c;
        int i3 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i4 = (i2 + i) * 31;
        String str2 = this.d;
        if (str2 != null) {
            i3 = str2.hashCode();
        }
        return i4 + i3;
    }
}
