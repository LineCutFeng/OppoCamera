package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import android.widget.TextView;
import com.oplus.cast.service.sdk.DeviceInfo;
import com.oplus.cast.service.sdk.PlayContentInfo;
import com.oplus.cast.service.sdk.RemoteDeviceContentInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ConfigAddress.kt */
@SourceDebugExtension({"SMAP\nConfigAddress.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigAddress.kt\ncom/oplus/gallery/business_lib/model/data/location/api/ConfigAddressKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,334:1\n1#2:335\n*E\n"})
/* loaded from: classes8.dex */
public final class fq4 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f4238a = false;
    public static boolean b = false;
    public static Context c;

    public static DeviceInfo a(o73 o73) {
        Log.d("ConvertUtil", "copyFromCastDevice");
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setDeviceIp(o73.b);
        deviceInfo.setRemoteIp(o73.c);
        deviceInfo.setDeviceManufacturer(o73.e);
        deviceInfo.setDeviceName(o73.f7918a);
        deviceInfo.setDevicePort(o73.d);
        deviceInfo.setSupportContext(o73.g);
        deviceInfo.setSupportMirror(o73.f);
        deviceInfo.setUid(o73.h);
        deviceInfo.setDeviceType(o73.i);
        deviceInfo.setDisplayID(o73.j);
        deviceInfo.setDisplayDPI(o73.k);
        return deviceInfo;
    }

    public static npi b(RemoteDeviceContentInfo remoteDeviceContentInfo) {
        Log.d("ConvertUtil", "copyFromDeviceContentInfo");
        if (remoteDeviceContentInfo == null) {
            return null;
        }
        npi npi = new npi();
        npi.f7703a = remoteDeviceContentInfo.getManufacturer();
        npi.b = remoteDeviceContentInfo.getModel();
        npi.c = remoteDeviceContentInfo.getHwVersion();
        npi.d = remoteDeviceContentInfo.getSwVersion();
        npi.e = remoteDeviceContentInfo.getUuid();
        npi.g = remoteDeviceContentInfo.getDeviceName();
        npi.f = remoteDeviceContentInfo.getLocalAddress();
        npi.h = remoteDeviceContentInfo.getSupportProprietary();
        npi.i = remoteDeviceContentInfo.getCanInstallCustomizedVer();
        return npi;
    }

    public static o73 c(DeviceInfo deviceInfo) {
        Log.d("ConvertUtil", "copyFromDeviceInfo");
        if (deviceInfo == null) {
            return null;
        }
        o73 o73 = new o73();
        o73.b = deviceInfo.getDeviceIp();
        o73.c = deviceInfo.getRemoteIp();
        o73.e = deviceInfo.getDeviceManufacturer();
        o73.f7918a = deviceInfo.getDeviceName();
        o73.d = deviceInfo.getDevicePort();
        o73.g = deviceInfo.isSupportContext();
        o73.f = deviceInfo.isSupportMirror();
        o73.h = deviceInfo.getUid();
        o73.i = deviceInfo.getDeviceType();
        o73.j = deviceInfo.getDisplayID();
        o73.k = deviceInfo.getDisplayDPI();
        return o73;
    }

    public static gbh d(PlayContentInfo playContentInfo) {
        Log.d("ConvertUtil", "copyFromPlayContent");
        if (playContentInfo == null) {
            return null;
        }
        gbh gbh = new gbh();
        gbh.f4510a = playContentInfo.getPlayerName();
        gbh.c = playContentInfo.getCurrentPlayUniqueId();
        gbh.b.f5826a = playContentInfo.getPlayState();
        gbh.d = playContentInfo.getPosition();
        gbh.e = playContentInfo.getDuration();
        gbh.f = playContentInfo.getVolume();
        gbh.g = playContentInfo.getMute();
        gbh.h = playContentInfo.getPlaySpeed();
        gbh.i = playContentInfo.getmCustomExtra();
        return gbh;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0062  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.HashMap e(int r4) {
        /*
            java.util.concurrent.ThreadPoolExecutor r0 = com.oplus.aiunit.vision.ugo.f10804a
            int r0 = com.oplus.aiunit.vision.cho.f2803a
            r1 = 10000(0x2710, float:1.4013E-41)
            if (r4 > r0) goto L_0x000c
            if (r4 <= 0) goto L_0x000c
            r0 = r1
            goto L_0x000e
        L_0x000c:
            r0 = 10001(0x2711, float:1.4014E-41)
        L_0x000e:
            java.lang.String r2 = ""
            if (r0 != r1) goto L_0x006b
            java.util.ArrayList r4 = com.oplus.aiunit.vision.ugo.g(r4)
            boolean r0 = com.oplus.aiunit.vision.fq4.f4238a
            java.lang.String r1 = "IDHelper"
            if (r0 != 0) goto L_0x0022
            java.lang.String r0 = "1001"
            android.util.Log.e(r1, r0)
            goto L_0x003b
        L_0x0022:
            boolean r0 = com.oplus.aiunit.vision.fq4.b
            if (r0 != 0) goto L_0x002c
            java.lang.String r0 = "1002"
            android.util.Log.e(r1, r0)
            goto L_0x003b
        L_0x002c:
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            if (r0 != r3) goto L_0x003d
            java.lang.String r0 = "1003"
            android.util.Log.e(r1, r0)
        L_0x003b:
            r0 = 0
            goto L_0x003e
        L_0x003d:
            r0 = 1
        L_0x003e:
            if (r0 != 0) goto L_0x0062
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Iterator r4 = r4.iterator()
        L_0x0049:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L_0x0061
            java.lang.Object r1 = r4.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r3 = "OUID_STATUS"
            if (r1 != r3) goto L_0x005c
            java.lang.String r3 = "FALSE"
            goto L_0x005d
        L_0x005c:
            r3 = r2
        L_0x005d:
            r0.put(r1, r3)
            goto L_0x0049
        L_0x0061:
            return r0
        L_0x0062:
            com.oplus.aiunit.vision.ygo r0 = com.oplus.aiunit.vision.ygo.a.f12553a
            android.content.Context r1 = com.oplus.aiunit.vision.fq4.c
            java.util.HashMap r4 = r0.e(r1, r4)
            return r4
        L_0x006b:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r0 = com.oplus.aiunit.vision.xj2.b(r0, r2)
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fq4.e(int):java.util.HashMap");
    }

    public static final wxh f(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(textView, "textView");
        return new wxh(textView, str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00a8, code lost:
        if (r5 == true) goto L_0x00ac;
     */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00ae  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.eq4 g(android.location.Address r7, kotlin.jvm.functions.Function2 r8) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "transformFunc"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.Map r0 = kotlin.collections.MapsKt.createMapBuilder()
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.lang.String r3 = r7.getCountryName()
            java.lang.Object r3 = r8.invoke(r2, r3)
            r0.put(r2, r3)
            r2 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            java.lang.String r4 = r7.getAdminArea()
            java.lang.Object r4 = r8.invoke(r3, r4)
            r0.put(r3, r4)
            r3 = 2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = r7.getSubAdminArea()
            java.lang.Object r4 = r8.invoke(r3, r4)
            r0.put(r3, r4)
            r3 = 3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = r7.getLocality()
            java.lang.Object r4 = r8.invoke(r3, r4)
            r0.put(r3, r4)
            r3 = 4
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = r7.getSubLocality()
            java.lang.Object r4 = r8.invoke(r3, r4)
            r0.put(r3, r4)
            r3 = 5
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = r7.getThoroughfare()
            if (r4 == 0) goto L_0x007a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r5 = r4.length()
            if (r5 <= 0) goto L_0x0075
            r5 = r2
            goto L_0x0076
        L_0x0075:
            r5 = r1
        L_0x0076:
            if (r5 != r2) goto L_0x007a
            r5 = r2
            goto L_0x007b
        L_0x007a:
            r5 = r1
        L_0x007b:
            r6 = 0
            if (r5 == 0) goto L_0x007f
            goto L_0x0080
        L_0x007f:
            r4 = r6
        L_0x0080:
            if (r4 != 0) goto L_0x0086
            java.lang.String r4 = r7.getFeatureName()
        L_0x0086:
            java.lang.Object r4 = r8.invoke(r3, r4)
            r0.put(r3, r4)
            r3 = 6
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r5 = r7.getThoroughfare()
            if (r5 == 0) goto L_0x00ab
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r5 = r5.length()
            if (r5 <= 0) goto L_0x00a7
            r5 = r2
            goto L_0x00a8
        L_0x00a7:
            r5 = r1
        L_0x00a8:
            if (r5 != r2) goto L_0x00ab
            goto L_0x00ac
        L_0x00ab:
            r2 = r1
        L_0x00ac:
            if (r2 == 0) goto L_0x00b2
            java.lang.String r6 = r7.getSubThoroughfare()
        L_0x00b2:
            java.lang.Object r7 = r8.invoke(r3, r6)
            r0.put(r4, r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            java.util.Map r7 = kotlin.collections.MapsKt.build(r0)
            com.oplus.aiunit.vision.eq4 r8 = new com.oplus.aiunit.vision.eq4
            r8.<init>(r7, r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fq4.g(android.location.Address, kotlin.jvm.functions.Function2):com.oplus.aiunit.vision.eq4");
    }
}
