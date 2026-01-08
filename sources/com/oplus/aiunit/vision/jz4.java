package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.media.FaceDetector;
import android.os.Message;
import android.view.animation.DecelerateInterpolator;
import android.widget.Toast;
import com.oplus.aiunit.vision.o8m;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$string;
import java.util.ArrayList;

/* compiled from: CropView.java */
/* loaded from: classes10.dex */
public final class jz4 extends hg8 {
    public final q8h A;
    public final nf8 B;
    public final nf8 C;
    public int D;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public boolean u;
    public final a w;
    public final d x;
    public final e y;
    public final o8m z;
    public final b m = new b();
    public int n = -1;
    public int o = -1;
    public float v = -1.0f;

    /* compiled from: CropView.java */
    /* loaded from: classes10.dex */
    public class a extends unl {
        public a(com.oplus.gallery.photoeditor.gl.widget.a aVar) {
            super(aVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            c cVar = (c) message.obj;
            jz4 jz4 = jz4.this;
            boolean z = jz4.u;
            e eVar = jz4.y;
            if (z) {
                eVar.M();
                eVar.K(0);
            } else {
                int i = cVar.c;
                d dVar = jz4.x;
                FaceDetector.Face[] faceArr = cVar.f6097a;
                if (i > 1) {
                    for (int i2 = 0; i2 < i; i2++) {
                        dVar.m.add(cVar.a(faceArr[i2]));
                        dVar.t();
                    }
                    dVar.K(0);
                    Toast.makeText(jz4.A.v0(), R$string.picture3d_multiface_crop_help, 0).show();
                    eVar.K(1);
                } else if (i == 1) {
                    dVar.K(1);
                    RectF a2 = cVar.a(faceArr[0]);
                    eVar.m.set(a2);
                    jz4.this.m.g(a2);
                    eVar.t();
                    eVar.K(0);
                } else {
                    eVar.M();
                    eVar.K(0);
                }
            }
            jz4.this.t();
        }
    }

    /* compiled from: CropView.java */
    /* loaded from: classes10.dex */
    public class b extends lx0 {
        public float f;
        public float g;
        public float h;
        public float i;
        public float j;
        public float k;
        public float l;
        public float m;
        public float n;

        public b() {
            this.d = (int) (((float) 1250) * 60.0f * 0.001f);
            this.b = new DecelerateInterpolator(4.0f);
        }

        @Override // com.oplus.aiunit.vision.lx0
        public final void c(float f) {
            float f2 = this.i;
            this.f = (float) Math.round(((this.l - f2) * f) + f2);
            float f3 = this.j;
            this.g = (float) Math.round(((this.m - f3) * f) + f3);
            float f4 = this.k;
            this.h = kw5.a(this.n, f4, f, f4);
            if (Float.compare(this.f, this.l) == 0 && Float.compare(this.g, this.m) == 0 && Float.compare(this.h, this.n) == 0) {
                this.f6952a = -2;
            }
        }

        public final void d(RectF rectF) {
            int i;
            int i2;
            jz4 jz4 = jz4.this;
            float s = (float) jz4.s();
            float p = (float) jz4.p();
            int i3 = jz4.n;
            if (i3 != -1) {
                float min = Math.min(s / ((float) i3), p / ((float) jz4.o));
                float max = Math.max(s / ((float) jz4.n), p / ((float) jz4.o));
                float min2 = Math.min(s / (rectF.width() * ((float) jz4.n)), p / (rectF.height() * ((float) jz4.o))) * 0.6f;
                float floatValue = ((Float) tgc.f(Float.valueOf(min2), Float.valueOf(min), Float.valueOf(max))).floatValue();
                Math.round((rectF.left + rectF.right) * ((float) jz4.n) * 0.5f);
                Math.round((rectF.top + rectF.bottom) * ((float) jz4.o) * 0.5f);
                if (((float) Math.round(((float) jz4.n) * floatValue)) > s) {
                    int round = Math.round((s * 0.5f) / floatValue);
                    i = ((Integer) tgc.f(Integer.valueOf(Math.round(((rectF.left + rectF.right) * ((float) jz4.n)) / 2.0f)), Integer.valueOf(round), Integer.valueOf(jz4.n - round))).intValue();
                } else {
                    i = jz4.n / 2;
                }
                if (((float) Math.round(((float) jz4.o) * floatValue)) > p) {
                    int round2 = Math.round((p * 0.5f) / floatValue);
                    i2 = ((Integer) tgc.f(Integer.valueOf(Math.round(((rectF.top + rectF.bottom) * ((float) jz4.o)) / 2.0f)), Integer.valueOf(round2), Integer.valueOf(jz4.o - round2))).intValue();
                } else {
                    i2 = jz4.o / 2;
                }
                this.l = (float) i;
                this.m = (float) i2;
                this.n = floatValue;
                StringBuilder sb = new StringBuilder("calculateTarget, mTargetScale = ");
                zl2.a(sb, this.n, ", minScale =  ", min, ", maxScale = ");
                sb.append(max);
                sb.append(", srcScale = ");
                sb.append(min2);
                kg8.d("CropView", sb.toString());
            }
        }

