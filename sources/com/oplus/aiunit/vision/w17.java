package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.download.utils.ConfigChecker;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EliminatePenModelConfig.kt */
@SourceDebugExtension({"SMAP\nEliminatePenModelConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminatePenModelConfig.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/eliminate/normal/EliminatePenModelConfig\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,76:1\n29#2:77\n29#2:79\n81#3:78\n81#3:80\n*S KotlinDebug\n*F\n+ 1 EliminatePenModelConfig.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/eliminate/normal/EliminatePenModelConfig\n*L\n36#1:77\n47#1:79\n36#1:78\n47#1:80\n*E\n"})
/* loaded from: classes10.dex */
public final class w17 extends y1d {
    public final boolean j = true;

    public w17() {
        super("EliminatePenSourceV2");
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final String d() {
        String f = f().f();
        String i = bq4.i("eliminate_pen_component_current_component_dir_v2", null);
        if (i != null) {
            return i;
        }
        Intrinsics.checkNotNull(f);
        return f;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final int e() {
        return bq4.f("eliminate_pen_component_version_v2", 0);
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean k() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean m() {
        return y1d.b(d(), "libcv_inpainting.so");
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean n() {
        boolean z;
        tt7 tt7 = new tt7(d());
        tt7[] u = tt7.u();
        boolean z2 = true;
        if (u != null) {
            if (u.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                z2 = false;
            }
        }
        if (z2) {
            return false;
        }
        ConfigChecker configChecker = ConfigChecker.f14091a;
        tt7 h = h();
        configChecker.getClass();
        return ConfigChecker.a(h, tt7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
    @Override // com.oplus.aiunit.vision.y1d
    public final void p(String str) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(str, "value");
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
                yla.p1(str);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
    @Override // com.oplus.aiunit.vision.y1d
    public final void q(int i) {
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
                yla.D7(i);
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
