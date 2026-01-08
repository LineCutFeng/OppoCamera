package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class r31 implements Runnable {
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, java.lang.String] */
    @Override // java.lang.Runnable
    public final void run() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        GalleryApplication galleryApplication2;
        AutoCloseable autoCloseable2;
        boolean z = q9j.f8880a;
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        if (r8j.a(context, "pref_component", "pref_safe_box_album_key")) {
            kg8.e("SafeBoxHelper", "initShowSafeBoxAlbumSetting:update by 13.0.x", th);
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication2 = (GalleryApplication) applicationContext;
            } else {
                galleryApplication2 = th;
            }
            if (galleryApplication2 != null) {
                autoCloseable2 = galleryApplication2.a(yla.class);
            } else {
                autoCloseable2 = th;
            }
            yla yla = (yla) autoCloseable2;
            if (yla != null) {
                try {
                    yla.J(r8j.b(context, "pref_component", "pref_safe_box_album_key", true));
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(yla, th);
                    }
                }
            }
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter("pref_safe_box_album_key", "key");
            r8j.f(context, "pref_component").edit().remove("pref_safe_box_album_key").apply();
        } else if (bq4.a("show_safe_box_album")) {
            kg8.e("SafeBoxHelper", "initShowSafeBoxAlbumSetting:exist SHOW_SAFE_BOX_ALBUM value", th);
        } else {
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = th;
            }
            Context applicationContext2 = context2.getApplicationContext();
            if (applicationContext2 instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext2;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(yla.class);
            } else {
                autoCloseable = th;
            }
            yla yla2 = (yla) autoCloseable;
            try {
                if (!bq4.e("is_region_cn", false, 6)) {
                    kg8.e("SafeBoxHelper", "initShowSafeBoxAlbumSetting: export is first using", th);
                    if (yla2 != null) {
                        yla2.J(true);
                    }
                } else if (CTAHelper.k()) {
                    kg8.e("SafeBoxHelper", "initShowSafeBoxAlbumSetting: is first using", th);
                    if (yla2 != null) {
                        yla2.J(true);
                    }
                } else {
                    kg8.e("SafeBoxHelper", "initShowSafeBoxAlbumSetting:set SHOW_SAFE_BOX_ALBUM value by SP_KEY_IS_SAFE_BOX_MENU_ENTRY_TIPS_SHOWED", th);
                    if (yla2 != null) {
                        Context context3 = zt4.f13129a;
                        if (context3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context3 = th;
                        }
                        yla2.J(r8j.a(context3, th, "sp_key_is_safe_box_menu_entry_tips_showed"));
                    }
                    q9j.f();
                }
            } finally {
                yfa.b(yla2);
            }
        }
    }
}
