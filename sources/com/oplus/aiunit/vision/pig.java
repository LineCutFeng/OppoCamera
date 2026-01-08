package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoOutputChannelsViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoOutputChannelsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoOutputChannelsViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/outputmanager/PhotoOutputChannelsViewModel$sharingAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,210:1\n29#2:211\n81#3:212\n*S KotlinDebug\n*F\n+ 1 PhotoOutputChannelsViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/outputmanager/PhotoOutputChannelsViewModel$sharingAbility$2\n*L\n94#1:211\n94#1:212\n*E\n"})
/* loaded from: classes8.dex */
public final class pig extends Lambda implements Function0<ema> {
    final /* synthetic */ nig this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pig(nig nig) {
        super(0);
        this.this$0 = nig;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ema invoke() {
        Context context = this.this$0.c.getContext();
        AutoCloseable autoCloseable = null;
        Application application = context instanceof Application ? (Application) context : null;
        if (application == null) {
            return null;
        }
        Context applicationContext = application.getApplicationContext();
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(ema.class);
        }
        return (ema) autoCloseable;
    }
}
