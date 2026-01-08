package com.oplus.dmp.sdk.search;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.tmc;

/* loaded from: classes5.dex */
public class RawDocument {
    private final long mChecksum;
    private final Object mIdentification;

    public RawDocument(Object obj, long j) {
        this.mIdentification = obj;
        this.mChecksum = j;
    }

    public long getChecksum() {
        return this.mChecksum;
    }

    public Object getIdentification() {
        return this.mIdentification;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("RawDocument{identification=");
        sb.append(this.mIdentification);
        sb.append(",checksum=");
        return tmc.a(sb, this.mChecksum, "}");
    }
}
