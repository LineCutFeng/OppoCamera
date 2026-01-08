package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageQualityEnhanceVM.kt */
@SourceDebugExtension({"SMAP\nImageQualityEnhanceVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageQualityEnhanceVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/ImageQualityEnhanceVM$updateAIUnitConfig$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1060:1\n29#2:1061\n81#3:1062\n*S KotlinDebug\n*F\n+ 1 ImageQualityEnhanceVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/ImageQualityEnhanceVM$updateAIUnitConfig$1\n*L\n381#1:1061\n381#1:1062\n*E\n"})
/* loaded from: classes10.dex */
public final class gxa extends Lambda implements Function0<Unit> {
    final /* synthetic */ fwa this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gxa(fwa fwa) {
        super(0);
        this.this$0 = fwa;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Context applicationContext = this.this$0.d.getApplicationContext();
        Throwable th = null;
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
        yla yla = (yla) (galleryApplication != 0 ? galleryApplication.a(yla.class) : th);
        if (yla != null) {
            try {
                yla.U6(this.this$0.d, "is_need_update_image_quality_enhance", "is_need_download_image_quality_enhance", "image_quality_enhance_detect_state");
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(yla, th2);
                }
            }
        }
    }
}
