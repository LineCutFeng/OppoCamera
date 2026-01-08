package com.oplus.aiunit.vision;

import com.oplus.sharealbum.state.CloudKitSharedState;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumSyncState.kt */
/* loaded from: classes11.dex */
public final class ofk {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f8030a;
    public final CloudKitSharedState b;

    public ofk(boolean z, CloudKitSharedState cloudKitSharedState) {
        Intrinsics.checkNotNullParameter(cloudKitSharedState, "uploadState");
        this.f8030a = z;
        this.b = cloudKitSharedState;
    }

    public final boolean equals(Object obj) {
        ofk ofk;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ofk) && this.f8030a == (ofk = (ofk) obj).f8030a && this.b == ofk.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f8030a) * 31);
    }

    public final String toString() {
        return "SharedAlbumSyncState(isUploading=" + this.f8030a + ", uploadState=" + this.b + ')';
    }

    public ofk() {
        this(false, CloudKitSharedState.SUCCESS);
    }
}
