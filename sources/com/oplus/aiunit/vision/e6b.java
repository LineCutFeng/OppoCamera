package com.oplus.aiunit.vision;

import java.util.HashMap;

/* compiled from: IntentDataHolder.java */
/* loaded from: classes11.dex */
public final class e6b {
    public static volatile e6b b;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f3562a = new HashMap();

    public static e6b b() {
        if (b == null) {
            synchronized (e6b.class) {
                if (b == null) {
                    b = new e6b();
                }
            }
        }
        return b;
    }

    public final Object a(String str) {
        Object remove = this.f3562a.remove(str);
        if (remove != null) {
            return remove;
        }
        return null;
    }
}
