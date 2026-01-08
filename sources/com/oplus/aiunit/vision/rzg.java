package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hzg;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.j0;
import com.oplus.gallery.photopager.PhotoPager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoThumbLineSection.kt */
/* loaded from: classes9.dex */
public final class rzg extends Lambda implements Function0<Unit> {
    final /* synthetic */ ij5 $diff;
    final /* synthetic */ asf $focusHint;
    final /* synthetic */ PhotoThumbLineSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rzg(PhotoThumbLineSection photoThumbLineSection, ij5 ij5, asf asf) {
        super(0);
        this.this$0 = photoThumbLineSection;
        this.$diff = ij5;
        this.$focusHint = asf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        hzg hzg = this.this$0.m;
        j0 j0Var = null;
        if (hzg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoThumbLineCoordinator");
            hzg = null;
        }
        hzg.a aVar = (hzg.a) hzg.d;
        if (aVar != null) {
            aVar.f5289a = null;
        }
        if (this.$diff.f5518a != null) {
            eng eng = this.this$0.n;
            if (eng == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPagerContract");
                eng = null;
            }
            asf asf = this.$focusHint;
            int i = asf.b;
            eng.getClass();
            String str = asf.f2058a;
            Intrinsics.checkNotNullParameter(str, "id");
            kg8.z("PhotoPagerContract", null, new fng(i));
            eng.h(new hzg.b.C0242b(i, str));
        } else {
            eng eng2 = this.this$0.n;
            if (eng2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPagerContract");
                eng2 = null;
            }
            int i2 = this.$focusHint.b;
            eng2.getClass();
            kg8.z("PhotoPagerContract", null, new gng(i2));
            eng2.h(new hzg.b.c(i2));
        }
        PhotoPagerSection g0 = this.this$0.g0();
        if (g0 != null) {
            int i3 = this.$focusHint.b;
            PhotoPager photoPager = g0.d;
            if (photoPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager = null;
            }
            photoPager.getLoadingStrategy().b(i3);
        }
        j0 j0Var2 = this.this$0.k;
        if (j0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbLineWindowLoadingStrategy");
        } else {
            j0Var = j0Var2;
        }
        j0Var.b(this.$focusHint.b);
    }
}
