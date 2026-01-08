package com.oplus.tbl.exoplayer2.metadata.id3;

import com.oplus.tbl.exoplayer2.metadata.Metadata;

/* loaded from: classes11.dex */
public abstract class Id3Frame implements Metadata.Entry {
    public final String id;

    public Id3Frame(String str) {
        this.id = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public String toString() {
        return this.id;
    }
}
