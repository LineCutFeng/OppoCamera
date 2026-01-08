package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsPanelSection.kt */
/* loaded from: classes9.dex */
public final class qqf extends Lambda implements Function1<a0, Boolean> {
    final /* synthetic */ PhotoDetailsPanelSection this$0;

    /* compiled from: PhotoDetailsPanelSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $canDetailsSlideUp;
        final /* synthetic */ float $currentPoseAngle;
        final /* synthetic */ float $finalPoseAngle;
        final /* synthetic */ boolean $isSuperTextSelected;
        final /* synthetic */ boolean $isValidAngleToEnterDetail;
        final /* synthetic */ boolean $supportDetailAbility;
        final /* synthetic */ PhotoDetailsPanelSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, boolean z2, boolean z3, float f, float f2, PhotoDetailsPanelSection photoDetailsPanelSection, boolean z4) {
            super(0);
            this.$supportDetailAbility = z;
            this.$isSuperTextSelected = z2;
            this.$isValidAngleToEnterDetail = z3;
            this.$finalPoseAngle = f;
            this.$currentPoseAngle = f2;
            this.this$0 = photoDetailsPanelSection;
            this.$canDetailsSlideUp = z4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<slotSlideUpListener> supportDetailAbility=");
            sb.append(this.$supportDetailAbility);
            sb.append(" isSuperTextSelected=");
            sb.append(this.$isSuperTextSelected);
            sb.append(" isValidAngleAndPermitted=");
            sb.append(this.$isValidAngleToEnterDetail);
            sb.append(" finalPoseAngle=");
            sb.append(this.$finalPoseAngle);
            sb.append(" currentPoseAngle=");
            sb.append(this.$currentPoseAngle);
            sb.append(" canIntercept=");
            gqf b0 = PhotoDetailsPanelSection.b0(this.this$0);
            sb.append(b0 != null ? Boolean.valueOf(b0.t) : null);
            sb.append(" canDetailsSlideUp=");
            sb.append(this.$canDetailsSlideUp);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qqf(PhotoDetailsPanelSection photoDetailsPanelSection) {
        super(1);
        this.this$0 = photoDetailsPanelSection;
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00b8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Boolean invoke(com.oplus.gallery.photo_page.ui.section.photopagersection.a0 r13) {
        /*
            r12 = this;
            java.lang.String r0 = "slideUpEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection r0 = r12.this$0
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection.c0(r0)
            com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel r0 = r0.L()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = r0.c
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel r0 = r0.J()
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.menucontrol.h> r0 = r0.q
            java.lang.Object r0 = r0.getValue()
            com.oplus.gallery.photo_page.viewmodel.menucontrol.h r0 = (com.oplus.gallery.photo_page.viewmodel.menucontrol.h) r0
            r1 = 0
            if (r0 == 0) goto L_0x0025
            boolean r0 = r0.e
            r3 = r0
            goto L_0x0026
        L_0x0025:
            r3 = r1
        L_0x0026:
            com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection r0 = r12.this$0
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection.c0(r0)
            com.oplus.aiunit.vision.azg r0 = r0.Z()
            kotlin.Lazy r0 = r0.e
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection r0 = r12.this$0
            com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection r0 = r0.f0()
            if (r0 == 0) goto L_0x005f
            com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection r2 = r12.this$0
            int r2 = r2.W()
            com.oplus.gallery.photopager.d r0 = r0.e0(r2)
            if (r0 == 0) goto L_0x005f
            com.oplus.aiunit.vision.ly8 r0 = r0.e()
            if (r0 == 0) goto L_0x005f
            com.oplus.aiunit.vision.ky8 r0 = r0.m
            goto L_0x0060
        L_0x005f:
            r0 = 0
        L_0x0060:
            r2 = 0
            if (r0 == 0) goto L_0x006b
            com.oplus.aiunit.vision.hkh r5 = r0.j
            if (r5 == 0) goto L_0x006b
            float r5 = r5.e
            r6 = r5
            goto L_0x006c
        L_0x006b:
            r6 = r2
        L_0x006c:
            if (r0 == 0) goto L_0x0076
            com.oplus.aiunit.vision.hkh r0 = r0.i
            if (r0 == 0) goto L_0x0076
            float r0 = r0.e
            r7 = r0
            goto L_0x0077
        L_0x0076:
            r7 = r2
        L_0x0077:
            boolean r0 = com.oplus.aiunit.vision.tgc.q(r7)
            r10 = 1
            if (r0 == 0) goto L_0x0086
            boolean r0 = com.oplus.aiunit.vision.tgc.q(r6)
            if (r0 == 0) goto L_0x0086
            r5 = r10
            goto L_0x0087
        L_0x0086:
            r5 = r1
        L_0x0087:
            if (r3 == 0) goto L_0x00a0
            if (r4 != 0) goto L_0x00a0
            com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection r0 = r12.this$0
            com.oplus.aiunit.vision.gqf r0 = com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection.b0(r0)
            if (r0 == 0) goto L_0x0099
            boolean r0 = r0.t
            if (r0 != r10) goto L_0x0099
            r0 = r10
            goto L_0x009a
        L_0x0099:
            r0 = r1
        L_0x009a:
            if (r0 != 0) goto L_0x00a0
            if (r5 == 0) goto L_0x00a0
            r0 = r10
            goto L_0x00a1
        L_0x00a0:
            r0 = r1
        L_0x00a1:
            boolean r2 = com.oplus.aiunit.vision.bi8.Q()
            if (r2 == 0) goto L_0x00b6
            com.oplus.aiunit.vision.qqf$a r11 = new com.oplus.aiunit.vision.qqf$a
            com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection r8 = r12.this$0
            r2 = r11
            r9 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            java.lang.String r2 = "PhotoDetailsPanelSection"
            r3 = 3
            com.oplus.aiunit.vision.kg8.c(r2, r3, r11)
        L_0x00b6:
            if (r0 == 0) goto L_0x00d0
            com.oplus.gallery.photo_page.ui.section.photopagersection.a0$a r0 = com.oplus.gallery.photo_page.ui.section.photopagersection.a0.a.f14445a
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
            if (r13 == 0) goto L_0x00cf
            com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection r12 = r12.this$0
            com.oplus.aiunit.vision.gqf r12 = com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection.b0(r12)
            if (r12 == 0) goto L_0x00cf
            r12.g = r10
            kotlin.jvm.functions.Function1<? super com.oplus.gallery.photo_page.ui.section.photopagersection.a0, java.lang.Boolean> r12 = r12.d
            r12.invoke(r0)
        L_0x00cf:
            r1 = r10
        L_0x00d0:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r1)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qqf.invoke(com.oplus.gallery.photo_page.ui.section.photopagersection.a0):java.lang.Boolean");
    }
}
