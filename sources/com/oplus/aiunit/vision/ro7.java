package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UiFlowInterceptors.kt */
@SourceDebugExtension({"SMAP\nUiFlowInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UiFlowInterceptors.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/FaceScanPermissionInterceptor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,428:1\n29#2:429\n29#2:431\n81#3:430\n81#3:432\n*S KotlinDebug\n*F\n+ 1 UiFlowInterceptors.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/FaceScanPermissionInterceptor\n*L\n269#1:429\n277#1:431\n269#1:430\n277#1:432\n*E\n"})
/* loaded from: classes8.dex */
public final class ro7 extends fr4 {
    public final Context b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ro7(Application application, Function1 function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = application;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        GalleryApplication galleryApplication;
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(bundle, "param");
        Context applicationContext = this.b.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(bja.class);
        } else {
            obj = th;
        }
        bja bja = (bja) obj;
        if (bja == null) {
            return true;
        }
        try {
            Boolean A1 = bja.A1("authorize_face_scan");
            if (A1 != null) {
                z = A1.booleanValue();
            } else {
                z = false;
            }
            return z;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new qo7(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // com.oplus.aiunit.vision.fr4
    public final void f(Activity activity) {
        GalleryApplication galleryApplication;
        Object obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Context applicationContext = this.b.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(bja.class);
        } else {
            obj = th;
        }
        bja bja = (bja) obj;
        if (bja != null) {
            try {
                bja.r8("authorize_face_scan");
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(bja, th2);
                }
            }
        }
    }
}
