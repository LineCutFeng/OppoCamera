package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoSourceInfo.kt */
/* loaded from: classes9.dex */
public final class hz4 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hz4)) {
            return false;
        }
        ((hz4) obj).getClass();
        if (Intrinsics.areEqual((Object) null, (Object) null) && Float.compare(0.0f, 0.0f) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "CropVideoContentInfo(contentRect=null, scale=0.0)";
    }
}
