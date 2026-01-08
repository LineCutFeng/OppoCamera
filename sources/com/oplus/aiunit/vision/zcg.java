package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class zcg extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoMenuSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zcg(PhotoMenuSection photoMenuSection) {
        super(0);
        this.this$0 = photoMenuSection;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, com.oplus.gallery.basebiz.helper.ailighting.AiLightingGuideDialogBuilder] */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Context B = this.this$0.B();
        th = 0;
        if (B != null) {
            Context applicationContext = B.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
            AutoCloseable a2 = galleryApplication != null ? galleryApplication.a(yla.class) : th;
            try {
                yla yla = (yla) a2;
                if (yla != null) {
                    yla.x1();
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        this.this$0.v = th;
    }
}
