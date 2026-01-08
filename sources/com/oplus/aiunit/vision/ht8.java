package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import com.videoeditor.requestconverter.utils.VideoUtils;

/* compiled from: GallerySlimLimitHelper.java */
/* loaded from: classes8.dex */
public final class ht8 {
    public static volatile ht8 d;

    /* renamed from: a  reason: collision with root package name */
    public final Context f5219a;
    public final String b;
    public final a c;

    /* compiled from: GallerySlimLimitHelper.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public float f5220a = -1.0f;
        public int b = -1;
        public int c = -1;
        public int d = -1;
        public int e = -1;
        public int f = -1;
        public int g = -1;
        public int h = -1;
        public int i = -1;
        public int j = -1;
        public int k = -1;
        public int l = -1;
        public int m = -1;
        public int n = -1;
        public float o = -1.0f;
        public int p = 0;
        public int q = 0;
    }

    public ht8(Context context) {
        this.f5219a = context;
        String str = context.getPackageName() + "_persist_pref";
        this.b = str;
        a aVar = new a();
        this.c = aVar;
        if (((Boolean) ps7.m0.getValue()).booleanValue()) {
            kg8.y("GallerySlimLimitHelper", "initLimitDataAfterUserUnlock start");
            SharedPreferences f = r8j.f(context, str);
            aVar.f5220a = f.getFloat("aspect_ratio", 2.233f);
            aVar.b = f.getInt("target_size", VideoUtils.VIDEO_RESOLUTION_1440);
            aVar.c = f.getInt("threshold_long_side", VideoUtils.VIDEO_RESOLUTION_1440);
            aVar.d = f.getInt("threshold_short_side", 720);
            aVar.e = f.getInt("threshold_big_image", 5760);
            aVar.f = f.getInt("ratio_middle", 2);
            aVar.g = f.getInt("ratio_big", 2);
            aVar.h = f.getInt("force_slim_threshold_time", 48);
            aVar.i = f.getInt("force_slim_page_size", 100);
            aVar.j = f.getInt("force_slim_capacity_limit", 500);
            aVar.k = f.getInt("force_slim_battery_big", 70);
            aVar.l = f.getInt("force_slim_battery_small", 30);
            aVar.m = f.getInt("auto_slim_page_size", 100);
            aVar.n = f.getInt("slim_size_threshold", 500);
            aVar.o = f.getFloat("super_low_mem_threshold", 1.0f);
            return;
        }
        kg8.y("GallerySlimLimitHelper", "initLimitDataDefault start");
        aVar.f5220a = 2.233f;
        aVar.b = VideoUtils.VIDEO_RESOLUTION_1440;
        aVar.c = VideoUtils.VIDEO_RESOLUTION_1440;
        aVar.d = 720;
        aVar.e = 5760;
        aVar.f = 2;
        aVar.g = 2;
        aVar.h = 48;
        aVar.i = 100;
        aVar.j = 500;
        aVar.k = 70;
        aVar.l = 30;
        aVar.m = 100;
        aVar.n = 500;
        aVar.o = 1.0f;
    }

    public static ht8 a() {
        if (d == null) {
            synchronized (ht8.class) {
                if (d == null) {
                    d = new ht8(zt4.f13129a);
                }
            }
        }
        return d;
    }

    public static a b() {
        return a().c;
    }

    public final void c(a aVar) {
        if (bi8.f2380a) {
            kg8.F("GallerySlimLimitHelper", "toStringTest, values: aspectRatio=" + aVar.f5220a + ", targetSize=" + aVar.b + ", longSide=" + aVar.c + ", shortSide=" + aVar.d + ", bigImage=" + aVar.e + ", ratioMid=" + aVar.f + ", ratioBig=" + aVar.g + ", forceSlimTime=" + aVar.h + ", forcePage=" + aVar.i + ", forceCaoacity=" + aVar.j + ", batteryBig=" + aVar.k + ", batterySmall=" + aVar.l + ", autoPage=" + aVar.m + ", slimSizeThreshold=" + aVar.n + ", superLowMem=" + aVar.o + ", min battery threshold for charging=" + aVar.p + ", min battery threshold for not charging=" + aVar.q);
        }
        SharedPreferences.Editor edit = r8j.f(this.f5219a, this.b).edit();
        float f = aVar.f5220a;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        a aVar2 = this.c;
        if (i > 0) {
            edit.putFloat("aspect_ratio", f);
            aVar2.f5220a = aVar.f5220a;
        }
        int i2 = aVar.b;
        if (i2 > 0) {
            edit.putInt("target_size", i2);
            aVar2.b = aVar.b;
        }
        int i3 = aVar.c;
        if (i3 > 0) {
            edit.putInt("threshold_long_side", i3);
            aVar2.c = aVar.c;
        }
        int i4 = aVar.d;
        if (i4 > 0) {
            edit.putInt("threshold_short_side", i4);
            aVar2.d = aVar.d;
        }
        int i5 = aVar.e;
        if (i5 > 0) {
            edit.putInt("threshold_big_image", i5);
            aVar2.e = aVar.e;
        }
        int i6 = aVar.f;
        if (i6 > 0) {
            edit.putInt("ratio_middle", i6);
            aVar2.f = aVar.f;
        }
        int i7 = aVar.g;
        if (i7 > 0) {
            edit.putInt("ratio_big", i7);
            aVar2.g = aVar.g;
        }
        int i8 = aVar.h;
        if (i8 > 0) {
            edit.putInt("force_slim_threshold_time", i8);
            aVar2.h = aVar.h;
        }
        int i9 = aVar.i;
        if (i9 > 0) {
            edit.putInt("force_slim_page_size", i9);
            aVar2.i = aVar.i;
        }
        int i10 = aVar.j;
        if (i10 > 0) {
            edit.putInt("force_slim_capacity_limit", i10);
            aVar2.j = aVar.j;
        }
        int i11 = aVar.k;
        if (i11 > 0) {
            edit.putInt("force_slim_battery_big", i11);
            aVar2.k = aVar.k;
        }
        int i12 = aVar.l;
        if (i12 > 0) {
            edit.putInt("force_slim_battery_small", i12);
            aVar2.l = aVar.l;
        }
        int i13 = aVar.m;
        if (i13 > 0) {
            edit.putInt("auto_slim_page_size", i13);
            aVar2.m = aVar.m;
        }
        int i14 = aVar.n;
        if (i14 > 0) {
            edit.putInt("slim_size_threshold", i14);
            aVar2.n = aVar.n;
        }
        float f2 = aVar.o;
        if (f2 > 0.0f) {
            edit.putFloat("super_low_mem_threshold", f2);
            aVar2.o = aVar.o;
        }
        int i15 = aVar.p;
        if (i15 > 0) {
            edit.putInt("sync_min_battery_threshold_for_charing", i15);
            aVar2.p = aVar.p;
        }
        int i16 = aVar.q;
        if (i16 > 0) {
            edit.putInt("sync_min_battery_threshold_for_not_charing", i16);
            aVar2.q = aVar.q;
        }
        edit.apply();
    }
}
