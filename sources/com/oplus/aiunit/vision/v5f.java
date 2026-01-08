package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhoneClonePageHelper.kt */
@SourceDebugExtension({"SMAP\nPhoneClonePageHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneClonePageHelper.kt\ncom/oplus/gallery/basebiz/helper/PhoneClonePageHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,47:1\n29#2:48\n81#3:49\n*S KotlinDebug\n*F\n+ 1 PhoneClonePageHelper.kt\ncom/oplus/gallery/basebiz/helper/PhoneClonePageHelper\n*L\n35#1:48\n35#1:49\n*E\n"})
/* loaded from: classes8.dex */
public final class v5f {
    public static boolean a(String str) {
        boolean z;
        if (str == null) {
            z = true;
        } else {
            z = "".equals(str.trim());
        }
        if (z || "unknown".equalsIgnoreCase(str) || "null".equalsIgnoreCase(str) || "0".equalsIgnoreCase(str)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    @JvmStatic
    public static final void b(long j) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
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
                yla.F4(j);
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
}
