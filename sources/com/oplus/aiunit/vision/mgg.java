package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoOliveSection.kt */
@SourceDebugExtension({"SMAP\nPhotoOliveSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoOliveSection.kt\ncom/oplus/gallery/photo_page/ui/section/olive/PhotoOliveSection$settingsAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,826:1\n29#2:827\n81#3:828\n*S KotlinDebug\n*F\n+ 1 PhotoOliveSection.kt\ncom/oplus/gallery/photo_page/ui/section/olive/PhotoOliveSection$settingsAbility$2\n*L\n100#1:827\n100#1:828\n*E\n"})
/* loaded from: classes9.dex */
public final class mgg extends Lambda implements Function0<yla> {
    final /* synthetic */ PhotoOliveSection this$0;

    /* compiled from: PhotoOliveSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[settingsAbility]init settingsAbility failed , settingsAbility is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mgg(PhotoOliveSection photoOliveSection) {
        super(0);
        this.this$0 = photoOliveSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final yla invoke() {
        Context B = this.this$0.B();
        yla yla = null;
        AutoCloseable autoCloseable = null;
        if (B != null) {
            Context applicationContext = B.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(yla.class);
            }
            yla = (yla) autoCloseable;
        }
        if (yla == null) {
            kg8.x("PhotoOliveSection", 3, a.INSTANCE);
        }
        return yla;
    }
}
