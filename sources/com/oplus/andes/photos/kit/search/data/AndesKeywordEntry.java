package com.oplus.andes.photos.kit.search.data;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes7.dex */
public class AndesKeywordEntry implements Parcelable {
    public static final Parcelable.Creator<AndesKeywordEntry> CREATOR = new a();
    public int mAlbumType;
    public int mGroupId;
    public boolean mIsMultiSearch;
    public String mName;
    public int mType;

    /* loaded from: classes7.dex */
    public class a implements Parcelable.Creator<AndesKeywordEntry> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AndesKeywordEntry createFromParcel(Parcel parcel) {
            return new AndesKeywordEntry(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AndesKeywordEntry[] newArray(int i) {
            return new AndesKeywordEntry[i];
        }
    }

    public AndesKeywordEntry(int i, String str, int i2, int i3, boolean z) {
        this.mType = i;
        this.mName = str;
        this.mGroupId = i2;
        this.mAlbumType = i3;
        this.mIsMultiSearch = z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof AndesKeywordEntry)) {
            return false;
        }
        AndesKeywordEntry andesKeywordEntry = (AndesKeywordEntry) obj;
        int i = this.mType;
        if (i == 2 || i == 1024) {
            z = true;
        } else {
            z = false;
        }
        if ((!z || this.mGroupId == andesKeywordEntry.mGroupId) && this.mName.equals(andesKeywordEntry.mName) && this.mType == andesKeywordEntry.mType && this.mAlbumType == andesKeywordEntry.mAlbumType) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return super.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mType);
        parcel.writeString(this.mName);
        parcel.writeInt(this.mGroupId);
        parcel.writeInt(this.mAlbumType);
        parcel.writeByte(this.mIsMultiSearch ? (byte) 1 : 0);
    }

    public AndesKeywordEntry(Parcel parcel) {
        this.mType = parcel.readInt();
        this.mName = parcel.readString();
        this.mGroupId = parcel.readInt();
        this.mAlbumType = parcel.readInt();
        this.mIsMultiSearch = parcel.readByte() != 0;
    }
}
