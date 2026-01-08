package com.oplus.aiunit.vision;

/* compiled from: FaceDetectResult.kt */
/* loaded from: classes9.dex */
public final class on7 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f8123a;

    public on7() {
        this(false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof on7) && this.f8123a == ((on7) obj).f8123a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8123a);
    }

    public final String toString() {
        return lg2.c(new StringBuilder("FaceDetectResult{hasFace:"), this.f8123a, '}');
    }

    public on7(boolean z) {
        this.f8123a = z;
    }
}
