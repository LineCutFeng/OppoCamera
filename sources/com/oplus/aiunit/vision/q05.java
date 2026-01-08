package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomCloudKitError.kt */
/* loaded from: classes7.dex */
public final class q05 {

    /* renamed from: a  reason: collision with root package name */
    public final CloudKitError f8766a;
    public final int b;

    public q05(CloudKitError cloudKitError, int i) {
        Intrinsics.checkNotNullParameter(cloudKitError, "cloudKitError");
        this.f8766a = cloudKitError;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q05)) {
            return false;
        }
        q05 q05 = (q05) obj;
        if (Intrinsics.areEqual(this.f8766a, q05.f8766a) && this.b == q05.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f8766a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomCloudKitError(cloudKitError=");
        sb.append(this.f8766a);
        sb.append(", bizErrorCode=");
        return kj1.a(sb, this.b, ')');
    }
}
