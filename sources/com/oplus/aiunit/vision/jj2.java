package com.oplus.aiunit.vision;

import android.location.Location;
import com.coui.appcompat.uiutil.COUIBackgroundBlurBuilder;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.abilities.map.LatLng;
import java.util.Arrays;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class jj2 implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5917a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jj2(Object obj, int i) {
        this.f5917a = i;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z;
        boolean z2;
        int i = this.f5917a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((COUIBackgroundBlurBuilder) obj2).lambda$applyBlurBackground$0((Boolean) obj);
                return;
            default:
                bwb bwb = (bwb) obj2;
                Location location = (Location) obj;
                Intrinsics.checkNotNullParameter(bwb, "this$0");
                bwb.getClass();
                IMapAbility.d dVar = bwb.d;
                if (location == null) {
                    kg8.G(3, "LocalLocation", "coordinate null, return");
                    dVar.b(6, "coordinate unavailable", null);
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                StringBuilder a2 = gq.a("onLocationChanged, endTime:", currentTimeMillis, ", location spendTime:");
                a2.append(currentTimeMillis - bwb.f);
                a2.append(", currentLocation: ");
                a2.append(location.getProvider());
                a2.append(", ");
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String format = String.format(" %.3f, %.3f", Arrays.copyOf(new Object[]{Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude())}, 2));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                a2.append(format);
                kg8.b("LocalLocation", 3, a2.toString());
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                boolean z3 = true;
                if (Double.compare(latitude, -99.0d) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (Double.compare(longitude, -189.0d) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                kg8.b("LocationUtil", 3, x8b.a("isValidCoordinate: ", z, ", ", z2));
                if (!z || !z2) {
                    z3 = false;
                }
                if (!z3) {
                    kg8.G(3, "LocalLocation", "coordinate unavailable");
                    dVar.b(6, "coordinate unavailable", null);
                    return;
                }
                dVar.b(3, "network location success", new LatLng(location.getLatitude(), location.getLongitude()));
                return;
        }
    }
}
