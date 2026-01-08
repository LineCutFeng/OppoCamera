package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoCastingDeviceListDialog.kt */
@SourceDebugExtension({"SMAP\nPhotoCastingDeviceListDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCastingDeviceListDialog.kt\ncom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingDeviceListDialog$castAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,681:1\n29#2:682\n81#3:683\n*S KotlinDebug\n*F\n+ 1 PhotoCastingDeviceListDialog.kt\ncom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingDeviceListDialog$castAbility$2\n*L\n239#1:682\n239#1:683\n*E\n"})
/* loaded from: classes9.dex */
public final class abf extends Lambda implements Function0<q5a> {
    final /* synthetic */ PhotoCastingDeviceListDialog this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public abf(PhotoCastingDeviceListDialog photoCastingDeviceListDialog) {
        super(0);
        this.this$0 = photoCastingDeviceListDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final q5a invoke() {
        Context context = this.this$0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Context applicationContext = context.getApplicationContext();
        AutoCloseable autoCloseable = null;
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(q5a.class);
        }
        return (q5a) autoCloseable;
    }
}
