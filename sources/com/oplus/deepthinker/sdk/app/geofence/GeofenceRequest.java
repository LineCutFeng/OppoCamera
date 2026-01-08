package com.oplus.deepthinker.sdk.app.geofence;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GeofenceRequest.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u001bB\u001f\b\u0002\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/geofence/GeofenceRequest;", "Landroid/os/Parcelable;", "", "toString", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "", "Lcom/oplus/deepthinker/sdk/app/geofence/Geofence;", "geofenceList", "Ljava/util/List;", "getGeofenceList", "()Ljava/util/List;", "", "callbackTimeInMillis", "J", "getCallbackTimeInMillis", "()J", "<init>", "(Ljava/util/List;J)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "b", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public final class GeofenceRequest implements Parcelable {
    public static final long CALLBACK_TIME_NOT_SET = 0;
    public static final b CREATOR = new b();
    private final long callbackTimeInMillis;
    private final List<Geofence> geofenceList;

    /* compiled from: GeofenceRequest.kt */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f13290a = new ArrayList();
    }

    /* compiled from: GeofenceRequest.kt */
    /* loaded from: classes7.dex */
    public static final class b implements Parcelable.Creator<GeofenceRequest> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final GeofenceRequest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new GeofenceRequest(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final GeofenceRequest[] newArray(int i) {
            return new GeofenceRequest[i];
        }
    }

    public /* synthetic */ GeofenceRequest(List list, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, j);
    }

    @JvmStatic
    public static final GeofenceRequest build(Function1<? super a, Unit> function1) {
        CREATOR.getClass();
        Intrinsics.checkNotNullParameter(function1, "block");
        a aVar = new a();
        function1.invoke(aVar);
        ArrayList arrayList = aVar.f13290a;
        if (!arrayList.isEmpty()) {
            return new GeofenceRequest(arrayList, 0, null);
        }
        throw new IllegalArgumentException("geofenceList must not be empty.");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final long getCallbackTimeInMillis() {
        return this.callbackTimeInMillis;
    }

    public final List<Geofence> getGeofenceList() {
        return this.geofenceList;
    }

    @Override // java.lang.Object
    public String toString() {
        return "GeofenceRequest: geofenceList=" + this.geofenceList + ", callbackTimeInMillis=" + this.callbackTimeInMillis;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeTypedList(this.geofenceList);
        parcel.writeLong(this.callbackTimeInMillis);
    }

    private GeofenceRequest(List<Geofence> list, long j) {
        this.geofenceList = list;
        this.callbackTimeInMillis = j;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public GeofenceRequest(android.os.Parcel r4) {
        /*
            r3 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.oplus.deepthinker.sdk.app.geofence.Geofence$b r0 = com.oplus.deepthinker.sdk.app.geofence.Geofence.CREATOR
            java.util.ArrayList r0 = r4.createTypedArrayList(r0)
            if (r0 != 0) goto L_0x0011
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L_0x0011:
            long r1 = r4.readLong()
            r3.<init>(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deepthinker.sdk.app.geofence.GeofenceRequest.<init>(android.os.Parcel):void");
    }
}
