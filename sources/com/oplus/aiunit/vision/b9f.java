package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class b9f extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Boolean $isHdrVideoOlive;
        final /* synthetic */ Boolean $lnSShowingState;
        final /* synthetic */ Float $lnsEffectViewAlpha;
        final /* synthetic */ boolean $shouldUpdateBrightenState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, Boolean bool, Boolean bool2, Float f) {
            super(0);
            this.$shouldUpdateBrightenState = z;
            this.$lnSShowingState = bool;
            this.$isHdrVideoOlive = bool2;
            this.$lnsEffectViewAlpha = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<subscribeLiveDataFromViewModel> shouldUpdateBrightenState=" + this.$shouldUpdateBrightenState + " lnSShowingState=" + this.$lnSShowingState + " isHdrVideoOlive=" + this.$isHdrVideoOlive + " lnsEffectViewAlpha=" + this.$lnsEffectViewAlpha;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b9f(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
        super(1);
        this.this$0 = photoBrightenSectionCompatLHDR;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(java.lang.Boolean r6) {
        /*
            r5 = this;
            com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR r0 = r5.this$0
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR.c0(r0)
            com.oplus.gallery.photo_page.viewmodel.liftandshift.b r0 = r0.K()
            androidx.lifecycle.MutableLiveData<java.lang.Float> r0 = r0.v
            java.lang.Object r0 = r0.getValue()
            java.lang.Float r0 = (java.lang.Float) r0
            com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR r1 = r5.this$0
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r1 = com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR.c0(r1)
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r1 = r1.H()
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r1 = com.oplus.aiunit.vision.e7j.f(r1)
            if (r1 == 0) goto L_0x002d
            com.oplus.aiunit.vision.qlc r1 = r1.f14564a
            boolean r1 = com.oplus.aiunit.vision.vlc.n(r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L_0x002e
        L_0x002d:
            r1 = 0
        L_0x002e:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r3 = 1
            if (r2 != 0) goto L_0x0038
            goto L_0x004c
        L_0x0038:
            if (r0 == 0) goto L_0x003f
            float r2 = r0.floatValue()
            goto L_0x0040
        L_0x003f:
            r2 = 0
        L_0x0040:
            r4 = 1056964608(0x3f000000, float:0.5)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x004e
            boolean r2 = r6.booleanValue()
            if (r2 != 0) goto L_0x004e
        L_0x004c:
            r2 = r3
            goto L_0x004f
        L_0x004e:
            r2 = 0
        L_0x004f:
            com.oplus.aiunit.vision.b9f$a r4 = new com.oplus.aiunit.vision.b9f$a
            r4.<init>(r2, r6, r1, r0)
            java.lang.String r0 = "PhotoBrightenSectionCompatLHDR"
            r1 = 3
            com.oplus.aiunit.vision.kg8.c(r0, r1, r4)
            if (r2 == 0) goto L_0x0066
            com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR r5 = r5.this$0
            boolean r6 = r6.booleanValue()
            r6 = r6 ^ r3
            r5.o0(r6, r3)
        L_0x0066:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b9f.invoke(java.lang.Boolean):void");
    }
}
