package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PoiModelConfig.kt */
@SourceDebugExtension({"SMAP\nPoiModelConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PoiModelConfig.kt\ncom/oplus/gallery/framework/abilities/scan/template/modelconfig/PoiModelConfig\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n29#2:45\n29#2:48\n81#3:46\n81#3:49\n1#4:47\n*S KotlinDebug\n*F\n+ 1 PoiModelConfig.kt\ncom/oplus/gallery/framework/abilities/scan/template/modelconfig/PoiModelConfig\n*L\n33#1:45\n42#1:48\n33#1:46\n42#1:49\n*E\n"})
/* loaded from: classes9.dex */
public final class kgh extends y1d {
    public final Context j;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kgh(Context context) {
        super("PoiAddressSource");
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = context;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final int e() {
        return bq4.f("poi_cur_version", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // com.oplus.aiunit.vision.y1d
    public final void q(int i) {
        GalleryApplication galleryApplication;
        Object obj;
        Context applicationContext = this.j.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(m7a.class);
        } else {
            obj = th;
        }
        m7a m7a = (m7a) obj;
        if (m7a != null) {
            try {
                m7a.z1(i, "poi_cur_version");
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(m7a, th2);
                }
            }
        }
    }
}
