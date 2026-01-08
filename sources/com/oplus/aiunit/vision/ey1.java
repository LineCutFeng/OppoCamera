package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;

/* compiled from: BaseVideoEffect.kt */
/* loaded from: classes11.dex */
public class ey1 {
    @SerializedName("name")

    /* renamed from: a  reason: collision with root package name */
    private String f3890a;
    @SerializedName("type")
    private int b = -1;

    public ey1(String str) {
        this.f3890a = str;
    }

    public final String a() {
        return this.f3890a;
    }

    public final int b() {
        return this.b;
    }

    public final void d(int i) {
        this.b = i;
    }
}
