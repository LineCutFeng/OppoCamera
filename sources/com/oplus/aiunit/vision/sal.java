package com.oplus.aiunit.vision;

/* compiled from: StickerRecyclerViewConfig.kt */
/* loaded from: classes10.dex */
public final class sal {

    /* renamed from: a  reason: collision with root package name */
    public int f9827a;
    public int b;
    public int c;
    public int d;
    public int e;

    public sal() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sal)) {
            return false;
        }
        sal sal = (sal) obj;
        if (this.f9827a == sal.f9827a && this.b == sal.b && this.c == sal.c && this.d == sal.d && this.e == sal.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f9827a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StickerRecyclerViewConfig(stickerGridViewItemGap=");
        sb.append(this.f9827a);
        sb.append(", stickerGridViewMinItemWidth=");
        sb.append(this.b);
        sb.append(", stickerGridViewMaxItemWidth=");
        sb.append(this.c);
        sb.append(", stickerGridViewDesignColumn=");
        sb.append(this.d);
        sb.append(", screenWidth=");
        return kj1.a(sb, this.e, ')');
    }

    public sal(int i) {
        this.f9827a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 5;
        this.e = 0;
    }
}
