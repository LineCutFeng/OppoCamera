package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CacheFile.kt */
/* loaded from: classes8.dex */
public final class hu2 {

    /* renamed from: a  reason: collision with root package name */
    public final tt7 f5227a;
    public final DownloadSpec b;

    public hu2(tt7 tt7, DownloadSpec downloadSpec) {
        Intrinsics.checkNotNullParameter(tt7, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(downloadSpec, "downloadSpec");
        this.f5227a = tt7;
        this.b = downloadSpec;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hu2)) {
            return false;
        }
        hu2 hu2 = (hu2) obj;
        if (Intrinsics.areEqual(this.f5227a, hu2.f5227a) && this.b == hu2.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f5227a.hashCode() * 31);
    }

    public final String toString() {
        return "CacheFile(file=" + this.f5227a + ", downloadSpec=" + this.b + ')';
    }
}
