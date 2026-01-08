package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.download.utils.ConfigChecker;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveCoverProXDRModelConfig.kt */
@SourceDebugExtension({"SMAP\nOliveCoverProXDRModelConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveCoverProXDRModelConfig.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/dwonload/OliveCoverProXDRModelConfig\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,103:1\n29#2:104\n29#2:107\n81#3:105\n81#3:108\n1#4:106\n4117#5:109\n4217#5,2:110\n1855#6,2:112\n*S KotlinDebug\n*F\n+ 1 OliveCoverProXDRModelConfig.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/dwonload/OliveCoverProXDRModelConfig\n*L\n46#1:104\n52#1:107\n46#1:105\n52#1:108\n74#1:109\n74#1:110,2\n80#1:112,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ixd extends y1d {
    public final boolean j = true;

    public ixd() {
        super("OliveCoverEditProXDRSource");
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final String d() {
        boolean z;
        String i = bq4.i("olive_cover_proxdr_component_init_component_dir", null);
        if (i == null || i.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return i;
        }
        String f = f().f();
        Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
        return f;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final int e() {
        return bq4.f("olive_cover_proxdr_component_version", -1);
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean k() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean m() {
        tt7[] u = new tt7(d()).u();
        if (u != null) {
            ArrayList<tt7> arrayList = new ArrayList();
            for (tt7 tt7 : u) {
                if (!Intrinsics.areEqual(tt7.j(), "config.json")) {
                    arrayList.add(tt7);
                }
            }
            if (!(!arrayList.isEmpty())) {
                arrayList = null;
            }
            if (arrayList != null) {
                for (tt7 tt72 : arrayList) {
                    String d = d();
                    String j = tt72.j();
                    Intrinsics.checkNotNullExpressionValue(j, "getName(...)");
                    if (!y1d.b(d, j)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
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
                yla.t3(str);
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
                yla.s4(i);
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
