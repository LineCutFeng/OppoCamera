package com.baidu.platform.comapi.map;

import android.os.Bundle;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.baidu.platform.comjni.map.basemap.a;
import com.oplus.aiunit.vision.gq;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: OverlayMapCallBack.java */
/* loaded from: classes.dex */
public final class p implements a {

    /* renamed from: a  reason: collision with root package name */
    static final String f1147a = "com.baidu.platform.comapi.map.p";
    Map<Long, InnerOverlay> b = new ConcurrentHashMap();
    AppBaseMap c;

    public p(AppBaseMap appBaseMap) {
        this.c = appBaseMap;
    }

    public void a(InnerOverlay innerOverlay) {
        this.b.put(Long.valueOf(innerOverlay.mLayerID), innerOverlay);
        innerOverlay.SetMapParam(innerOverlay.mLayerID, this.c);
    }

    @Override // com.baidu.platform.comjni.map.basemap.a
    public boolean hasLayer(long j) {
        return this.b.containsKey(Long.valueOf(j));
    }

    @Override // com.baidu.platform.comjni.map.basemap.a
    public int mapLayerDataReq(Bundle bundle, long j, int i) {
        long j2;
        if (k.f1145a) {
            j2 = System.currentTimeMillis();
        } else {
            j2 = 0;
        }
        InnerOverlay innerOverlay = this.b.get(Long.valueOf(j));
        if (innerOverlay != null && (innerOverlay instanceof com.baidu.mapsdkplatform.comapi.map.z.a)) {
            com.baidu.mapsdkplatform.comapi.map.z.a aVar = (com.baidu.mapsdkplatform.comapi.map.z.a) innerOverlay;
            if (aVar.c()) {
                bundle.putString("statusupdate", innerOverlay.getData());
                if (!aVar.b()) {
                    aVar.c(false);
                }
                return aVar.getType();
            }
        }
        if (innerOverlay == null) {
            return 0;
        }
        String data = innerOverlay.getData();
        if (this.c.LayersIsShow(j)) {
            bundle.putString("jsondata", data);
            Bundle param = innerOverlay.getParam();
            if (param != null) {
                bundle.putBundle("param", param);
            }
        } else {
            bundle.putString("jsondata", null);
        }
        if (k.f1145a) {
            String str = f1147a;
            StringBuilder a2 = gq.a("MapLayerDataReq:", j, " tag:");
            a2.append(innerOverlay.getLayerTag());
            a2.append(" [");
            a2.append(System.currentTimeMillis() - j2);
            a2.append("ms] LayerData:");
            a2.append(data);
            k.a(str, a2.toString());
        }
        return innerOverlay.getType();
    }

    public void a(Overlay overlay) {
        this.b.remove(Long.valueOf(overlay.mLayerID));
    }

    public void a() {
        if (this.c != null) {
            for (Long l : this.b.keySet()) {
                if (l.longValue() > 0) {
                    this.c.ClearLayer(l.longValue());
                    this.c.RemoveLayer(l.longValue());
                }
            }
        }
        this.b.clear();
    }
}
