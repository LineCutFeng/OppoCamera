package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.result.ocr.OCRResult;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: SuperTextModel.kt */
@SourceDebugExtension({"SMAP\nSuperTextModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextModel.kt\ncom/oplus/supertext/core/view/supertext/SuperTextModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,591:1\n1855#2:592\n1864#2,3:593\n1856#2:596\n1855#2,2:597\n1855#2,2:599\n1855#2,2:601\n1855#2,2:603\n1855#2,2:605\n1855#2,2:607\n1855#2,2:620\n1#3:609\n6143#4,2:610\n6143#4,2:612\n13374#4,2:614\n13374#4,3:616\n13376#4:619\n*S KotlinDebug\n*F\n+ 1 SuperTextModel.kt\ncom/oplus/supertext/core/view/supertext/SuperTextModel\n*L\n118#1:592\n120#1:593,3\n118#1:596\n141#1:597,2\n152#1:599,2\n171#1:601,2\n201#1:603,2\n225#1:605,2\n298#1:607,2\n93#1:620,2\n474#1:610,2\n485#1:612,2\n498#1:614,2\n508#1:616,3\n498#1:619\n*E\n"})
/* loaded from: classes5.dex */
public final class xil implements thl {

    /* renamed from: a  reason: collision with root package name */
    public final uhl f12140a;
    public zhl f;
    public mnb i;
    public mnb j;
    public boolean o;
    public boolean p;
    public final RectF q;
    public boolean s;
    public final Matrix b = new Matrix();
    public final Matrix c = new Matrix();
    public final float[] d = new float[2];
    public final float[] e = new float[2];
    public int g = -1;
    public int h = -1;
    public final Handler k = new Handler(Looper.getMainLooper());
    public final StringBuilder l = new StringBuilder();
    public final wqj m = new wqj();
    public final PointF n = new PointF();
    public boolean r = true;
    public final ArrayList<vgl> t = new ArrayList<>();

