package com.oplus.deepthinker.sdk.app.awareness.capability.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TypeLocationEvent.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u0000  2\u00020\u0001:\u0001!B\u001f\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u001d\u0010\u001eB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u001fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00042\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/capability/impl/TypeLocationEvent;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "component1", "Ljava/util/ArrayList;", "Lcom/oplus/deepthinker/sdk/app/awareness/capability/impl/PlacePoi;", "component2", "type", "poiList", "copy", "", "toString", "hashCode", "", "other", "", "equals", "I", "getType", "()I", "Ljava/util/ArrayList;", "getPoiList", "()Ljava/util/ArrayList;", "<init>", "(ILjava/util/ArrayList;)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public final class TypeLocationEvent implements Parcelable {
    public static final String BUNDLE_KEY_TYPE_LOCATION_EVENT = "type_location_event";
    public static final String BUNDLE_KEY_TYPE_VALUE = "poi_type";
    public static final a CREATOR = new a();
    private final ArrayList<PlacePoi> poiList;
    private final int type;

    /* compiled from: TypeLocationEvent.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<TypeLocationEvent> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final TypeLocationEvent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TypeLocationEvent(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final TypeLocationEvent[] newArray(int i) {
            return new TypeLocationEvent[i];
        }
    }

    public TypeLocationEvent(int i, ArrayList<PlacePoi> arrayList) {
        this.type = i;
        this.poiList = arrayList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.deepthinker.sdk.app.awareness.capability.impl.TypeLocationEvent */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TypeLocationEvent copy$default(TypeLocationEvent typeLocationEvent, int i, ArrayList arrayList, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = typeLocationEvent.type;
        }
        if ((i2 & 2) != 0) {
            arrayList = typeLocationEvent.poiList;
        }
        return typeLocationEvent.copy(i, arrayList);
    }

    public final int component1() {
        return this.type;
    }

    public final ArrayList<PlacePoi> component2() {
        return this.poiList;
    }

    public final TypeLocationEvent copy(int i, ArrayList<PlacePoi> arrayList) {
        return new TypeLocationEvent(i, arrayList);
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
        if (!(obj instanceof TypeLocationEvent)) {
            return false;
        }
        TypeLocationEvent typeLocationEvent = (TypeLocationEvent) obj;
        if (this.type == typeLocationEvent.type && Intrinsics.areEqual(this.poiList, typeLocationEvent.poiList)) {
            return true;
        }
        return false;
    }

    public final ArrayList<PlacePoi> getPoiList() {
        return this.poiList;
    }

    public final int getType() {
        return this.type;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.type) * 31;
        ArrayList<PlacePoi> arrayList = this.poiList;
        if (arrayList == null) {
            i = 0;
        } else {
            i = arrayList.hashCode();
        }
        return hashCode + i;
    }

    @Override // java.lang.Object
    public String toString() {
        return "TypeLocationEvent(type=" + this.type + ", poiList=" + this.poiList + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.type);
        parcel.writeTypedList(this.poiList);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public TypeLocationEvent(Parcel parcel) {
        this(parcel.readInt(), parcel.createTypedArrayList(PlacePoi.CREATOR));
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
