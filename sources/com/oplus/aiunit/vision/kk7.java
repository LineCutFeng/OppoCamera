package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ExportVideoOperation.kt */
@SourceDebugExtension({"SMAP\nExportVideoOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportVideoOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/ExportVideoOperation$loadThumbnail$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,707:1\n17#2,5:708\n22#2:715\n29#3:713\n81#4:714\n*S KotlinDebug\n*F\n+ 1 ExportVideoOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/ExportVideoOperation$loadThumbnail$1\n*L\n641#1:708,5\n641#1:715\n651#1:713\n651#1:714\n*E\n"})
/* loaded from: classes8.dex */
public final class kk7 extends Lambda implements Function0<Unit> {
    final /* synthetic */ fue $itemPath;
    final /* synthetic */ tj7 this$0;

    /* compiled from: ExportVideoOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $loadThumbnailCost;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$loadThumbnailCost = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return tmc.a(new StringBuilder("[loadThumbnail] cost time "), this.$loadThumbnailCost, " ms");
        }
    }

    /* compiled from: ExportVideoOperation.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loadThumbnail] can't save bitmap because item path is null";
        }
    }

    /* compiled from: ExportVideoOperation.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loadThumbnail] save thumbnail error because mediaItem is invalid";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kk7(fue fue, tj7 tj7) {
        super(0);
        this.$itemPath = fue;
        this.this$0 = tj7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [kotlin.Unit] */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        fue fue = this.$itemPath;
        tj7 tj7 = this.this$0;
        long currentTimeMillis = System.currentTimeMillis();
        if (fue == null) {
            kg8.H("ExportVideoOperation", 5, b.INSTANCE);
        } else {
            qlc i = fwb.i(fue, false, false);
            Throwable th = null;
            if (i != null) {
                sxi b2 = txi.b(i);
                if (b2 != null) {
                    rxi rxi = new rxi(0, 0, 0, null, null, null, 63);
                    rxi.f9686a = m6m.b();
                    yu2.f fVar = yu2.f.b;
                    Intrinsics.checkNotNullParameter(fVar, "<set-?>");
                    rxi.g = fVar;
                    AppCompatActivity H = tj7.H();
                    if (H != null) {
                        Context applicationContext = H.getApplicationContext();
                        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
                        dka dka = (dka) (galleryApplication != null ? galleryApplication.a(dka.class) : null);
                        if (dka != null) {
                            try {
                                pxa<Bitmap> I = dka.I(b2, rxi, null, null);
                                if (I != null) {
                                    Bitmap bitmap = I.f8733a;
                                    Bitmap bitmap2 = bitmap instanceof Bitmap ? bitmap : null;
                                    if (bitmap2 != null) {
                                        bitmap2.recycle();
                                        Unit unit = Unit.INSTANCE;
                                    }
                                }
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        }
                    }
                }
                th = Unit.INSTANCE;
            }
            if (th == null) {
                kg8.H("ExportVideoOperation", 5, c.INSTANCE);
            }
        }
        kg8.c("ExportVideoOperation", 5, new a(System.currentTimeMillis() - currentTimeMillis));
    }
}
