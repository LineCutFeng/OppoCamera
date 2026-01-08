package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.Marker;
import com.oplus.aiunit.vision.dda;
import com.oplus.gallery.framework.abilities.map.LatLng;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MapMarkerWrapper.kt */
/* loaded from: classes9.dex */
public final class h7c implements dda.b {

    /* renamed from: a  reason: collision with root package name */
    public final Marker f4945a;

    public h7c(Marker marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        this.f4945a = marker;
    }

    @Override // com.oplus.aiunit.vision.dda.b
    public final void a(LatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "position");
        this.f4945a.setPosition(new com.baidu.mapapi.model.LatLng(latLng.getLatitude(), latLng.getLongitude()));
    }

    @Override // com.oplus.aiunit.vision.dda.b
    public final void b(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.f4945a.setIcon(BitmapDescriptorFactory.fromBitmap(bitmap));
    }

    @Override // com.oplus.aiunit.vision.dda.b
    public final void c() {
        this.f4945a.setToTop();
    }

    public final boolean equals(Object obj) {
        Bitmap bitmap;
        boolean z;
        boolean z2;
        if (!(obj instanceof h7c)) {
            return false;
        }
        Marker marker = ((h7c) obj).f4945a;
        Marker marker2 = this.f4945a;
        BitmapDescriptor icon = marker2.getIcon();
        Bitmap bitmap2 = null;
        if (icon != null) {
            bitmap = icon.getBitmap();
        } else {
            bitmap = null;
        }
        BitmapDescriptor icon2 = marker.getIcon();
        if (icon2 != null) {
            bitmap2 = icon2.getBitmap();
        }
        if (!Intrinsics.areEqual(bitmap, bitmap2)) {
            return false;
        }
        if (marker2.getPosition().latitude == marker.getPosition().latitude) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        if (marker2.getPosition().longitude == marker.getPosition().longitude) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.dda.b
    public final Bitmap getIcon() {
        BitmapDescriptor icon = this.f4945a.getIcon();
        if (icon != null) {
            return icon.getBitmap();
        }
        return null;
    }

    public final int hashCode() {
        Bitmap bitmap;
        Object[] objArr = new Object[3];
        Marker marker = this.f4945a;
        BitmapDescriptor icon = marker.getIcon();
        if (icon != null) {
            bitmap = icon.getBitmap();
        } else {
            bitmap = null;
        }
        objArr[0] = bitmap;
        objArr[1] = Double.valueOf(marker.getPosition().latitude);
        objArr[2] = Double.valueOf(marker.getPosition().longitude);
        return Objects.hash(objArr);
    }

    @Override // com.oplus.aiunit.vision.dda.b
    public final boolean isVisible() {
        return this.f4945a.isVisible();
    }

    @Override // com.oplus.aiunit.vision.dda.b
    public final void setVisible(boolean z) {
        this.f4945a.setVisible(z);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" oppoMarker: ");
        Marker marker = this.f4945a;
        sb.append(marker);
        sb.append(", isVisible ");
        sb.append(marker.isVisible());
        return sb.toString();
    }
}
