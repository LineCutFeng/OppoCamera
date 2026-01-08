package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.f8d;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.kac;
import com.oplus.aiunit.vision.kw5;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.MeicamRegionInfo;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.widget.base.IntercepableBaseView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class EditorMaskEditRectView extends IntercepableBaseView {
    public final int b;
    public final float c;
    public a d;
    public final Path e;
    public final Path f;
    public final Paint g;
    public kac.a h;
    public PointF i;
    public PointF j;
    public final PointF[] k;
    public boolean l;
    public boolean m;
    public int n;
    public final Drawable o;
    public final Drawable p;
    public final Drawable q;
    public final Drawable r;
    public int s;
    public float t;

    /* loaded from: classes11.dex */
    public interface a {
    }

    public EditorMaskEditRectView(Context context) {
        this(context, null);
    }

    public final void a(kac.a aVar, ArrayList arrayList, int[] iArr) {
        float f;
        float f2;
        this.h = aVar;
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr2);
        PointF pointF = aVar.j;
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        this.i = pointF2;
        float f3 = (float) ((iArr[0] - iArr2[0]) - 1);
        float f4 = (float) ((iArr[1] - iArr2[1]) + 1);
        pointF2.offset(f3, f4);
        Path path = this.f;
        path.reset();
        PointF pointF3 = this.i;
        float f5 = pointF3.x;
        float f6 = pointF3.y;
        float f7 = this.c;
        float f8 = 4.0f * f7;
        path.addCircle(f5, f6, f8, Path.Direction.CCW);
        Path path2 = this.e;
        path2.reset();
        PointF pointF4 = (PointF) arrayList.get(arrayList.size() - 3);
        path2.moveTo(pointF4.x, pointF4.y);
        PointF pointF5 = (PointF) arrayList.get(arrayList.size() - 1);
        Iterator it = arrayList.iterator();
        PointF pointF6 = null;
        while (it.hasNext()) {
            PointF pointF7 = (PointF) it.next();
            if (pointF5 == null) {
                pointF5 = pointF7;
            } else if (pointF6 == null) {
                pointF6 = pointF7;
            } else {
                path2.cubicTo(pointF5.x, pointF5.y, pointF7.x, pointF7.y, pointF6.x, pointF6.y);
                pointF5 = null;
                pointF6 = null;
            }
        }
        path2.close();
        path2.offset(f3, f4);
        float f9 = 18.0f * f7;
        float f10 = f7 * 6.5f;
        int i = this.s;
        if (i == 5) {
            float min = Math.min(aVar.e / 296.0f, aVar.f / 271.0f);
            f = Math.max(f8, (296.0f * min) / 2.0f);
            f2 = Math.max(f8, (min * 271.0f) / 2.0f);
        } else if (i == 6) {
            float min2 = Math.min(aVar.e / 282.0f, aVar.f / 270.0f);
            f = Math.max(f8, (282.0f * min2) / 2.0f);
            f2 = Math.max(f8, (min2 * 270.0f) / 2.0f);
        } else {
            f = Math.max(f8, aVar.e / 2.0f);
            f2 = Math.max(f8, aVar.f / 2.0f);
        }
        float f11 = f9 / 2.0f;
        int i2 = (int) (-f11);
        float f12 = f9 + f2 + f10;
        int i3 = (int) f11;
        float f13 = f2 + f10;
        this.q.setBounds(i2, (int) (-f12), i3, (int) (-f13));
        this.r.setBounds((int) (f + f10), i2, (int) (f9 + f + f10), i3);
        float f14 = this.t;
        kac.a aVar2 = this.h;
        float max = (f14 / Math.max(aVar2.c, aVar2.d)) * f9 * 2.0f;
        this.p.setBounds(i2, (int) (f13 + max), i3, (int) (f12 + max));
        float f15 = f8 + f10;
        float max2 = (aVar.i * f9) + Math.max(f15, f);
        float max3 = (aVar.i * f9) + Math.max(f15, f2);
        this.o.setBounds((int) (-(max2 + f9)), (int) (-(f9 + max3)), (int) (-max2), (int) (-max3));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s != -1) {
            canvas.save();
            canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            Path path = this.f;
            Paint paint = this.g;
            canvas.drawPath(path, paint);
            if (this.s == 1) {
                canvas.clipOutPath(path);
            }
            canvas.drawPath(this.e, paint);
            PointF pointF = this.i;
            canvas.translate(pointF.x, pointF.y);
            canvas.rotate(this.h.g);
            int i = this.s;
            Drawable drawable = this.p;
            if (i == 1) {
                drawable.draw(canvas);
            } else if (i == 2) {
                drawable.draw(canvas);
            } else {
                Drawable drawable2 = this.r;
                Drawable drawable3 = this.q;
                if (i == 3) {
                    drawable.draw(canvas);
                    drawable3.draw(canvas);
                    drawable2.draw(canvas);
                } else if (i == 4) {
                    this.o.draw(canvas);
                    drawable.draw(canvas);
                    drawable3.draw(canvas);
                    drawable2.draw(canvas);
                } else if (i == 5) {
                    drawable.draw(canvas);
                } else if (i == 6) {
                    drawable.draw(canvas);
                }
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        float f2;
        float f3;
        float f4;
        BaseVideoClipEffect baseVideoClipEffect;
        float f5;
        float f6;
        BaseVideoClipEffect baseVideoClipEffect2;
        BaseVideoClipEffect baseVideoClipEffect3;
        if (this.f15909a || !isEnabled() || this.d == null || this.s == -1) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i = 4;
        float f7 = this.c;
        if (actionMasked != 0) {
            PointF[] pointFArr = this.k;
            if (actionMasked == 2) {
                int pointerCount = motionEvent.getPointerCount();
                if (pointerCount == 1) {
                    PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
                    if (this.l) {
                        if (this.m) {
                            int i2 = this.n;
                            if (i2 == 1) {
                                double d = (double) ((float) ((((double) this.h.h) * 3.141592653589793d) / 180.0d));
                                float cos = (float) Math.cos(d);
                                float sin = (float) Math.sin(d);
                                float f8 = pointF.x;
                                PointF pointF2 = this.j;
                                float f9 = f8 - pointF2.x;
                                float f10 = pointF.y - pointF2.y;
                                float f11 = f10 * sin;
                                float f12 = (f10 * cos) - (f9 * sin);
                                a aVar = this.d;
                                kac.a aVar2 = this.h;
                                float f13 = (f11 + (f9 * cos)) / aVar2.c;
                                float f14 = f12 / aVar2.d;
                                EditorPreviewView editorPreviewView = EditorPreviewView.this;
                                ipa ipa = editorPreviewView.s;
                                if (ipa == null) {
                                    baseVideoClipEffect = null;
                                } else {
                                    baseVideoClipEffect = ipa.X0("Mask Generator");
                                }
                                MeicamRegionInfo b = EditorPreviewView.b(baseVideoClipEffect);
                                if (b != null) {
                                    float min = Math.min(0.5f, Math.max(-0.5f, b.getHorizontalTranslationRatio() + f13));
                                    float min2 = Math.min(0.5f, Math.max(-0.5f, b.getVerticalTranslationRatio() + f14));
                                    b.setHorizontalTranslationRatio(min);
                                    b.mHorizontalTranslationRelative = min;
                                    b.setVerticalTranslationRatio(min2);
                                    b.mVerticalTranslationRelative = min2;
                                    if (editorPreviewView.e.getVisibility() == 0) {
                                        editorPreviewView.i(editorPreviewView.s);
                                    }
                                    baseVideoClipEffect.getSatisticsMaps().put("extra_mask_translate", "1");
                                }
                            } else if (i2 == 2) {
                                int i3 = this.s;
                                if (i3 == 3 || i3 == 4) {
                                    double d2 = (double) ((float) ((((double) this.h.g) * 3.141592653589793d) / 180.0d));
                                    float cos2 = (float) Math.cos(d2);
                                    float f15 = pointF.x;
                                    PointF pointF3 = this.j;
                                    float a2 = f8d.a(pointF3.y, pointF.y, (float) Math.sin(d2), (f15 - pointF3.x) * cos2);
                                    kac.a aVar3 = this.h;
                                    float min3 = Math.min(aVar3.c / 2.0f, aVar3.d / 2.0f);
                                    if (min3 > 0.0f) {
                                        kac.a aVar4 = this.h;
                                        float f16 = aVar4.e / min3;
                                        float f17 = aVar4.f / min3;
                                        if (min3 > 0.0f) {
                                            f5 = (a2 * 2.0f) / min3;
                                        } else {
                                            f5 = 0.0f;
                                        }
                                        ((EditorPreviewView.b) this.d).a(Math.max(0.0f, f16 + f5), f17, 0.0f, 1);
                                    }
                                }
                            } else if (i2 == 3) {
                                int i4 = this.s;
                                if (i4 == 3 || i4 == 4) {
                                    double d3 = (double) ((float) ((((double) this.h.g) * 3.141592653589793d) / 180.0d));
                                    float cos3 = (float) Math.cos(d3);
                                    float f18 = pointF.x;
                                    PointF pointF4 = this.j;
                                    float a3 = kw5.a(pointF4.y, pointF.y, cos3, (f18 - pointF4.x) * ((float) Math.sin(d3)));
                                    kac.a aVar5 = this.h;
                                    float min4 = Math.min(aVar5.c / 2.0f, aVar5.d / 2.0f);
                                    if (min4 > 0.0f) {
                                        kac.a aVar6 = this.h;
                                        float f19 = aVar6.e / min4;
                                        float f20 = aVar6.f / min4;
                                        if (min4 > 0.0f) {
                                            f6 = (a3 * 2.0f) / min4;
                                        } else {
                                            f6 = 0.0f;
                                        }
                                        ((EditorPreviewView.b) this.d).a(f19, Math.max(0.0f, f20 + f6), 0.0f, 2);
                                    }
                                }
                            } else if (i2 != 4) {
                                if (i2 == 5) {
                                    double d4 = (double) ((float) ((((double) this.h.g) * 3.141592653589793d) / 180.0d));
                                    float cos4 = (float) Math.cos(d4);
                                    float sin2 = (float) Math.sin(d4);
                                    float f21 = pointF.x;
                                    PointF pointF5 = this.j;
                                    float a4 = kw5.a(pointF5.y, pointF.y, cos4, (f21 - pointF5.x) * sin2);
                                    float f22 = f7 * 18.0f * 2.0f;
                                    if (f22 > 0.0f) {
                                        kac.a aVar7 = this.h;
                                        float max = Math.max(aVar7.c, aVar7.d);
                                        float max2 = Math.max(0.0f, Math.min(max, this.t - ((a4 / f22) * max)));
                                        EditorPreviewView editorPreviewView2 = EditorPreviewView.this;
                                        ipa ipa2 = editorPreviewView2.s;
                                        if (ipa2 == null) {
                                            baseVideoClipEffect3 = null;
                                        } else {
                                            baseVideoClipEffect3 = ipa2.X0("Mask Generator");
                                        }
                                        if (EditorPreviewView.b(baseVideoClipEffect3) != null) {
                                            baseVideoClipEffect3.setRegionalFeatherWidth(max2);
                                            if (editorPreviewView2.e.getVisibility() == 0) {
                                                editorPreviewView2.i(editorPreviewView2.s);
                                            }
                                            baseVideoClipEffect3.getSatisticsMaps().put("extra_mask_blur", "1");
                                        }
                                    }
                                }
                            } else if (this.s == 4) {
                                double d5 = (double) ((float) ((((double) (this.h.g - 45.0f)) * 3.141592653589793d) / 180.0d));
                                float cos5 = (float) Math.cos(d5);
                                float sin3 = (float) Math.sin(d5);
                                float f23 = pointF.x;
                                PointF pointF6 = this.j;
                                float a5 = kw5.a(pointF6.y, pointF.y, cos5, (f23 - pointF6.x) * sin3);
                                float f24 = f7 * 18.0f * 1.414f;
                                if (f24 > 0.0f) {
                                    a aVar8 = this.d;
                                    float max3 = Math.max(0.0f, Math.min(1.0f, (a5 / f24) + this.h.i));
                                    EditorPreviewView editorPreviewView3 = EditorPreviewView.this;
                                    ipa ipa3 = editorPreviewView3.s;
                                    if (ipa3 == null) {
                                        baseVideoClipEffect2 = null;
                                    } else {
                                        baseVideoClipEffect2 = ipa3.X0("Mask Generator");
                                    }
                                    MeicamRegionInfo b2 = EditorPreviewView.b(baseVideoClipEffect2);
                                    if (b2 != null) {
                                        b2.setCornerRatio(Math.max(0.0f, Math.min(1.0f, max3)));
                                        if (editorPreviewView3.e.getVisibility() == 0) {
                                            editorPreviewView3.i(editorPreviewView3.s);
                                        }
                                        baseVideoClipEffect2.getSatisticsMaps().put("extra_mask_corner", "1");
                                    }
                                }
                            }
                            this.j = pointF;
                        } else {
                            float abs = Math.abs(this.j.x - pointF.x);
                            float f25 = (float) this.b;
                            if (abs > f25 || Math.abs(this.j.y - pointF.y) > f25) {
                                this.m = true;
                                this.j = pointF;
                            }
                        }
                    }
                } else {
                    float f26 = 1.0f;
                    if (pointerCount == 2) {
                        PointF pointF7 = new PointF(motionEvent.getX(0), motionEvent.getY(0));
                        PointF pointF8 = new PointF(motionEvent.getX(1), motionEvent.getY(1));
                        PointF pointF9 = pointFArr[1];
                        float f27 = pointF9.y;
                        PointF pointF10 = pointFArr[0];
                        float degrees = (float) Math.toDegrees(Math.atan2((double) (f27 - pointF10.y), (double) (pointF10.x - pointF9.x)));
                        float degrees2 = (float) Math.toDegrees(Math.atan2((double) (pointF8.y - pointF7.y), (double) (pointF7.x - pointF8.x)));
                        if (this.s != 1) {
                            PointF pointF11 = pointFArr[1];
                            float f28 = pointF11.x;
                            PointF pointF12 = pointFArr[0];
                            float f29 = f28 - pointF12.x;
                            float f30 = pointF11.y - pointF12.y;
                            float sqrt = (float) Math.sqrt((double) ((f30 * f30) + (f29 * f29)));
                            float f31 = pointF8.x - pointF7.x;
                            float f32 = pointF8.y - pointF7.y;
                            f26 = ((float) Math.sqrt((double) ((f32 * f32) + (f31 * f31)))) / sqrt;
                        }
                        kac.a aVar9 = this.h;
                        float min5 = Math.min(aVar9.c / 2.0f, aVar9.d / 2.0f);
                        if (min5 > 0.0f) {
                            kac.a aVar10 = this.h;
                            ((EditorPreviewView.b) this.d).a((aVar10.e / min5) * f26, (aVar10.f / min5) * f26, degrees - degrees2, 3);
                            pointFArr[0] = pointF7;
                            pointFArr[1] = pointF8;
                        }
                    }
                }
            } else if (actionMasked == 5) {
                this.m = true;
                this.l = false;
                if (motionEvent.getPointerCount() == 2) {
                    pointFArr[0] = new PointF(motionEvent.getX(0), motionEvent.getY(0));
                    pointFArr[1] = new PointF(motionEvent.getX(1), motionEvent.getY(1));
                }
            }
        } else {
            this.m = false;
            this.l = true;
            this.j = new PointF(motionEvent.getX(), motionEvent.getY());
            double d6 = (double) ((float) ((((double) this.h.g) * 3.141592653589793d) / 180.0d));
            float cos6 = (float) Math.cos(d6);
            float sin4 = (float) Math.sin(d6);
            PointF pointF13 = this.j;
            float f33 = pointF13.x;
            PointF pointF14 = this.i;
            float f34 = f33 - pointF14.x;
            float f35 = pointF14.y - pointF13.y;
            float f36 = (f34 * cos6) - (f35 * sin4);
            float f37 = (f35 * cos6) + (f34 * sin4);
            float f38 = 6.5f * f7;
            int i5 = this.s;
            float f39 = 2.1474836E9f;
            if (i5 == 1) {
                f = (f38 / 2.0f) + (f7 * 4.0f);
            } else if (i5 == 2) {
                f = (f38 / 2.0f) + Math.max(f7 * 4.0f, this.h.f / 2.0f);
            } else {
                if (i5 == 5) {
                    kac.a aVar11 = this.h;
                    float min6 = Math.min(aVar11.e / 296.0f, aVar11.f / 271.0f);
                    float f40 = f7 * 4.0f;
                    f4 = f38 / 2.0f;
                    f2 = Math.max(f40, (271.0f * min6) / 2.0f) + f4;
                    f3 = Math.max(f40, (min6 * 296.0f) / 2.0f);
                } else if (i5 == 6) {
                    kac.a aVar12 = this.h;
                    float min7 = Math.min(aVar12.e / 282.0f, aVar12.f / 270.0f);
                    float f41 = f7 * 4.0f;
                    f4 = f38 / 2.0f;
                    f2 = Math.max(f41, (270.0f * min7) / 2.0f) + f4;
                    f3 = Math.max(f41, (min7 * 282.0f) / 2.0f);
                } else {
                    float f42 = f7 * 4.0f;
                    f4 = f38 / 2.0f;
                    float max4 = Math.max(f42, this.h.e / 2.0f);
                    f2 = Math.max(f42, this.h.f / 2.0f) + f4;
                    f3 = max4;
                }
                f39 = f4 + f3;
                f = f2;
            }
            if (f37 > f) {
                if (f36 >= (-f39)) {
                    if (f36 <= f39) {
                        i = 3;
                    }
                    i = 0;
                }
                this.n = i;
            } else if (f37 < (-f)) {
                if (Math.abs(f36) <= f39) {
                    i = 5;
                    this.n = i;
                }
                i = 0;
                this.n = i;
            } else if (f36 > f39) {
                if (Math.abs(f37) <= f) {
                    i = 2;
                    this.n = i;
                }
                i = 0;
                this.n = i;
            } else {
                if (f36 >= (-f39)) {
                    i = 1;
                    this.n = i;
                }
                i = 0;
                this.n = i;
            }
        }
        return true;
    }

    public void setMaskFeatherWidth(float f) {
        this.t = f;
    }

    public void setMaskType(int i) {
        this.s = i;
    }

    public void setOnEditTouchListener(a aVar) {
        this.d = aVar;
    }

    public EditorMaskEditRectView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = new Path();
        this.f = new Path();
        this.g = new Paint();
        this.i = new PointF();
        this.j = new PointF();
        this.k = new PointF[2];
        this.b = ViewConfiguration.get(context).getScaledTouchSlop();
        float f = context.getResources().getDisplayMetrics().density;
        this.c = f;
        Paint paint = new Paint();
        this.g = paint;
        paint.setColor(getResources().getColor(R$color.color_F9BE01));
        paint.setAntiAlias(true);
        paint.setStrokeWidth(f * 1.5f);
        paint.setStyle(Paint.Style.STROKE);
        this.o = getResources().getDrawable(R$drawable.editor_mask_edit_zoom_corner);
        this.p = getResources().getDrawable(R$drawable.editor_mask_edit_zoom_feather);
        this.q = getResources().getDrawable(R$drawable.editor_mask_edit_scale_vertical);
        this.r = getResources().getDrawable(R$drawable.editor_mask_edit_scale_horizontal);
    }
}
