package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Texture.kt */
/* loaded from: classes9.dex */
public final class ovl {

    /* renamed from: a  reason: collision with root package name */
    public final int f8246a;
    public final int b;
    public final int c;
    public final TexConfig d;
    public final int e;
    public final int f;

    public ovl(int i, int i2, int i3, TexConfig texConfig, int i4, int i5) {
        Intrinsics.checkNotNullParameter(texConfig, "texConfig");
        this.f8246a = i;
        this.b = i2;
        this.c = i3;
        this.d = texConfig;
        this.e = i4;
        this.f = i5;
    }

    public final boolean equals(Object obj) {
        ovl ovl;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ovl) && this.f8246a == (ovl = (ovl) obj).f8246a && this.b == ovl.b && this.c == ovl.c && this.d == ovl.d && this.e == ovl.e && this.f == ovl.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f8246a) * 31, 31), 31);
        return Integer.hashCode(this.f) + l65.a(this.e, (this.d.hashCode() + a2) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TexKey(width=");
        sb.append(this.f8246a);
        sb.append(", height=");
        sb.append(this.b);
        sb.append(", depth=");
        sb.append(this.c);
        sb.append(", texConfig=");
        sb.append(this.d);
        sb.append(", texTarget=");
        sb.append(this.e);
        sb.append(", textureId=");
        return kj1.a(sb, this.f, ')');
    }

    public /* synthetic */ ovl(int i, int i2, int i3, TexConfig texConfig, int i4, int i5, int i6) {
        this(i, i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? TexConfig.ARGB_8888 : texConfig, (i5 & 16) != 0 ? 3553 : i4, 0);
    }
}
