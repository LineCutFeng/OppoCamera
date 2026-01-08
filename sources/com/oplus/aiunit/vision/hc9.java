package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GroupPhotoFuncGuard.kt */
@SourceDebugExtension({"SMAP\nGroupPhotoFuncGuard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoFuncGuard.kt\ncom/oplus/gallery/business/open/guard/GroupPhotoFuncGuard\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,107:1\n50#2:108\n29#2:109\n81#3:110\n*S KotlinDebug\n*F\n+ 1 GroupPhotoFuncGuard.kt\ncom/oplus/gallery/business/open/guard/GroupPhotoFuncGuard\n*L\n76#1:108\n76#1:109\n76#1:110\n*E\n"})
/* loaded from: classes8.dex */
public final class hc9 extends lc {
    public final PhotoViewModel b;
    public final String c;

    public hc9(PhotoViewModel photoViewModel, String str) {
        Intrinsics.checkNotNullParameter(photoViewModel, "photoVM");
        this.b = photoViewModel;
        this.c = str;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean a() {
        if (Intrinsics.areEqual(this.c, "closeEyesRepair")) {
            return bq4.e("feature_is_support_expression_opt", false, 6);
        }
        return ((Boolean) this.b.L().E.getValue()).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean b() {
        if (Intrinsics.areEqual(this.c, "closeEyesRepair")) {
            return NetworkMonitor.d;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean c() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (!AISettings.isPrivacyAvailable(context) || !lc.g() || !vid.d()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // com.oplus.aiunit.vision.lc
    public final boolean d(PhotoViewModel photoViewModel) {
        boolean z;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(photoViewModel, "photoVM");
        PhotoItemViewData f = e7j.f(photoViewModel.H());
        boolean z2 = false;
        if (f == null) {
            return false;
        }
        PhotoItemViewData f2 = e7j.f(photoViewModel.H());
        if (f2 == null || (f2.f() & 4194304) != 0) {
            z = false;
        } else {
            z = true;
        }
        boolean z3 = !z;
        Context applicationContext = photoViewModel.getContext().getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            autoCloseable = galleryApplication.a(lba.class);
        } else {
            autoCloseable = th;
        }
        try {
            lba lba = (lba) autoCloseable;
            String str = f.h;
            if (str == null) {
                return false;
            }
            String str2 = f.f;
            if (str2 == null) {
                return false;
            }
            if (lba != null) {
                if (lba.F0(str, z3, str2, false)) {
                    z2 = true;
                }
            }
            return z2;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean e() {
        boolean a2 = bq4.a("ai_group_photo_detect_state");
        boolean e = bq4.e("is_need_download_ai_group_photo", false, 6);
        kg8.b("GroupPhotoFuncGuard", 3, x8b.a("[checkUserActionRequired] isDetectAvailable=", a2, ", isNeedDownload=", e));
        if (!a2 || e) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean f() {
        return true;
    }
}
