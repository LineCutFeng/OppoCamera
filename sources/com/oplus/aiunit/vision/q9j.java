package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.basebiz.R$string;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SafeBoxHelper.kt */
@SourceDebugExtension({"SMAP\nSafeBoxHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeBoxHelper.kt\ncom/oplus/gallery/business_lib/safebox/SafeBoxHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,288:1\n29#2:289\n29#2:293\n29#2:295\n81#3:290\n81#3:294\n81#3:296\n1855#4,2:291\n*S KotlinDebug\n*F\n+ 1 SafeBoxHelper.kt\ncom/oplus/gallery/business_lib/safebox/SafeBoxHelper\n*L\n104#1:289\n239#1:293\n252#1:295\n104#1:290\n239#1:294\n252#1:296\n176#1:291,2\n*E\n"})
/* loaded from: classes8.dex */
public final class q9j {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f8880a = true;
    public static boolean b;
    public static final Lazy c = LazyKt.lazy(b.INSTANCE);
    public static final ArrayList<a> d = new ArrayList<>();

    /* compiled from: SafeBoxHelper.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void J1(boolean z);
    }

    /* compiled from: SafeBoxHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_safe_box_album", false, 6));
        }
    }

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        f8880a = r8j.b(context, null, "first_encrypt_alert_should_show", true);
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        b = r8j.b(context2, null, "sp_key_is_safe_box_menu_entry_tips_showed", false);
    }

    public static void a(boolean z) {
        Iterator<a> it = d.iterator();
        while (it.hasNext()) {
            it.next().J1(z);
        }
    }

    public static void b() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        r8j.h(context, null, "first_encrypt_alert_should_show", false);
        f8880a = false;
    }

    public static void c() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        r8j.h(context, null, "sp_key_is_safe_box_menu_entry_tips_showed", true);
        b = true;
    }

    public static void d(Activity activity) {
        try {
            Intent intent = new Intent((String) y11.a.w.getValue());
            intent.setPackage((String) y11.f.g.getValue());
            intent.putExtra("package_name_key", activity.getPackageName());
            intent.putExtra("from_external_app", true);
            activity.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            kg8.o("SafeBoxHelper", "startSafeBox ActivityNotFoundException : " + e.getMessage(), null);
        }
    }

    public static void e(Activity activity, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "trackFrom");
        if (activity != null) {
            ynm.c(kom.b, "2006002022", "2006002", null, false, new mn0(str), 12);
            if (Intrinsics.areEqual(str, "bottom_tab")) {
                StringBuilder sb = new StringBuilder("isSafeBoxMenuEntryTipsNotShow isSupportSafeBoxAlbum = ");
                Lazy lazy = c;
                sb.append(((Boolean) lazy.getValue()).booleanValue());
                kg8.e("SafeBoxHelper", sb.toString(), null);
                if (b || !((Boolean) lazy.getValue()).booleanValue()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    er4.a aVar = new er4.a(activity);
                    COUIThemeOverlay.getInstance().applyThemeOverlays(aVar.c());
                    aVar.i(R$string.base_safe_box_menu_entry_tips_dialog_tab_title);
                    aVar.e(false);
                    aVar.n(R$string.common_ok, new xo3(activity, 1));
                    aVar.a().k();
                    return;
                }
                d(activity);
            } else if (Intrinsics.areEqual(str, "safe_box_album")) {
                if (!b) {
                    c();
                }
                d(activity);
            } else if (TextUtils.isEmpty(str)) {
                d(activity);
            }
        }
    }

    public static void f() {
        if (!b) {
            c();
            a(false);
        }
    }
}
