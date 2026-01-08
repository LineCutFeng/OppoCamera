package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIGCFuncGuard.kt */
@SourceDebugExtension({"SMAP\nAIGCFuncGuard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIGCFuncGuard.kt\ncom/oplus/gallery/business/open/guard/AIGCFuncGuard\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,139:1\n29#2:140\n29#2:142\n81#3:141\n81#3:143\n*S KotlinDebug\n*F\n+ 1 AIGCFuncGuard.kt\ncom/oplus/gallery/business/open/guard/AIGCFuncGuard\n*L\n57#1:140\n67#1:142\n57#1:141\n67#1:143\n*E\n"})
/* loaded from: classes8.dex */
public abstract class lc {

    /* renamed from: a  reason: collision with root package name */
    public static lc f6703a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable] */
    public static boolean g() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter("authorize_request_server_update_and_download", "key");
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(bja.class);
        } else {
            autoCloseable = th;
        }
        bja bja = (bja) autoCloseable;
        if (bja != null) {
            try {
                Boolean A1 = bja.A1("authorize_request_server_update_and_download");
                if (A1 != null) {
                    return A1.booleanValue();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(bja, th);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable] */
    @WorkerThread
    public static void i(String... strArr) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(strArr, "configIds");
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(yla.class);
        } else {
            autoCloseable = th;
        }
        yla yla = (yla) autoCloseable;
        if (yla != null) {
            try {
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = th;
                }
                yla.U6(context2, (String[]) Arrays.copyOf(strArr, strArr.length));
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(yla, th);
                }
            }
        }
    }

    public abstract boolean a();

    public boolean b() {
        return NetworkMonitor.d;
    }

    public abstract boolean c();

    public abstract boolean d(PhotoViewModel photoViewModel);

    public abstract boolean e();

    public boolean f() {
        boolean e = bq4.e("feature_is_sell_mode", false, 6);
        if (e) {
            kg8.c("AIGCFuncGuard", 3, new kc(e));
        }
        if (e || e01.c().t0()) {
            return true;
        }
        return false;
    }

    public abstract boolean h(yc7 yc7);
}