    public xil(uhl uhl) {
        Intrinsics.checkNotNullParameter(uhl, "mView");
        this.f12140a = uhl;
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, (float) uhl.getViewWidth(), (float) uhl.getViewHeight());
        this.q = rectF;
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0126  */
    @Override // com.oplus.aiunit.vision.thl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Pair a(int r11, android.content.Context r12) {
        /*
        // Method dump skipped, instructions count: 310
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xil.a(int, android.content.Context):kotlin.Pair");
    }

    @Override // com.oplus.aiunit.vision.thl
    public final int b() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.thl
    public final void c() {
        int i;
        int i2;
        zhl zhl;
        nxl e;
        nxl e2;
        zhl zhl2;
        nxl e3;
        if (this.r) {
            zhl zhl3 = this.f;
            PointF pointF = this.n;
            uhl uhl = this.f12140a;
            boolean z = false;
            if (zhl3 == null || (e2 = zhl3.e(Math.min(this.h, this.g))) == null) {
                i2 = 0;
                i = 0;
            } else {
                PointF pointF2 = e2.e;
                pointF.set(pointF2.x, pointF2.y);
                v(pointF);
                i2 = (int) (uhl.getViewStartX() + pointF.x);
                i = (int) (uhl.getViewStartY() + pointF.y);
                int toolBarHeight = (int) uhl.getToolBarHeight();
                if (!(uhl.getViewGlobalRect().top + i >= toolBarHeight || (zhl2 = this.f) == null || (e3 = zhl2.e(Math.max(this.h, this.g))) == null)) {
                    PointF pointF3 = e3.h;
                    pointF.set(pointF3.x, pointF3.y);
                    v(pointF);
                    i2 = (int) (uhl.getViewStartX() + pointF.x);
                    i = ((int) (uhl.getViewStartY() + pointF.y)) + toolBarHeight;
                }
            }
            int viewWidth = uhl.getViewWidth() + ((int) uhl.getViewStartX());
            int viewHeight = uhl.getViewHeight() + ((int) uhl.getViewStartY());
            if (i2 < 0) {
                i2 = 0;
            } else if (i2 > viewWidth) {
                i2 = viewWidth;
            }
            if (i < 0) {
                i = 0;
            } else if (!(i <= viewHeight || (zhl = this.f) == null || (e = zhl.e(Math.max(this.h, this.g))) == null)) {
                PointF pointF4 = e.f;
                pointF.set(pointF4.x, pointF4.y);
                v(pointF);
                i = Math.min((int) (uhl.getViewStartY() + pointF.y), viewHeight);
            }
            String d = d();
            zhl zhl4 = this.f;
            if (zhl4 != null && Math.max(this.h, this.g) - Math.min(this.h, this.g) == zhl4.h.size() - 1) {
                z = true;
            }
            uhl.i(d, i2, i, z);
        }
    }

    @Override // com.oplus.aiunit.vision.thl
    public final String d() {
        nxl e;
        StringBuilder sb = this.l;
        StringsKt.b(sb);
        int min = Math.min(this.g, this.h);
        int max = Math.max(this.g, this.h);
        if (min <= max) {
            while (true) {
                zhl zhl = this.f;
                if (!(zhl == null || (e = zhl.e(min)) == null)) {
                    sb.append(e.c);
                    if (zhl.c.contains(Integer.valueOf(min))) {
                        sb.append("\n");
                    }
                }
                if (min == max) {
                    break;
                }
                min++;
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @Override // com.oplus.aiunit.vision.thl
    public final Pair<Integer, Integer> e(int i) {
        zhl zhl;
        Pair<Integer, Integer> pair = new Pair<>(-1, -1);
        if (!this.p && (zhl = this.f) != null) {
            if (zhl.i.contains(Integer.valueOf(i))) {
                snb c = zhl.c(i);
                if (c != null) {
                    pair = new Pair<>(Integer.valueOf(c.f10004a), Integer.valueOf(c.b));
                }
                if (xhl.a()) {
                    Context context = gjl.f4611a;
                    gjl.c = System.currentTimeMillis();
                    gjl.e(0, "c", "e", false);
                }
            } else if (xhl.a()) {
                Context context2 = gjl.f4611a;
                System.currentTimeMillis();
                gjl.e(0, "c", "d", false);
            }
        }
        return pair;
    }

    @Override // com.oplus.aiunit.vision.thl
    public final boolean f(int i) {
        zhl zhl;
        if (!this.p && (zhl = this.f) != null && zhl.i.contains(Integer.valueOf(i))) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.thl
    public final void g(int i) {
        float f;
        float f2;
        String str;
        zhl zhl = this.f;
        if (zhl != null) {
            nxl e = zhl.e(i);
            if (e != null) {
                PointF pointF = e.g;
                f = pointF.x;
                f2 = pointF.y;
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            PointF pointF2 = this.n;
            pointF2.set(f, f2);
            v(pointF2);
            snb c = zhl.c(i);
            if (c != null) {
                int i2 = (int) pointF2.x;
                int i3 = (int) pointF2.y;
                StringBuilder sb = new StringBuilder();
                HashMap<Integer, nxl> hashMap = zhl.h;
                int i4 = c.f10004a;
                int i5 = c.b;
                if (i4 <= i5) {
                    while (true) {
                        nxl nxl = hashMap.get(Integer.valueOf(i4));
                        if (nxl != null) {
                            str = nxl.c;
                        } else {
                            str = null;
                        }
                        sb.append(str);
                        if (i4 == i5) {
                            break;
                        }
                        i4++;
                    }
                }
                String sb2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                this.f12140a.e(i2, i3, c, sb2);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.thl
    public final void h(int i, int i2, boolean z) {
        int i3;
        int i4;
        nxl nxl;
        nxl nxl2;
        zhl zhl;
        int i5;
        int i6;
        int i7;
        int min;
        int max;
        ArrayList<mnb> arrayList;
        this.g = i;
        this.h = i2;
        zhl zhl2 = this.f;
        if (zhl2 == null || (arrayList = zhl2.d) == null) {
            i4 = -1;
            i3 = -1;
        } else {
            int i8 = -1;
            int i9 = -1;
            for (mnb mnb : arrayList) {
                int i10 = mnb.b;
                int i11 = mnb.f7245a;
                int i12 = mnb.c;
                if (i >= i10 && i <= i12) {
                    this.i = mnb;
                    i8 = i11;
                }
                if (i2 >= i10 && i2 <= i12) {
                    this.j = mnb;
                    i9 = i11;
                }
            }
            i4 = i8;
            i3 = i9;
        }
        int i13 = this.g;
        if (i13 == -1 && this.h == -1) {
            zhl zhl3 = this.f;
            if (zhl3 != null) {
                zhl3.o.reset();
                zhl3.p.clear();
            }
        } else {
            zhl zhl4 = this.f;
            if (zhl4 != null) {
                nxl = zhl4.e(i13);
            } else {
                nxl = null;
            }
            if (nxl != null) {
                zhl zhl5 = this.f;
                if (zhl5 != null) {
                    nxl2 = zhl5.e(this.h);
                } else {
                    nxl2 = null;
                }
                if (nxl2 != null && (zhl = this.f) != null) {
                    xxl xxl = new xxl(i4, i3, this.g, this.h, nxl, nxl2);
                    Intrinsics.checkNotNullParameter(xxl, "data");
                    Path path = zhl.o;
                    path.reset();
                    ArrayList<nxl> arrayList2 = zhl.p;
                    arrayList2.clear();
                    int i14 = xxl.f12316a;
                    if (i14 >= 0 && (i5 = xxl.b) >= 0 && (i6 = xxl.c) >= 0 && (i7 = xxl.d) >= 0 && (min = Math.min(i14, i5)) <= (max = Math.max(i14, i5))) {
                        int i15 = min;
                        while (true) {
                            boolean z2 = true;
                            if (min + 1 > i15 || i15 >= max) {
                                z2 = false;
                            }
                            ArrayList<mnb> arrayList3 = zhl.d;
                            if (z2) {
                                path.addPath(arrayList3.get(i15).d.j);
                                arrayList2.add(arrayList3.get(i15).d);
                            } else {
                                for (nxl nxl3 : arrayList3.get(i15).e) {
                                    if (nxl3.b >= Math.min(i6, i7) && nxl3.b <= Math.max(i6, i7)) {
                                        path.addPath(nxl3.j);
                                        arrayList2.add(nxl3);
                                    }
                                }
                            }
                            if (i15 == max) {
                                break;
                            }
                            i15++;
                        }
                    }
                }
            }
        }
        uhl uhl = this.f12140a;
        for (cil cil : uhl.getSuperTextEventListeners()) {
            d();
            cil.a();
        }
        uhl.b();
        uhl.f(z);
    }

    @Override // com.oplus.aiunit.vision.thl
    public final boolean i(PointF pointF) {
        ArrayList<nxl> arrayList;
        Intrinsics.checkNotNullParameter(pointF, "point");
        zhl zhl = this.f;
        if (zhl == null || (arrayList = zhl.p) == null) {
            return false;
        }
        for (nxl nxl : arrayList) {
            if (nxl.a(pointF)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.thl
    public final int j(PointF pointF, boolean z) {
        mnb mnb;
        ArrayList<nxl> arrayList;
        boolean z2;
        ArrayList<mnb> arrayList2;
        boolean z3;
        Intrinsics.checkNotNullParameter(pointF, "eventPoint");
        if (z) {
            mnb = this.i;
        } else {
            mnb = this.j;
        }
        zhl zhl = this.f;
        if (!(zhl == null || (arrayList2 = zhl.d) == null)) {
            for (mnb mnb2 : arrayList2) {
                nxl nxl = mnb2.d;
                float f = nxl.l;
                float f2 = pointF.y;
                if (f > f2 || f2 > nxl.m) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    float f3 = pointF.x;
                    if (f3 < nxl.n) {
                        return mnb2.b;
                    }
                    if (f3 > nxl.o) {
                        return mnb2.c;
                    }
                }
            }
        }
        if (!(mnb == null || (arrayList = mnb.e) == null)) {
            int i = Integer.MAX_VALUE;
            int i2 = Integer.MIN_VALUE;
            for (nxl nxl2 : arrayList) {
                i = Math.min(i, nxl2.b);
                int i3 = nxl2.b;
                i2 = Math.max(i2, i3);
                float f4 = pointF.x;
                if (nxl2.n > f4 || f4 > nxl2.o) {
                    z2 = false;
                    continue;
                } else {
                    z2 = true;
                    continue;
                }
                if (z2) {
                    return i3;
                }
            }
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.thl
    public final int k() {
        zhl zhl = this.f;
        if (zhl != null) {
            return zhl.h.size() - 1;
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.thl
    public final boolean l(String str) {
        if (str != null) {
            return this.f12140a.getDeepLinkManager().b(str);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.thl
    public final String m() {
        zhl zhl = this.f;
        if (zhl != null) {
            return zhl.f13009a;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.thl
    public final int n() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.thl
    public final void o(float f, int i) {
        mnb b;
        float f2;
        float f3;
        boolean z;
        nxl e;
        zhl zhl = this.f;
        if (zhl != null && (b = zhl.b(i)) != null) {
            nxl nxl = b.d;
            float f4 = nxl.n;
            zhl zhl2 = this.f;
            if (zhl2 == null || (e = zhl2.e(i)) == null) {
                f3 = 0.0f;
                f2 = 0.0f;
            } else {
                float f5 = e.e.y;
                PointF pointF = e.g;
                f3 = (f5 + pointF.y) / ((float) 2);
                f2 = pointF.x;
            }
            if (f4 > f || f > nxl.o) {
                z = false;
            } else {
                z = true;
            }
            PointF pointF2 = this.n;
            if (z) {
                pointF2.set(f, f3);
            } else {
                pointF2.set(f2, f3);
            }
            v(pointF2);
            this.f12140a.d(pointF2.x, pointF2.y);
        }
    }

    @Override // com.oplus.aiunit.vision.thl
    public final zhl p() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.thl
    public final boolean q() {
        if (this.g == -1 || this.h == -1) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.thl
    public final void r(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "eventPoint");
        float f = pointF.x;
        float[] fArr = this.e;
        fArr[0] = f;
        fArr[1] = pointF.y;
        Matrix matrix = this.c;
        float[] fArr2 = this.d;
        matrix.mapPoints(fArr2, fArr);
        pointF.x = fArr2[0];
        pointF.y = fArr2[1];
    }

    @Override // com.oplus.aiunit.vision.thl
    public final int s(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "eventPoint");
        zhl zhl = this.f;
        if (zhl == null) {
            return -1;
        }
        for (mnb mnb : zhl.d) {
            if (mnb.d.a(pointF)) {
                int i = 0;
                for (Object obj : mnb.e) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    nxl nxl = (nxl) obj;
                    if (nxl.a(pointF)) {
                        return nxl.b;
                    }
                    i = i2;
                }
                continue;
            }
        }
        return -1;
    }

    public final nxl t(int i, int i2, String str, boolean z, double[] dArr, int i3) {
        RectF rectF = this.q;
        return new nxl(i, i2, str, z, new PointF(((float) dArr[0]) + rectF.left, ((float) dArr[1]) + rectF.top), new PointF(((float) dArr[2]) + rectF.left, ((float) dArr[3]) + rectF.top), new PointF(((float) dArr[4]) + rectF.left, ((float) dArr[5]) + rectF.top), new PointF(((float) dArr[6]) + rectF.left, ((float) dArr[7]) + rectF.top), i3);
    }

    public final boolean u(PointF pointF) {
        ArrayList<mnb> arrayList;
        Intrinsics.checkNotNullParameter(pointF, "downPoint");
        zhl zhl = this.f;
        if (zhl == null || (arrayList = zhl.d) == null) {
            return false;
        }
        for (mnb mnb : arrayList) {
            if (mnb.d.a(pointF)) {
                return true;
            }
        }
        return false;
    }

    public final void v(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "eventPoint");
        float f = pointF.x;
        float[] fArr = this.e;
        fArr[0] = f;
        fArr[1] = pointF.y;
        Matrix matrix = this.b;
        float[] fArr2 = this.d;
        matrix.mapPoints(fArr2, fArr);
        pointF.x = fArr2[0];
        pointF.y = fArr2[1];
    }

    public final void w(Matrix matrix, OCRResult oCRResult) {
        Intrinsics.checkNotNullParameter(oCRResult, "ocrResult");
        v0m.c(new Runnable(matrix, oCRResult) { // from class: com.oplus.aiunit.vision.uil
            public final /* synthetic */ Matrix b;
            public final /* synthetic */ OCRResult c;

            {
                this.b = r2;
                this.c = r3;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:96:0x034f
                	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:86)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
                */
            @Override // java.lang.Runnable
            public final void run() {
                /*
                // Method dump skipped, instructions count: 2193
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uil.run():void");
            }
        });
    }

    public final void x(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        this.q.set(rectF);
    }

    public final void y(Matrix matrix) {
        Matrix matrix2 = this.b;
        matrix2.set(matrix);
        matrix2.invert(this.c);
        this.k.post(new fz2(this, 7));
    }
}
