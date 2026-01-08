package com.oplus.gallery.photo_page.ui.section.brighten;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rba;
import com.oplus.aiunit.vision.wrf;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class e extends Lambda implements Function1<wrf, Unit> {
    final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[subscribeLiveDataFromViewModel] skip init brighten params , cause enterHdrImageArgument is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
        super(1);
        this.this$0 = photoBrightenSectionCompatLHDR;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(wrf wrf) {
        invoke(wrf);
        return Unit.INSTANCE;
    }

    public final void invoke(wrf wrf) {
        if (wrf == null) {
            kg8.H("PhotoBrightenSectionCompatLHDR", 3, a.INSTANCE);
            return;
        }
        rba rba = wrf.b;
        Bitmap f = rba.f();
        IHdrMetadataPack metadata = rba.getMetadata();
        this.this$0.k = new PhotoBrightenSectionCompatLHDR.b(wrf.f11826a, f, metadata);
        PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.this$0;
        photoBrightenSectionCompatLHDR.l = photoBrightenSectionCompatLHDR.k;
        photoBrightenSectionCompatLHDR.k0("targetHdrImageArgument");
    }
}
