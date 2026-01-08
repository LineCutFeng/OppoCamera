package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.nearx.track.internal.common.EventNetType;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashWifi;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventRealTime;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventWifi;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: TrackEventUtils.kt */
/* loaded from: classes11.dex */
public final class omm {
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0102  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.qoa a(java.lang.String r19) {
        /*
        // Method dump skipped, instructions count: 262
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.omm.a(java.lang.String):com.oplus.aiunit.vision.qoa");
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0045 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0048 A[ORIG_RETURN, RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Class b(int r4, int r5) {
        /*
            com.oplus.nearx.track.internal.common.EventNetType r0 = com.oplus.nearx.track.internal.common.EventNetType.NET_TYPE_ALL_NET
            int r0 = r0.value()
            if (r4 != r0) goto L_0x000a
            r4 = 1
            goto L_0x000b
        L_0x000a:
            r4 = 0
        L_0x000b:
            com.oplus.nearx.track.internal.common.UploadType r0 = com.oplus.nearx.track.internal.common.UploadType.REALTIME
            int r0 = r0.value()
            if (r5 != r0) goto L_0x0016
            java.lang.Class<com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventRealTime> r4 = com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventRealTime.class
            goto L_0x004a
        L_0x0016:
            com.oplus.nearx.track.internal.common.UploadType r0 = com.oplus.nearx.track.internal.common.UploadType.TIMING
            int r0 = r0.value()
            if (r5 != r0) goto L_0x0021
            if (r4 == 0) goto L_0x0048
            goto L_0x0045
        L_0x0021:
            com.oplus.nearx.track.internal.common.UploadType r0 = com.oplus.nearx.track.internal.common.UploadType.HASH
            int r0 = r0.value()
            if (r5 != r0) goto L_0x0031
            if (r4 == 0) goto L_0x002e
            java.lang.Class<com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashAllNet> r4 = com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashAllNet.class
            goto L_0x004a
        L_0x002e:
            java.lang.Class<com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashWifi> r4 = com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashWifi.class
            goto L_0x004a
        L_0x0031:
            com.oplus.aiunit.vision.i0c r0 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.String r1 = "return TrackEventAllNet or TrackEventWifi when uploadType=["
            java.lang.String r2 = "] is wrong"
            java.lang.String r5 = com.oplus.aiunit.vision.onb.a(r1, r5, r2)
            r1 = 0
            r2 = 12
            java.lang.String r3 = "TrackExt"
            com.oplus.aiunit.vision.i0c.m(r0, r3, r5, r1, r2)
            if (r4 == 0) goto L_0x0048
        L_0x0045:
            java.lang.Class<com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventAllNet> r4 = com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventAllNet.class
            goto L_0x004a
        L_0x0048:
            java.lang.Class<com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventWifi> r4 = com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventWifi.class
        L_0x004a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.omm.b(int, int):java.lang.Class");
    }

    public static int c(Class cls) {
        Intrinsics.checkParameterIsNotNull(cls, "clazz");
        if (Intrinsics.areEqual(cls, TrackEventRealTime.class)) {
            return EventNetType.NET_TYPE_ALL_NET.value();
        }
        if (Intrinsics.areEqual(cls, TrackEventHashWifi.class)) {
            return EventNetType.NET_TYPE_WIFI.value();
        }
        if (Intrinsics.areEqual(cls, TrackEventHashAllNet.class)) {
            return EventNetType.NET_TYPE_ALL_NET.value();
        }
        if (Intrinsics.areEqual(cls, TrackEventWifi.class)) {
            return EventNetType.NET_TYPE_WIFI.value();
        }
        if (Intrinsics.areEqual(cls, TrackEventAllNet.class)) {
            return EventNetType.NET_TYPE_ALL_NET.value();
        }
        i0c i0c = tmm.f10424a;
        i0c.m(i0c, "TrackExt", "return all_net when clazz=[" + cls + "] is wrong", null, 12);
        return EventNetType.NET_TYPE_ALL_NET.value();
    }

    public static int d(Class cls) {
        Intrinsics.checkParameterIsNotNull(cls, "clazz");
        if (Intrinsics.areEqual(cls, TrackEventRealTime.class)) {
            return UploadType.REALTIME.value();
        }
        if (Intrinsics.areEqual(cls, TrackEventHashAllNet.class)) {
            return UploadType.HASH.value();
        }
        if (Intrinsics.areEqual(cls, TrackEventHashWifi.class)) {
            return UploadType.HASH.value();
        }
        if (Intrinsics.areEqual(cls, TrackEventAllNet.class)) {
            return UploadType.TIMING.value();
        }
        if (Intrinsics.areEqual(cls, TrackEventWifi.class)) {
            return UploadType.TIMING.value();
        }
        i0c i0c = tmm.f10424a;
        i0c.m(i0c, "TrackExt", "return TIMING when clazz=[" + cls + "] is wrong", null, 12);
        return UploadType.TIMING.value();
    }

    public static JSONObject e(qoa qoa) {
        Intrinsics.checkParameterIsNotNull(qoa, NotificationCompat.CATEGORY_EVENT);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("_id", qoa.get_id());
        jSONObject.put("data", qoa.getData());
        jSONObject.put("eventTime", qoa.getEventTime());
        jSONObject.put("netType", qoa.getNetType());
        jSONObject.put("isRealTime", qoa.isRealTime());
        jSONObject.put("uploadType", qoa.getUploadType());
        jSONObject.put("encryptType", qoa.getEncryptType());
        jSONObject.put("dataType", qoa.getDataType());
        jSONObject.put("eventCacheStatus", qoa.getEventCacheStatus());
        return jSONObject;
    }
}
