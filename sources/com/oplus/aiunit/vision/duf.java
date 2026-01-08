package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoFunctionalSection.kt */
@SourceDebugExtension({"SMAP\nPhotoFunctionalSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoFunctionalSection.kt\ncom/oplus/gallery/photo_page/ui/section/photofunctional/PhotoFunctionalSection$subscribeLiveDataFromViewModel$2$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,578:1\n1#2:579\n*E\n"})
/* loaded from: classes9.dex */
public final class duf extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoFunctionalSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public duf(PhotoFunctionalSection photoFunctionalSection) {
        super(0);
        this.this$0 = photoFunctionalSection;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004c  */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke() {
        /*
            r9 = this;
            com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection r0 = r9.this$0
            com.coui.appcompat.animation.COUIMoveEaseInterpolator r1 = com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection.p
            java.lang.Object r0 = r0.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r0
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r0 = r0.H()
            kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> r0 = r0.f
            java.lang.Object r0 = r0.getValue()
            com.oplus.aiunit.vision.jj5 r0 = (com.oplus.aiunit.vision.jj5) r0
            if (r0 == 0) goto L_0x00c5
            com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection r9 = r9.this$0
            android.widget.Button r1 = r9.k
            if (r1 != 0) goto L_0x0020
            goto L_0x00c5
        L_0x0020:
            boolean r1 = com.oplus.aiunit.vision.kj5.b(r0)
            if (r1 == 0) goto L_0x0029
            com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection$a r0 = com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection.a.CENTER
            goto L_0x0031
        L_0x0029:
            boolean r0 = com.oplus.aiunit.vision.kj5.c(r0)
            if (r0 == 0) goto L_0x00c5
            com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection$a r0 = com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection.a.END
        L_0x0031:
            android.widget.Button r1 = r9.k
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0044
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L_0x003f
            r1 = r2
            goto L_0x0040
        L_0x003f:
            r1 = r3
        L_0x0040:
            if (r1 != 0) goto L_0x0044
            r1 = r2
            goto L_0x0045
        L_0x0044:
            r1 = r3
        L_0x0045:
            if (r1 == 0) goto L_0x004c
            r9.k0(r0)
            goto L_0x00c5
        L_0x004c:
            android.widget.Button r1 = r9.k
            r4 = 0
            if (r1 == 0) goto L_0x0056
            float r1 = r1.getAlpha()
            goto L_0x0057
        L_0x0056:
            r1 = r4
        L_0x0057:
            android.animation.ObjectAnimator r5 = r9.i
            if (r5 == 0) goto L_0x005e
            r5.cancel()
        L_0x005e:
            android.animation.ObjectAnimator r5 = r9.j
            if (r5 == 0) goto L_0x0065
            r5.cancel()
        L_0x0065:
            r5 = 0
            r9.i = r5
            r9.j = r5
            android.widget.Button r5 = r9.k
            android.util.Property r6 = android.widget.ViewAnimator.ALPHA
            r7 = 2
            float[] r8 = new float[r7]
            r8[r3] = r1
            r8[r2] = r4
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r5, r6, r8)
            r3 = 100
            r1.setDuration(r3)
            com.coui.appcompat.animation.COUIMoveEaseInterpolator r3 = com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection.p
            r1.setInterpolator(r3)
            r1.start()
            r9.i = r1
            int[] r1 = com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection.b.f14429a
            int r3 = r0.ordinal()
            r1 = r1[r3]
            if (r1 == r2) goto L_0x009b
            if (r1 != r7) goto L_0x0095
            goto L_0x009b
        L_0x0095:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        L_0x009b:
            android.widget.Button r1 = r9.k
            android.util.Property r2 = android.widget.ViewAnimator.ALPHA
            float[] r3 = new float[r7]
            r3 = {x00c6: FILL_ARRAY_DATA  , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r1, r2, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.oplus.aiunit.vision.suf r2 = new com.oplus.aiunit.vision.suf
            r2.<init>(r9, r0)
            r1.addListener(r2)
            r2 = 200(0xc8, double:9.9E-322)
            r1.setStartDelay(r2)
            r1.setDuration(r2)
            com.coui.appcompat.animation.COUIMoveEaseInterpolator r0 = com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection.q
            r1.setInterpolator(r0)
            r1.start()
            r9.j = r1
        L_0x00c5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.duf.invoke():void");
    }
}
