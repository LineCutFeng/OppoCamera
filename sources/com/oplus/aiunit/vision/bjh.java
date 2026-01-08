package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.uih;

/* compiled from: PopoutEntities.kt */
/* loaded from: classes8.dex */
public final class bjh<T extends uih> {

    /* renamed from: a  reason: collision with root package name */
    public final T f2396a;
    public final boolean b;

    public bjh() {
        this(null, false, 3);
    }

    public bjh(uih uih, boolean z, int i) {
        uih = (i & 1) != 0 ? (T) null : uih;
        z = (i & 2) != 0 ? false : z;
        this.f2396a = (T) uih;
        this.b = z;
    }
}
