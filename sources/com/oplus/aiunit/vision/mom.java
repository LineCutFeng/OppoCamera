package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TranscodeFileInfo.kt */
/* loaded from: classes11.dex */
public final class mom {

    /* renamed from: a  reason: collision with root package name */
    public final long f7265a;
    public final long b;
    public final long c;
    public final Size d;
    public final float e;
    public float f;
    public boolean g = false;
    public String h = null;

    public mom(long j, long j2, long j3, Size size, float f, float f2) {
        this.f7265a = j;
        this.b = j2;
        this.c = j3;
        this.d = size;
        this.e = f;
        this.f = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mom)) {
            return false;
        }
        mom mom = (mom) obj;
        if (this.f7265a == mom.f7265a && this.b == mom.b && this.c == mom.c && Intrinsics.areEqual(this.d, mom.d) && Float.compare(this.e, mom.e) == 0 && Float.compare(this.f, mom.f) == 0 && this.g == mom.g && Intrinsics.areEqual(this.h, mom.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = u8b.a(this.c, u8b.a(this.b, Long.hashCode(this.f7265a) * 31, 31), 31);
        int i2 = 0;
        Size size = this.d;
        if (size == null) {
            i = 0;
        } else {
            i = size.hashCode();
        }
        int a3 = rd5.a(this.g, ym4.a(this.f, ym4.a(this.e, (a2 + i) * 31, 31), 31), 31);
        String str = this.h;
        if (str != null) {
            i2 = str.hashCode();
        }
        return a3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TranscodeFileInfo(startPositionInTimeline=");
        sb.append(this.f7265a);
        sb.append(", fileDuration=");
        sb.append(this.b);
        sb.append(", timelineDuration=");
        sb.append(this.c);
        sb.append(", sourceFileSize=");
        sb.append(this.d);
        sb.append(", sourceFileFps=");
        sb.append(this.e);
        sb.append(", transcodeFps=");
        sb.append(this.f);
        sb.append(", needChangeSrcFileWhenSave=");
        sb.append(this.g);
        sb.append(", resolutionRatio=");
        return q15.a(sb, this.h, ')');
    }
}
