package com.oplus.gallery.framework.abilities.search.entry;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.jlc;
import com.oplus.aiunit.vision.kj1;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchResultEntry.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 52\u00020\u0001:\u000267B\u0011\b\u0012\u0012\u0006\u0010/\u001a\u00020\t¢\u0006\u0004\b0\u00101B\u0011\b\u0012\u0012\u0006\u00103\u001a\u000202¢\u0006\u0004\b0\u00104J\u0013\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0006\u0010\u000e\u001a\u00020\u0004J\u0006\u0010\u000f\u001a\u00020\u0004J\u0006\u0010\u0010\u001a\u00020\u0004J\u0006\u0010\u0011\u001a\u00020\u0004J\u0006\u0010\u0012\u001a\u00020\u0004J\u0006\u0010\u0013\u001a\u00020\u0004J\u0006\u0010\u0014\u001a\u00020\u0004J\b\u0010\u0016\u001a\u00020\u0015H\u0016R\u0016\u0010\u0017\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u001c\u0010\u001b\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u0012\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\u0016\u0010\u001f\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018R\u0016\u0010 \u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b \u0010\u0018R\u0016\u0010!\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0018R\u0016\u0010#\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010%\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b'\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u001e\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b-\u0010\u0018R\u0016\u0010.\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b.\u0010\u0018¨\u00068"}, d2 = {"Lcom/oplus/gallery/framework/abilities/search/entry/SearchResultEntry;", "Landroid/os/Parcelable;", "", "o", "", "equals", "", "hashCode", "describeContents", "Landroid/os/Parcel;", "dest", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "isFaceEntry", "isLocationEntry", "isGuideLabelEntry", "isMemoriesAlbumEntry", "isChildLabelEntry", "isAlbumEntry", "isRecycleAlbum", "", "toString", "type", "I", GalleryOpenProvider.COLUMN_COUNT, "localCount", "coverId", "getCoverId$annotations", "()V", "coverPersonId", "coverMemoriesId", "coverGalleryId", "coverMediaType", "", "coverDateTaken", "J", "name", "Ljava/lang/String;", "idStr", "galleryIdStr", "", "Lcom/oplus/aiunit/vision/jlc;", "mediaIdEntryList", "Ljava/util/List;", "groupId", "albumType", "inParcel", "<init>", "(Landroid/os/Parcel;)V", "Lcom/oplus/gallery/framework/abilities/search/entry/SearchResultEntry$a;", "builder", "(Lcom/oplus/gallery/framework/abilities/search/entry/SearchResultEntry$a;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "c", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SearchResultEntry implements Parcelable {
    @JvmField
    public int albumType;
    @JvmField
    public int count;
    @JvmField
    public long coverDateTaken;
    @JvmField
    public int coverGalleryId;
    @JvmField
    public int coverId;
    @JvmField
    public int coverMediaType;
    @JvmField
    public int coverMemoriesId;
    @JvmField
    public int coverPersonId;
    @JvmField
    public String galleryIdStr;
    @JvmField
    public int groupId;
    @JvmField
    public String idStr;
    @JvmField
    public int localCount;
    @JvmField
    public List<jlc> mediaIdEntryList;
    @JvmField
    public String name;
    @JvmField
    public int type;
    public static final c Companion = new c();
    @JvmField
    public static final Parcelable.Creator<SearchResultEntry> CREATOR = new b();

    /* compiled from: SearchResultEntry.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f14238a;
        public int b;
        public int c;
        public String d;
        public String e;
        public String f;
        public List<jlc> g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int l;

        public final SearchResultEntry a() {
            return new SearchResultEntry(this, (DefaultConstructorMarker) null);
        }
    }

    /* compiled from: SearchResultEntry.kt */
    /* loaded from: classes9.dex */
    public static final class b implements Parcelable.Creator<SearchResultEntry> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SearchResultEntry createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "inParcel");
            return new SearchResultEntry(parcel, (DefaultConstructorMarker) null);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SearchResultEntry[] newArray(int i) {
            return new SearchResultEntry[i];
        }
    }

    /* compiled from: SearchResultEntry.kt */
    /* loaded from: classes9.dex */
    public static final class c {
    }

    public /* synthetic */ SearchResultEntry(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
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
        if (obj == null || !Intrinsics.areEqual(SearchResultEntry.class, obj.getClass())) {
            return false;
        }
        SearchResultEntry searchResultEntry = (SearchResultEntry) obj;
        if (this.type == searchResultEntry.type && this.count == searchResultEntry.count && this.localCount == searchResultEntry.localCount && this.coverId == searchResultEntry.coverId && this.coverMediaType == searchResultEntry.coverMediaType && this.groupId == searchResultEntry.groupId && this.albumType == searchResultEntry.albumType && Intrinsics.areEqual(this.name, searchResultEntry.name) && Intrinsics.areEqual(this.idStr, searchResultEntry.idStr) && Intrinsics.areEqual(this.galleryIdStr, searchResultEntry.galleryIdStr)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        String str = this.name;
        int i2 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i3 = (i + 31) * 31;
        String str2 = this.galleryIdStr;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i3 + i2;
    }

    public final boolean isAlbumEntry() {
        if ((this.type & 4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isChildLabelEntry() {
        if ((this.type & 64) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isFaceEntry() {
        if ((this.type & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isGuideLabelEntry() {
        if ((this.type & 128) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isLocationEntry() {
        if ((this.type & 32) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isMemoriesAlbumEntry() {
        if ((this.type & 1024) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isRecycleAlbum() {
        if (!isAlbumEntry() || this.albumType != 4) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("SearchResult(type=");
        sb.append(this.type);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", localCount=");
        sb.append(this.localCount);
        sb.append(", coverId=");
        sb.append(this.coverId);
        sb.append(", coverPersonId=");
        sb.append(this.coverPersonId);
        sb.append(", coverMemoriesId=");
        sb.append(this.coverMemoriesId);
        sb.append(", coverGalleryId=");
        sb.append(this.coverGalleryId);
        sb.append(", coverMediaType=");
        sb.append(this.coverMediaType);
        sb.append(", coverDateTaken=");
        sb.append(this.coverDateTaken);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", idStr=");
        sb.append(this.idStr);
        sb.append(", galleryIdStr=");
        sb.append(this.galleryIdStr);
        sb.append(", mediaIdEntryList=");
        sb.append(this.mediaIdEntryList);
        sb.append(", groupId=");
        sb.append(this.groupId);
        sb.append(", albumType=");
        return kj1.a(sb, this.albumType, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "dest");
        parcel.writeInt(this.type);
        parcel.writeInt(this.count);
        parcel.writeInt(this.localCount);
        parcel.writeInt(this.coverId);
        parcel.writeInt(this.coverMediaType);
        parcel.writeLong(this.coverDateTaken);
        parcel.writeString(this.name);
        parcel.writeString(this.idStr);
        parcel.writeString(this.galleryIdStr);
        parcel.writeInt(this.groupId);
        parcel.writeInt(this.albumType);
    }

    public /* synthetic */ SearchResultEntry(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    private SearchResultEntry(Parcel parcel) {
        this.type = parcel.readInt();
        this.count = parcel.readInt();
        this.localCount = parcel.readInt();
        this.coverId = parcel.readInt();
        this.coverMediaType = parcel.readInt();
        this.coverDateTaken = parcel.readLong();
        this.name = parcel.readString();
        this.idStr = parcel.readString();
        this.galleryIdStr = parcel.readString();
        this.groupId = parcel.readInt();
        this.albumType = parcel.readInt();
    }

    private SearchResultEntry(a aVar) {
        this.type = aVar.f14238a;
        this.count = aVar.b;
        this.localCount = aVar.c;
        this.name = aVar.d;
        this.idStr = aVar.e;
        this.galleryIdStr = aVar.f;
        List<jlc> list = aVar.g;
        this.mediaIdEntryList = list;
        this.groupId = aVar.h;
        this.albumType = aVar.l;
        this.coverId = aVar.i;
        this.coverMemoriesId = aVar.j;
        this.coverGalleryId = 0;
        this.coverMediaType = aVar.k;
        if (list != null && (!list.isEmpty())) {
            CollectionsKt.sort(list);
            jlc jlc = list.get(0);
            this.coverId = jlc.f5943a;
            this.coverGalleryId = jlc.b;
            this.coverMediaType = jlc.c;
            this.coverDateTaken = jlc.d;
        }
    }

    @Deprecated(message = "已经一拆三：coverPersonId、coverMemoriesId、coverGalleryId")
    public static /* synthetic */ void getCoverId$annotations() {
    }
}
