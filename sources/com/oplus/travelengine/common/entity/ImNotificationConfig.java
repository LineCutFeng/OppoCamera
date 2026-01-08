package com.oplus.travelengine.common.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.irl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;

/* compiled from: ImNotificationConfig.kt */
@Parcelize
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0019\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fHÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0019"}, d2 = {"Lcom/oplus/travelengine/common/entity/ImNotificationConfig;", "Landroid/os/Parcelable;", "imNotificationList", "", "Lcom/oplus/travelengine/common/entity/ImNotification;", "(Ljava/util/List;)V", "getImNotificationList", "()Ljava/util/List;", "setImNotificationList", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", Downloads.Impl.COLUMN_FLAGS, "common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ImNotificationConfig implements Parcelable {
    public static final Parcelable.Creator<ImNotificationConfig> CREATOR = new a();
    private List<ImNotification> imNotificationList;

    /* compiled from: ImNotificationConfig.kt */
    /* loaded from: classes4.dex */
    public static final class a implements Parcelable.Creator<ImNotificationConfig> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ImNotificationConfig createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i = 0; i != readInt; i++) {
                    arrayList2.add(ImNotification.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new ImNotificationConfig(arrayList);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ImNotificationConfig[] newArray(int i) {
            return new ImNotificationConfig[i];
        }
    }

    public ImNotificationConfig() {
        this(null, 1, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.travelengine.common.entity.ImNotificationConfig */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImNotificationConfig copy$default(ImNotificationConfig imNotificationConfig, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = imNotificationConfig.imNotificationList;
        }
        return imNotificationConfig.copy(list);
    }

    public final List<ImNotification> component1() {
        return this.imNotificationList;
    }

    public final ImNotificationConfig copy(List<ImNotification> list) {
        return new ImNotificationConfig(list);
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
        if ((obj instanceof ImNotificationConfig) && Intrinsics.areEqual(this.imNotificationList, ((ImNotificationConfig) obj).imNotificationList)) {
            return true;
        }
        return false;
    }

    public final List<ImNotification> getImNotificationList() {
        return this.imNotificationList;
    }

    @Override // java.lang.Object
    public int hashCode() {
        List<ImNotification> list = this.imNotificationList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setImNotificationList(List<ImNotification> list) {
        this.imNotificationList = list;
    }

    @Override // java.lang.Object
    public String toString() {
        return irl.a(new StringBuilder("ImNotificationConfig(imNotificationList="), this.imNotificationList, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        List<ImNotification> list = this.imNotificationList;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (ImNotification imNotification : list) {
            imNotification.writeToParcel(parcel, i);
        }
    }

    public ImNotificationConfig(List<ImNotification> list) {
        this.imNotificationList = list;
    }

    public /* synthetic */ ImNotificationConfig(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }
}
