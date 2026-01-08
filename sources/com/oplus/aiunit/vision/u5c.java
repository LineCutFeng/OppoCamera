package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.re8;
import com.oplus.gallery.pictureeditorpage.app.mosaic.processor.MosaicEntry;
import com.oplus.gallery.pictureeditorpage.app.mosaic.processor.f;
import java.util.ArrayList;

/* compiled from: ManualMosaicJob.java */
/* loaded from: classes10.dex */
public final class u5c implements re8.a<yyl> {

    /* renamed from: a  reason: collision with root package name */
    public final gri f10649a;
    public final yyl b;
    public final MosaicEntry.BrushState c;
    public final MosaicEntry d;
    public final ArrayList e;
    public final f f;

    /* compiled from: ManualMosaicJob.java */
    /* loaded from: classes10.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10650a;

        static {
            int[] iArr = new int[MosaicEntry.BrushState.values().length];
            f10650a = iArr;
            try {
                iArr[MosaicEntry.BrushState.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10650a[MosaicEntry.BrushState.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10650a[MosaicEntry.BrushState.ADD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10650a[MosaicEntry.BrushState.HOLD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10650a[MosaicEntry.BrushState.FINISH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public u5c(yyl yyl, gri gri, MosaicEntry mosaicEntry, MosaicEntry.BrushState brushState, pzl pzl, f fVar) {
        ArrayList arrayList;
        this.f10649a = gri;
        this.b = yyl;
        this.d = mosaicEntry;
        this.c = brushState;
        this.f = fVar;
        if (mosaicEntry != null) {
            synchronized (mosaicEntry) {
                arrayList = new ArrayList();
                arrayList.addAll(mosaicEntry.f15302a);
                mosaicEntry.f15302a.clear();
            }
            this.e = arrayList;
        }
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean a(re8.c cVar) {
        gri gri = this.f10649a;
        if (gri == null || !gri.c || this.b == null || this.c == null || this.e == null || this.d == null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0099, code lost:
        if (r0 != false) goto L_0x00b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b1, code lost:
        if (r0 != false) goto L_0x00b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00b3, code lost:
        android.opengl.GLES20.glEnable(3089);
        com.oplus.aiunit.vision.pe8.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00b9, code lost:
        android.opengl.GLES20.glBlendFunc(1, 771);
        com.oplus.aiunit.vision.pe8.q();
        r14 = new java.lang.StringBuilder("onRun, time: ");
        r15 = com.oplus.aiunit.vision.kg8.f6299a;
        com.oplus.aiunit.vision.xn.c(r3, r14, "MosaicJob", null);
     */
    @Override // com.oplus.aiunit.vision.re8.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(com.oplus.aiunit.vision.re8.c r15) {
        /*
        // Method dump skipped, instructions count: 238
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u5c.b(com.oplus.aiunit.vision.re8$c):java.lang.Object");
    }

    public final yyl c() {
        yyl yyl = this.b;
        int c = yyl.c();
        if (c == 0) {
            kg8.K("MosaicJob", "checkInitTexture, Texture Id is invalid!", null);
            return null;
        }
        gri gri = this.f10649a;
        gri.getClass();
        if (c != 0) {
            qi8.d("checkInitTexture_updateInputTexture");
            int f = yyl.f();
            int d = yyl.d();
            try {
                gri.f4720a = f;
                gri.b = d;
            } catch (Exception e) {
                kg8.M("RenderEngine", e);
            }
            qi8.g();
        }
        return yyl;
    }

    public final yyl d() {
        int i = a.f10650a[this.c.ordinal()];
        if (i == 1) {
            return c();
        }
        ArrayList arrayList = this.e;
        gri gri = this.f10649a;
        if (i == 2) {
            c();
            yyl yyl = this.b;
            int c = yyl.c();
            qi8.d("Render_startBrush");
            qi8.g();
            kg8.e("MosaicJob", "startBrush, id: " + c, null);
            if (arrayList.isEmpty()) {
                return yyl;
            }
            qi8.d("Render_addBrushPaint");
            gri.getClass();
            qi8.g();
            kg8.e("MosaicJob", "startBrush, outputId: 0", null);
            return null;
        } else if (i != 3) {
            if (i == 4) {
                qi8.d("Render_holdBrush");
                gri.getClass();
                qi8.g();
                kg8.e("MosaicJob", "holdBrush, paintTexture: 0", null);
                return null;
            } else if (i != 5) {
                return null;
            } else {
                qi8.d("Render_finishBrush");
                gri.getClass();
                qi8.g();
                kg8.e("MosaicJob", "finishBrush, paintTexture: 0", null);
                return null;
            }
        } else if (arrayList.isEmpty()) {
            return null;
        } else {
            qi8.d("Render_addBrushPaint");
            gri.getClass();
            qi8.g();
            kg8.e("MosaicJob", "addBrush, outputId: 0", null);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean onRelease() {
        return false;
    }
}
