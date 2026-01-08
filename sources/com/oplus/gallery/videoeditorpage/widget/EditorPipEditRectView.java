package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.util.Size;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.ehc;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lq1;
import com.oplus.aiunit.vision.reb;
import com.oplus.aiunit.vision.rgj;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$styleable;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.widget.base.IntercepableBaseView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class EditorPipEditRectView extends IntercepableBaseView {
    public int A;
    public ipa B;
    public ipa C;
    public long D;
    public ch6 E;
    public Paint b;
    public float c;
    public float d;
    public double e;
    public double f;
    public double g;
    public int h;
    public final PointF i;
    public final PointF j;
    public final PointF k;
    public ArrayList l;
    public final Path m;
    public a n;
    public int o;
    public int p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public PointF w;
    public boolean x;
    public boolean y;
    public int z;

    /* loaded from: classes11.dex */
    public interface a {
    }

    public EditorPipEditRectView(Context context) {
        this(context, null);
    }

    public final void a(PointF pointF, PointF pointF2) {
        float f;
        float f2;
        String str;
        float f3;
        EditorPreviewView editorPreviewView;
        ipa ipa;
        boolean z;
        boolean z2;
        ch6 ch6;
        String str2;
        float f4;
        lq1 lq1;
        float f5;
        float f6;
        float f7;
        List<lq1> u0;
        boolean z3;
        ipa ipa2 = this.B;
        if (ipa2 != null) {
            BaseVideoClipEffect D = ipa.D(ipa2);
            if (D == null) {
                kg8.o("EditorPipEditRectView", "calculateTranslatePointF transform effect is null", null);
                this.w = new PointF(0.0f, 0.0f);
                invalidate();
                return;
            }
            float f8 = this.u;
            if (f8 == 0.0f) {
                f8 = pointF.x;
            }
            float f9 = this.v;
            if (f9 == 0.0f) {
                f9 = pointF.y;
            }
            float f10 = pointF2.x - f8;
            float f11 = pointF2.y - f9;
            String str3 = "Trans X";
            if (!D.hasKeyframe() || (ch6 = this.E) == null) {
                str = str3;
                f2 = this.B.t0(D, str);
                f = this.B.t0(D, "Trans Y");
            } else {
                long B = ch6.B() - this.B.getInPoint();
                float floatValAtTime = D.getFloatValAtTime(str3, B);
                f = D.getFloatValAtTime("Trans Y", B);
                ipa ipa3 = this.B;
                long B2 = this.E.B();
                int i = reb.f9398a;
                if (!(ipa3 == null || (u0 = ipa3.u0()) == null || u0.isEmpty())) {
                    long s = ipa3.s();
                    if (ipa3.a() == 1) {
                        s = ipa3.c0();
                    }
                    for (Iterator<lq1> it = u0.iterator(); it.hasNext(); it = it) {
                        lq1 next = it.next();
                        str2 = str3;
                        long a2 = next.a() - s;
                        long inPoint = B2 - ipa3.getInPoint();
                        xmm xmm = xmm.f12190a;
                        f4 = floatValAtTime;
                        Context context = zt4.f13129a;
                        xmm.getClass();
                        int e = (int) xmm.e(a2, context);
                        int e2 = (int) xmm.e(inPoint, zt4.f13129a);
                        int i2 = reb.f9398a;
                        if (e - i2 > e2 || ((i2 * 2) + e) - reb.b < e2) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            lq1 = next;
                            break;
                        }
                        floatValAtTime = f4;
                        str3 = str2;
                    }
                }
                f4 = floatValAtTime;
                str2 = str3;
                lq1 = null;
                if (lq1 != null) {
                    f6 = lq1.b();
                    f5 = lq1.c();
                    f7 = lq1.d();
                } else {
                    f6 = D.getFloatValAtTime("Rotation", B);
                    f5 = D.getFloatValAtTime("Scale X", B);
                    f7 = D.getFloatValAtTime("Scale Y", B);
                }
                D.removeAllKeyframe();
                this.B.I(D, "Rotation", f6);
                this.B.I(D, "Scale X", f5);
                this.B.I(D, "Scale Y", f7);
                f2 = f4;
                str = str2;
            }
            float f12 = this.s;
            float f13 = (f2 * f12) + f10;
            float f14 = (f * f12) - f11;
            PointF n0 = this.B.n0();
            float f15 = n0.x + f13;
            float f16 = f14 - n0.y;
            kg8.e("EditorPipEditRectView", "calculateTranslatePointF TranX: " + f15 + "  TranY: " + f16, null);
            PointF n02 = this.B.n0();
            if (Math.abs(f15 - n02.x) <= 2.0f) {
                f15 = n02.x;
                f3 = 0.0f;
                if (this.u == 0.0f) {
                    this.u = pointF2.x;
                }
                f13 = 0.0f;
            } else {
                f3 = 0.0f;
                this.u = 0.0f;
            }
            if (Math.abs(n02.y + f16) <= 2.0f) {
                f16 = -n02.y;
                if (this.v == f3) {
                    this.v = pointF2.y;
                }
                f14 = f3;
            } else {
                this.v = f3;
            }
            this.B.I(D, str, f13 / this.s);
            this.B.I(D, "Trans Y", f14 / this.s);
            PointF pointF3 = new PointF(f15, -f16);
            this.C = this.B.clone();
            a aVar = this.n;
            if (!(aVar == null || (ipa = (editorPreviewView = EditorPreviewView.this).r) == null)) {
                PointF n03 = ipa.n0();
                if (n03 == null) {
                    z = false;
                } else {
                    PointF pointF4 = editorPreviewView.u;
                    if (pointF3.equals(pointF4.x, pointF4.y)) {
                        if (pointF4.x == n03.x) {
                            z2 = true;
                            editorPreviewView.setVerticalReferenceLineVisibility(true);
                            z = false;
                        } else {
                            z2 = true;
                            z = false;
                            editorPreviewView.setVerticalReferenceLineVisibility(false);
                        }
                        if (pointF4.y == n03.y) {
                            editorPreviewView.setHorizontalReferenceLineVisibility(z2);
                        } else {
                            editorPreviewView.setHorizontalReferenceLineVisibility(z);
                        }
                    } else {
                        z = false;
                        if (editorPreviewView.f != null) {
                            if (pointF3.x == n03.x) {
                                editorPreviewView.setVerticalReferenceLineVisibility(true);
                            } else {
                                editorPreviewView.setVerticalReferenceLineVisibility(false);
                            }
                            if (pointF3.y == n03.y) {
                                editorPreviewView.setHorizontalReferenceLineVisibility(true);
                            } else {
                                editorPreviewView.setHorizontalReferenceLineVisibility(false);
                            }
                        }
                        pointF4.x = pointF3.x;
                        pointF4.y = pointF3.y;
                    }
                }
                editorPreviewView.a(D, editorPreviewView.r, z);
                ch6 ch62 = editorPreviewView.q;
                long B3 = ch62.B();
                int i3 = z ? 1 : 0;
                int i4 = z ? 1 : 0;
                int i5 = z ? 1 : 0;
                int i6 = z ? 1 : 0;
                int i7 = z ? 1 : 0;
                int i8 = z ? 1 : 0;
                ch62.a0(i3, B3);
            }
            this.w = pointF3;
            invalidate();
        }
    }

    public final int b(float f, float f2) {
        ArrayList arrayList = this.l;
        if (arrayList == null || arrayList.size() < 4) {
            return 800;
        }
        RectF rectF = new RectF();
        Path path = new Path();
        path.moveTo(((PointF) this.l.get(0)).x, ((PointF) this.l.get(0)).y);
        path.lineTo(((PointF) this.l.get(1)).x, ((PointF) this.l.get(1)).y);
        path.lineTo(((PointF) this.l.get(2)).x, ((PointF) this.l.get(2)).y);
        path.lineTo(((PointF) this.l.get(3)).x, ((PointF) this.l.get(3)).y);
        PointF pointF = this.w;
        if (pointF != null) {
            path.offset(pointF.x, pointF.y);
        }
        path.close();
        path.computeBounds(rectF, true);
        Region region = new Region();
        region.setPath(path, new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
        if (region.contains((int) f, (int) f2)) {
            return 784;
        }
        return 800;
    }

    public final void c(ipa ipa) {
        float f;
        float f2;
        float f3;
        float f4;
        long j;
        this.B = ipa;
        if (ipa == null) {
            kg8.o("EditorPipEditRectView", "drawClipRectView videoClip is null", null);
            this.l = null;
            invalidate();
            return;
        }
        PointF n0 = ipa.n0();
        BaseVideoClipEffect D = ipa.D(this.B);
        if (n0 == null || D == null) {
            kg8.o("EditorPipEditRectView", "getCurrentPipPointFList transform effect or adsorbPointF is null", null);
            this.l = null;
            invalidate();
            return;
        }
        if (D.hasKeyframe()) {
            ch6 ch6 = this.E;
            if (ch6 != null) {
                j = ch6.B() - ipa.getInPoint();
            } else {
                j = 0;
            }
            f4 = D.getFloatValAtTime("Rotation", j);
            f = D.getFloatValAtTime("Scale X", j);
            f2 = D.getFloatValAtTime("Trans X", j);
            f3 = D.getFloatValAtTime("Trans Y", j);
        } else {
            f4 = this.B.t0(D, "Rotation");
            f = this.B.t0(D, "Scale X");
            f2 = this.B.t0(D, "Trans X");
            f3 = this.B.t0(D, "Trans Y");
        }
        this.l = ehc.n(ipa.L0(), (double) f4, (double) f);
        float f5 = this.s;
        this.w = new PointF((f2 * f5) + n0.x, (-(f3 * f5)) + n0.y);
        invalidate();
    }

    public final float d(String str) {
        BaseVideoClipEffect D;
        long j;
        ipa ipa = this.B;
        if (ipa == null || (D = ipa.D(ipa)) == null) {
            return 0.0f;
        }
        if (!D.hasKeyframe()) {
            return this.B.t0(D, str);
        }
        ch6 ch6 = this.E;
        if (ch6 != null) {
            j = ch6.B() - this.B.getInPoint();
        } else {
            j = 0;
        }
        return D.getFloatValAtTime(str, j);
    }

    public final void e(float f, int i, ipa ipa) {
        boolean z;
        boolean z2;
        boolean z3;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        if (ipa != null) {
            if (ipa.n0() == null || ipa.L0() == null || this.z != i || this.s != f) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                Size G = ipa.G();
                if (!(G == null || G.getHeight() == 0)) {
                    float width = (float) G.getWidth();
                    float height = (float) G.getHeight();
                    int P = ipa.P();
                    if (P == 1 || P == 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        width = height;
                        height = width;
                    }
                    float f7 = ((float) this.o) / ((float) this.p);
                    float f8 = width / height;
                    if (!ipa.b0() || ((!ipa.e0() || ipa.Z0() != 2) && (!(i == 6 || i == 7) || Math.abs(f8 - f7) >= 0.025f))) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (ipa.v() == 1.0f) {
                        z3 = true;
                    }
                    float f9 = (float) this.o;
                    float f10 = (float) this.p;
                    float f11 = 0.0f;
                    if (z3) {
                        f2 = 0.0f;
                    } else if (f7 < f8) {
                        float f12 = f9 / f8;
                        float f13 = ((f10 - f12) + 1.0f) / 2.0f;
                        f10 = f12;
                        f2 = f13;
                    } else {
                        float f14 = f8 * f10;
                        float f15 = ((f9 - f14) + 1.0f) / 2.0f;
                        f9 = f14;
                        f2 = 0.0f;
                        f11 = f15;
                    }
                    Size W = ipa.W();
                    if (W == null) {
                        f6 = f9;
                        f5 = f11;
                    } else if (((float) W.getWidth()) == width) {
                        float height2 = (((float) W.getHeight()) * f9) / ((float) W.getWidth());
                        float f16 = (f10 - height2) / 2.0f;
                        f3 = f16;
                        f10 = height2 + f16;
                        f4 = f11;
                        float[] fArr = {f4, f3, f9 + f4, f10 + f3, f11, f2};
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new PointF(fArr[0], fArr[1]));
                        arrayList.add(new PointF(fArr[0], fArr[3]));
                        arrayList.add(new PointF(fArr[2], fArr[3]));
                        arrayList.add(new PointF(fArr[2], fArr[1]));
                        PointF pointF = new PointF(fArr[4], fArr[5]);
                        ipa.R(arrayList);
                        ipa.h0(pointF);
                    } else {
                        float width2 = (((float) W.getWidth()) * f10) / ((float) W.getHeight());
                        f5 = (f9 - width2) / 2.0f;
                        f6 = width2 + f5;
                    }
                    f3 = f2;
                    f9 = f6;
                    f4 = f5;
                    float[] fArr = {f4, f3, f9 + f4, f10 + f3, f11, f2};
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new PointF(fArr[0], fArr[1]));
                    arrayList.add(new PointF(fArr[0], fArr[3]));
                    arrayList.add(new PointF(fArr[2], fArr[3]));
                    arrayList.add(new PointF(fArr[2], fArr[1]));
                    PointF pointF = new PointF(fArr[4], fArr[5]);
                    ipa.R(arrayList);
                    ipa.h0(pointF);
                }
                this.z = i;
                this.s = f;
            } else if (!ipa.e0() && ipa.X0("Transform 2D") == null) {
                ipa.P0();
            }
        }
    }

    public int getLiveWindowHeight() {
        return this.p;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.l;
        if (arrayList != null && arrayList.size() >= 4) {
            Path path = this.m;
            path.reset();
            path.moveTo(((PointF) this.l.get(0)).x + 1.7f, ((PointF) this.l.get(0)).y + 1.7f);
            path.lineTo(((PointF) this.l.get(1)).x + 1.7f, ((PointF) this.l.get(1)).y - 1.7f);
            path.lineTo(((PointF) this.l.get(2)).x - 1.7f, ((PointF) this.l.get(2)).y - 1.7f);
            path.lineTo(((PointF) this.l.get(3)).x - 1.7f, ((PointF) this.l.get(3)).y + 1.7f);
            float f = this.q;
            float f2 = this.r;
            PointF pointF = this.w;
            if (pointF != null) {
                f += pointF.x;
                f2 += pointF.y;
            }
            path.offset(f, f2);
            path.close();
            canvas.drawPath(path, this.b);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.q = (float) (((getMeasuredWidth() - this.o) + 1) / 2);
        this.r = (float) (((getMeasuredHeight() - this.p) + 1) / 2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:121:0x0311  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x032c  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x035b  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x035e  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0368  */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        /*
        // Method dump skipped, instructions count: 1103
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.EditorPipEditRectView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setEngine(ch6 ch6) {
        this.E = ch6;
    }

    public void setOnEditTouchListener(a aVar) {
        this.n = aVar;
    }

    public void setTouchable(boolean z) {
        this.y = z;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(8);
    }

    public EditorPipEditRectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: finally extract failed */
    public EditorPipEditRectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = 0.0d;
        this.h = 0;
        this.i = new PointF(0.0f, 0.0f);
        this.j = new PointF(0.0f, 0.0f);
        this.k = new PointF();
        this.m = new Path();
        this.o = 0;
        this.p = 0;
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = 1.0f;
        this.t = 0.0f;
        this.u = 0.0f;
        this.v = 0.0f;
        this.x = false;
        this.y = true;
        this.z = -1;
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.EditorPipEditRectView, i, 0);
        try {
            int i2 = R$styleable.EditorPipEditRectView_strokeWidth;
            Lazy lazy = rgj.f9475a;
            Intrinsics.checkNotNullParameter(context, "context");
            obtainStyledAttributes.getDimensionPixelOffset(i2, (int) ((context.getResources().getDisplayMetrics().density * 1.3f) + 0.5f));
            this.A = obtainStyledAttributes.getColor(R$styleable.EditorPipEditRectView_strokeColor, getContext().getColor(R$color.engine_editor_theme_yellow));
            obtainStyledAttributes.recycle();
            this.b.setColor(this.A);
            Paint paint2 = this.b;
            Intrinsics.checkNotNullParameter(context, "context");
            paint2.setStrokeWidth((float) ((int) ((context.getResources().getDisplayMetrics().density * 1.3f) + 0.5f)));
            this.b.setStyle(Paint.Style.STROKE);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }
}
