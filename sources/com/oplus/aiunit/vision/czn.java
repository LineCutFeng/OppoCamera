package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkSection;
import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkUiBeanId;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.PrivacyWatermarkStyleAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkSection.kt */
/* loaded from: classes10.dex */
public final class czn implements CustomInfoEditDialogHelper.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkSection f3064a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public czn(WatermarkSection watermarkSection, boolean z, String str, int i) {
        this.f3064a = watermarkSection;
        this.b = z;
        this.c = str;
        this.d = i;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void a() {
        WatermarkSection watermarkSection = this.f3064a;
        CustomInfoEditDialogHelper customInfoEditDialogHelper = watermarkSection.Q;
        if (customInfoEditDialogHelper != null) {
            customInfoEditDialogHelper.a();
        }
        if (this.b) {
            gmd<Unit> gmd = watermarkSection.T;
            if (gmd != null) {
                gmd.a(new w0o(WatermarkUiBeanId.CHANGE_PRIVACY_WATERMARK_CUSTOM_INFO, this.c, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217722));
                return;
            }
            return;
        }
        PrivacyWatermarkStyleAdapter privacyWatermarkStyleAdapter = watermarkSection.u;
        if (privacyWatermarkStyleAdapter != null) {
            privacyWatermarkStyleAdapter.L(this.d);
        }
        gmd<Unit> gmd2 = watermarkSection.T;
        if (gmd2 != null) {
            gmd2.a(new w0o(WatermarkUiBeanId.ON_PRIVACY_WATERMARK_STYLE_SELECTED, null, this.d, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217718));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void b(String str) {
        gmd<Unit> gmd = this.f3064a.T;
        if (gmd != null) {
            gmd.a(new w0o(WatermarkUiBeanId.CHANGE_PRIVACY_WATERMARK_CUSTOM_INFO, str, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217722));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void c(String str) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        WatermarkSection watermarkSection = this.f3064a;
        CustomInfoEditDialogHelper customInfoEditDialogHelper = watermarkSection.Q;
        if (customInfoEditDialogHelper != null) {
            customInfoEditDialogHelper.a();
        }
        watermarkSection.getClass();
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
                yla.O0(str);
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
