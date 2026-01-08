package com.oplus.deepthinker.sdk.app.userprofile.labels;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.k3f;
import com.oplus.aiunit.vision.l65;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResidenceInfo.kt */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J=\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0007HÖ\u0001J\t\u0010%\u001a\u00020\tHÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006&"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/userprofile/labels/LocationClusterInfo;", "", "longitude", "", "latitude", "chaos", "appearNum", "", "mainWifi", "", "(DDDILjava/lang/String;)V", "getAppearNum", "()I", "setAppearNum", "(I)V", "getChaos", "()D", "setChaos", "(D)V", "getLatitude", "setLatitude", "getLongitude", "setLongitude", "getMainWifi", "()Ljava/lang/String;", "setMainWifi", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class LocationClusterInfo {
    private int appearNum;
    private double chaos;
    private double latitude;
    private double longitude;
    private String mainWifi;

    public LocationClusterInfo(double d, double d2, double d3, int i, String str) {
        this.longitude = d;
        this.latitude = d2;
        this.chaos = d3;
        this.appearNum = i;
        this.mainWifi = str;
    }

    public static /* synthetic */ LocationClusterInfo copy$default(LocationClusterInfo locationClusterInfo, double d, double d2, double d3, int i, String str, int i2, Object obj) {
        double d4;
        double d5;
        double d6;
        int i3;
        String str2;
        if ((i2 & 1) != 0) {
            d4 = locationClusterInfo.longitude;
        } else {
            d4 = d;
        }
        if ((i2 & 2) != 0) {
            d5 = locationClusterInfo.latitude;
        } else {
            d5 = d2;
        }
        if ((i2 & 4) != 0) {
            d6 = locationClusterInfo.chaos;
        } else {
            d6 = d3;
        }
        if ((i2 & 8) != 0) {
            i3 = locationClusterInfo.appearNum;
        } else {
            i3 = i;
        }
        if ((i2 & 16) != 0) {
            str2 = locationClusterInfo.mainWifi;
        } else {
            str2 = str;
        }
        return locationClusterInfo.copy(d4, d5, d6, i3, str2);
    }

    public final double component1() {
        return this.longitude;
    }

    public final double component2() {
        return this.latitude;
    }

    public final double component3() {
        return this.chaos;
    }

    public final int component4() {
        return this.appearNum;
    }

    public final String component5() {
        return this.mainWifi;
    }

    public final LocationClusterInfo copy(double d, double d2, double d3, int i, String str) {
        return new LocationClusterInfo(d, d2, d3, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationClusterInfo)) {
            return false;
        }
        LocationClusterInfo locationClusterInfo = (LocationClusterInfo) obj;
        if (Intrinsics.areEqual((Object) Double.valueOf(this.longitude), (Object) Double.valueOf(locationClusterInfo.longitude)) && Intrinsics.areEqual((Object) Double.valueOf(this.latitude), (Object) Double.valueOf(locationClusterInfo.latitude)) && Intrinsics.areEqual((Object) Double.valueOf(this.chaos), (Object) Double.valueOf(locationClusterInfo.chaos)) && this.appearNum == locationClusterInfo.appearNum && Intrinsics.areEqual(this.mainWifi, locationClusterInfo.mainWifi)) {
            return true;
        }
        return false;
    }

    public final int getAppearNum() {
        return this.appearNum;
    }

    public final double getChaos() {
        return this.chaos;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getMainWifi() {
        return this.mainWifi;
    }

    public int hashCode() {
        int i;
        int a2 = l65.a(this.appearNum, k3f.a(this.chaos, k3f.a(this.latitude, Double.hashCode(this.longitude) * 31, 31), 31), 31);
        String str = this.mainWifi;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return a2 + i;
    }

    public final void setAppearNum(int i) {
        this.appearNum = i;
    }

    public final void setChaos(double d) {
        this.chaos = d;
    }

    public final void setLatitude(double d) {
        this.latitude = d;
    }

    public final void setLongitude(double d) {
        this.longitude = d;
    }

    public final void setMainWifi(String str) {
        this.mainWifi = str;
    }

    public String toString() {
        return "LocationClusterInfo(longitude=" + this.longitude + ", latitude=" + this.latitude + ", chaos=" + this.chaos + ", appearNum=" + this.appearNum + ", mainWifi=" + ((Object) this.mainWifi) + ')';
    }

    public /* synthetic */ LocationClusterInfo(double d, double d2, double d3, int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, d3, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? null : str);
    }
}
