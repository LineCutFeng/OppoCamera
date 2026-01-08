package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoBrightenViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoBrightenViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoBrightenViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/brighten/PhotoBrightenViewModel$hardwareAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,877:1\n29#2:878\n81#3:879\n*S KotlinDebug\n*F\n+ 1 PhotoBrightenViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/brighten/PhotoBrightenViewModel$hardwareAbility$2\n*L\n280#1:878\n280#1:879\n*E\n"})
/* loaded from: classes7.dex */
public final class n9f extends Lambda implements Function0<pba> {
    final /* synthetic */ i9f this$0;

    /* compiled from: PhotoBrightenViewModel.kt */
    /* loaded from: classes7.dex */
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
    public n9f(i9f i9f) {
        super(0);
        this.this$0 = i9f;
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
            kg8.x("PhotoBrightenViewModel", 3, a.INSTANCE);
        }
        return pba;
    }
}
