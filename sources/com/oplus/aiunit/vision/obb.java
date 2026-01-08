package com.oplus.aiunit.vision;

/* compiled from: ItemInfo.kt */
/* loaded from: classes8.dex */
public class obb<TData> {

    /* renamed from: a  reason: collision with root package name */
    public final int f7968a;
    public TData b;
    public long c;
    public long d;

    public obb() {
        this(0);
    }

    public final String toString() {
        return "pos: " + this.f7968a + ", ver: " + this.c + ", setVer: " + this.d + ", " + this.b;
    }

    public /* synthetic */ obb(int i) {
        this(-1, -1, -1, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public obb(int i, long j, long j2, Object obj) {
        this.f7968a = i;
        this.b = obj;
        this.c = j;
        this.d = j2;
    }
}
