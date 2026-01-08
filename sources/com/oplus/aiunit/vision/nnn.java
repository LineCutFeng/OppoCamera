package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;

/* compiled from: Volume.java */
/* loaded from: classes11.dex */
public final class nnn {
    @SerializedName("leftVolume")

    /* renamed from: a  reason: collision with root package name */
    private float f7678a;
    @SerializedName("rightVolume")
    private float b;

    public nnn() {
        this.f7678a = 1.0f;
        this.b = 1.0f;
    }

    public final float a() {
        return this.f7678a;
    }

    public final float b() {
        return this.b;
    }

    public final void c(boolean z) {
        float f = 0.0f;
        if (!z) {
            float f2 = this.f7678a;
            if (f2 == 0.0f) {
                f2 = 1.0f;
            }
            f = f2;
        }
        this.f7678a = f;
        this.b = f;
    }

    public nnn(float f, float f2) {
        this.f7678a = f;
        this.b = f2;
    }
}
