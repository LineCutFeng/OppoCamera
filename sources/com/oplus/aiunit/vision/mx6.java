package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorWatermarkUIController.kt */
/* loaded from: classes10.dex */
public final class mx6 implements CustomInfoEditDialogHelper.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dx6 f7365a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public mx6(dx6 dx6, boolean z, String str, int i) {
        this.f7365a = dx6;
        this.b = z;
        this.c = str;
        this.d = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.aiunit.vision.x9e] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r3 = this;
            com.oplus.aiunit.vision.dx6 r0 = r3.f7365a
            com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper r1 = r0.q0
            if (r1 == 0) goto L_0x0009
            r1.a()
        L_0x0009:
            boolean r1 = r3.b
            r2 = 0
            if (r1 == 0) goto L_0x001f
            com.oplus.aiunit.vision.zd6 r0 = r0.p
            boolean r1 = r0 instanceof com.oplus.aiunit.vision.zw6
            if (r1 == 0) goto L_0x0017
            r2 = r0
            com.oplus.aiunit.vision.zw6 r2 = (com.oplus.aiunit.vision.zw6) r2
        L_0x0017:
            if (r2 == 0) goto L_0x0036
            java.lang.String r3 = r3.c
            r2.T(r3)
            goto L_0x0036
        L_0x001f:
            com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.PrivacyWatermarkStyleAdapter r1 = r0.U
            int r3 = r3.d
            if (r1 == 0) goto L_0x0028
            r1.L(r3)
        L_0x0028:
            com.oplus.aiunit.vision.x9e r0 = r0.W
            if (r0 != 0) goto L_0x0032
            java.lang.String r0 = "onEditorStateIconListener"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L_0x0033
        L_0x0032:
            r2 = r0
        L_0x0033:
            r2.h(r3)
        L_0x0036:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mx6.a():void");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void b(String str) {
        zw6 zw6;
        zd6 zd6 = this.f7365a.p;
        if (zd6 instanceof zw6) {
            zw6 = (zw6) zd6;
        } else {
            zw6 = null;
        }
        if (zw6 != null) {
            zw6.T(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    @Override // com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.a
    public final void c(String str) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        dx6 dx6 = this.f7365a;
        CustomInfoEditDialogHelper customInfoEditDialogHelper = dx6.q0;
        if (customInfoEditDialogHelper != null) {
            customInfoEditDialogHelper.a();
        }
        dx6.getClass();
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
