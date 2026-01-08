package com.oplus.aiunit.vision;

import android.view.ViewTreeObserver;
import com.oplus.gallery.basebiz.permission.authrioty.PrivacyStatementContentFragment;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class j2i implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PrivacyStatementContentFragment f5726a;

    public /* synthetic */ j2i(PrivacyStatementContentFragment privacyStatementContentFragment) {
        this.f5726a = privacyStatementContentFragment;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x004c, code lost:
        if (r7 != null) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0058, code lost:
        if (r7 == null) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x005a, code lost:
        com.oplus.aiunit.vision.kg8.i("PrivacyStatementContentFragment", new com.oplus.aiunit.vision.n2i(r0, r2, r5, r7), 2);
        r0 = r7.getLayoutParams();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0066, code lost:
        if (r0 == null) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0068, code lost:
        r0.height = r5.getHeight();
        r7.setLayoutParams(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x007a, code lost:
        throw new java.lang.NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x002d  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onPreDraw() {
        /*
            r7 = this;
            int r0 = com.oplus.gallery.basebiz.permission.authrioty.PrivacyStatementContentFragment.X
            com.oplus.gallery.basebiz.permission.authrioty.PrivacyStatementContentFragment r7 = r7.f5726a
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.oplus.aiunit.vision.umn<android.view.View> r0 = r7.D
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0021
            T extends android.view.View r0 = r0.b
            if (r0 == 0) goto L_0x0021
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x001c
            r0 = r1
            goto L_0x001d
        L_0x001c:
            r0 = r2
        L_0x001d:
            if (r0 != r1) goto L_0x0021
            r0 = r1
            goto L_0x0022
        L_0x0021:
            r0 = r2
        L_0x0022:
            r3 = 2
            java.lang.String r4 = "PrivacyStatementContentFragment"
            if (r0 != 0) goto L_0x002d
            com.oplus.aiunit.vision.k2i r7 = com.oplus.aiunit.vision.k2i.INSTANCE
            com.oplus.aiunit.vision.kg8.i(r4, r7, r3)
            goto L_0x008c
        L_0x002d:
            com.coui.appcompat.button.COUIButton r0 = r7.P
            if (r0 == 0) goto L_0x0036
            int r0 = r0.getLineCount()
            goto L_0x0037
        L_0x0036:
            r0 = r2
        L_0x0037:
            android.widget.TextView r5 = r7.Q
            if (r5 == 0) goto L_0x003f
            int r2 = r5.getLineCount()
        L_0x003f:
            if (r0 <= 0) goto L_0x0084
            if (r2 > 0) goto L_0x0044
            goto L_0x0084
        L_0x0044:
            if (r0 <= r2) goto L_0x004f
            com.coui.appcompat.button.COUIButton r5 = r7.P
            if (r5 == 0) goto L_0x008c
            android.widget.TextView r7 = r7.Q
            if (r7 != 0) goto L_0x005a
            goto L_0x008c
        L_0x004f:
            if (r0 >= r2) goto L_0x007b
            android.widget.TextView r5 = r7.Q
            if (r5 != 0) goto L_0x0056
            goto L_0x008c
        L_0x0056:
            com.coui.appcompat.button.COUIButton r7 = r7.P
            if (r7 == 0) goto L_0x008c
        L_0x005a:
            com.oplus.aiunit.vision.n2i r6 = new com.oplus.aiunit.vision.n2i
            r6.<init>(r0, r2, r5, r7)
            com.oplus.aiunit.vision.kg8.i(r4, r6, r3)
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            if (r0 == 0) goto L_0x0072
            int r2 = r5.getHeight()
            r0.height = r2
            r7.setLayoutParams(r0)
            goto L_0x008c
        L_0x0072:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r7.<init>(r0)
            throw r7
        L_0x007b:
            com.oplus.aiunit.vision.m2i r7 = new com.oplus.aiunit.vision.m2i
            r7.<init>(r0, r2)
            com.oplus.aiunit.vision.kg8.i(r4, r7, r3)
            goto L_0x008c
        L_0x0084:
            com.oplus.aiunit.vision.l2i r7 = new com.oplus.aiunit.vision.l2i
            r7.<init>(r0, r2)
            com.oplus.aiunit.vision.kg8.i(r4, r7, r3)
        L_0x008c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j2i.onPreDraw():boolean");
    }
}
