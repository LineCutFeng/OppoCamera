package com.oplus.aiunit.vision;

import android.os.ParcelFileDescriptor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DecoderSource.kt */
/* loaded from: classes9.dex */
public final class b95 {

    /* renamed from: a  reason: collision with root package name */
    public final ParcelFileDescriptor f2266a;
    public final String b = null;

    public b95(ParcelFileDescriptor parcelFileDescriptor) {
        this.f2266a = parcelFileDescriptor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b95)) {
            return false;
        }
        b95 b95 = (b95) obj;
        if (Intrinsics.areEqual(this.f2266a, b95.f2266a) && Intrinsics.areEqual(this.b, b95.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        ParcelFileDescriptor parcelFileDescriptor = this.f2266a;
        if (parcelFileDescriptor == null) {
            i = 0;
        } else {
            i = parcelFileDescriptor.hashCode();
        }
        int i3 = i * 31;
        String str = this.b;
        if (str != null) {
            i2 = str.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DecoderSource(fd=");
        sb.append(this.f2266a);
        sb.append(", filePath=");
        return q15.a(sb, this.b, ')');
    }
}
