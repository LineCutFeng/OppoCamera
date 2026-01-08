package com.oplus.aiunit.vision;

/* compiled from: IBackupErrorProcessor.kt */
/* loaded from: classes7.dex */
public final class e5i {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3550a;
    public final int b;

    public e5i(boolean z, int i) {
        this.f3550a = z;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        e5i e5i;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof e5i) && this.f3550a == (e5i = (e5i) obj).f3550a && this.b == e5i.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Boolean.hashCode(this.f3550a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProcessResult(isSuccess=");
        sb.append(this.f3550a);
        sb.append(", failReason=");
        return kj1.a(sb, this.b, ')');
    }
}
