package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ywc;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuIconDrawableManager.kt */
/* loaded from: classes9.dex */
public final class ebg {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<Integer, ywc.a> f3621a = MapsKt.mapOf(TuplesKt.to(0, new ywc.a(0)), TuplesKt.to(1, new ywc.a(1)), TuplesKt.to(16, new ywc.a(16)), TuplesKt.to(17, new ywc.a(17)));
    public static final Map<Integer, ywc.c> b = MapsKt.mapOf(TuplesKt.to(0, new ywc.c(R$drawable.photopage_ic_menu_favorites_unselected, R$drawable.photopage_ic_menu_favorites_unselected_light)), TuplesKt.to(1, new ywc.c(R$drawable.photopage_ic_menu_favorites_selected, R$drawable.photopage_ic_menu_favorites_selected_light)));
    public static final Map<Integer, ywc.c> c = MapsKt.mapOf(TuplesKt.to(0, new ywc.c(R$drawable.coui_shape_btn_check_off_normal_photo, R$drawable.photopage_ic_menu_btn_check_off_normal_light)), TuplesKt.to(1, new ywc.c(com.support.appcompat.R$drawable.coui_btn_check_on_normal, R$drawable.photopage_ic_menu_btn_check_on_normal_light)));

    public static ywc a(int i, int i2) {
        Map map;
        if (i == R$id.action_details) {
            map = f3621a;
        } else if (i == R$id.action_favorites) {
            map = b;
        } else if (i == R$id.action_preview_check) {
            map = c;
        } else {
            map = null;
        }
        if (map == null) {
            return ywc.b.f12747a;
        }
        ywc ywc = (ywc) map.get(Integer.valueOf(i2));
        if (ywc == null) {
            return ywc.b.f12747a;
        }
        return ywc;
    }

    public static int b(int i, ywc ywc) {
        Map map;
        Intrinsics.checkNotNullParameter(ywc, "menuIcon");
        if (i == R$id.action_details) {
            map = f3621a;
        } else if (i == R$id.action_favorites) {
            map = b;
        } else if (i == R$id.action_preview_check) {
            map = c;
        } else {
            map = null;
        }
        if (map == null) {
            return 0;
        }
        for (Map.Entry entry : map.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            if (Intrinsics.areEqual(ywc, (ywc) entry.getValue())) {
                return intValue;
            }
        }
        return 0;
    }
}
