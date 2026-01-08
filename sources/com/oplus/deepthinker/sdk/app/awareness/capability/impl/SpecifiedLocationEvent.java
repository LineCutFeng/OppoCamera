package com.oplus.deepthinker.sdk.app.awareness.capability.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpecifiedLocationEvent.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0019\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0014J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/capability/impl/SpecifiedLocationEvent;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "type", "I", "getType", "()I", "Lcom/oplus/deepthinker/sdk/app/awareness/capability/impl/PlacePoi;", "placePoi", "Lcom/oplus/deepthinker/sdk/app/awareness/capability/impl/PlacePoi;", "getPlacePoi", "()Lcom/oplus/deepthinker/sdk/app/awareness/capability/impl/PlacePoi;", "<init>", "(ILcom/oplus/deepthinker/sdk/app/awareness/capability/impl/PlacePoi;)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public final class SpecifiedLocationEvent implements Parcelable {
    public static final String BUNDLE_KEY_TYPE_LOCATION_EVENT = "specified_location_event";
    public static final String BUNDLE_KEY_TYPE_VALUE = "poi_type";
    public static final a CREATOR = new a();
    private final PlacePoi placePoi;
    private final int type;

    /* compiled from: SpecifiedLocationEvent.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<SpecifiedLocationEvent> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SpecifiedLocationEvent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SpecifiedLocationEvent(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SpecifiedLocationEvent[] newArray(int i) {
            return new SpecifiedLocationEvent[i];
        }
    }

    public SpecifiedLocationEvent(int i, PlacePoi placePoi) {
        this.type = i;
        this.placePoi = placePoi;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final PlacePoi getPlacePoi() {
        return this.placePoi;
    }

    public final int getType() {
        return this.type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.placePoi, i);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public SpecifiedLocationEvent(Parcel parcel) {
        this(parcel.readInt(), (PlacePoi) parcel.readParcelable(PlacePoi.class.getClassLoader()));
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
