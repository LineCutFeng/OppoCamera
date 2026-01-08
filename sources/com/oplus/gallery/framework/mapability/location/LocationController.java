package com.oplus.gallery.framework.mapability.location;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bwb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nl;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.abilities.map.LatLng;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;

/* compiled from: LocationController.kt */
/* loaded from: classes9.dex */
public final class LocationController implements IMapAbility.d, Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14256a;
    public IMapAbility.d b;
    public bwb c;
    public Handler d;
    public int e = 1;
    public volatile boolean f;

    /* compiled from: LocationController.kt */
    @Parcelize
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\u0019\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/oplus/gallery/framework/mapability/location/LocationController$MsgBundleObject;", "Landroid/os/Parcelable;", "code", "", "extra", "", "position", "Lcom/oplus/gallery/framework/abilities/map/LatLng;", "(ILjava/lang/String;Lcom/oplus/gallery/framework/abilities/map/LatLng;)V", "getCode", "()I", "getExtra", "()Ljava/lang/String;", "getPosition", "()Lcom/oplus/gallery/framework/abilities/map/LatLng;", "component1", "component2", "component3", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", Downloads.Impl.COLUMN_FLAGS, "mapability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class MsgBundleObject implements Parcelable {
        public static final Parcelable.Creator<MsgBundleObject> CREATOR = new a();
        private final int code;
        private final String extra;
        private final LatLng position;

        /* compiled from: LocationController.kt */
        /* loaded from: classes9.dex */
        public static final class a implements Parcelable.Creator<MsgBundleObject> {
            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final MsgBundleObject createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MsgBundleObject(parcel.readInt(), parcel.readString(), (LatLng) parcel.readParcelable(MsgBundleObject.class.getClassLoader()));
            }

            /* Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final MsgBundleObject[] newArray(int i) {
                return new MsgBundleObject[i];
            }
        }

        public MsgBundleObject(int i, String str, LatLng latLng) {
            Intrinsics.checkNotNullParameter(str, "extra");
            this.code = i;
            this.extra = str;
            this.position = latLng;
        }

        public static /* synthetic */ MsgBundleObject copy$default(MsgBundleObject msgBundleObject, int i, String str, LatLng latLng, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = msgBundleObject.code;
            }
            if ((i2 & 2) != 0) {
                str = msgBundleObject.extra;
            }
            if ((i2 & 4) != 0) {
                latLng = msgBundleObject.position;
            }
            return msgBundleObject.copy(i, str, latLng);
        }

        public final int component1() {
            return this.code;
        }

        public final String component2() {
            return this.extra;
        }

        public final LatLng component3() {
            return this.position;
        }

        public final MsgBundleObject copy(int i, String str, LatLng latLng) {
            Intrinsics.checkNotNullParameter(str, "extra");
            return new MsgBundleObject(i, str, latLng);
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
            if (!(obj instanceof MsgBundleObject)) {
                return false;
            }
            MsgBundleObject msgBundleObject = (MsgBundleObject) obj;
            if (this.code == msgBundleObject.code && Intrinsics.areEqual(this.extra, msgBundleObject.extra) && Intrinsics.areEqual(this.position, msgBundleObject.position)) {
                return true;
            }
            return false;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getExtra() {
            return this.extra;
        }

        public final LatLng getPosition() {
            return this.position;
        }

        @Override // java.lang.Object
        public int hashCode() {
            int i;
            int b = nl.b(this.extra, Integer.hashCode(this.code) * 31, 31);
            LatLng latLng = this.position;
            if (latLng == null) {
                i = 0;
            } else {
                i = latLng.hashCode();
            }
            return b + i;
        }

        @Override // java.lang.Object
        public String toString() {
            return "MsgBundleObject(code=" + this.code + ", extra=" + this.extra + ", position=" + this.position + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeInt(this.code);
            parcel.writeString(this.extra);
            parcel.writeParcelable(this.position, i);
        }
    }

    public LocationController(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14256a = context;
    }

    public final void a(int i, String str, LatLng latLng) {
        MsgBundleObject msgBundleObject = new MsgBundleObject(i, str, latLng);
        Handler handler = this.d;
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(1);
            Intrinsics.checkNotNullExpressionValue(obtainMessage, "obtainMessage(...)");
            Bundle bundle = new Bundle();
            bundle.putParcelable("location_msg_key", msgBundleObject);
            obtainMessage.setData(bundle);
            handler.sendMessage(obtainMessage);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility.d
    public final void b(int i, String str, LatLng latLng) {
        Intrinsics.checkNotNullParameter(str, "extra");
        if (i == 3) {
            kg8.b("LocationHelper", 3, "Location success");
            this.e = 1;
            this.f = false;
            Handler handler = this.d;
            if (handler != null) {
                handler.removeMessages(2);
            }
            a(i, str, latLng);
        } else if (i == 4) {
            kg8.b("LocationHelper", 3, "Location failed");
            this.e = 1;
            this.f = false;
            Handler handler2 = this.d;
            if (handler2 != null) {
                handler2.removeMessages(2);
            }
            a(4, str, null);
        } else if (i != 6) {
            a(i, str, latLng);
        } else if (this.e <= 3) {
            kg8.b("LocationHelper", 3, "Location failed and retry, locationFailRetryCount:" + this.e);
            a(6, "network location failed retry:" + this.e, latLng);
            this.e = this.e + 1;
            bwb bwb = this.c;
            if (bwb != null) {
                bwb.b();
            }
            c(this.b);
        } else {
            kg8.b("LocationHelper", 3, "Location failed and retry more than 3 times");
            this.e = 1;
            this.f = false;
            Handler handler3 = this.d;
            if (handler3 != null) {
                handler3.removeMessages(2);
            }
            a(4, "network location failed retry,finally failed:" + str, null);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:72:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0148  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(com.oplus.gallery.framework.abilities.map.IMapAbility.d r15) {
        /*
        // Method dump skipped, instructions count: 433
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.mapability.location.LocationController.c(com.oplus.gallery.framework.abilities.map.IMapAbility$d):void");
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        boolean z;
        IMapAbility.d dVar;
        Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
        int i = message.what;
        MsgBundleObject msgBundleObject = null;
        if (i == 1) {
            if (bi8.c0() >= 33) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                msgBundleObject = (MsgBundleObject) message.getData().getParcelable("location_msg_key", MsgBundleObject.class);
            } else {
                Parcelable parcelable = message.getData().getParcelable("location_msg_key");
                if (parcelable instanceof MsgBundleObject) {
                    msgBundleObject = (MsgBundleObject) parcelable;
                }
            }
            kg8.b("LocationHelper", 3, "locationResultInvoke msgBundleObject " + msgBundleObject + ", msg: " + message);
            if (!(msgBundleObject == null || (dVar = this.b) == null)) {
                dVar.b(msgBundleObject.getCode(), msgBundleObject.getExtra(), msgBundleObject.getPosition());
            }
        } else if (i == 2) {
            kg8.G(3, "LocationHelper", "now, location is timeout!");
            b(4, "location timeout", null);
        }
        return true;
    }
}
