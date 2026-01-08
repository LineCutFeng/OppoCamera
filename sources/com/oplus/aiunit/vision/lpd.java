package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import java.io.DataOutputStream;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IOLiveImageContent.kt */
/* loaded from: classes8.dex */
public final class lpd implements zea, k4a {

    /* renamed from: a  reason: collision with root package name */
    public final k4a f6864a;
    public final Boolean b;
    public final boolean c = true;
    public Bitmap d = null;
    public Bitmap e = null;
    public final float f;

    public lpd(hod hod, Boolean bool, float f) {
        Intrinsics.checkNotNullParameter(hod, "basicOLiveImageContent");
        this.f6864a = hod;
        this.b = bool;
        this.f = f;
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final boolean a() {
        return this.f6864a.a();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final boolean b() {
        return this.f6864a.b();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final AVPlayer.d c() {
        return this.f6864a.c();
    }

    @Override // com.oplus.aiunit.vision.g65
    public final void d(DataOutputStream dataOutputStream) {
        Intrinsics.checkNotNullParameter(dataOutputStream, "dos");
        this.f6864a.d(dataOutputStream);
    }

    @Override // com.oplus.aiunit.vision.zea
    public final boolean e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lpd)) {
            return false;
        }
        lpd lpd = (lpd) obj;
        if (Intrinsics.areEqual(this.f6864a, lpd.f6864a) && Intrinsics.areEqual(this.b, lpd.b) && this.c == lpd.c && Intrinsics.areEqual(this.d, lpd.d) && Intrinsics.areEqual(this.e, lpd.e) && Float.compare(this.f, lpd.f) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final long g() {
        return this.f6864a.g();
    }

    @Override // com.oplus.aiunit.vision.zea
    public final float getFps() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.zea
    public final Bitmap h() {
        return this.d;
    }

    public final int hashCode() {
        int i;
        int i2;
        int hashCode = this.f6864a.hashCode() * 31;
        int i3 = 0;
        Boolean bool = this.b;
        if (bool == null) {
            i = 0;
        } else {
            i = bool.hashCode();
        }
        int a2 = rd5.a(this.c, (hashCode + i) * 31, 31);
        Bitmap bitmap = this.d;
        if (bitmap == null) {
            i2 = 0;
        } else {
            i2 = bitmap.hashCode();
        }
        int i4 = (a2 + i2) * 31;
        Bitmap bitmap2 = this.e;
        if (bitmap2 != null) {
            i3 = bitmap2.hashCode();
        }
        return Float.hashCode(this.f) + ((i4 + i3) * 31);
    }

    @Override // com.oplus.aiunit.vision.zea
    public final Bitmap i() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final RectF j() {
        return this.f6864a.j();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final long k() {
        return this.f6864a.k();
    }

    @Override // com.oplus.aiunit.vision.zea
    public final Boolean l() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final long m() {
        return this.f6864a.m();
    }

    @Override // com.oplus.aiunit.vision.zea
    public final void n() {
        this.d = null;
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final Long o() {
        return this.f6864a.o();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final RectF p() {
        return this.f6864a.p();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final boolean q() {
        return this.f6864a.q();
    }

    @Override // com.oplus.aiunit.vision.zea
    public final void r() {
        this.e = null;
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final long s() {
        return this.f6864a.s();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final boolean t() {
        return this.f6864a.t();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OLiveImageContent(basicOLiveImageContent=");
        sb.append(this.f6864a);
        sb.append(", isVideoSupportByDecoder=");
        sb.append(this.b);
        sb.append(", shouldReleaseVideoBackground=");
        sb.append(this.c);
        sb.append(", oliveVideoBackground=");
        sb.append(this.d);
        sb.append(", oliveVideoForeground=");
        sb.append(this.e);
        sb.append(", fps=");
        return tue.b(sb, this.f, ')');
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final long u() {
        return this.f6864a.u();
    }
}
