package com.oplus.gallery.photoeditor.editingvvm.ailogo;

import android.app.Activity;
import android.content.Context;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.yla;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.ailogo.a;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AILogoSection.kt */
/* loaded from: classes10.dex */
public final class b implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AILogoSection f14757a;

    public b(AILogoSection aILogoSection) {
        this.f14757a = aILogoSection;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void a() {
        doj doj = AILogoSection.u;
        han.e(this.f14757a.j, "{AILogoVM/AILogoIntent", a.c.f14756a);
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        doj doj = AILogoSection.u;
        han.e(this.f14757a.j, "{AILogoVM/AILogoIntent", a.C0917a.f14754a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v10 */
    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void onDismiss() {
        GalleryApplication galleryApplication;
        Object obj;
        AILogoSection aILogoSection = this.f14757a;
        aILogoSection.t = false;
        Context applicationContext = aILogoSection.f.getApplicationContext();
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
                yla.s5();
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        han.e(aILogoSection.j, "{AILogoVM/AILogoIntent", a.b.f14755a);
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void b() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void c() {
    }
}
