package com.oplus.aiunit.vision;

import android.graphics.Bitmap;

/* compiled from: TextEnhanceEntry.java */
/* loaded from: classes10.dex */
public final class yvl {

    /* renamed from: a  reason: collision with root package name */
    public final int f12740a;
    public final int b;
    public final int c;
    public Bitmap d;

    public yvl(int i, int i2, int i3) {
        this.f12740a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof yvl) && ((yvl) obj).c == this.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return super.hashCode();
    }
}
