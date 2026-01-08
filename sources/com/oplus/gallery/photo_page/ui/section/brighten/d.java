package com.oplus.gallery.photo_page.ui.section.brighten;

import android.graphics.drawable.Drawable;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.oplus.aiunit.vision.i9f;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.rba;
import com.oplus.aiunit.vision.v8f;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.f;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class d extends Lambda implements Function1<i9f.b, Unit> {
    final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ i9f.b $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(i9f.b bVar) {
            super(0);
            this.$it = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[subscribeLiveDataFromViewModel] focusPreviewLoadingStatus changed. startDrawable:");
            i9f.b bVar = this.$it;
            Drawable drawable = null;
            sb.append(bVar != null ? bVar.c : null);
            sb.append(", endDrawable:");
            i9f.b bVar2 = this.$it;
            if (bVar2 != null) {
                drawable = bVar2.d;
            }
            sb.append(drawable);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
        super(1);
        this.this$0 = photoBrightenSectionCompatLHDR;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(i9f.b bVar) {
        invoke(bVar);
        return Unit.INSTANCE;
    }

    public final void invoke(i9f.b bVar) {
        pba pba;
        f v5;
        PhotoBrightenSectionCompatLHDR.b bVar2;
        kg8.c("PhotoBrightenSectionCompatLHDR", 3, new a(bVar));
        Drawable drawable = bVar != null ? bVar.d : null;
        rba rba = drawable instanceof rba ? (rba) drawable : null;
        if (rba != null) {
            this.this$0.k = new PhotoBrightenSectionCompatLHDR.b(bVar.f5402a, rba.f(), rba.getMetadata());
        }
        PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.this$0;
        COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
        i9f.b value = photoBrightenSectionCompatLHDR.D().C().f.getValue();
        if (!(value == null || (bVar2 = photoBrightenSectionCompatLHDR.k) == null)) {
            PhotoBrightenSectionCompatLHDR.b bVar3 = photoBrightenSectionCompatLHDR.l;
            int i = value.f5402a;
            if (!(bVar3 != null && bVar3.f14327a == i)) {
                photoBrightenSectionCompatLHDR.l = null;
            }
            if (i != bVar2.f14327a || value.b == 0) {
                kg8.H("PhotoBrightenSectionCompatLHDR", 3, new b(value, bVar2));
            } else {
                IBrightenSession iBrightenSession = photoBrightenSectionCompatLHDR.g;
                if (iBrightenSession == null) {
                    kg8.H("PhotoBrightenSectionCompatLHDR", 3, v8f.INSTANCE);
                } else {
                    qi8.b("PhotoBrightenSectionCompatLHDR.startLocalHdrAnimation", new c(iBrightenSession, bVar2, photoBrightenSectionCompatLHDR, value));
                }
            }
        }
        if (this.this$0.l0()) {
            PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR2 = this.this$0;
            if (photoBrightenSectionCompatLHDR2.n0() && (pba = photoBrightenSectionCompatLHDR2.e) != null && (v5 = pba.v5()) != null) {
                v5.c(IScreen.EdrScene.IMAGE_EDR_ENTER, ((Number) photoBrightenSectionCompatLHDR2.x.getValue()).intValue(), 800);
            }
        }
    }
}
