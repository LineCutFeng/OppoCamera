package com.oplus.aiunit.vision;

import com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Texture.kt */
/* loaded from: classes12.dex */
public final class nvl {

    /* renamed from: a  reason: collision with root package name */
    public final int f7795a;
    public final int b;
    public final TexConfig c;
    public final int d;
    public final int e;

    public nvl(int i, int i2, TexConfig texConfig, int i3, int i4) {
        Intrinsics.checkNotNullParameter(texConfig, "texConfig");
        this.f7795a = i;
        this.b = i2;
        this.c = texConfig;
        this.d = i3;
        this.e = i4;
    }

    public final boolean equals(Object obj) {
        nvl nvl;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof nvl) && this.f7795a == (nvl = (nvl) obj).f7795a && this.b == nvl.b && this.c == nvl.c && this.d == nvl.d && this.e == nvl.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = l65.a(this.b, Integer.hashCode(this.f7795a) * 31, 31);
        return Integer.hashCode(this.e) + l65.a(this.d, (this.c.hashCode() + a2) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TexKey(width=");
        sb.append(this.f7795a);
        sb.append(", height=");
        sb.append(this.b);
        sb.append(", texConfig=");
        sb.append(this.c);
        sb.append(", texTarget=");
        sb.append(this.d);
        sb.append(", textureId=");
        return kj1.a(sb, this.e, ')');
    }
}
