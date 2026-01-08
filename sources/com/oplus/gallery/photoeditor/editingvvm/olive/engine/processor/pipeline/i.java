package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline;

import android.content.Context;
import com.oplus.aiunit.vision.h7a;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SingleThreadBlockingPipeline.kt */
@SourceDebugExtension({"SMAP\nSingleThreadBlockingPipeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleThreadBlockingPipeline.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/pipeline/SingleThreadBlockingPipeline$shouldProcessXdrWorker$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,277:1\n50#2:278\n29#2:279\n81#3:280\n*S KotlinDebug\n*F\n+ 1 SingleThreadBlockingPipeline.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/pipeline/SingleThreadBlockingPipeline$shouldProcessXdrWorker$2\n*L\n81#1:278\n81#1:279\n81#1:280\n*E\n"})
/* loaded from: classes10.dex */
public final class i extends Lambda implements Function0<Boolean> {
    final /* synthetic */ SingleThreadBlockingPipeline this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(SingleThreadBlockingPipeline singleThreadBlockingPipeline) {
        super(0);
        this.this$0 = singleThreadBlockingPipeline;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        Boolean l6;
        Boolean l62;
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        SingleThreadBlockingPipeline singleThreadBlockingPipeline = this.this$0;
        Context applicationContext = context.getApplicationContext();
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
        AutoCloseable a2 = galleryApplication != null ? galleryApplication.a(h7a.class) : th;
        try {
            h7a h7a = (h7a) a2;
            boolean z = false;
            boolean booleanValue = (h7a == null || (l62 = h7a.l6("feature_is_support_olive_sdr_to_hdr", false)) == null) ? false : l62.booleanValue();
            boolean booleanValue2 = (h7a == null || (l6 = h7a.l6("local_hdr_switch_read", false)) == null) ? false : l6.booleanValue();
            if (booleanValue && booleanValue2 && !singleThreadBlockingPipeline.b && ((Boolean) singleThreadBlockingPipeline.c.getValue()).booleanValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
