package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoOliveViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoOliveViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoOliveViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/olive/PhotoOliveViewModel$hardwareAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1029:1\n29#2:1030\n81#3:1031\n*S KotlinDebug\n*F\n+ 1 PhotoOliveViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/olive/PhotoOliveViewModel$hardwareAbility$2\n*L\n294#1:1030\n294#1:1031\n*E\n"})
/* loaded from: classes8.dex */
public final class mhg extends Lambda implements Function0<pba> {
    final /* synthetic */ PhotoOliveViewModel this$0;

    /* compiled from: PhotoOliveViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[hardwareAbility]init hardwareAbility failed , hardwareAbility is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mhg(PhotoOliveViewModel photoOliveViewModel) {
        super(0);
        this.this$0 = photoOliveViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final pba invoke() {
        Context applicationContext = this.this$0.c.getContext().getApplicationContext();
        AutoCloseable autoCloseable = null;
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(pba.class);
        }
        pba pba = (pba) autoCloseable;
        if (pba == null) {
            kg8.x("PhotoOliveViewModel", 3, a.INSTANCE);
        }
        return pba;
    }
}
