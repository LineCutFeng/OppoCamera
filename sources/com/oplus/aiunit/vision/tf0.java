package com.oplus.aiunit.vision;

import java.io.Serializable;

/* compiled from: AlbumGroupInfo.kt */
/* loaded from: classes8.dex */
public class tf0<DATA> {

    /* renamed from: a  reason: collision with root package name */
    public final int f10319a;
    public final DATA b;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.io.Serializable */
    /* JADX WARN: Multi-variable type inference failed */
    public tf0(int i, Serializable serializable) {
        this.f10319a = i;
        this.b = serializable;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof tf0)) {
            return false;
        }
        if (this == obj || this.f10319a == ((tf0) obj).f10319a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.f10319a * 31;
        DATA data = this.b;
        if (data != null) {
            i = data.hashCode();
        } else {
            i = 0;
        }
        return i2 + i;
    }
}
