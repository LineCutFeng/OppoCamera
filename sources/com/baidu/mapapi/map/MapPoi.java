package com.baidu.mapapi.map;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.map.MapBundleKey;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MapPoi {

    /* renamed from: a  reason: collision with root package name */
    String f667a;
    LatLng b;
    String c;
    TrafficUGCType d = TrafficUGCType.NoTrafficUGC;

    /* loaded from: classes.dex */
    public enum TrafficUGCType {
        NoTrafficUGC,
        TrafficConstruction,
        TrafficJam,
        TrafficBlocking,
        TrafficEmergency
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            String optString = jSONObject.optString(MapBundleKey.MapObjKey.OBJ_TEXT);
            this.f667a = optString;
            if (optString != null && !optString.equals("")) {
                this.f667a = this.f667a.replaceAll("\\\\", "").replaceAll("/?[a-zA-Z]{1,10};", "").replaceAll("<[^>]*>", "").replaceAll("[(/>)<]", "");
            }
            this.b = CoordUtil.decodeNodeLocation(jSONObject.optString(MapBundleKey.MapObjKey.OBJ_GEO));
            this.c = jSONObject.optString("ud");
            int i = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE);
            if (i == 0) {
                this.d = TrafficUGCType.TrafficConstruction;
            } else if (i == 2040) {
                this.d = TrafficUGCType.TrafficJam;
            } else if (i == 2041) {
                this.d = TrafficUGCType.TrafficBlocking;
            } else if (i == 2042) {
                this.d = TrafficUGCType.TrafficEmergency;
            } else {
                this.d = TrafficUGCType.NoTrafficUGC;
            }
        }
    }

    public String getName() {
        return this.f667a;
    }

    public LatLng getPosition() {
        return this.b;
    }

    public TrafficUGCType getTrafficUGCType() {
        return this.d;
    }

    public String getUid() {
        return this.c;
    }
}
