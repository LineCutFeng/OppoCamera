package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuLensActionRule.kt */
/* loaded from: classes8.dex */
public final class kbg extends j3g {
    public final BaseActivity k;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kbg(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity) {
        super("PhotoMenuLensActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.k = baseActivity;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0061  */
    @Override // com.oplus.aiunit.vision.j3g
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(com.oplus.aiunit.vision.qlc r2, com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r3, kotlin.jvm.functions.Function0 r4) {
        /*
            r1 = this;
            java.lang.String r0 = "viewData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r3 = "mediaItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
            java.lang.String r2 = "onDone"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            java.lang.String r2 = "clicklens"
            r1.q(r2)
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r2 = r1.c
            com.oplus.aiunit.vision.nig r2 = r2.P()
            com.oplus.aiunit.vision.cjg r2 = r2.i()
            r2.getClass()
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r1 = r1.k
            java.lang.String r3 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            boolean r3 = r2.a()
            r0 = 0
            if (r3 != 0) goto L_0x0032
            goto L_0x0053
        L_0x0032:
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r3 = r2.f2817a
            androidx.lifecycle.Lifecycle r3 = r3.b
            if (r3 == 0) goto L_0x0053
            kotlin.jvm.functions.Function0<com.oplus.aiunit.vision.sca> r2 = r2.b
            java.lang.Object r2 = r2.invoke()
            com.oplus.aiunit.vision.sca r2 = (com.oplus.aiunit.vision.sca) r2
            if (r2 == 0) goto L_0x004b
            boolean r1 = r2.Q2(r1, r3)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L_0x004c
        L_0x004b:
            r1 = r0
        L_0x004c:
            if (r1 == 0) goto L_0x0053
            boolean r1 = r1.booleanValue()
            goto L_0x0054
        L_0x0053:
            r1 = 0
        L_0x0054:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "[execute] execute lens "
            r2.<init>(r3)
            if (r1 == 0) goto L_0x0061
            java.lang.String r1 = "success"
            goto L_0x0063
        L_0x0061:
            java.lang.String r1 = "fail"
        L_0x0063:
            r2.append(r1)
            r1 = 32
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "PhotoMenuLensActionRule"
            com.oplus.aiunit.vision.kg8.e(r2, r1, r0)
            r4.invoke()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kbg.b(com.oplus.aiunit.vision.qlc, com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData, kotlin.jvm.functions.Function0):void");
    }
}
