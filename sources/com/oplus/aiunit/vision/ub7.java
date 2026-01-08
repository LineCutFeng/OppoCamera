package com.oplus.aiunit.vision;

import com.google.gson.JsonObject;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.TreeMap;

/* compiled from: EnvInfo.java */
/* loaded from: classes11.dex */
public final class ub7 extends dei {
    public static final TreeMap<String, String[]> j;

    /* renamed from: a  reason: collision with root package name */
    public boolean f10737a = false;
    public String b = "";
    public boolean c = false;
    public boolean d = false;
    public boolean e = false;
    public boolean f = false;
    public boolean g = false;
    public int h = 0;
    public static final String[] i = {"/ueventd.android_x86.rc", "/init.android_x86.rc", "/fstab.android_x86"};
    public static final String[] k = {"ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5pbnN0YWxsZXI=\n", "Y29tLnNhdXJpay5zdWJzdHJhdGU=\n"};

    static {
        TreeMap<String, String[]> treeMap = new TreeMap<>();
        j = treeMap;
        treeMap.put("LUDASHI", new String[]{"/system/bin/ludashi-prop", "/system/etc/init.ludashi.sh"});
        treeMap.put("MUMU", new String[]{"/system/etc/mumu-configs/device-prop-configs/mumu.config"});
        treeMap.put("TIANTIAN", new String[]{"/system/etc/init.tiantian.sh", "/system/lib/egl/libEGL_tiantianVM.so", "/system/lib/egl/libGLESv1_CM_tiantianVM.so", "/system/lib/egl/libGLESv2_tiantianVM.so"});
        treeMap.put("NOX", new String[]{"/system/bin/nox-prop", "/system/bin/nox-vbox-sf", "/system/bin/noxd", "/system/lib/libnoxd.so", "/system/app/Helper/NoxHelp_zh.apk", "/data/property/persist.nox.model"});
        treeMap.put("DROID4X", new String[]{"/system/bin/droid4x", "/system/bin/droid4x-prop", "/system/bin/droid4x-vbox-sf", "/system/bin/droid4x_setprop"});
        treeMap.put("MEMU", new String[]{"/data/misc/profiles/cur/0/com.microvirt.memuime", "/data/misc/profiles/ref/com.microvirt.memuime"});
        treeMap.put("TENCENT", new String[]{"/system/lib/egl/libEGL_tencent.so", "/system/lib/egl/libGLESv2_tencent.so", "/system/lib64/egl/libEGL_tencent.so", "/system/lib64/egl/libGLESv2_tencent.so"});
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00e3  */
    @Override // com.oplus.aiunit.vision.dei
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(android.content.Context r17) {
        /*
        // Method dump skipped, instructions count: 1253
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ub7.c(android.content.Context):void");
    }

    @Override // com.oplus.aiunit.vision.dei
    public final void d(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("isRoot", Boolean.valueOf(this.f10737a));
        jsonObject2.addProperty(GalleryOpenProvider.IS_VIRTUAL, Boolean.valueOf(this.f));
        jsonObject2.addProperty("vmApp", this.b);
        jsonObject2.addProperty("hookFrame", Boolean.valueOf(this.c));
        jsonObject2.addProperty("hookMethods", Boolean.valueOf(this.d));
        jsonObject2.addProperty("isFileExist", Boolean.valueOf(this.e));
        jsonObject2.addProperty("OSisDebuggable", Boolean.valueOf(this.g));
        jsonObject2.addProperty("roSecure", Integer.valueOf(this.h));
        jsonObject.add("EnvInfo", jsonObject2);
    }
}
