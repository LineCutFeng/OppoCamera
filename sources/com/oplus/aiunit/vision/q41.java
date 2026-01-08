package com.oplus.aiunit.vision;

import android.content.Context;
import com.coloros.gallery3d.app.manager.AppModule;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AppModule.kt */
@SourceDebugExtension({"SMAP\nAppModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppModule.kt\ncom/coloros/gallery3d/app/manager/AppModule$onCPUIdle$10$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,604:1\n50#2:605\n29#2:606\n81#3:607\n*S KotlinDebug\n*F\n+ 1 AppModule.kt\ncom/coloros/gallery3d/app/manager/AppModule$onCPUIdle$10$1\n*L\n432#1:605\n432#1:606\n432#1:607\n*E\n"})
/* loaded from: classes5.dex */
public final class q41 extends Lambda implements Function0<Unit> {
    final /* synthetic */ AppModule this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q41(AppModule appModule) {
        super(0);
        this.this$0 = appModule;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Context applicationContext = this.this$0.f15340a.getApplicationContext();
        Throwable th = null;
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
        AutoCloseable a2 = galleryApplication != 0 ? galleryApplication.a(t7a.class) : th;
        try {
            t7a t7a = (t7a) a2;
            if (t7a != null) {
                t7a.V();
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
