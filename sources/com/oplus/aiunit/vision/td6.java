package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class td6 implements NetworkMonitor.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ae6 f10295a;

    public /* synthetic */ td6(ae6 ae6) {
        this.f10295a = ae6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0064, code lost:
        if (r9 == 1) goto L_0x0068;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l(com.oplus.gallery.standard_lib.util.network.NetworkMonitor.ConnectType r8, boolean r9) {
        /*
            r7 = this;
            com.oplus.aiunit.vision.ae6 r7 = r7.f10295a
            com.oplus.gallery.videoeditorpage.memories.app.ControlBarView r0 = r7.b
            com.oplus.aiunit.vision.ae6 r1 = r0.getCurrentEditor()
            if (r1 != 0) goto L_0x000c
            goto L_0x00ad
        L_0x000c:
            com.oplus.aiunit.vision.ae6 r0 = r0.getCurrentEditor()
            java.lang.String r0 = r0.k
            r1 = 2
            r2 = 1
            if (r9 == 0) goto L_0x0022
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor$ConnectType r9 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.ConnectType.MOBILE
            if (r8 != r9) goto L_0x001c
            r8 = r1
            goto L_0x0023
        L_0x001c:
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor$ConnectType r9 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.ConnectType.WIFI
            if (r8 != r9) goto L_0x0022
            r8 = r2
            goto L_0x0023
        L_0x0022:
            r8 = 0
        L_0x0023:
            java.lang.String r9 = "[onStateChange] networkState = "
            java.lang.String r3 = "; mEditorTypeName = "
            java.lang.StringBuilder r9 = com.oplus.aiunit.vision.be8.a(r9, r8, r3)
            java.lang.String r3 = r7.k
            java.lang.String r4 = "; currentTag = "
            java.lang.String r5 = "; mCurrentNetWorkState = "
            com.oplus.aiunit.vision.ydo.a(r9, r3, r4, r0, r5)
            int r4 = r7.l
            r9.append(r4)
            java.lang.String r9 = r9.toString()
            java.lang.String r4 = "EditorBaseState"
            r6 = 0
            com.oplus.aiunit.vision.kg8.e(r4, r9, r6)
            boolean r9 = android.text.TextUtils.equals(r3, r0)
            if (r9 == 0) goto L_0x00ad
            int r9 = r7.l
            r7.l = r8
            if (r8 != 0) goto L_0x005b
            if (r9 != r2) goto L_0x0053
            r1 = 4
            goto L_0x0068
        L_0x0053:
            if (r9 != r1) goto L_0x0058
            r1 = 16
            goto L_0x0068
        L_0x0058:
            r1 = 32
            goto L_0x0068
        L_0x005b:
            if (r8 != r2) goto L_0x0062
            if (r9 != r1) goto L_0x0067
            r1 = 8
            goto L_0x0068
        L_0x0062:
            if (r8 != r1) goto L_0x0067
            if (r9 != r2) goto L_0x0067
            goto L_0x0068
        L_0x0067:
            r1 = r2
        L_0x0068:
            java.lang.String r8 = "[onStateChange] state = "
            java.lang.String r0 = "; preNetWorkState = "
            java.lang.StringBuilder r8 = com.oplus.aiunit.vision.bl2.a(r8, r1, r0, r9, r5)
            int r0 = r7.l
            com.oplus.aiunit.vision.d3c.a(r8, r0, r4, r6)
            r3 = 2000(0x7d0, double:9.88E-321)
            if (r1 == r2) goto L_0x009b
            com.oplus.gallery.videoeditorpage.memories.resource.manager.a r8 = com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t()
            r8.a()
            com.oplus.gallery.videoeditorpage.memories.resource.manager.b r8 = com.oplus.gallery.videoeditorpage.memories.resource.manager.b.v()
            r8.a()
            android.os.Message r8 = android.os.Message.obtain()
            r8.arg1 = r1
            r0 = 11
            r8.what = r0
            com.oplus.aiunit.vision.ae6$b r1 = r7.j
            r1.removeMessages(r0)
            com.oplus.aiunit.vision.ae6$b r0 = r7.j
            r0.sendMessageDelayed(r8, r3)
        L_0x009b:
            int r8 = r7.l
            if (r8 <= 0) goto L_0x00ad
            if (r8 == r9) goto L_0x00ad
            com.oplus.aiunit.vision.ae6$b r8 = r7.j
            r9 = 12
            r8.removeMessages(r9)
            com.oplus.aiunit.vision.ae6$b r7 = r7.j
            r7.sendEmptyMessageDelayed(r9, r3)
        L_0x00ad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.td6.l(com.oplus.gallery.standard_lib.util.network.NetworkMonitor$ConnectType, boolean):void");
    }
}
