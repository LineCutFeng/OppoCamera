package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoCommonViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoCommonViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCommonViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/PhotoCommonViewModel$dragAndDropAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,222:1\n81#2:223\n*S KotlinDebug\n*F\n+ 1 PhotoCommonViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/PhotoCommonViewModel$dragAndDropAbility$2\n*L\n60#1:223\n*E\n"})
/* loaded from: classes7.dex */
public final class vcf extends Lambda implements Function0<v8a> {
    final /* synthetic */ fdf this$0;

    /* compiled from: PhotoCommonViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[dragAndDropAbility]init dragAndDropAbility failed , dragAndDropAbility is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vcf(fdf fdf) {
        super(0);
        this.this$0 = fdf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final v8a invoke() {
        Context context = this.this$0.c.getContext();
        v8a v8a = null;
        GalleryApplication galleryApplication = context instanceof GalleryApplication ? (GalleryApplication) context : null;
        if (galleryApplication != null) {
            v8a = (v8a) galleryApplication.a(v8a.class);
        }
        if (v8a == null) {
            kg8.x("PhotoCommonViewModel", 3, a.INSTANCE);
        }
        return v8a;
    }
}
