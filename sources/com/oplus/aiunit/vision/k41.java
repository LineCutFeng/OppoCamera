package com.oplus.aiunit.vision;

import android.content.Context;
import com.coloros.gallery3d.app.manager.AppModule;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AppModule.kt */
@SourceDebugExtension({"SMAP\nAppModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppModule.kt\ncom/coloros/gallery3d/app/manager/AppModule$onAppCreate$initGlobalCacheConfigTask$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,604:1\n29#2:605\n81#3:606\n*S KotlinDebug\n*F\n+ 1 AppModule.kt\ncom/coloros/gallery3d/app/manager/AppModule$onAppCreate$initGlobalCacheConfigTask$1\n*L\n214#1:605\n214#1:606\n*E\n"})
/* loaded from: classes5.dex */
public final class k41 extends Lambda implements Function0<Unit> {
    final /* synthetic */ AppModule this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k41(AppModule appModule) {
        super(0);
        this.this$0 = appModule;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Context applicationContext = this.this$0.f15340a.getApplicationContext();
        AutoCloseable autoCloseable = null;
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(g5a.class);
        }
        g5a g5a = (g5a) autoCloseable;
        if (g5a != null) {
            g5a.close();
        }
        m6m.d = bq4.e("feature_is_immersive_presentation_supported", false, 6) ? m6m.b : m6m.c;
    }
}
