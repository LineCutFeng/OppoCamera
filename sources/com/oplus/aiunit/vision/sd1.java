package com.oplus.aiunit.vision;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: AuthResult.java */
/* loaded from: classes6.dex */
public final class sd1 {

    /* renamed from: a  reason: collision with root package name */
    public final String f9851a;
    public final int b;
    public final byte[] c;
    public long d;
    public ConcurrentHashMap e;
    public String f;

    public sd1(String str, int i, byte[] bArr) {
        this.f9851a = str;
        this.b = i;
        this.c = bArr;
    }

    public final boolean a(String str, String str2) {
        rwe rwe = (rwe) this.e.get(str);
        if (rwe != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = rwe.f9671a;
            if (copyOnWriteArrayList.size() != 0) {
                return copyOnWriteArrayList.contains(str2);
            }
        }
        return false;
    }
}
