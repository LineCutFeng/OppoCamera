package com.oplus.gallery.photo_page.ui.section.photopagersection;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class w extends Lambda implements Function2<Integer, Float, Unit> {
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w(PhotoPagerSection photoPagerSection) {
        super(2);
        this.this$0 = photoPagerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Float f) {
        invoke(num.intValue(), f.floatValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(int r19, float r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection r3 = r0.this$0
            com.oplus.aiunit.vision.cla<PageArch, PageViewModel> r3 = r3.f13946a
            java.lang.Object r3 = r3.B0()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r3 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r3
            com.oplus.aiunit.vision.d3g r4 = r3.f
            java.lang.Integer r5 = java.lang.Integer.valueOf(r19)
            java.lang.Object r4 = r4.invoke(r5)
            com.oplus.aiunit.vision.qlc r4 = (com.oplus.aiunit.vision.qlc) r4
            r5 = 1
            if (r4 != 0) goto L_0x0021
            goto L_0x00b8
        L_0x0021:
            long r6 = r4.h()
            r8 = 2
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            r7 = 0
            java.lang.String r8 = "PhotoViewModel"
            if (r6 == 0) goto L_0x0035
            java.lang.String r6 = "[calculateRotationAngle] ignore for not support rotation"
            com.oplus.aiunit.vision.kg8.e(r8, r6, r7)
            goto L_0x005a
        L_0x0035:
            boolean r6 = java.lang.Float.isNaN(r20)
            if (r6 == 0) goto L_0x0041
            java.lang.String r6 = "[calculateRotationAngle] ignore for correctedAngleInDegree=NaN"
            com.oplus.aiunit.vision.kg8.e(r8, r6, r7)
            goto L_0x005a
        L_0x0041:
            r6 = 0
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 <= 0) goto L_0x0048
            r6 = r5
            goto L_0x0049
        L_0x0048:
            r6 = -1
        L_0x0049:
            int r9 = (int) r2
            int r6 = r6 * 45
            int r6 = r6 + r9
            int r6 = r6 / 90
            int r6 = r6 * 90
            int r6 = r6 % 360
            if (r6 != 0) goto L_0x005c
            java.lang.String r6 = "[calculateRotationAngle] ignore for correctedAngleInDegree=0"
            com.oplus.aiunit.vision.kg8.e(r8, r6, r7)
        L_0x005a:
            r6 = r7
            goto L_0x0071
        L_0x005c:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "[calculateRotationAngle] correctedAngleInDegree="
            r9.<init>(r10)
            r9.append(r6)
            java.lang.String r9 = r9.toString()
            com.oplus.aiunit.vision.kg8.e(r8, r9, r7)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
        L_0x0071:
            if (r6 == 0) goto L_0x00b8
            int r6 = r6.intValue()
            com.oplus.aiunit.vision.x2h r9 = new com.oplus.aiunit.vision.x2h
            r9.<init>(r1, r4, r6)
            r10 = 2
            com.oplus.aiunit.vision.kg8.i(r8, r9, r10)
            com.oplus.aiunit.vision.j5j r8 = new com.oplus.aiunit.vision.j5j
            r8.<init>()
            java.lang.String r9 = "mediaItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r9)
            r8.d = r4
            r8.e = r6
            com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry r4 = new com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry
            java.lang.String r11 = "picture_fragment"
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 30
            r17 = 0
            r10 = r4
            r10.<init>(r11, r12, r13, r14, r15, r16, r17)
            r8.f8198a = r4
            java.util.HashMap r4 = r8.a()
            r6 = 12
            r8 = 8
            com.oplus.aiunit.vision.jxc.f(r8, r4, r7, r6)
            com.oplus.aiunit.vision.h2h r3 = r3.a0()
            java.lang.String r4 = "rotatePhoto"
            r3.j(r3, r4)
            r3 = r5
            goto L_0x00b9
        L_0x00b8:
            r3 = 0
        L_0x00b9:
            com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection r4 = r0.this$0
            com.oplus.gallery.photopager.d r1 = r4.e0(r1)
            if (r1 == 0) goto L_0x00c6
            r3 = r3 ^ r5
            com.oplus.aiunit.vision.gwk r1 = r1.e
            r1.h = r3
        L_0x00c6:
            float r1 = java.lang.Math.abs(r20)
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1119092736(0x42b40000, float:90.0)
            boolean r1 = com.oplus.aiunit.vision.tgc.c(r1, r3, r2)
            if (r1 == 0) goto L_0x00d9
            com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection r0 = r0.this$0
            r0.H0()
        L_0x00d9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.photopagersection.w.invoke(int, float):void");
    }
}
