package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.baidu.mapapi.http.HttpClient;
import com.oplus.anim.model.DocumentData;
import com.oplus.anim.model.layer.Layer;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* compiled from: TextLayer.java */
/* loaded from: classes7.dex */
public final class gwl extends com.oplus.anim.model.layer.a {
    public final StringBuilder C = new StringBuilder(2);
    public final RectF D = new RectF();
    public final Matrix E = new Matrix();
    public final a F = new a();
    public final b G = new b();
    public final HashMap H = new HashMap();
    public final LongSparseArray<String> I = new LongSparseArray<>();
    public final ArrayList J = new ArrayList();
    public final dwl K;
    public final az6 L;
    public final ky6 M;
    @Nullable
    public final gk4 N;
    @Nullable
    public jan O;
    @Nullable
    public final gk4 P;
    @Nullable
    public jan Q;
    @Nullable
    public final d38 R;
    @Nullable
    public jan S;
    @Nullable
    public final d38 T;
    @Nullable
    public jan U;
    @Nullable
    public jan V;
    @Nullable
    public jan W;

    /* compiled from: TextLayer.java */
    /* loaded from: classes7.dex */
    public class a extends Paint {
        public a() {
            super(1);
            setStyle(Paint.Style.FILL);
        }
    }

    /* compiled from: TextLayer.java */
    /* loaded from: classes7.dex */
    public class b extends Paint {
        public b() {
            super(1);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* compiled from: TextLayer.java */
    /* loaded from: classes7.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4824a;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            f4824a = iArr;
            try {
                iArr[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4824a[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4824a[DocumentData.Justification.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: TextLayer.java */
    /* loaded from: classes7.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public String f4825a = "";
        public float b = 0.0f;
    }

    public gwl(az6 az6, Layer layer) {
        super(az6, layer);
        tv0 tv0;
        tv0 tv02;
        qv0 qv0;
        qv0 qv02;
        this.L = az6;
        this.M = layer.b;
        dwl dwl = new dwl((List) layer.q.b);
        this.K = dwl;
        dwl.a(this);
        b(dwl);
        mw0 mw0 = layer.r;
        if (!(mw0 == null || (qv02 = mw0.f7350a) == null)) {
            pq1<?, ?> a2 = qv02.a();
            this.N = (gk4) a2;
            a2.a(this);
            b(a2);
        }
        if (!(mw0 == null || (qv0 = mw0.b) == null)) {
            pq1<?, ?> a3 = qv0.a();
            this.P = (gk4) a3;
            a3.a(this);
            b(a3);
        }
        if (!(mw0 == null || (tv02 = mw0.c) == null)) {
            pq1<?, ?> a4 = tv02.a();
            this.R = (d38) a4;
            a4.a(this);
            b(a4);
        }
        if (mw0 != null && (tv0 = mw0.d) != null) {
            pq1<?, ?> a5 = tv0.a();
            this.T = (d38) a5;
            a5.a(this);
            b(a5);
        }
    }

    public static void t(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
            }
        }
    }

    public static void u(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawPath(path, paint);
            }
        }
    }

    public static List w(String str) {
        return Arrays.asList(str.replaceAll(HttpClient.NEWLINE, "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    public static void x(Canvas canvas, DocumentData documentData, int i, float f) {
        float f2;
        float f3;
        PointF pointF = documentData.l;
        PointF pointF2 = documentData.m;
        float c2 = s9n.c();
        float f4 = 0.0f;
        if (pointF == null) {
            f2 = 0.0f;
        } else {
            f2 = (documentData.f * c2) + pointF.y;
        }
        float a2 = hx2.a((float) i, documentData.f, c2, f2);
        if (pointF == null) {
            f3 = 0.0f;
        } else {
            f3 = pointF.x;
        }
        if (pointF2 != null) {
            f4 = pointF2.x;
        }
        int i2 = c.f4824a[documentData.d.ordinal()];
        if (i2 == 1) {
            canvas.translate(f3, a2);
        } else if (i2 == 2) {
            canvas.translate((f3 + f4) - f, a2);
        } else if (i2 == 3) {
            canvas.translate(((f4 / 2.0f) + f3) - (f / 2.0f), a2);
        }
    }

    @Override // com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.mw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        ky6 ky6 = this.M;
        rectF.set(0.0f, 0.0f, (float) ky6.j.width(), (float) ky6.j.height());
    }

    @Override // com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.yeb
    public final void f(@Nullable a07 a07, Object obj) {
        super.f(a07, obj);
        if (obj == cz6.f3055a) {
            jan jan = this.O;
            if (jan != null) {
                p(jan);
            }
            if (a07 == null) {
                this.O = null;
                return;
            }
            jan jan2 = new jan(a07, null);
            this.O = jan2;
            jan2.a(this);
            b(this.O);
        } else if (obj == cz6.b) {
            jan jan3 = this.Q;
            if (jan3 != null) {
                p(jan3);
            }
            if (a07 == null) {
                this.Q = null;
                return;
            }
            jan jan4 = new jan(a07, null);
            this.Q = jan4;
            jan4.a(this);
            b(this.Q);
        } else if (obj == cz6.s) {
            jan jan5 = this.S;
            if (jan5 != null) {
                p(jan5);
            }
            if (a07 == null) {
                this.S = null;
                return;
            }
            jan jan6 = new jan(a07, null);
            this.S = jan6;
            jan6.a(this);
            b(this.S);
        } else if (obj == cz6.t) {
            jan jan7 = this.U;
            if (jan7 != null) {
                p(jan7);
            }
            if (a07 == null) {
                this.U = null;
                return;
            }
            jan jan8 = new jan(a07, null);
            this.U = jan8;
            jan8.a(this);
            b(this.U);
        } else if (obj == cz6.F) {
            jan jan9 = this.V;
            if (jan9 != null) {
                p(jan9);
            }
            if (a07 == null) {
                this.V = null;
                return;
            }
            jan jan10 = new jan(a07, null);
            this.V = jan10;
            jan10.a(this);
            b(this.V);
        } else if (obj == cz6.M) {
            jan jan11 = this.W;
            if (jan11 != null) {
                p(jan11);
            }
            if (a07 == null) {
                this.W = null;
                return;
            }
            jan jan12 = new jan(a07, null);
            this.W = jan12;
            jan12.a(this);
            b(this.W);
        } else if (obj == cz6.O) {
            dwl dwl = this.K;
            dwl.getClass();
            dwl.k(new cwl(new uz6(), a07, new DocumentData()));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v11, resolved type: java.util.HashMap */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v31, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x034c  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x03b7  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x012d  */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // com.oplus.anim.model.layer.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k(android.graphics.Canvas r27, android.graphics.Matrix r28, int r29) {
        /*
        // Method dump skipped, instructions count: 1246
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gwl.k(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }

    public final d v(int i) {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size(); size < i; size++) {
            arrayList.add(new d());
        }
        return (d) arrayList.get(i - 1);
    }

    public final List<d> y(String str, float f, h48 h48, float f2, float f3, boolean z) {
        float f4;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char charAt = str.charAt(i4);
            if (z) {
                n48 n48 = this.M.g.get(h48.c.hashCode() + nl.b(h48.f4911a, charAt * TimeNerCollection.TIME_SPLIT_CHAR, 31));
                if (n48 != null) {
                    f4 = (s9n.c() * ((float) n48.c) * f2) + f3;
                }
            } else {
                f4 = this.F.measureText(str.substring(i4, i4 + 1)) + f3;
            }
            if (charAt == ' ') {
                z2 = true;
                f7 = f4;
            } else if (z2) {
                i3 = i4;
                f6 = f4;
                z2 = false;
            } else {
                f6 += f4;
            }
            f5 += f4;
            if (f > 0.0f && f5 >= f && charAt != ' ') {
                i++;
                d v = v(i);
                if (i3 == i2) {
                    String substring = str.substring(i2, i4);
                    String trim = substring.trim();
                    v.f4825a = trim;
                    v.b = (f5 - f4) - (((float) (trim.length() - substring.length())) * f7);
                    i2 = i4;
                    i3 = i2;
                    f5 = f4;
                    f6 = f5;
                } else {
                    String substring2 = str.substring(i2, i3 - 1);
                    String trim2 = substring2.trim();
                    v.f4825a = trim2;
                    v.b = ((f5 - f6) - (((float) (substring2.length() - trim2.length())) * f7)) - f7;
                    f5 = f6;
                    i2 = i3;
                }
            }
        }
        if (f5 > 0.0f) {
            i++;
            d v2 = v(i);
            v2.f4825a = str.substring(i2);
            v2.b = f5;
        }
        return this.J.subList(0, i);
    }
}
