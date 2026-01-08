package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.vn6;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.photoeditor.editingvvm.olive.e;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveThumbnailSeekBar;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveTrimView;
import com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController;
import com.oplus.gallery.pictureeditorpage.frame.data.EditCacheType;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OliveSheet.kt */
@SourceDebugExtension({"SMAP\nOliveSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/olive/OliveSheet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,265:1\n1#2:266\n*E\n"})
/* loaded from: classes10.dex */
public final class z2e extends ljk {
    public z2e() {
        this.h = true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0090, code lost:
        if (r2 == null) goto L_0x0092;
     */
    @Override // com.oplus.aiunit.vision.ljk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A(com.oplus.aiunit.vision.q8h r8, com.oplus.gallery.photoeditor.base.PhotoEditorView r9, com.oplus.aiunit.vision.zd6 r10, com.oplus.aiunit.vision.vn6 r11) {
        /*
            r7 = this;
            super.A(r8, r9, r10, r11)
            r8 = 0
            com.oplus.aiunit.vision.vn6$g r9 = r11.b
            if (r9 == 0) goto L_0x000f
            com.oplus.gallery.pictureeditorpage.frame.data.EditCacheType r10 = com.oplus.gallery.pictureeditorpage.frame.data.EditCacheType.OLIVE_PHOTO
            com.oplus.aiunit.vision.h16 r9 = r9.c(r10)
            goto L_0x0010
        L_0x000f:
            r9 = r8
        L_0x0010:
            boolean r10 = r9 instanceof com.oplus.aiunit.vision.god
            if (r10 == 0) goto L_0x0017
            com.oplus.aiunit.vision.god r9 = (com.oplus.aiunit.vision.god) r9
            goto L_0x0018
        L_0x0017:
            r9 = r8
        L_0x0018:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "[initialize] postEntry["
            r10.<init>(r0)
            r10.append(r9)
            r0 = 93
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            java.lang.String r0 = "OliveSheet"
            com.oplus.aiunit.vision.kg8.e(r0, r10, r8)
            com.oplus.aiunit.vision.zd6 r10 = r7.e
            com.oplus.aiunit.vision.pe6 r10 = r10.h
            boolean r0 = r10 instanceof com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController
            if (r0 == 0) goto L_0x003b
            com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController r10 = (com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController) r10
            goto L_0x003c
        L_0x003b:
            r10 = r8
        L_0x003c:
            if (r10 == 0) goto L_0x00ca
            java.lang.String r0 = r11.f
            java.lang.String r1 = "<set-?>"
            if (r0 == 0) goto L_0x0049
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r10.W = r0
        L_0x0049:
            android.net.Uri r11 = r11.d
            if (r11 == 0) goto L_0x0052
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            r10.V = r11
        L_0x0052:
            if (r9 == 0) goto L_0x0057
            com.oplus.aiunit.vision.npd r11 = r9.f4680a
            goto L_0x0058
        L_0x0057:
            r11 = r8
        L_0x0058:
            r10.X = r11
            if (r9 == 0) goto L_0x005f
            com.oplus.aiunit.vision.wod r11 = r9.b
            goto L_0x0060
        L_0x005f:
            r11 = r8
        L_0x0060:
            r10.Y = r11
            r0 = 0
            if (r9 == 0) goto L_0x006f
            java.lang.Long r11 = r9.c
            if (r11 == 0) goto L_0x006f
            long r2 = r11.longValue()
            goto L_0x0070
        L_0x006f:
            r2 = r0
        L_0x0070:
            r10.Z = r2
            r11 = 1
            if (r9 == 0) goto L_0x0092
            com.oplus.aiunit.vision.npd r2 = r9.f4680a
            if (r2 == 0) goto L_0x0092
            long r2 = r2.j
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            long r3 = r2.longValue()
            r5 = -1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x008b
            r3 = r11
            goto L_0x008c
        L_0x008b:
            r3 = 0
        L_0x008c:
            if (r3 != 0) goto L_0x008f
            goto L_0x0090
        L_0x008f:
            r2 = r8
        L_0x0090:
            if (r2 != 0) goto L_0x00a0
        L_0x0092:
            if (r9 == 0) goto L_0x009f
            com.oplus.aiunit.vision.npd r9 = r9.f4680a
            if (r9 == 0) goto L_0x009f
            long r2 = r9.i
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            goto L_0x00a0
        L_0x009f:
            r2 = r8
        L_0x00a0:
            if (r2 == 0) goto L_0x00aa
            long r0 = r2.longValue()
            r9 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r9
            long r0 = r0 / r2
        L_0x00aa:
            r10.b0 = r0
            android.graphics.Bitmap r7 = r7.w(r11)
            r10.a0 = r7
            long r0 = r10.Z
            long r2 = r10.b0
            int r9 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r9 != 0) goto L_0x00ca
            if (r7 == 0) goto L_0x00c8
            android.graphics.Bitmap$Config r8 = com.oplus.aiunit.vision.a42.f(r7)
            boolean r9 = r7.isMutable()
            android.graphics.Bitmap r8 = r7.copy(r8, r9)
        L_0x00c8:
            r10.c0 = r8
        L_0x00ca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z2e.A(com.oplus.aiunit.vision.q8h, com.oplus.gallery.photoeditor.base.PhotoEditorView, com.oplus.aiunit.vision.zd6, com.oplus.aiunit.vision.vn6):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00f0, code lost:
        if (r0 == null) goto L_0x00f2;
     */
    @Override // com.oplus.aiunit.vision.ljk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int T(com.oplus.aiunit.vision.zd6.b r15) {
        /*
        // Method dump skipped, instructions count: 389
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z2e.T(com.oplus.aiunit.vision.zd6$b):int");
    }

    public final boolean a0() {
        h16 h16;
        god god;
        Long l;
        EditorOliveUIController editorOliveUIController;
        Long l2;
        vn6.g gVar;
        vn6 vn6 = this.c;
        if (vn6 == null || (gVar = vn6.b) == null) {
            h16 = null;
        } else {
            h16 = gVar.c(EditCacheType.OLIVE_PHOTO);
        }
        if (h16 instanceof god) {
            god = (god) h16;
        } else {
            god = null;
        }
        if (god != null) {
            l = god.c;
        } else {
            l = null;
        }
        pe6 pe6 = this.e.h;
        if (pe6 instanceof EditorOliveUIController) {
            editorOliveUIController = (EditorOliveUIController) pe6;
        } else {
            editorOliveUIController = null;
        }
        if (editorOliveUIController != null) {
            l2 = Long.valueOf(editorOliveUIController.Z);
        } else {
            l2 = null;
        }
        kg8.e("OliveSheet", "[hasModified] oldTimeMs: " + l + ", newTimeMs: " + l2, null);
        if (l == null || l2 == null || Intrinsics.areEqual(l, l2)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ljk, com.oplus.aiunit.vision.t5n.a
    public final boolean n(MotionEvent motionEvent) {
        Integer num;
        EditorOliveUIController editorOliveUIController;
        StringBuilder sb = new StringBuilder("[onUpOrCancel] start. action: ");
        if (motionEvent != null) {
            num = Integer.valueOf(motionEvent.getAction());
        } else {
            num = null;
        }
        yn.c(sb, num, "OliveSheet", null);
        pe6 pe6 = this.e.h;
        if (pe6 instanceof EditorOliveUIController) {
            editorOliveUIController = (EditorOliveUIController) pe6;
        } else {
            editorOliveUIController = null;
        }
        if (editorOliveUIController == null) {
            return false;
        }
        e D0 = editorOliveUIController.D0();
        Job job = D0.i;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        D0.f.b.pause();
        editorOliveUIController.L0(false, true);
        long j = editorOliveUIController.f0;
        long j2 = editorOliveUIController.Z;
        if (j == j2) {
            editorOliveUIController.H0(j2);
        } else {
            editorOliveUIController.h0 = true;
            OLiveThumbnailSeekBar F0 = editorOliveUIController.F0();
            long j3 = editorOliveUIController.Z;
            OLiveTrimView oLiveTrimView = F0.b;
            oLiveTrimView.l(j3);
            oLiveTrimView.k(false);
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ljk, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return true;
    }

    @Override // com.oplus.aiunit.vision.ljk, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        EditorOliveUIController editorOliveUIController;
        boolean z;
        long j;
        i0d i0d;
        Long l;
        i0d i0d2;
        Long l2;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        kg8.e("OliveSheet", "[onLongPress] start. action: " + motionEvent.getAction(), null);
        pe6 pe6 = this.e.h;
        if (pe6 instanceof EditorOliveUIController) {
            editorOliveUIController = (EditorOliveUIController) pe6;
        } else {
            editorOliveUIController = null;
        }
        if (editorOliveUIController != null) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            boolean z2 = false;
            if (editorOliveUIController.E0().getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z || !zln.c(editorOliveUIController.C0(), true).contains(x, y)) {
                StringBuilder sb = new StringBuilder("[playVideoIfNeed] Tip isVisible: ");
                if (editorOliveUIController.E0().getVisibility() == 0) {
                    z2 = true;
                }
                sb.append(z2);
                sb.append(", return");
                kg8.A("EditorOliveUIController", sb.toString());
                return;
            }
            VibratorUtils.d(editorOliveUIController.d.r0(), VibratorUtils.EffectType.VIBRATE_TYPE_WEAK, false);
            e D0 = editorOliveUIController.D0();
            if (!D0.f.a() || D0.f.b.r()) {
                kg8.K("OLiveViewController", "player is not prepared or is playing!", null);
                return;
            }
            Job job = D0.i;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            D0.a(false);
            npd npd = D0.g;
            if (npd == null || (i0d2 = npd.h) == null || (l2 = i0d2.e) == null) {
                j = 0;
            } else {
                j = l2.longValue() / ((long) 1000);
            }
            npd npd2 = D0.g;
            if (npd2 != null && (i0d = npd2.h) != null && (l = i0d.f) != null) {
                D0.i = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new crd(D0, j, l.longValue() / ((long) 1000), null), 2, null);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final String x() {
        return "OliveSheet";
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        return a0();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void X() {
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
    }
}
