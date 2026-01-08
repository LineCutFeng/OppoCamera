package com.oplus.nearx.track.internal.common;

import kotlin.Metadata;

/* compiled from: UploadType.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/nearx/track/internal/common/UploadType;", "", "uploadType", "", "(Ljava/lang/String;II)V", "value", "TIMING", "REALTIME", "HASH", "core-statistics_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes11.dex */
public enum UploadType {
    TIMING(1),
    REALTIME(2),
    HASH(3);
    
    private final int uploadType;

    UploadType(int i) {
        this.uploadType = i;
    }

    public final int value() {
        return this.uploadType;
    }
}
