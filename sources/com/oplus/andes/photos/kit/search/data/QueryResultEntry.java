package com.oplus.andes.photos.kit.search.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.nd5;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.xt0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class QueryResultEntry implements Parcelable {
    public static final Parcelable.Creator<QueryResultEntry> CREATOR = new a();
    public int mAlbumType;
    public int mCompositePositionType;
    public int mCount;
    public long mCoverDateTaken;
    public int mCoverGalleryId;
    public int mCoverId;
    public int mCoverMediaType;
    public int mCoverMemoriesId;
    public int mCoverPersonId;
    public String mGalleryIdStr;
    public int mGroupId;
    public String mIdStr;
    public int mLocalCount;
    public final List<xt0> mMediaIdEntryList;
    public String mName;
    public int mType;

    /* loaded from: classes7.dex */
    public class a implements Parcelable.Creator<QueryResultEntry> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final QueryResultEntry createFromParcel(Parcel parcel) {
            return new QueryResultEntry(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final QueryResultEntry[] newArray(int i) {
            return new QueryResultEntry[i];
        }
    }

    /* loaded from: classes7.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public int f13205a;
        public int b;
        public int c;
        public String d;
        public String e;
        public String f;
        public final ArrayList g = new ArrayList();
        public int h;
        public int i;
        public int j;
        public int k;
        public xt0 l;
        public int m;
        public int n;

        public final QueryResultEntry a() {
            return new QueryResultEntry(this, 0);
        }

        public final void b(List list) {
            if (list != null) {
                this.g.addAll(list);
            }
        }
    }

    public /* synthetic */ QueryResultEntry(b bVar, int i) {
        this(bVar);
    }

    private boolean isAlbumEntry() {
        if ((this.mType & 4) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        QueryResultEntry queryResultEntry = (QueryResultEntry) obj;
        if (this.mType == queryResultEntry.mType && this.mLocalCount == queryResultEntry.mLocalCount && this.mCoverId == queryResultEntry.mCoverId && this.mCoverMediaType == queryResultEntry.mCoverMediaType && this.mGroupId == queryResultEntry.mGroupId && this.mAlbumType == queryResultEntry.mAlbumType && this.mName.equals(queryResultEntry.mName) && this.mIdStr.equals(queryResultEntry.mIdStr) && this.mGalleryIdStr.equals(queryResultEntry.mGalleryIdStr)) {
            return true;
        }
        return false;
    }

    public String getScoreStr() {
        return "";
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int i3 = this.mCoverId;
        int i4 = ((((((this.mType * 31) + this.mLocalCount) * 31) + (i3 ^ (i3 >>> 32))) * 31) + this.mCoverMediaType) * 31;
        String str = this.mName;
        int i5 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i6 = (i4 + i) * 31;
        String str2 = this.mIdStr;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i7 = (i6 + i2) * 31;
        String str3 = this.mGalleryIdStr;
        if (str3 != null) {
            i5 = str3.hashCode();
        }
        return ((((i7 + i5) * 31) + this.mGroupId) * 31) + this.mAlbumType;
    }

    public boolean isChildLabelEntry() {
        if ((this.mType & 64) != 0) {
            return true;
        }
        return false;
    }

    public boolean isFaceEntry() {
        if ((this.mType & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean isGuideLabelEntry() {
        if ((this.mType & 128) != 0) {
            return true;
        }
        return false;
    }

    public boolean isLocationEntry() {
        if ((this.mType & 32) != 0) {
            return true;
        }
        return false;
    }

    public boolean isMemoriesAlbumEntry() {
        if ((this.mType & 1024) != 0) {
            return true;
        }
        return false;
    }

    public boolean isRecycleAlbum() {
        if (!isAlbumEntry() || this.mAlbumType != 4) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Object
    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("QueryResultEntry{mType=");
        sb.append(this.mType);
        sb.append(", mLocalCount=");
        sb.append(this.mLocalCount);
        sb.append(", mCount=");
        sb.append(this.mCount);
        sb.append(", mCoverId=");
        sb.append(this.mCoverId);
        sb.append(", mCoverMediaType=");
        sb.append(this.mCoverMediaType);
        sb.append(", mCoverDateTaken=");
        sb.append(this.mCoverDateTaken);
        sb.append(", mName='");
        sb.append(this.mName);
        sb.append("', mMediaIdEntryList.size=");
        nd5.a(this.mMediaIdEntryList, sb, ", mGroupId=");
        sb.append(this.mGroupId);
        sb.append(", mAlbumType=");
        sb.append(this.mAlbumType);
        sb.append(", mCoverGalleryId=");
        sb.append(this.mCoverGalleryId);
        sb.append(", mCoverPersonId=");
        sb.append(this.mCoverPersonId);
        sb.append(", mCoverMemoriesId=");
        sb.append(this.mCoverMemoriesId);
        sb.append(", mGalleryIdStr='");
        return vdo.a(sb, this.mGalleryIdStr, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mType);
        parcel.writeInt(this.mLocalCount);
        parcel.writeInt(this.mCoverId);
        parcel.writeInt(this.mCoverMediaType);
        parcel.writeLong(this.mCoverDateTaken);
        parcel.writeString(this.mName);
        parcel.writeString(this.mIdStr);
        parcel.writeString(this.mGalleryIdStr);
        parcel.writeInt(this.mGroupId);
        parcel.writeInt(this.mAlbumType);
    }

    private QueryResultEntry(b bVar) {
        ArrayList arrayList = new ArrayList();
        this.mMediaIdEntryList = arrayList;
        this.mCoverGalleryId = 0;
        this.mCoverPersonId = 0;
        this.mCoverMemoriesId = 0;
        this.mType = bVar.f13205a;
        this.mCount = bVar.b;
        this.mLocalCount = bVar.c;
        this.mName = bVar.d;
        this.mIdStr = bVar.e;
        this.mGalleryIdStr = bVar.f;
        arrayList.addAll(bVar.g);
        this.mGroupId = bVar.h;
        this.mAlbumType = bVar.m;
        this.mCoverId = bVar.i;
        this.mCoverPersonId = bVar.j;
        this.mCoverMemoriesId = bVar.k;
        this.mCompositePositionType = bVar.n;
        xt0 xt0 = bVar.l;
        if (xt0 != null) {
            this.mCoverGalleryId = xt0.f12256a;
            this.mCoverMediaType = xt0.c;
            this.mCoverDateTaken = xt0.d;
        }
    }

    public QueryResultEntry(Parcel parcel) {
        this.mMediaIdEntryList = new ArrayList();
        this.mCoverGalleryId = 0;
        this.mCoverPersonId = 0;
        this.mCoverMemoriesId = 0;
        this.mType = parcel.readInt();
        this.mLocalCount = parcel.readInt();
        this.mCoverId = parcel.readInt();
        this.mCoverMediaType = parcel.readInt();
        this.mCoverDateTaken = parcel.readLong();
        this.mName = parcel.readString();
        this.mIdStr = parcel.readString();
        this.mGalleryIdStr = parcel.readString();
        this.mGroupId = parcel.readInt();
        this.mAlbumType = parcel.readInt();
    }
}
