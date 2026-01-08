package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CShotOutputChannelsViewModel.kt */
/* loaded from: classes8.dex */
public final class sp2 extends nr2 {
    public final CShotViewModel c;
    public final Lazy d = LazyKt.lazy(new a(this));
    public final fq2 e;

    /* compiled from: CShotOutputChannelsViewModel.kt */
    @SourceDebugExtension({"SMAP\nCShotOutputChannelsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotOutputChannelsViewModel.kt\ncom/oplus/gallery/cshot_page/viewmodel/output/CShotOutputChannelsViewModel$sharingAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,89:1\n29#2:90\n81#3:91\n*S KotlinDebug\n*F\n+ 1 CShotOutputChannelsViewModel.kt\ncom/oplus/gallery/cshot_page/viewmodel/output/CShotOutputChannelsViewModel$sharingAbility$2\n*L\n44#1:90\n44#1:91\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<ema> {
        final /* synthetic */ sp2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(sp2 sp2) {
            super(0);
            this.this$0 = sp2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ema invoke() {
            Context context = this.this$0.c.getContext();
            AutoCloseable autoCloseable = null;
            Application application = context instanceof Application ? (Application) context : null;
            if (application == null) {
                return null;
            }
            Context applicationContext = application.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(ema.class);
            }
            return (ema) autoCloseable;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sp2(CShotViewModel cShotViewModel) {
        super(cShotViewModel);
        Intrinsics.checkNotNullParameter(cShotViewModel, "pageViewModel");
        this.c = cShotViewModel;
        this.e = new fq2(cShotViewModel);
    }

    @Override // com.oplus.aiunit.vision.nr2, com.oplus.aiunit.vision.gla
    public final void d() {
        super.d();
        ema ema = (ema) this.d.getValue();
        if (ema != null) {
            ema.close();
        }
    }
}
