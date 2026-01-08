package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Point;
import com.oplus.aiunit.vision.fx8;
import com.oplus.aiunit.vision.tne;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.abilities.map.LatLng;
import com.oplus.gallery.framework.mapability.location.LocationController;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: MapWrapper.kt */
@SourceDebugExtension({"SMAP\nMapWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapWrapper.kt\ncom/oplus/gallery/framework/mapability/MapWrapper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,514:1\n215#2,2:515\n*S KotlinDebug\n*F\n+ 1 MapWrapper.kt\ncom/oplus/gallery/framework/mapability/MapWrapper\n*L\n501#1:515,2\n*E\n"})
/* loaded from: classes9.dex */
public final class m9c implements IMapAbility.d, tne.b {

    /* renamed from: a  reason: collision with root package name */
    public String f7091a;
    public v8c b;
    public fx8 c;
    public tne d;
    public g7c e;
    public IMapAbility.k f;
    public LocationController g;
    public IMapAbility.a h;
    public IMapAbility.h i;
    public boolean j;
    public boolean k;
    public boolean l;
    public final LinkedHashMap m = new LinkedHashMap();

    @Override // com.oplus.aiunit.vision.tne.b
    public final void a(ArrayList<fue> arrayList, Point point) {
        IMapAbility.k kVar;
        kg8.b("MapWrapper", 3, "onPick items " + arrayList + ", point " + point);
        if (arrayList != null && point != null && (!arrayList.isEmpty()) && (kVar = this.f) != null) {
            kVar.a(arrayList, point);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility.d
    public final void b(int i, String str, LatLng latLng) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(str, "extra");
        StringBuilder sb = new StringBuilder("onLocationResult resultCode ");
        sb.append(i);
        sb.append(", extra ");
        sb.append(str);
        sb.append(", isCaptureMap ");
        al2.b(sb, this.k, "MapWrapper", 3);
        if (i == 3 && latLng != null) {
            v8c v8c = this.b;
            if (v8c != null) {
                if (this.j) {
                    f = 10.0f;
                } else {
                    f = 14.0f;
                }
                if (this.l) {
                    f2 = 0.1f;
                } else {
                    f2 = 0.0f;
                }
                v8c.d(latLng, f, f2, true, this.k);
            }
        } else if (i == 4 || i == 6) {
            if (!this.k || !this.j) {
                kg8.b("MapWrapper", 3, "onLocationResult retry or failed");
            } else {
                IMapAbility.a aVar = this.h;
                if (aVar != null) {
                    aVar.a(new LatLng(Double.NaN, Double.NaN), null, 1);
                }
            }
        }
        for (Map.Entry entry : this.m.entrySet()) {
            ((IMapAbility.d) entry.getValue()).b(i, str, latLng);
        }
    }

    public final String c(IMapAbility.e eVar) {
        if (this.f7091a == null) {
            StringBuilder sb = new StringBuilder("config:");
            sb.append(eVar.hashCode());
            sb.append("randomId:");
            String uuid = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
            sb.append(StringsKt__StringsJVMKt.replace$default(uuid, "-", "", false, 4, (Object) null));
            this.f7091a = sb.toString();
        }
        String str = this.f7091a;
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
        return str;
    }

    public final void d(IMapAbility.e eVar, Context context, h7a h7a, pba pba) {
        String str;
        IMapAbility.f fVar = eVar.d;
        qwb qwb = null;
        if (fVar != null) {
            str = fVar.d;
        } else {
            str = null;
        }
        if (fVar != null) {
            qwb = fVar.c;
        }
        fx8 fx8 = new fx8(context, this.e, this.b);
        fx8.k = this.d;
        if (qwb != null) {
            fx8.g = qwb;
            fx8.d dVar = fx8.f;
            if (dVar != null) {
                synchronized (dVar) {
                    dVar.c = true;
                    dVar.notifyAll();
                }
            }
            IMapAbility.EntranceType entranceType = eVar.f14162a;
            if (entranceType == IMapAbility.EntranceType.IMAGE_DETAIL_INNER || entranceType == IMapAbility.EntranceType.IMAGE_DETAIL_OUTER) {
                fx8.q = qwb;
            }
            if (eVar.f14162a == IMapAbility.EntranceType.IMAGE_DETAIL_OUTER) {
                fx8.p = true;
            }
        }
        if (str == null) {
            fx8.b(false);
        } else {
            fx8.b(true);
        }
        IMapAbility.l lVar = eVar.g;
        if (lVar != null) {
            fx8.o = lVar;
        }
        this.c = fx8;
        if (h7a != null) {
            fx8.m = h7a;
            fx8.n = pba;
            if (fx8.l == null) {
                fx8.l = new pv2(h7a, pba);
                kg8.b("GeocodeClustering", 3, "initCacheStrategyContext: mCacheStrategyContext:" + fx8.l);
            }
        }
        fx8.d();
        StringBuilder sb = new StringBuilder("initGeocodecClustering this ");
        sb.append(this);
        sb.append(", cluster ");
        sb.append(this.c);
        sb.append(" mapLocationAlbum ");
        sb.append(this.e);
        sb.append(" hintImage ");
        sb.append(qwb);
        sb.append(", singleItemPathString ");
        t58.c(sb, str, "MapWrapper", 3);
    }
}
