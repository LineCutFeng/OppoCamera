package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.a3a;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ConvertPrivacyDialogInterceptor.kt */
@SourceDebugExtension({"SMAP\nConvertPrivacyDialogInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConvertPrivacyDialogInterceptor.kt\ncom/oplus/gallery/pictureeditorpage/app/supertext/docconvert/ConvertPrivacyDialogInterceptor$createBuild$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,94:1\n29#2:95\n81#3:96\n*S KotlinDebug\n*F\n+ 1 ConvertPrivacyDialogInterceptor.kt\ncom/oplus/gallery/pictureeditorpage/app/supertext/docconvert/ConvertPrivacyDialogInterceptor$createBuild$1\n*L\n82#1:95\n82#1:96\n*E\n"})
/* loaded from: classes10.dex */
public final class fu4 implements d3a<qld> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hu4 f4284a;

    public fu4(hu4 hu4) {
        this.f4284a = hu4;
    }

    @Override // com.oplus.aiunit.vision.d3a
    public final void a(y2a y2a) {
        GalleryApplication galleryApplication;
        Intrinsics.checkNotNullParameter((qld) y2a, "alert");
        hu4 hu4 = this.f4284a;
        Context applicationContext = hu4.e.getApplicationContext();
        AutoCloseable autoCloseable = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(bja.class);
        }
        bja bja = (bja) autoCloseable;
        if (bja != null) {
            bja.r8("authorize_request_server_update_and_download");
        }
        vid.h(true);
        a3a.a<D> aVar = hu4.f10877a;
        if (aVar != 0) {
            aVar.a(hu4.b, hu4.d);
        }
    }
}
