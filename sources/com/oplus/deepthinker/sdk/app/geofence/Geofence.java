package com.oplus.deepthinker.sdk.app.geofence;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Geofence.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u000e\u0018\u0000 &2\u00020\u0001:\u0003'()BC\b\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010!\u001a\u00020\u001c¢\u0006\u0004\b#\u0010$B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b#\u0010%J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 ¨\u0006*"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/geofence/Geofence;", "Landroid/os/Parcelable;", "", "toString", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "", "longitude", "D", "getLongitude", "()D", "latitude", "getLatitude", StoryBoardUtils.VALUE_RADIUS, "I", "getRadius", "()I", "transitionTypes", "getTransitionTypes", "", "loiteringDelayMs", "J", "getLoiteringDelayMs", "()J", "expirationDurationInMillis", "getExpirationDurationInMillis", "<init>", "(Ljava/lang/String;DDIIJJ)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "b", "TransitionType", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public final class Geofence implements Parcelable {
    public static final b CREATOR = new b();
    private static final int DWELL_VALUE = 4;
    private static final int ENTER_VALUE = 1;
    private static final int EXIT_VALUE = 2;
    public static final long LOITERING_DELAY_NOT_SET = 0;
    public static final int MIN_RADIUS = 150;
    public static final long NEVER_EXPIRE = 0;
    private static final int UNKNOWN_VALUE = 0;
    private final long expirationDurationInMillis;
    private final String id;
    private final double latitude;
    private final long loiteringDelayMs;
    private final double longitude;
    private final int radius;
    private final int transitionTypes;

    /* compiled from: Geofence.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/geofence/Geofence$TransitionType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "ENTER", "EXIT", "DWELL", "UNKNOWN", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public enum TransitionType {
        ENTER(1),
        EXIT(2),
        DWELL(4),
        UNKNOWN(0);
        
        private final int value;

        TransitionType(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* compiled from: Geofence.kt */
    /* loaded from: classes7.dex */
    public static final class a {
        public a() {
            TransitionType.UNKNOWN.getValue();
        }
    }

    /* compiled from: Geofence.kt */
    /* loaded from: classes7.dex */
    public static final class b implements Parcelable.Creator<Geofence> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final Geofence createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Geofence(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final Geofence[] newArray(int i) {
            return new Geofence[i];
        }
    }

    public /* synthetic */ Geofence(String str, double d, double d2, int i, int i2, long j, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, d, d2, i, i2, j, j2);
    }

    @JvmStatic
    public static final Geofence build(Function1<? super a, Unit> function1) {
        CREATOR.getClass();
        Intrinsics.checkNotNullParameter(function1, "block");
        function1.invoke(new a());
        Intrinsics.checkNotNull(null);
        throw null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final long getExpirationDurationInMillis() {
        return this.expirationDurationInMillis;
    }

    public final String getId() {
        return this.id;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final long getLoiteringDelayMs() {
        return this.loiteringDelayMs;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final int getRadius() {
        return this.radius;
    }

    public final int getTransitionTypes() {
        return this.transitionTypes;
    }

    @Override // java.lang.Object
    public String toString() {
        return "Geofence: GeofenceId=" + ((Object) this.id) + ", Longitude=" + this.longitude + ", Latitude=" + this.latitude + ", Radius=" + this.radius + ", TransitionTypes=" + this.transitionTypes + ", LoiteringDelay=" + this.loiteringDelayMs + ", Expiration=" + this.expirationDurationInMillis;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.id);
        parcel.writeDouble(this.longitude);
        parcel.writeDouble(this.latitude);
        parcel.writeInt(this.radius);
        parcel.writeInt(this.transitionTypes);
        parcel.writeLong(this.loiteringDelayMs);
        parcel.writeLong(this.expirationDurationInMillis);
    }

    private Geofence(String str, double d, double d2, int i, int i2, long j, long j2) {
        this.id = str;
        this.longitude = d;
        this.latitude = d2;
        this.radius = i;
        this.transitionTypes = i2;
        this.loiteringDelayMs = j;
        this.expirationDurationInMillis = j2;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public Geofence(Parcel parcel) {
        this(parcel.readString(), parcel.readDouble(), parcel.readDouble(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readLong());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
