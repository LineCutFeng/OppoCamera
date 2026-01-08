package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import com.oplus.gallery.framework.abilities.watermark.conifg.RestrictWatermarkResourceType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RestrictWatermarkResourcesLoadingTemplate.kt */
/* loaded from: classes9.dex */
public final class mxi implements s6i {

    /* renamed from: a  reason: collision with root package name */
    public final k3j f7371a;
    public final Map<String, ArrayList<f3j>> b;
    public final f3j c;
    public final Map<Integer, Float> d;
    public final Lazy e = LazyKt.lazy(new lxi(this));

    public mxi(k3j k3j, Map map, f3j f3j, LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(k3j, "template");
        Intrinsics.checkNotNullParameter(map, "styleJsonResourceMap");
        Intrinsics.checkNotNullParameter(f3j, Downloads.Impl.COLUMN_APP_DATA);
        Intrinsics.checkNotNullParameter(linkedHashMap, "totalProgress");
        this.f7371a = k3j;
        this.b = map;
        this.c = f3j;
        this.d = linkedHashMap;
    }

    public static boolean b(f3j f3j) {
        int i = f3j.c;
        if (i == RestrictWatermarkResourceType.SMALL_THUMBNAIL.getValue() || i == RestrictWatermarkResourceType.LARGE_THUMBNAIL.getValue() || i == RestrictWatermarkResourceType.CAMERA_THUMBNAIL.getValue()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.s6i
    public final void a(long j, long j2, boolean z) {
        float f;
        boolean z2;
        if (j2 > 0) {
            f = (((float) j) * 100.0f) / ((float) j2);
        } else {
            f = 0.0f;
        }
        Float valueOf = Float.valueOf(f);
        f3j f3j = this.c;
        this.d.put(Integer.valueOf(f3j.hashCode()), valueOf);
        int i = (int) f;
        k3j k3j = this.f7371a;
        k3j.getClass();
        k3j.g(new tn(i));
        Map map = (Map) this.e.getValue();
        if (map != null) {
            String str = f3j.g;
            Map map2 = (Map) map.get(str);
            if (map2 != null) {
                int i2 = 0;
                if (f3j.c == RestrictWatermarkResourceType.NONE.getValue() || b(f3j)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    map2.put(f3j.d, Integer.valueOf(i));
                    int sumOfInt = CollectionsKt.sumOfInt(map2.values());
                    if (sumOfInt > 0) {
                        i2 = sumOfInt / map2.size();
                    }
                    kg8.c("RestrictWatermarkResourcesLoadingTemplate", 3, new jxi(str, i2));
                } else if (b(f3j) && i == 100) {
                    kg8.c("RestrictWatermarkResourcesLoadingTemplate", 3, new kxi(str, this));
                }
            }
        }
    }
}
