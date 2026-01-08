package com.oplus.aiunit.vision;

import android.view.View;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class fv5 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4292a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fv5(Object obj, int i) {
        this.f4292a = i;
        this.b = obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a9, code lost:
        if (r4 != false) goto L_0x00ae;
     */
    @Override // android.view.View.OnTouchListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            int r0 = r6.f4292a
            java.lang.Object r6 = r6.b
            switch(r0) {
                case 0: goto L_0x0008;
                default: goto L_0x0007;
            }
        L_0x0007:
            goto L_0x000f
        L_0x0008:
            androidx.core.view.DragStartHelper r6 = (androidx.core.view.DragStartHelper) r6
            boolean r6 = r6.onTouch(r7, r8)
            return r6
        L_0x000f:
            com.oplus.gallery.photopager.PhotoItemHolder r6 = (com.oplus.gallery.photopager.PhotoItemHolder) r6
            int r7 = com.oplus.gallery.photopager.PhotoItemHolder.f
            java.lang.String r7 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r7)
            com.oplus.gallery.photopager.d r6 = r6.e
            r7 = 0
            if (r6 == 0) goto L_0x00c7
            com.oplus.aiunit.vision.gwk r6 = r6.e
            if (r6 == 0) goto L_0x00c7
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r1 = r8.getAction()
            r2 = 3
            r3 = 1
            if (r1 == 0) goto L_0x0066
            if (r1 == r3) goto L_0x0063
            r4 = 2
            if (r1 == r4) goto L_0x0060
            if (r1 == r2) goto L_0x005d
            r4 = 5
            if (r1 == r4) goto L_0x005a
            r4 = 6
            if (r1 == r4) goto L_0x0057
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "OTHER("
            r1.<init>(r4)
            int r4 = r8.getAction()
            r1.append(r4)
            r4 = 41
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            goto L_0x0068
        L_0x0057:
            java.lang.String r1 = "POINTER_UP"
            goto L_0x0068
        L_0x005a:
            java.lang.String r1 = "POINTER_DOWN"
            goto L_0x0068
        L_0x005d:
            java.lang.String r1 = "CANCEL"
            goto L_0x0068
        L_0x0060:
            java.lang.String r1 = "MOVE"
            goto L_0x0068
        L_0x0063:
            java.lang.String r1 = "UP"
            goto L_0x0068
        L_0x0066:
            java.lang.String r1 = "DOWN"
        L_0x0068:
            com.oplus.aiunit.vision.uwk r4 = new com.oplus.aiunit.vision.uwk
            r4.<init>(r1)
            java.lang.String r1 = "SlotGesture"
            com.oplus.aiunit.vision.n85.b(r1, r4)
            com.oplus.aiunit.vision.vwk r1 = new com.oplus.aiunit.vision.vwk
            r1.<init>(r6, r8)
            java.lang.Object r1 = r6.j(r1)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            int r4 = r8.getAction()
            if (r4 != 0) goto L_0x008b
            if (r1 == 0) goto L_0x008b
            r6.u = r3
        L_0x008b:
            if (r1 != 0) goto L_0x00ae
            boolean r4 = r6.u
            if (r4 != 0) goto L_0x00ac
            boolean r4 = r6.h
            if (r4 == 0) goto L_0x00ac
            com.oplus.aiunit.vision.iy8 r4 = r6.n
            boolean r4 = r4.onTouchEvent(r8)
            com.oplus.aiunit.vision.sz8 r5 = r6.r
            r5.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r8.getAction()
            r8.getActionMasked()
            if (r4 == 0) goto L_0x00ac
            goto L_0x00ae
        L_0x00ac:
            r0 = r7
            goto L_0x00af
        L_0x00ae:
            r0 = r3
        L_0x00af:
            int r4 = r8.getAction()
            if (r4 == r2) goto L_0x00bb
            int r2 = r8.getAction()
            if (r2 != r3) goto L_0x00c6
        L_0x00bb:
            if (r1 == 0) goto L_0x00c4
            boolean r1 = r6.u
            if (r1 == 0) goto L_0x00c4
            r6.a(r8)
        L_0x00c4:
            r6.u = r7
        L_0x00c6:
            r7 = r0
        L_0x00c7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fv5.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
