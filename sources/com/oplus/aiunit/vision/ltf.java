package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoFuncViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoFuncViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoFuncViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/PhotoFuncViewModel$watermarkAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,813:1\n29#2:814\n81#3:815\n*S KotlinDebug\n*F\n+ 1 PhotoFuncViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/PhotoFuncViewModel$watermarkAbility$2\n*L\n200#1:814\n200#1:815\n*E\n"})
/* loaded from: classes8.dex */
public final class ltf extends Lambda implements Function0<aqa> {
    final /* synthetic */ c this$0;

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[watermarkAbility]init watermarkAbility failed , watermarkAbility is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ltf(c cVar) {
        super(0);
        this.this$0 = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final aqa invoke() {
        Context applicationContext = this.this$0.c.getContext().getApplicationContext();
        AutoCloseable autoCloseable = null;
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(aqa.class);
        }
        aqa aqa = (aqa) autoCloseable;
        if (aqa == null) {
            kg8.x("PhotoFuncViewModel", 3, a.INSTANCE);
        }
        return aqa;
    }
}
