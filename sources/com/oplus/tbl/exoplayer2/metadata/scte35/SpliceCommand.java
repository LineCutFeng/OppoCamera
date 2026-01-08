package com.oplus.tbl.exoplayer2.metadata.scte35;

import com.oplus.tbl.exoplayer2.metadata.Metadata;

/* loaded from: classes11.dex */
public abstract class SpliceCommand implements Metadata.Entry {
    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public String toString() {
        return "SCTE-35 splice command: type=".concat(getClass().getSimpleName());
    }
}
