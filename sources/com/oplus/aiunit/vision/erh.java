package com.oplus.aiunit.vision;

/* compiled from: TimelineAnimationConfig.kt */
/* loaded from: classes8.dex */
public final class erh {

    /* renamed from: a  reason: collision with root package name */
    public final float f3817a;
    public final long b;

    public erh(float f, long j) {
        this.f3817a = f;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof erh)) {
            return false;
        }
        erh erh = (erh) obj;
        if (Float.compare(this.f3817a, erh.f3817a) == 0 && this.b == erh.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Float.hashCode(this.f3817a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PresentationSwitcherConfig(zoomFlingVelocityFactor=");
        sb.append(this.f3817a);
        sb.append(", zoomSwitchAnimationDuration=");
        return mu7.a(sb, this.b, ')');
    }
}
