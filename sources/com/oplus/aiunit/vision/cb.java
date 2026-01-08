package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIEliminateInterceptors.kt */
@SourceDebugExtension({"SMAP\nAIEliminateInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIEliminateInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/eliminate/ai/AIEliminateOfflineInterceptor$intercept$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,186:1\n29#2:187\n81#3:188\n*S KotlinDebug\n*F\n+ 1 AIEliminateInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/eliminate/ai/AIEliminateOfflineInterceptor$intercept$1\n*L\n66#1:187\n66#1:188\n*E\n"})
/* loaded from: classes10.dex */
public final class cb implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ db f2700a;
    public final /* synthetic */ hca.a<Bundle, Unit> b;

    public cb(db dbVar, zfi zfi) {
        this.f2700a = dbVar;
        this.b = zfi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void a() {
        GalleryApplication galleryApplication;
        Object obj;
        Context applicationContext = this.f2700a.f3179a.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(yla.class);
        } else {
            obj = th;
        }
        yla yla = (yla) obj;
        if (yla != null) {
            try {
                yla.N(true);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        hca.a<Bundle, Unit> aVar = this.b;
        aVar.b(aVar.getParam());
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void b() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void c() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void onDismiss() {
    }
}
