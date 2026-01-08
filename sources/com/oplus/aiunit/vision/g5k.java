package com.oplus.aiunit.vision;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.oplus.anim.model.layer.a;

/* compiled from: ShapeFill.java */
/* loaded from: classes7.dex */
public final class g5k implements xs4 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f4432a;
    public final Path.FillType b;
    public final String c;
    @Nullable
    public final qv0 d;
    @Nullable
    public final xv0 e;
    public final boolean f;

    public g5k(String str, boolean z, Path.FillType fillType, @Nullable qv0 qv0, @Nullable xv0 xv0, boolean z2) {
        this.c = str;
        this.f4432a = z;
        this.b = fillType;
        this.d = qv0;
        this.e = xv0;
        this.f = z2;
    }

    @Override // com.oplus.aiunit.vision.xs4
    public final ds4 a(az6 az6, ky6 ky6, a aVar) {
        return new jy7(az6, aVar, this);
    }

    public final String toString() {
        return lg2.c(new StringBuilder("ShapeFill{color=, fillEnabled="), this.f4432a, '}');
    }
}
