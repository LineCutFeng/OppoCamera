package com.oplus.aiunit.travelalbum.data;

import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.zl2;

/* loaded from: classes7.dex */
public final class AlbumFaceInfo {

    /* renamed from: a  reason: collision with root package name */
    public final int f1729a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public AlbumFaceInfo(int i, int i2, int i3, int i4, float f, float f2, float f3, float f4) {
        this.f1729a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = f;
        this.f = f2;
        this.g = f3;
        this.h = f4;
    }

    public static /* synthetic */ AlbumFaceInfo copy$default(AlbumFaceInfo albumFaceInfo, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4, int i5, Object obj) {
        int i6;
        int i7;
        int i8;
        int i9;
        float f5;
        float f6;
        float f7;
        float f8;
        if ((i5 & 1) != 0) {
            i6 = albumFaceInfo.f1729a;
        } else {
            i6 = i;
        }
        if ((i5 & 2) != 0) {
            i7 = albumFaceInfo.b;
        } else {
            i7 = i2;
        }
        if ((i5 & 4) != 0) {
            i8 = albumFaceInfo.c;
        } else {
            i8 = i3;
        }
        if ((i5 & 8) != 0) {
            i9 = albumFaceInfo.d;
        } else {
            i9 = i4;
        }
        if ((i5 & 16) != 0) {
            f5 = albumFaceInfo.e;
        } else {
            f5 = f;
        }
        if ((i5 & 32) != 0) {
            f6 = albumFaceInfo.f;
        } else {
            f6 = f2;
        }
        if ((i5 & 64) != 0) {
            f7 = albumFaceInfo.g;
        } else {
            f7 = f3;
        }
        if ((i5 & 128) != 0) {
            f8 = albumFaceInfo.h;
        } else {
            f8 = f4;
        }
        return albumFaceInfo.copy(i6, i7, i8, i9, f5, f6, f7, f8);
    }

    public final int component1() {
        return this.f1729a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final int component4() {
        return this.d;
    }

    public final float component5() {
        return this.e;
    }

    public final float component6() {
        return this.f;
    }

    public final float component7() {
        return this.g;
    }

    public final float component8() {
        return this.h;
    }

    public final AlbumFaceInfo copy(int i, int i2, int i3, int i4, float f, float f2, float f3, float f4) {
        return new AlbumFaceInfo(i, i2, i3, i4, f, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumFaceInfo)) {
            return false;
        }
        AlbumFaceInfo albumFaceInfo = (AlbumFaceInfo) obj;
        if (this.f1729a == albumFaceInfo.f1729a && this.b == albumFaceInfo.b && this.c == albumFaceInfo.c && this.d == albumFaceInfo.d && Float.compare(this.e, albumFaceInfo.e) == 0 && Float.compare(this.f, albumFaceInfo.f) == 0 && Float.compare(this.g, albumFaceInfo.g) == 0 && Float.compare(this.h, albumFaceInfo.h) == 0) {
            return true;
        }
        return false;
    }

    public final float getEyeOpenWidth() {
        return this.e;
    }

    public final float getPitch() {
        return this.g;
    }

    public final int getRectBottom() {
        return this.d;
    }

    public final int getRectLeft() {
        return this.f1729a;
    }

    public final int getRectRight() {
        return this.c;
    }

    public final int getRectTop() {
        return this.b;
    }

    public final float getRoll() {
        return this.h;
    }

    public final float getYaw() {
        return this.f;
    }

    public int hashCode() {
        return Float.hashCode(this.h) + ym4.a(this.g, ym4.a(this.f, ym4.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f1729a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        int i = this.f1729a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        float f = this.e;
        float f2 = this.f;
        float f3 = this.g;
        float f4 = this.h;
        StringBuilder a2 = bl2.a("AlbumFaceInfo(rectLeft=", i, ", rectTop=", i2, ", rectRight=");
        u61.b(a2, i3, ", rectBottom=", i4, ", eyeOpenWidth=");
        zl2.a(a2, f, ", yaw=", f2, ", pitch=");
        a2.append(f3);
        a2.append(", roll=");
        a2.append(f4);
        a2.append(")");
        return a2.toString();
    }
}