        public final void e() {
            float f;
            jz4 jz4 = jz4.this;
            this.f = ((float) jz4.n) / 2.0f;
            this.g = ((float) jz4.o) / 2.0f;
            d(jz4.y.m);
            if (jz4.n <= 0 || jz4.o <= 0) {
                f = 1.0f;
            } else {
                f = Math.min(((float) jz4.s()) / ((float) jz4.n), ((float) jz4.p()) / ((float) jz4.o));
            }
            this.h = f;
        }

        public final void f(RectF rectF, RectF rectF2) {
            jz4 jz4 = jz4.this;
            float s = ((float) jz4.s()) * 0.5f;
            float p = ((float) jz4.p()) * 0.5f;
            float f = this.f;
            float f2 = this.g;
            float f3 = this.h;
            float f4 = rectF.left;
            float f5 = (float) jz4.n;
            float f6 = rectF.top;
            float f7 = (float) jz4.o;
            rectF2.set((((f4 * f5) - f) * f3) + s, (((f6 * f7) - f2) * f3) + p, (((rectF.right * f5) - f) * f3) + s, (((rectF.bottom * f7) - f2) * f3) + p);
        }

        public final void g(RectF rectF) {
            jz4 jz4 = jz4.this;
            b bVar = jz4.m;
            RectF rectF2 = new RectF();
            bVar.f(rectF, rectF2);
            int s = jz4.s();
            int p = jz4.p();
            float width = rectF2.width() / ((float) s);
            float height = rectF2.height() / ((float) p);
            if (width < 0.4f || width >= 0.8f || height < 0.4f || height >= 0.8f || rectF2.left < 64.0f || rectF2.right >= ((float) (s - 64)) || rectF2.top < 64.0f || rectF2.bottom >= ((float) (p - 64))) {
                this.i = this.f;
                this.j = this.g;
                this.k = this.h;
                d(rectF);
                this.f6952a = -1;
                return;
            }
            kg8.e("CropView", String.format("startParkingAnimation, wr: %f, hr: %f, width: %d, height: %d, d: %d, RectF: %s", Float.valueOf(width), Float.valueOf(height), Integer.valueOf(s), Integer.valueOf(p), 64, rectF2), null);
        }
    }

    /* compiled from: CropView.java */
    /* loaded from: classes10.dex */
    public class c extends Thread {

        /* renamed from: a  reason: collision with root package name */
        public final FaceDetector.Face[] f6097a = new FaceDetector.Face[3];
        public final Bitmap b;
        public int c;

        public c(Bitmap bitmap) {
            this.b = bitmap;
            setName("face-detect");
        }

        public final RectF a(FaceDetector.Face face) {
            float f;
            PointF pointF = new PointF();
            face.getMidPoint(pointF);
            Bitmap bitmap = this.b;
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            float eyesDistance = face.eyesDistance() * 2.0f;
            float f2 = jz4.this.v;
            int i = (f2 > -1.0f ? 1 : (f2 == -1.0f ? 0 : -1));
            if (i == 0) {
                f = eyesDistance;
            } else if (f2 > 1.0f) {
                f = eyesDistance;
                eyesDistance *= f2;
            } else {
                f = eyesDistance / f2;
            }
            float f3 = pointF.x;
            float f4 = pointF.y;
            RectF rectF = new RectF(f3 - eyesDistance, f4 - f, f3 + eyesDistance, f4 + f);
            float f5 = (float) width;
            float f6 = (float) height;
            rectF.intersect(0.0f, 0.0f, f5, f6);
            if (i != 0) {
                if (rectF.width() / rectF.height() > f2) {
                    float height2 = rectF.height() * f2;
                    float f7 = ((rectF.left + rectF.right) - height2) * 0.5f;
                    rectF.left = f7;
                    rectF.right = f7 + height2;
                } else {
                    float width2 = rectF.width() / f2;
                    float f8 = ((rectF.top + rectF.bottom) - width2) * 0.5f;
                    rectF.top = f8;
                    rectF.bottom = f8 + width2;
                }
            }
            rectF.left /= f5;
            rectF.right /= f5;
            rectF.top /= f6;
            rectF.bottom /= f6;
            return rectF;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Bitmap bitmap = this.b;
            this.c = new FaceDetector(bitmap.getWidth(), bitmap.getHeight(), 3).findFaces(bitmap, this.f6097a);
            a aVar = jz4.this.w;
            aVar.sendMessage(aVar.obtainMessage(1, this));
        }
    }

