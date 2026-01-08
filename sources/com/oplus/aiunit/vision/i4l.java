package com.oplus.aiunit.vision;

import java.util.HashMap;

/* compiled from: SpringConfigRegistry.java */
/* loaded from: classes5.dex */
public final class i4l {
    public static final i4l b = new i4l();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f5347a = new HashMap();

    public i4l() {
        a(h4l.c, "default config");
    }

    public final void a(h4l h4l, String str) {
        if (h4l == null) {
            throw new IllegalArgumentException("springConfig is required");
        } else if (str != null) {
            HashMap hashMap = this.f5347a;
            if (!hashMap.containsKey(h4l)) {
                hashMap.put(h4l, str);
            }
        } else {
            throw new IllegalArgumentException("configName is required");
        }
    }
}
