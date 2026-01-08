package com.oplus.aiunit.vision;

/* compiled from: GalleryScanProgressCollector.kt */
/* loaded from: classes9.dex */
public final class qej {

    /* renamed from: a  reason: collision with root package name */
    public int f8958a;
    public int b;
    public boolean c;
    public final float d;

    public qej() {
        this(0.0f, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qej)) {
            return false;
        }
        qej qej = (qej) obj;
        if (this.f8958a == qej.f8958a && this.b == qej.b && this.c == qej.c && Float.compare(this.d, qej.d) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + rd5.a(this.c, l65.a(this.b, Integer.hashCode(this.f8958a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScanProgress(totalTasks=");
        sb.append(this.f8958a);
        sb.append(", completedTasks=");
        sb.append(this.b);
        sb.append(", isCompleted=");
        sb.append(this.c);
        sb.append(", weight=");
        return tue.b(sb, this.d, ')');
    }

    public qej(float f, int i) {
        f = (i & 8) != 0 ? 1.0f : f;
        this.f8958a = 0;
        this.b = 0;
        this.c = false;
        this.d = f;
    }
}
