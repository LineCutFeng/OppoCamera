package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.IdRes;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuGooglePassScanActionRule.kt */
/* loaded from: classes8.dex */
public final class sag extends j3g {
    public final Lazy k;

    /* compiled from: PhotoMenuGooglePassScanActionRule.kt */
    @SourceDebugExtension({"SMAP\nPhotoMenuGooglePassScanActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuGooglePassScanActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuGooglePassScanActionRule$googlePassScanAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,143:1\n29#2:144\n81#3:145\n*S KotlinDebug\n*F\n+ 1 PhotoMenuGooglePassScanActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuGooglePassScanActionRule$googlePassScanAbility$2\n*L\n48#1:144\n48#1:145\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<jba> {
        final /* synthetic */ PhotoViewModel $viewModel;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoViewModel photoViewModel) {
            super(0);
            this.$viewModel = photoViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final jba invoke() {
            Context applicationContext = this.$viewModel.getContext().getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(jba.class);
            }
            return (jba) autoCloseable;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sag(@IdRes int i, PhotoViewModel photoViewModel) {
        super("PhotoMenuGooglePassScanActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        this.k = LazyKt.lazy(new a(photoViewModel));
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        kg8.c("PhotoMenuGooglePassScanActionRule", 3, new qag(qlc));
        rag rag = new rag(this, qlc, function0);
        kg8.c("PhotoMenuGooglePassScanActionRule", 3, oag.INSTANCE);
        jba jba = (jba) this.k.getValue();
        if (jba == null) {
            rag.invoke((rag) null);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.c), Dispatchers.getDefault(), null, new pag(jba, qlc, rag, null), 2, null);
        }
    }
}
