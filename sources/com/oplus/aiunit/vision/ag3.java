package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libsync.service.CloudIOFile;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudIOErrorFile.kt */
/* loaded from: classes7.dex */
public final class ag3<T extends CloudIOFile> {

    /* renamed from: a  reason: collision with root package name */
    public final T f1919a;
    public final q05 b;

    public ag3(T t, q05 q05) {
        Intrinsics.checkNotNullParameter(t, "cloudIOFile");
        Intrinsics.checkNotNullParameter(q05, "customCloudKitError");
        this.f1919a = t;
        this.b = q05;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ag3)) {
            return false;
        }
        ag3 ag3 = (ag3) obj;
        if (Intrinsics.areEqual(this.f1919a, ag3.f1919a) && Intrinsics.areEqual(this.b, ag3.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f1919a.hashCode() * 31);
    }

    public final String toString() {
        return "CloudIOErrorFile(cloudIOFile=" + this.f1919a + ", customCloudKitError=" + this.b + ')';
    }
}
