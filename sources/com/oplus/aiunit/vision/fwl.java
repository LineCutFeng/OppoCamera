package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.layer.Layer;
import java.util.HashMap;
import java.util.List;

/* compiled from: TextLayer.java */
/* loaded from: classes.dex */
public final class fwl extends com.airbnb.lottie.model.layer.a {
    public final ewl F;
    public final g1c G;
    public final y0c H;
    @Nullable
    public final hk4 I;
    @Nullable
    public kan J;
    @Nullable
    public final hk4 K;
    @Nullable
    public kan L;
    @Nullable
    public final e38 M;
    @Nullable
    public kan N;
    @Nullable
    public final e38 O;
    @Nullable
    public kan P;
    @Nullable
    public kan Q;
    public final StringBuilder y = new StringBuilder(2);
    public final RectF z = new RectF();
    public final Matrix A = new Matrix();
    public final a B = new a();
    public final b C = new b();
    public final HashMap D = new HashMap();
    public final LongSparseArray<String> E = new LongSparseArray<>();

    /* compiled from: TextLayer.java */
    /* loaded from: classes.dex */
    public class a extends Paint {
        public a() {
            super(1);
            setStyle(Paint.Style.FILL);
        }
    }

    /* compiled from: TextLayer.java */
    /* loaded from: classes.dex */
    public class b extends Paint {
        public b() {
            super(1);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* compiled from: TextLayer.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4317a;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            f4317a = iArr;
            try {
                iArr[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4317a[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4317a[DocumentData.Justification.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public fwl(g1c g1c, Layer layer) {
        super(g1c, layer);
        uv0 uv0;
        uv0 uv02;
        rv0 rv0;
        rv0 rv02;
        this.G = g1c;
        this.H = layer.b;
        ewl ewl = new ewl((List) layer.q.b);
        this.F = ewl;
        ewl.a(this);
        b(ewl);
        nw0 nw0 = layer.r;
        if (!(nw0 == null || (rv02 = nw0.f7797a) == null)) {
            oq1<?, ?> a2 = rv02.a();
            this.I = (hk4) a2;
            a2.a(this);
            b(a2);
        }
        if (!(nw0 == null || (rv0 = nw0.b) == null)) {
            oq1<?, ?> a3 = rv0.a();
            this.K = (hk4) a3;
            a3.a(this);
            b(a3);
        }
        if (!(nw0 == null || (uv02 = nw0.c) == null)) {
            oq1<?, ?> a4 = uv02.a();
            this.M = (e38) a4;
            a4.a(this);
            b(a4);
        }
        if (nw0 != null && (uv0 = nw0.d) != null) {
            oq1<?, ?> a5 = uv0.a();
            this.O = (e38) a5;
            a5.a(this);
            b(a5);
        }
    }

    public static void q(DocumentData.Justification justification, Canvas canvas, float f) {
        int i = c.f4317a[justification.ordinal()];
        if (i == 2) {
            canvas.translate(-f, 0.0f);
        } else if (i == 3) {
            canvas.translate((-f) / 2.0f, 0.0f);
        }
    }

    public static void r(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
            }
        }
    }

    public static void s(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawPath(path, paint);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.nw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        y0c y0c = this.H;
        rectF.set(0.0f, 0.0f, (float) y0c.j.width(), (float) y0c.j.height());
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.zeb
    public final void g(@Nullable r1c r1c, Object obj) {
        super.g(r1c, obj);
        if (obj == m1c.f7003a) {
            kan kan = this.J;
            if (kan != null) {
                m(kan);
            }
            if (r1c == null) {
                this.J = null;
                return;
            }
            kan kan2 = new kan(r1c, null);
            this.J = kan2;
            kan2.a(this);
            b(this.J);
        } else if (obj == m1c.b) {
            kan kan3 = this.L;
            if (kan3 != null) {
                m(kan3);
            }
            if (r1c == null) {
                this.L = null;
                return;
            }
            kan kan4 = new kan(r1c, null);
            this.L = kan4;
            kan4.a(this);
            b(this.L);
        } else if (obj == m1c.q) {
            kan kan5 = this.N;
            if (kan5 != null) {
                m(kan5);
            }
            if (r1c == null) {
                this.N = null;
                return;
            }
            kan kan6 = new kan(r1c, null);
            this.N = kan6;
            kan6.a(this);
            b(this.N);
        } else if (obj == m1c.r) {
            kan kan7 = this.P;
            if (kan7 != null) {
                m(kan7);
            }
            if (r1c == null) {
                this.P = null;
                return;
            }
            kan kan8 = new kan(r1c, null);
            this.P = kan8;
            kan8.a(this);
            b(this.P);
        } else if (obj == m1c.D) {
            kan kan9 = this.Q;
            if (kan9 != null) {
                m(kan9);
            }
            if (r1c == null) {
                this.Q = null;
                return;
            }
            kan kan10 = new kan(r1c, null);
            this.Q = kan10;
            kan10.a(this);
            b(this.Q);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v32, resolved type: java.util.HashMap */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v3, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x038a  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x03fb  */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // com.airbnb.lottie.model.layer.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(android.graphics.Canvas r30, android.graphics.Matrix r31, int r32) {
        /*
        // Method dump skipped, instructions count: 1259
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fwl.j(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }
}
