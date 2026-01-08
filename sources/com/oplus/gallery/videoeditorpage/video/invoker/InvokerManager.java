package com.oplus.gallery.videoeditorpage.video.invoker;

import android.content.Intent;
import android.graphics.RectF;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.gq1;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvokerManager.kt */
/* loaded from: classes11.dex */
public final class InvokerManager extends gq1 {

    /* renamed from: a  reason: collision with root package name */
    public final BaseActivity f15866a;
    public final ch6 b;
    public final String c;
    public final gq1 d;

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0047, code lost:
        if (r5.equals("gallery_wallpaper") == false) goto L_0x006e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004a, code lost:
        r5 = new com.oplus.aiunit.vision.vnn(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002f, code lost:
        if (r5.equals("wallpaper") == false) goto L_0x006e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public InvokerManager(com.oplus.gallery.basebiz.uikit.activity.BaseActivity r3, com.oplus.aiunit.vision.ch6 r4, java.lang.String r5) {
        /*
            r2 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "editorEngine"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r2.<init>()
            r2.f15866a = r3
            r2.b = r4
            r2.c = r5
            androidx.lifecycle.Lifecycle r0 = r3.getLifecycle()
            com.oplus.gallery.videoeditorpage.video.invoker.InvokerManager$1 r1 = new com.oplus.gallery.videoeditorpage.video.invoker.InvokerManager$1
            r1.<init>(r2)
            r0.addObserver(r1)
            if (r5 == 0) goto L_0x006e
            int r0 = r5.hashCode()
            switch(r0) {
                case -1236583518: goto L_0x005f;
                case -336513505: goto L_0x0050;
                case 80478549: goto L_0x0041;
                case 1018341725: goto L_0x0032;
                case 1474694658: goto L_0x0029;
                default: goto L_0x0028;
            }
        L_0x0028:
            goto L_0x006e
        L_0x0029:
            java.lang.String r0 = "wallpaper"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x004a
            goto L_0x006e
        L_0x0032:
            java.lang.String r0 = "gallery_export_olive"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x003b
            goto L_0x006e
        L_0x003b:
            com.oplus.aiunit.vision.li7 r5 = new com.oplus.aiunit.vision.li7
            r5.<init>(r3, r4)
            goto L_0x0073
        L_0x0041:
            java.lang.String r0 = "gallery_wallpaper"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x004a
            goto L_0x006e
        L_0x004a:
            com.oplus.aiunit.vision.vnn r5 = new com.oplus.aiunit.vision.vnn
            r5.<init>(r3, r4)
            goto L_0x0073
        L_0x0050:
            java.lang.String r0 = "fileEncryption"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0059
            goto L_0x006e
        L_0x0059:
            com.oplus.aiunit.vision.ru7 r5 = new com.oplus.aiunit.vision.ru7
            r5.<init>(r3, r4)
            goto L_0x0073
        L_0x005f:
            java.lang.String r0 = "ringtone"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0068
            goto L_0x006e
        L_0x0068:
            com.oplus.aiunit.vision.e5j r5 = new com.oplus.aiunit.vision.e5j
            r5.<init>(r3, r4)
            goto L_0x0073
        L_0x006e:
            com.oplus.aiunit.vision.na5 r5 = new com.oplus.aiunit.vision.na5
            r5.<init>(r3)
        L_0x0073:
            r2.d = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.invoker.InvokerManager.<init>(com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.aiunit.vision.ch6, java.lang.String):void");
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final ee6<?> j() {
        return this.d.j();
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final RectF l() {
        return this.d.l();
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final boolean n(int i, int i2, Intent intent) {
        return this.d.n(i, i2, intent);
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final void o(EditorActivity editorActivity, Intent intent) {
        Intrinsics.checkNotNullParameter(editorActivity, "activity");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        this.d.o(editorActivity, intent);
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final boolean s() {
        return this.d.s();
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final boolean t() {
        return this.d.t();
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final void v() {
        this.d.v();
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final Intent x(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        return this.d.x(intent);
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final void z() {
        this.d.z();
    }
}
