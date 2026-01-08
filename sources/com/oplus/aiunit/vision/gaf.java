package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoBrightenViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoBrightenViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoBrightenViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/brighten/PhotoBrightenViewModel$resourcingAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,877:1\n29#2:878\n81#3:879\n*S KotlinDebug\n*F\n+ 1 PhotoBrightenViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/brighten/PhotoBrightenViewModel$resourcingAbility$2\n*L\n291#1:878\n291#1:879\n*E\n"})
/* loaded from: classes7.dex */
public final class gaf extends Lambda implements Function0<dka> {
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
            return "[resourcingAbility]init resourcingAbility failed , resourcingAbility is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gaf(i9f i9f) {
        super(0);
        this.this$0 = i9f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final dka invoke() {
        Context applicationContext = this.this$0.c.getContext().getApplicationContext();
        AutoCloseable autoCloseable = null;
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(dka.class);
        }
        dka dka = (dka) autoCloseable;
        if (dka == null) {
            kg8.x("PhotoBrightenViewModel", 3, a.INSTANCE);
        }
        return dka;
    }
}
