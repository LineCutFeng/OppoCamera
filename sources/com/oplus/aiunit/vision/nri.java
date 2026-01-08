package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.aiunit.vision.re8;
import java.util.HashMap;

/* compiled from: RenderJob.java */
/* loaded from: classes10.dex */
public abstract class nri implements re8.a<yyl> {

    /* renamed from: a  reason: collision with root package name */
    public final yyl f7736a;
    public final gri b;
    public final HashMap c;
    public final boolean d;

    public nri(yyl yyl, gri gri) {
        this.c = new HashMap();
        this.d = false;
        this.f7736a = yyl;
        this.b = gri;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean a(re8.c cVar) {
        gri gri = this.b;
        if (gri == null) {
            kg8.K("RenderJob", "onPrepare, Render is null!", null);
            return false;
        } else if (this.f7736a == null || !gri.c || !c()) {
            return false;
        } else {
            return true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00d3, code lost:
        if (r11 != false) goto L_0x00f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00f3, code lost:
        if (r11 == false) goto L_0x00d6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00f5, code lost:
        android.opengl.GLES20.glEnable(3089);
        com.oplus.aiunit.vision.pe8.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00fc, code lost:
        android.opengl.GLES20.glBlendFunc(1, 771);
        com.oplus.aiunit.vision.pe8.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0104, code lost:
        if (r16.d != false) goto L_0x0108;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0106, code lost:
        if (r3 == false) goto L_0x0110;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0108, code lost:
        r16.b.getClass();
        android.opengl.GLES20.glBlendFunc(1, 771);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0110, code lost:
        r3 = r16.f7736a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0112, code lost:
        monitor-enter(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0115, code lost:
        if (r17.b != false) goto L_0x011f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0117, code lost:
        r0 = r16.f7736a.m(0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x011f, code lost:
        r0 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0120, code lost:
        monitor-exit(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0121, code lost:
        if (r0 != false) goto L_0x0130;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0129, code lost:
        if (r16.f7736a.h() != false) goto L_0x0130;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x012b, code lost:
        r0 = 0;
        r4.f(0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0130, code lost:
        r0 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0131, code lost:
        com.oplus.aiunit.vision.qi8.g();
        r4 = java.lang.Integer.valueOf(r7);
        r7 = java.lang.Integer.valueOf(r0);
        r0 = java.lang.Integer.valueOf(r0);
        r8 = com.oplus.aiunit.vision.kg8.f6299a;
        com.oplus.aiunit.vision.kg8.e("RenderJob", java.lang.String.format("onRun, id: %d, oldInputId: %d, outputId: %d, job: %s, time: %s", r4, r7, r0, r16, com.oplus.aiunit.vision.yj3.a(r5)), null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0158, code lost:
        return r16.f7736a;
     */
    @Override // com.oplus.aiunit.vision.re8.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(com.oplus.aiunit.vision.re8.c r17) {
        /*
        // Method dump skipped, instructions count: 380
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nri.b(com.oplus.aiunit.vision.re8$c):java.lang.Object");
    }

    public abstract boolean c();

    public void d() {
        this.c.clear();
    }

    public void e() {
        if (!this.c.isEmpty()) {
            this.b.getClass();
            GLES20.glBlendFunc(1, 771);
            return;
        }
        kg8.K("RenderJob", "updateStates, State Map is empty!", null);
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean onRelease() {
        return false;
    }

    public nri(yyl yyl, gri gri, int i) {
        this(yyl, gri);
        this.d = true;
    }
}
