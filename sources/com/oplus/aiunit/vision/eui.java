package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.airbnb.lottie.model.layer.a;

/* compiled from: Repeater.java */
/* loaded from: classes.dex */
public final class eui implements ys4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f3855a;
    public final uv0 b;
    public final uv0 c;
    public final rw0 d;
    public final boolean e;

    public eui(String str, uv0 uv0, uv0 uv02, rw0 rw0, boolean z) {
        this.f3855a = str;
        this.b = uv0;
        this.c = uv02;
        this.d = rw0;
        this.e = z;
    }

    @Override // com.oplus.aiunit.vision.ys4
    @Nullable
    public final es4 a(g1c g1c, a aVar) {
        return new gui(g1c, aVar, this);
    }
}
