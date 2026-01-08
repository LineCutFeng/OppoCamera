package com.oplus.travelengine.common.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.irl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;

/* compiled from: ImNotification.kt */
@Parcelize
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005HÆ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000fHÖ\u0001R\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/oplus/travelengine/common/entity/ImNotification;", "Landroid/os/Parcelable;", "packageName", "", "addressRegexList", "", "(Ljava/lang/String;Ljava/util/List;)V", "getAddressRegexList", "()Ljava/util/List;", "getPackageName", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", Downloads.Impl.COLUMN_FLAGS, "common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ImNotification implements Parcelable {
    public static final Parcelable.Creator<ImNotification> CREATOR = new a();
    private final List<String> addressRegexList;
    private final String packageName;

    /* compiled from: ImNotification.kt */
    /* loaded from: classes4.dex */
    public static final class a implements Parcelable.Creator<ImNotification> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ImNotification createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ImNotification(parcel.readString(), parcel.createStringArrayList());
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ImNotification[] newArray(int i) {
            return new ImNotification[i];
        }
    }

    public ImNotification() {
        this(null, null, 3, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.travelengine.common.entity.ImNotification */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImNotification copy$default(ImNotification imNotification, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = imNotification.packageName;
        }
        if ((i & 2) != 0) {
            list = imNotification.addressRegexList;
        }
        return imNotification.copy(str, list);
    }

    public final String component1() {
        return this.packageName;
    }

    public final List<String> component2() {
        return this.addressRegexList;
    }

    public final ImNotification copy(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        return new ImNotification(str, list);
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
        if (!(obj instanceof ImNotification)) {
            return false;
        }
        ImNotification imNotification = (ImNotification) obj;
        if (Intrinsics.areEqual(this.packageName, imNotification.packageName) && Intrinsics.areEqual(this.addressRegexList, imNotification.addressRegexList)) {
            return true;
        }
        return false;
    }

    public final List<String> getAddressRegexList() {
        return this.addressRegexList;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int hashCode = this.packageName.hashCode() * 31;
        List<String> list = this.addressRegexList;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        return hashCode + i;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("ImNotification(packageName=");
        sb.append(this.packageName);
        sb.append(", addressRegexList=");
        return irl.a(sb, this.addressRegexList, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.packageName);
        parcel.writeStringList(this.addressRegexList);
    }

    public ImNotification(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        this.packageName = str;
        this.addressRegexList = list;
    }

    public /* synthetic */ ImNotification(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : list);
    }
}
