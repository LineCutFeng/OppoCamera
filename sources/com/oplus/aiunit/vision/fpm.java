package com.oplus.aiunit.vision;

import android.view.Choreographer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class fpm implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hpm f4233a;

    public /* synthetic */ fpm(hpm hpm) {
        this.f4233a = hpm;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    @Override // android.view.Choreographer.FrameCallback
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void doFrame(long r9) {
        /*
            r8 = this;
            com.oplus.aiunit.vision.hpm r8 = r8.f4233a
            java.lang.String r9 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r9)
            com.oplus.gallery.foundation.opengl.transform.Pose r9 = r8.f
            com.oplus.gallery.foundation.opengl.transform.CompoundMatrixProxy r10 = r8.c
            r9.apply(r10)
            boolean r0 = r8.v
            com.oplus.gallery.foundation.opengl.transform.Pose r1 = r8.g
            if (r0 != 0) goto L_0x0039
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r1)
            if (r0 != 0) goto L_0x0039
            java.lang.String r0 = r8.g()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "[animate] form:\n"
            r2.<init>(r3)
            r2.append(r9)
            java.lang.String r3 = " to \n"
            r2.append(r3)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            r3 = 5
            com.oplus.aiunit.vision.kg8.b(r0, r3, r2)
        L_0x0039:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r1)
            r2 = 1
            com.oplus.aiunit.vision.l38 r3 = r8.j
            com.oplus.aiunit.vision.l38 r4 = r8.i
            com.oplus.aiunit.vision.xan r5 = r8.h
            r6 = 0
            if (r0 == 0) goto L_0x0048
            goto L_0x009d
        L_0x0048:
            java.util.ArrayList<com.oplus.gallery.foundation.opengl.transform.Vector> r0 = r5.h
            r0.clear()
            java.util.ArrayList<com.oplus.gallery.foundation.opengl.transform.Vector> r0 = r5.h
            com.oplus.gallery.foundation.opengl.transform.Vector r7 = r9.getPolyOg()
            r0.add(r7)
            com.oplus.gallery.foundation.opengl.transform.Vector r7 = r9.getPolyUp()
            r0.add(r7)
            com.oplus.gallery.foundation.opengl.transform.Vector r7 = r9.getPolyRt()
            r0.add(r7)
            com.oplus.gallery.foundation.opengl.transform.Vector r7 = r9.getPolyFt()
            r0.add(r7)
            java.util.ArrayList<com.oplus.gallery.foundation.opengl.transform.Vector> r0 = r5.i
            r0.clear()
            com.oplus.gallery.foundation.opengl.transform.Vector r7 = r1.getPolyOg()
            r0.add(r7)
            com.oplus.gallery.foundation.opengl.transform.Vector r7 = r1.getPolyUp()
            r0.add(r7)
            com.oplus.gallery.foundation.opengl.transform.Vector r7 = r1.getPolyRt()
            r0.add(r7)
            com.oplus.gallery.foundation.opengl.transform.Vector r7 = r1.getPolyFt()
            r0.add(r7)
            r9.setRotateAnimator(r5)
            r9.setMirrorAnimator(r4)
            r9.setTiltAnimator(r3)
            int r0 = r9.forward(r1, r6)
            if (r0 <= 0) goto L_0x009d
            r0 = r2
            goto L_0x009e
        L_0x009d:
            r0 = r6
        L_0x009e:
            float r1 = r8.e()
            float r7 = r8.f()
            r9.affine(r10, r1, r7)
            r8.l()
            if (r0 != 0) goto L_0x00ba
            boolean r9 = r8.v
            if (r9 != 0) goto L_0x00ba
            kotlin.jvm.functions.Function0<kotlin.Unit> r9 = r8.p
            if (r9 == 0) goto L_0x00eb
            r9.invoke()
            goto L_0x00eb
        L_0x00ba:
            java.lang.Object r9 = r8.b(r10)
            boolean r10 = r8.v
            if (r10 != 0) goto L_0x00cb
            r8.v = r2
            kotlin.jvm.functions.Function0<kotlin.Unit> r10 = r8.q
            if (r10 == 0) goto L_0x00cb
            r10.invoke()
        L_0x00cb:
            kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r10 = r8.r
            if (r10 == 0) goto L_0x00d2
            r10.invoke(r9)
        L_0x00d2:
            kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r10 = r8.t
            if (r10 == 0) goto L_0x00d9
            r10.invoke(r9)
        L_0x00d9:
            if (r0 != 0) goto L_0x00ea
            kotlin.jvm.functions.Function0<kotlin.Unit> r9 = r8.s
            if (r9 == 0) goto L_0x00e2
            r9.invoke()
        L_0x00e2:
            r8.v = r6
            r5.d = r6
            r4.d = r6
            r3.d = r6
        L_0x00ea:
            r6 = r0
        L_0x00eb:
            if (r6 == 0) goto L_0x00f7
            android.view.Choreographer r9 = r8.k
            com.oplus.aiunit.vision.fpm r8 = r8.w
            r9.removeFrameCallback(r8)
            r9.postFrameCallback(r8)
        L_0x00f7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fpm.doFrame(long):void");
    }
}