    /* compiled from: CropView.java */
    /* loaded from: classes10.dex */
    public class d extends hg8 {
        public final ArrayList<RectF> m = new ArrayList<>();
        public final RectF n = new RectF();
        public int o = -1;

        public d() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
            if (r11 != 3) goto L_0x0072;
         */
        @Override // com.oplus.aiunit.vision.hg8
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean C(android.view.MotionEvent r11) {
            /*
                r10 = this;
                float r0 = r11.getX()
                float r1 = r11.getY()
                int r11 = r11.getAction()
                java.util.ArrayList<android.graphics.RectF> r2 = r10.m
                r3 = 0
                com.oplus.aiunit.vision.jz4 r4 = com.oplus.aiunit.vision.jz4.this
                r5 = -1
                r6 = 1
                if (r11 == 0) goto L_0x004a
                if (r11 == r6) goto L_0x001e
                r7 = 2
                if (r11 == r7) goto L_0x004a
                r0 = 3
                if (r11 == r0) goto L_0x001e
                goto L_0x0072
            L_0x001e:
                int r11 = r10.o
                if (r11 != r5) goto L_0x0023
                goto L_0x0028
            L_0x0023:
                r10.o = r5
                r10.t()
            L_0x0028:
                if (r11 == r5) goto L_0x0072
                com.oplus.aiunit.vision.jz4$e r0 = r4.y
                java.lang.Object r11 = r2.get(r11)
                android.graphics.RectF r11 = (android.graphics.RectF) r11
                android.graphics.RectF r1 = r0.m
                r1.set(r11)
                com.oplus.aiunit.vision.jz4 r1 = com.oplus.aiunit.vision.jz4.this
                com.oplus.aiunit.vision.jz4$b r1 = r1.m
                r1.g(r11)
                r0.t()
                com.oplus.aiunit.vision.jz4$e r11 = r4.y
                r11.K(r3)
                r10.K(r6)
                goto L_0x0072
            L_0x004a:
                int r11 = r2.size()
            L_0x004e:
                if (r3 >= r11) goto L_0x0068
                com.oplus.aiunit.vision.jz4$b r7 = r4.m
                java.lang.Object r8 = r2.get(r3)
                android.graphics.RectF r8 = (android.graphics.RectF) r8
                android.graphics.RectF r9 = r10.n
                r7.f(r8, r9)
                boolean r7 = r9.contains(r0, r1)
                if (r7 == 0) goto L_0x0065
                r5 = r3
                goto L_0x0068
            L_0x0065:
                int r3 = r3 + 1
                goto L_0x004e
            L_0x0068:
                int r11 = r10.o
                if (r11 != r5) goto L_0x006d
                goto L_0x0072
            L_0x006d:
                r10.o = r5
                r10.t()
            L_0x0072:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jz4.d.C(android.view.MotionEvent):boolean");
        }

        @Override // com.oplus.aiunit.vision.hg8
        public final void H(uf8 uf8) {
            jz4 jz4;
            ArrayList<RectF> arrayList = this.m;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                jz4 = jz4.this;
                if (i >= size) {
                    break;
                }
                b bVar = jz4.m;
                RectF rectF = this.n;
                bVar.f(arrayList.get(i), rectF);
                uf8.L(rectF.left, rectF.top, rectF.width(), rectF.height(), 0);
                uf8.G(rectF.left, rectF.top, rectF.width(), rectF.height(), jz4.C);
                i++;
            }
            if (this.o != -1) {
                uf8.L(0.0f, 0.0f, (float) s(), (float) p(), jz4.s);
            }
        }
    }

    /* compiled from: CropView.java */
    /* loaded from: classes10.dex */
    public class e extends hg8 {
        public final cyi p;
        public final cyi q;
        public final cyi r;
        public final cyi s;
        public final cyi t;
        public final cyi u;
        public float w;
        public float x;
        public final RectF m = new RectF(0.25f, 0.25f, 0.75f, 0.75f);
        public final RectF n = new RectF();
        public final PointF o = new PointF();
        public int v = 0;

        public e() {
            this.p = new cyi(jz4.this.A.v0(), R$drawable.picture_crop_arrow_land);
            q8h q8h = jz4.this.A;
            this.q = new cyi(q8h.v0(), R$drawable.picture_crop_arrow_port);
            this.r = new cyi(q8h.v0(), R$drawable.picture_crop_left_top);
            this.s = new cyi(q8h.v0(), R$drawable.picture_crop_right_top);
            this.t = new cyi(q8h.v0(), R$drawable.picture_crop_left_bottom);
            this.u = new cyi(q8h.v0(), R$drawable.picture_crop_right_bottom);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:7:0x0015, code lost:
            if (r0 != 3) goto L_0x02bd;
         */
        @Override // com.oplus.aiunit.vision.hg8
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean C(android.view.MotionEvent r15) {
            /*
            // Method dump skipped, instructions count: 1018
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jz4.e.C(android.view.MotionEvent):boolean");
        }

        @Override // com.oplus.aiunit.vision.hg8
        public final void H(uf8 uf8) {
            jz4 jz4 = jz4.this;
            b bVar = jz4.m;
            RectF rectF = this.m;
            RectF rectF2 = this.n;
            bVar.f(rectF, rectF2);
            uf8.L(0.0f, 0.0f, rectF2.left, (float) p(), jz4.p);
            uf8.L(rectF2.right, 0.0f, ((float) s()) - rectF2.right, (float) p(), jz4.p);
            uf8.L(rectF2.left, 0.0f, rectF2.width(), rectF2.top, jz4.p);
            uf8.L(rectF2.left, rectF2.bottom, rectF2.width(), ((float) p()) - rectF2.bottom, jz4.p);
            int i = jz4.r;
            nf8 nf8 = jz4.B;
            nf8.b = i;
            int i2 = jz4.q;
            nf8.f7576a = (float) i2;
            double d = ((double) i2) / 2.0d;
            uf8.B((float) Math.round(rectF2.left), (float) Math.round(((double) rectF2.top) + d), (float) Math.round(rectF2.right), (float) Math.round(((double) rectF2.top) + d), jz4.B);
            uf8.B((float) Math.round(((double) rectF2.left) + d), (float) Math.round(rectF2.top), (float) Math.round(((double) rectF2.left) + d), (float) Math.round(rectF2.bottom), jz4.B);
            uf8.B((float) Math.round(rectF2.left), (float) Math.round(((double) rectF2.bottom) - d), (float) Math.round(rectF2.right), (float) Math.round(((double) rectF2.bottom) - d), jz4.B);
            uf8.B((float) Math.round(((double) rectF2.right) - d), (float) Math.round(rectF2.top), (float) Math.round(((double) rectF2.right) - d), (float) Math.round(rectF2.bottom), jz4.B);
            float f = (rectF2.top + rectF2.bottom) / 2.0f;
            float f2 = rectF2.left;
            float f3 = rectF2.right;
            float f4 = (f2 + f3) / 2.0f;
            cyi cyi = this.q;
            cyi.k(Math.round(f3 - ((float) cyi.getWidth())), Math.round(f - ((float) (cyi.getHeight() >> 1))), uf8);
            cyi.k(Math.round(rectF2.left), Math.round(f - ((float) (cyi.getHeight() >> 1))), uf8);
            cyi cyi2 = this.p;
            cyi2.k(Math.round(f4 - ((float) (cyi2.getWidth() >> 1))), Math.round(rectF2.top), uf8);
            cyi2.k(Math.round(f4 - ((float) (cyi2.getWidth() >> 1))), Math.round(rectF2.bottom - ((float) cyi2.getHeight())), uf8);
            this.r.k(Math.round(rectF2.left), Math.round(rectF2.top), uf8);
            cyi cyi3 = this.t;
            cyi3.k(Math.round(rectF2.left), Math.round(rectF2.bottom - ((float) cyi3.getHeight())), uf8);
            cyi cyi4 = this.s;
            cyi4.k(Math.round(rectF2.right - ((float) cyi4.getWidth())), Math.round(rectF2.top), uf8);
            cyi cyi5 = this.u;
            cyi5.k(Math.round(rectF2.right - ((float) cyi4.getWidth())), Math.round(rectF2.bottom - ((float) cyi5.getHeight())), uf8);
        }

        public final void M() {
            float f;
            float f2;
            jz4 jz4 = jz4.this;
            jz4.getClass();
            boolean z = jz4.u;
            RectF rectF = this.m;
            if (z) {
                rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
                return;
            }
            float f3 = jz4.v;
            if (f3 == -1.0f) {
                f = 1.0f;
            } else {
                f = (f3 * ((float) jz4.o)) / ((float) jz4.n);
            }
            float f4 = 0.3f;
            if (f > 1.0f) {
                f2 = 0.3f / f;
            } else {
                f2 = 0.3f;
                f4 = f * 0.3f;
            }
            rectF.set(0.5f - f4, 0.5f - f2, f4 + 0.5f, f2 + 0.5f);
        }
    }

    public jz4(q8h q8h) {
        int i;
        nf8 nf8 = new nf8();
        this.B = nf8;
        nf8 nf82 = new nf8();
        this.C = nf82;
        Resources resources = q8h.getResources();
        if (bq4.e("feature_is_support_hassel_device", false, 6)) {
            i = R$color.base_editor_theme_color_hassel_device;
        } else {
            i = R$color.base_editor_theme_color;
        }
        int color = resources.getColor(i, null);
        this.A = q8h;
        o8m o8m = new o8m(q8h);
        this.z = o8m;
        d dVar = new d();
        this.x = dVar;
        e eVar = new e();
        this.y = eVar;
        a(o8m);
        a(dVar);
        a(eVar);
        eVar.K(1);
        nf8.b = color;
        nf8.f7576a = 3.0f;
        nf82.b = 0;
        nf82.f7576a = 3.0f;
        this.w = new a(q8h.e1());
        this.p = resources.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_sixty_percent_black, null);
        this.s = resources.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_forty_percent_black, null);
        this.t = resources.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_crop_image_background_color, null);
        this.r = resources.getColor(com.oplus.gallery.photoeditor.R$color.picture_crop_image_stroke_color, null);
        this.q = resources.getDimensionPixelSize(R$dimen.picture_crop_image_stroke_width);
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final void G(uf8 uf8) {
        b bVar = this.m;
        if (bVar.a(t28.f10190a)) {
            t();
        }
        float f = bVar.f;
        float f2 = bVar.g;
        float f3 = bVar.h;
        float f4 = ((float) this.n) - f;
        float f5 = ((float) this.o) - f2;
        o8m o8m = this.z;
        int i = this.D;
        if (i == 0) {
            o8m.a0(f, f2, f3, f3, 0);
        } else if (i == 90) {
            o8m.a0(f2, f4, f3, f3, 90);
        } else if (i == 180) {
            o8m.a0(f4, f5, f3, f3, 180);
        } else if (i == 270) {
            o8m.a0(f5, f, f3, f3, 270);
        } else {
            throw new IllegalArgumentException(String.valueOf(i));
        }
        super.G(uf8);
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final void H(uf8 uf8) {
        uf8.V(this.t);
        uf8.t();
    }

    public final void M(Bitmap bitmap) {
        Bitmap bitmap2;
        int i = this.D;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float sqrt = (float) Math.sqrt((double) (120000.0f / ((float) (width * height))));
        if (((i / 90) & 1) == 0) {
            float f = (float) width;
            int round = Math.round(f * sqrt) & -2;
            float f2 = (float) height;
            int round2 = Math.round(sqrt * f2);
            bitmap2 = Bitmap.createBitmap(round, round2, Bitmap.Config.RGB_565);
            Canvas canvas = new Canvas(bitmap2);
            canvas.rotate((float) i, (float) (round >> 1), (float) (round2 >> 1));
            canvas.scale(((float) round) / f, ((float) round2) / f2);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(2));
        } else {
            float f3 = (float) height;
            int round3 = Math.round(f3 * sqrt) & -2;
            float f4 = (float) width;
            int round4 = Math.round(sqrt * f4);
            bitmap2 = Bitmap.createBitmap(round3, round4, Bitmap.Config.RGB_565);
            Canvas canvas2 = new Canvas(bitmap2);
            int i2 = round3 >> 1;
            int i3 = round4 >> 1;
            canvas2.translate((float) i2, (float) i3);
            canvas2.rotate((float) i);
            canvas2.translate((float) (-i3), (float) (-i2));
            canvas2.scale(((float) round3) / f3, ((float) round4) / f4);
            canvas2.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(2));
        }
        new c(bitmap2).start();
    }

    public final void N() {
        o8m o8m = this.z;
        o8m.R = true;
        o8m.O();
        int size = o8m.s.size();
        for (int i = 0; i < size; i++) {
            o8m.s.valueAt(i).o();
        }
        synchronized (o8m) {
            o8m.s.clear();
        }
        o8m.y.set(0, 0, 0, 0);
        synchronized (o8m) {
            o8m.u.a();
            o8m.v.a();
            for (o8m.b b2 = o8m.t.b(); b2 != null; b2 = o8m.t.b()) {
                b2.o();
            }
        }
        o8m.o = null;
    }

    public final void O() {
        boolean z;
        StringBuilder sb = new StringBuilder("<TileImageView> mTileDecoderNum = ");
        o8m o8m = this.z;
        int i = o8m.S;
        egj egj = null;
        d3c.a(sb, i, "TileImageView", null);
        if (o8m.T != null) {
            o8m.O();
        }
        int i2 = m8h.f7080a;
        boolean z2 = !((Boolean) ps7.Z.getValue()).booleanValue();
        o8m.T = new ArrayList<>();
        for (int i3 = 0; i3 < i; i3++) {
            if (i3 == 0) {
                z = false;
            } else {
                z = z2;
            }
            o8m.c cVar = new o8m.c(z);
            cVar.setName("TileDecoder-" + i3);
            cVar.start();
            kg8.e("TileImageView", "<TileImageView> create Thread-" + i3 + ", id = " + cVar.getId(), null);
            o8m.T.add(cVar);
        }
        o8m.Z();
        if (o8m.R) {
            o8m.U(o8m.D, o8m.E, o8m.p, o8m.r);
            o8m.R = false;
            o8m.a aVar = o8m.F;
            if (aVar != null) {
                egj = aVar.d();
            }
            o8m.o = egj;
        }
    }

    public final void P(o8m.a aVar, int i) {
        if (((i / 90) & 1) != 0) {
            this.n = aVar.a();
            this.o = aVar.b();
        } else {
            this.n = aVar.b();
            this.o = aVar.a();
        }
        this.D = i;
        o8m o8m = this.z;
        o8m.F = aVar;
        if (aVar instanceof ukg) {
            ((ukg) aVar).getMediaItem();
        }
        synchronized (o8m) {
            o8m.v.a();
            o8m.u.a();
            int size = o8m.s.size();
            for (int i2 = 0; i2 < size; i2++) {
                o8m.Y(o8m.s.valueAt(i2));
            }
            o8m.s.clear();
        }
        o8m.a aVar2 = o8m.F;
        if (aVar2 == null) {
            o8m.o = null;
            o8m.m = 0;
            o8m.n = 0;
            o8m.B = 0;
            o8m.C = -1;
        } else {
            o8m.o = aVar2.d();
            o8m.m = o8m.F.b();
            o8m.n = o8m.F.a();
            o8m.B = o8m.F.f();
            o8m.C = -1;
        }
        o8m.Z();
        o8m.U(o8m.D, o8m.E, o8m.p, o8m.r);
        o8m.t();
        this.m.e();
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final void z(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        this.x.u(0, 0, i5, i6);
        e eVar = this.y;
        eVar.u(0, 0, i5, i6);
        this.z.u(0, 0, i5, i6);
        if (this.o != -1) {
            b bVar = this.m;
            bVar.e();
            if (eVar.r() == 0) {
                bVar.d(eVar.m);
                bVar.f6952a = -2;
                float f = bVar.l;
                bVar.i = f;
                bVar.f = f;
                float f2 = bVar.m;
                bVar.j = f2;
                bVar.g = f2;
                float f3 = bVar.n;
                bVar.k = f3;
                bVar.h = f3;
            }
        }
    }
}
