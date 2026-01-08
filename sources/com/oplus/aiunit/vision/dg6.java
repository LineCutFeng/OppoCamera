package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import java.util.concurrent.CountDownLatch;

/* compiled from: EditorDoodleState.java */
/* loaded from: classes10.dex */
public final class dg6 extends zd6 {
    public ig6 p;
    public js6 q;
    public boolean r = false;

    /* compiled from: EditorDoodleState.java */
    /* loaded from: classes10.dex */
    public class a implements eae {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CountDownLatch f3257a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(CountDownLatch countDownLatch) {
            this.f3257a = countDownLatch;
        }
    }

    public dg6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("Doodle", q8h, viewGroup, photoEditorView);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0061, code lost:
        if (r9.r == false) goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x006e, code lost:
        if (r9.r != false) goto L_0x0074;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0070, code lost:
        super.o();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0074, code lost:
        com.oplus.aiunit.vision.kg8.o("EditorDoodleState", "clickDone # please check generate bitmap", null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0077, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:?, code lost:
        return;
     */
    @Override // com.oplus.aiunit.vision.zd6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o() {
        /*
            r9 = this;
            java.lang.String r0 = "clickDone # please check generate bitmap"
            java.lang.String r1 = "EditorDoodleState"
            com.oplus.aiunit.vision.pe6 r2 = r9.h
            if (r2 != 0) goto L_0x0009
            return
        L_0x0009:
            r3 = 0
            r9.r = r3
            java.util.concurrent.CountDownLatch r4 = new java.util.concurrent.CountDownLatch
            r5 = 1
            r4.<init>(r5)
            boolean r6 = r2 instanceof com.oplus.aiunit.vision.ig6
            if (r6 == 0) goto L_0x0025
            r6 = r2
            com.oplus.aiunit.vision.ig6 r6 = (com.oplus.aiunit.vision.ig6) r6
            com.oplus.aiunit.vision.dg6$a r7 = new com.oplus.aiunit.vision.dg6$a
            r7.<init>(r4)
            r6.R = r7
            com.oplusos.vfxsdk.doodleengine.PaintView r6 = r6.B
            r6.readCanvasData()
        L_0x0025:
            com.oplus.aiunit.vision.ljk r6 = r9.g
            boolean r6 = r6.z()
            r7 = 0
            if (r6 != 0) goto L_0x0047
            com.oplus.aiunit.vision.js6 r6 = r9.q
            if (r6 == 0) goto L_0x0047
            boolean r8 = r6.e
            if (r8 == 0) goto L_0x003b
            boolean r6 = r6.c
            if (r6 == 0) goto L_0x003b
            r3 = r5
        L_0x003b:
            if (r3 == 0) goto L_0x0047
            com.oplus.aiunit.vision.r86 r3 = r9.b
            if (r3 == 0) goto L_0x0047
            android.net.Uri r9 = r3.t
            r3.A(r9, r7, r7, r7)
            goto L_0x0077
        L_0x0047:
            boolean r2 = r2 instanceof com.oplus.aiunit.vision.ig6     // Catch: InterruptedException -> 0x0066, all -> 0x0064
            if (r2 == 0) goto L_0x005f
            com.oplus.aiunit.vision.ljk r2 = r9.g     // Catch: InterruptedException -> 0x0066, all -> 0x0064
            boolean r2 = r2.z()     // Catch: InterruptedException -> 0x0066, all -> 0x0064
            if (r2 == 0) goto L_0x005f
            r4.await()     // Catch: InterruptedException -> 0x0066, all -> 0x0064
            java.lang.String r2 = "5"
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: InterruptedException -> 0x0066, all -> 0x0064
            com.oplus.aiunit.vision.c9h.e(r2)     // Catch: InterruptedException -> 0x0066, all -> 0x0064
        L_0x005f:
            boolean r2 = r9.r
            if (r2 != 0) goto L_0x0074
            goto L_0x0070
        L_0x0064:
            r2 = move-exception
            goto L_0x0078
        L_0x0066:
            r2 = move-exception
            java.lang.String r3 = "clickDone interruptedException"
            com.oplus.aiunit.vision.kg8.o(r1, r3, r2)     // Catch: all -> 0x0064
            boolean r2 = r9.r
            if (r2 != 0) goto L_0x0074
        L_0x0070:
            super.o()
            goto L_0x0077
        L_0x0074:
            com.oplus.aiunit.vision.kg8.o(r1, r0, r7)
        L_0x0077:
            return
        L_0x0078:
            boolean r3 = r9.r
            if (r3 != 0) goto L_0x0080
            super.o()
            goto L_0x0083
        L_0x0080:
            com.oplus.aiunit.vision.kg8.o(r1, r0, r7)
        L_0x0083:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dg6.o():void");
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
        r86 r86 = this.b;
        if (r86 != null) {
            this.q = r86.Q;
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        qr5 qr5 = new qr5();
        qr5.r = this.p;
        return qr5;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        ig6 ig6 = new ig6(this.d, this.f, this);
        this.p = ig6;
        return ig6;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void v(boolean z) {
        ig6 ig6 = this.p;
        if (ig6 != null) {
            ig6.a0 = !z;
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return false;
    }
}
