package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.PrivacyWatermarkStyleAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorPrivacyWatermarkUIController.kt */
/* loaded from: classes10.dex */
public final class hp6 implements CustomInfoEditDialogHelper.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ gp6 f5165a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public hp6(gp6 gp6, boolean z, String str, int i) {
        this.f5165a = gp6;
        this.b = z;
        this.c = str;
        this.d = i;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void a() {
        gp6 gp6 = this.f5165a;
        CustomInfoEditDialogHelper customInfoEditDialogHelper = gp6.E;
        if (customInfoEditDialogHelper != null) {
            customInfoEditDialogHelper.a();
        }
        cp6 cp6 = null;
        if (this.b) {
            zd6 zd6 = gp6.p;
            if (zd6 instanceof cp6) {
                cp6 = (cp6) zd6;
            }
            if (cp6 != null) {
                cp6.W(this.c);
                return;
            }
            return;
        }
        PrivacyWatermarkStyleAdapter privacyWatermarkStyleAdapter = gp6.D;
        int i = this.d;
        if (privacyWatermarkStyleAdapter != null) {
            privacyWatermarkStyleAdapter.L(i);
        }
        zd6 zd62 = gp6.p;
        if (zd62 instanceof cp6) {
            cp6 = (cp6) zd62;
        }
        if (cp6 != null) {
            cp6.X(i);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void b(String str) {
        cp6 cp6;
        zd6 zd6 = this.f5165a.p;
        if (zd6 instanceof cp6) {
            cp6 = (cp6) zd6;
        } else {
            cp6 = null;
        }
        if (cp6 != null) {
            cp6.W(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void c(String str) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        gp6 gp6 = this.f5165a;
        CustomInfoEditDialogHelper customInfoEditDialogHelper = gp6.E;
        if (customInfoEditDialogHelper != null) {
            customInfoEditDialogHelper.a();
        }
        gp6.getClass();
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
