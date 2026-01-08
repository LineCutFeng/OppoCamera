package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.business_lib.model.data.config.PhotoOrder;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BusinessLibHelper.kt */
@SourceDebugExtension({"SMAP\nBusinessLibHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BusinessLibHelper.kt\ncom/oplus/gallery/business_lib/BusinessLibHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n"})
/* loaded from: classes8.dex */
public final class hh2 {

    /* renamed from: a  reason: collision with root package name */
    public static Integer f5064a = null;
    public static Boolean b = null;
    public static boolean c = true;

    @JvmStatic
    public static final String[] a(double d, double d2) {
        boolean z;
        boolean z2;
        eq4 b2 = tyb.f10576a.b(d, d2, 3);
        if (b2 == null) {
            return null;
        }
        String c2 = b2.c();
        boolean z3 = true;
        if (c2 == null || c2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        String g = b2.g();
        if (g == null || g.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return null;
        }
        String a2 = b2.a(false);
        if (!(a2 == null || a2.length() == 0)) {
            z3 = false;
        }
        if (z3) {
            return null;
        }
        return new String[]{c2, g, a2};
    }

    @JvmStatic
    public static final Uri b() {
        Uri parse = Uri.parse("content://com.oplus.gallery.database.provider.gallery" + File.separator + "network_permission_status");
        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
        return parse;
    }

    @JvmStatic
    public static final boolean c() {
        int i;
        PhotoOrder photoOrder = PhotoOrder.DESC;
        int value = photoOrder.value();
        int value2 = photoOrder.value();
        Integer num = f5064a;
        if (num != null) {
            i = num.intValue();
        } else {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            i = zn4.c(context, "pref_photo_order", value2);
            f5064a = Integer.valueOf(i);
        }
        if (value != i) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean d() {
        if (ps7.h()) {
            return tcd.a("authorize_location_resolve", false);
        }
        return true;
    }

    @JvmStatic
    public static final boolean e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean b2 = r8j.b(context, "pref_component", "pref_card_case_key", true);
        b = Boolean.valueOf(b2);
        return b2;
    }

    @JvmStatic
    public static final boolean f() {
        boolean a2 = tcd.a("use_open_network", false);
        nl.f("isUseOpenNetwork, isUseOpenNetwork = ", a2, "BusinessLibHelper", null);
        return a2;
    }
}
