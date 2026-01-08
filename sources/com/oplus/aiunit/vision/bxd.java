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

/* compiled from: OliveCoverProXDRInterceptors.kt */
@SourceDebugExtension({"SMAP\nOliveCoverProXDRInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveCoverProXDRInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/checker/OliveCoverProXDRInterceptors$ModelForegroundDownloadInterceptor$downloadStart$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,950:1\n29#2:951\n81#3:952\n1#4:953\n*S KotlinDebug\n*F\n+ 1 OliveCoverProXDRInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/checker/OliveCoverProXDRInterceptors$ModelForegroundDownloadInterceptor$downloadStart$1\n*L\n420#1:951\n420#1:952\n*E\n"})
/* loaded from: classes10.dex */
public final class bxd implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ axd f2576a;
    public final /* synthetic */ hca.a<Bundle, Unit> b;

    public bxd(axd axd, zfi zfi) {
        this.f2576a = axd;
        this.b = zfi;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void a() {
        axd axd = this.f2576a;
        axd.b = true;
        kg8.b("ModelDownloadInterceptor", 3, "[downloadCancel]");
        jxd.e = null;
        axd.b();
        axd.f2132a.invoke(new NotificationAction.g(null, null, false, 0, null, null, null, 123));
        Integer num = jxd.f6083a;
        jxd.b();
        hca.a<Bundle, Unit> aVar = this.b;
        aVar.a(aVar.getParam());
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.rn$a] */
    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Context applicationContext = activity.getApplicationContext();
        th = 0;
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
                yla.G4();
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        axd axd = this.f2576a;
        axd.b = true;
        kg8.b("ModelDownloadInterceptor", 3, "[downloadBackground]");
        jxd.e = th;
        axd.b();
        axd.f2132a.invoke(new NotificationAction.g(null, null, false, 0, null, null, null, 123));
        hca.a<Bundle, Unit> aVar = this.b;
        aVar.proceed(aVar.getParam());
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
