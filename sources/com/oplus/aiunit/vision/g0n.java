package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TravelPermissionManager.kt */
@SourceDebugExtension({"SMAP\nTravelPermissionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelPermissionManager.kt\ncom/oplus/gallery/settingpage/travel/TravelPermissionManager$checkPermission$1$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,437:1\n29#2:438\n81#3:439\n*S KotlinDebug\n*F\n+ 1 TravelPermissionManager.kt\ncom/oplus/gallery/settingpage/travel/TravelPermissionManager$checkPermission$1$1\n*L\n113#1:438\n113#1:439\n*E\n"})
/* loaded from: classes10.dex */
public final class g0n implements mwe.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f4362a;

    public g0n(FragmentActivity fragmentActivity) {
        this.f4362a = fragmentActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v6 */
    @Override // com.oplus.aiunit.vision.mwe.c
    public final void b() {
        GalleryApplication galleryApplication;
        Object obj;
        Context context = this.f4362a;
        Context applicationContext = context.getApplicationContext();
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
                bja.r8("authorize_travel_scan");
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        f0n.b(context);
    }
}
