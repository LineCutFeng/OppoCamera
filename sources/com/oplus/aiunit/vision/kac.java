package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.util.Size;
import androidx.annotation.Nullable;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data.EditableVideoClipInfo;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.mask.MeicamEllipse2D;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.mask.MeicamMaskRegionInfo;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.mask.MeicamTransform2D;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamBackgroundStoryboard;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.MeicamRegionInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MaskHelper.java */
/* loaded from: classes11.dex */
public final class kac {

    /* compiled from: MaskHelper.java */
    /* loaded from: classes11.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public float f6246a;
        public float b;
        public float c;
        public float d;
        public float e;
        public float f;
        public float g;
        public float h;
        public float i;
        public PointF j;
        public PointF k;

        public final String toString() {
            return "RectInfo{liveWindowWidth=" + this.f6246a + ", liveWindowHeight=" + this.b + ", videoWidth=" + this.c + ", videoHeight=" + this.d + ", maskWidth=" + this.e + ", maskHeight=" + this.f + ", rotation=" + this.g + ", cornerRatio=" + this.i + ", maskCenter=" + this.j + ", videoCenter=" + this.k + '}';
        }
    }

    public static ArrayList a(ch6 ch6, a aVar) {
        int i;
        float max = Math.max(aVar.c, aVar.d) * 1000.0f;
        double d = (double) ((float) ((((double) aVar.g) * 3.141592653589793d) / 180.0d));
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        float f = aVar.d / 2.0f;
        int i2 = -1;
        if (cos < 0.0f) {
            i = -1;
        } else {
            i = 1;
        }
        PointF pointF = aVar.k;
        float f2 = pointF.y;
        PointF pointF2 = aVar.j;
        float f3 = (((float) i) * f) - (f2 - pointF2.y);
        float f4 = aVar.c / 2.0f;
        if (sin > 0.0f) {
            i2 = 1;
        }
        float max2 = Math.max((f3 * cos) + (((pointF.x - pointF2.x) + (((float) i2) * f4)) * sin), Math.min(f, f4));
        PointF pointF3 = aVar.j;
        PointF pointF4 = new PointF((sin * max2) + pointF3.x, pointF3.y - (cos * max2));
        ArrayList arrayList = new ArrayList();
        float f5 = (-max) * 0.5f;
        float f6 = -max2;
        arrayList.add(i(ch6, pointF4, f5, f6, aVar.g));
        arrayList.add(i(ch6, pointF4, f5, max2, aVar.g));
        float f7 = max * 0.5f;
        arrayList.add(i(ch6, pointF4, f7, max2, aVar.g));
        arrayList.add(i(ch6, pointF4, f7, f6, aVar.g));
        return arrayList;
    }

    public static ArrayList b(ch6 ch6, a aVar) {
        float min = Math.min(aVar.e / 296.0f, aVar.f / 271.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(i(ch6, aVar.j, -0.04600525f * min, -103.471f * min, aVar.g));
        float f = -124.378f * min;
        arrayList.add(i(ch6, aVar.j, -23.385002f * min, f, aVar.g));
        arrayList.add(i(ch6, aVar.j, 23.296997f * min, f, aVar.g));
        float f2 = -131.5f * min;
        arrayList.add(i(ch6, aVar.j, 60.382004f * min, f2, aVar.g));
        arrayList.add(i(ch6, aVar.j, 41.054993f * min, f2, aVar.g));
        arrayList.add(i(ch6, aVar.j, 106.56f * min, f2, aVar.g));
        float f3 = 144.0f * min;
        float f4 = -41.074997f * min;
        arrayList.add(i(ch6, aVar.j, f3, f4, aVar.g));
        float f5 = -91.012f * min;
        arrayList.add(i(ch6, aVar.j, f3, f5, aVar.g));
        float f6 = -20.509003f * min;
        arrayList.add(i(ch6, aVar.j, f3, f6, aVar.g));
        float f7 = 15.123993f * min;
        arrayList.add(i(ch6, aVar.j, 125.367004f * min, f7, aVar.g));
        float f8 = -0.067993164f * min;
        arrayList.add(i(ch6, aVar.j, 136.05399f * min, f8, aVar.g));
        float f9 = 36.725998f * min;
        arrayList.add(i(ch6, aVar.j, 111.62601f * min, f9, aVar.g));
        float f10 = 77.524994f * min;
        arrayList.add(i(ch6, aVar.j, 66.425f * min, f10, aVar.g));
        float f11 = 55.524994f * min;
        arrayList.add(i(ch6, aVar.j, 89.959f * min, f11, aVar.g));
        float f12 = 93.203995f * min;
        arrayList.add(i(ch6, aVar.j, 49.654007f * min, f12, aVar.g));
        arrayList.add(i(ch6, aVar.j, 0.0f * min, 131.456f * min, aVar.g));
        float f13 = 131.45999f * min;
        arrayList.add(i(ch6, aVar.j, 6.593994f * min, f13, aVar.g));
        arrayList.add(i(ch6, aVar.j, -6.723007f * min, f13, aVar.g));
        arrayList.add(i(ch6, aVar.j, -66.477f * min, f10, aVar.g));
        arrayList.add(i(ch6, aVar.j, -49.706f * min, f12, aVar.g));
        arrayList.add(i(ch6, aVar.j, -90.0f * min, f11, aVar.g));
        arrayList.add(i(ch6, aVar.j, -125.423996f * min, f7, aVar.g));
        arrayList.add(i(ch6, aVar.j, -111.626f * min, f9, aVar.g));
        arrayList.add(i(ch6, aVar.j, -136.106f * min, f8, aVar.g));
        float f14 = -144.0f * min;
        arrayList.add(i(ch6, aVar.j, f14, f4, aVar.g));
        arrayList.add(i(ch6, aVar.j, f14, f6, aVar.g));
        arrayList.add(i(ch6, aVar.j, f14, f5, aVar.g));
        arrayList.add(i(ch6, aVar.j, -60.434f * min, f2, aVar.g));
        arrayList.add(i(ch6, aVar.j, -106.586f * min, f2, aVar.g));
        arrayList.add(i(ch6, aVar.j, min * -41.127f, f2, aVar.g));
        return arrayList;
    }

    public static void c(ch6 ch6, ipa ipa, EditableVideoClipInfo editableVideoClipInfo) {
        BaseVideoClipEffect X0;
        MeicamRegionInfo meicamRegionInfo;
        if (ch6 != null && ipa != null && (X0 = ipa.X0("Mask Generator")) != null) {
            int effectPlayType = X0.getEffectPlayType();
            MeicamMaskRegionInfo regionInfo = X0.getRegionInfo();
            if (regionInfo == null) {
                if (effectPlayType == -1) {
                    X0.setRegionInfo(null);
                    return;
                }
                regionInfo = new MeicamMaskRegionInfo();
            }
            List<MeicamRegionInfo> regionInfoArray = regionInfo.getRegionInfoArray();
            if (regionInfoArray.size() == 0) {
                meicamRegionInfo = null;
            } else {
                meicamRegionInfo = regionInfoArray.get(0);
            }
            if (meicamRegionInfo == null) {
                if (effectPlayType == -1) {
                    X0.setRegionInfo(regionInfo);
                    return;
                }
                meicamRegionInfo = new MeicamRegionInfo();
            }
            a g = g(ch6, meicamRegionInfo, ipa, null, editableVideoClipInfo);
            switch (X0.getEffectPlayType()) {
                case -1:
                    meicamRegionInfo.setType(0);
                    break;
                case 1:
                    meicamRegionInfo.setType(1);
                    meicamRegionInfo.setCubicBezierPoints(a(ch6, g));
                    break;
                case 2:
                    meicamRegionInfo.setType(1);
                    meicamRegionInfo.setCubicBezierPoints(d(ch6, g));
                    break;
                case 3:
                    meicamRegionInfo.setType(3);
                    MeicamEllipse2D meicamEllipse2D = new MeicamEllipse2D();
                    meicamEllipse2D.setCenter(ch6.N(g.j));
                    meicamEllipse2D.setWidthPercent(g.e / g.f6246a);
                    meicamEllipse2D.setHeightPercent(g.f / g.b);
                    MeicamTransform2D meicamTransform2D = new MeicamTransform2D();
                    meicamTransform2D.setRotation(-g.g);
                    meicamTransform2D.setAnchor(ch6.N(g.j));
                    meicamRegionInfo.setMeicamEllipse2D(meicamEllipse2D);
                    meicamRegionInfo.setMeicamTransform2D(meicamTransform2D);
                    break;
                case 4:
                    meicamRegionInfo.setType(2);
                    meicamRegionInfo.setCubicBezierPoints(e(ch6, g));
                    break;
                case 5:
                    meicamRegionInfo.setType(2);
                    meicamRegionInfo.setCubicBezierPoints(b(ch6, g));
                    break;
                case 6:
                    meicamRegionInfo.setType(2);
                    meicamRegionInfo.setCubicBezierPoints(h(ch6, g));
                    break;
            }
            regionInfo.addRegionInfo(meicamRegionInfo);
            X0.setRegionInfo(regionInfo);
        }
    }

    public static ArrayList d(ch6 ch6, a aVar) {
        float max = Math.max(aVar.c, aVar.d) * 1000.0f;
        ArrayList arrayList = new ArrayList();
        float f = (-max) * 0.5f;
        arrayList.add(i(ch6, aVar.j, f, (-aVar.f) * 0.5f, aVar.g));
        arrayList.add(i(ch6, aVar.j, f, aVar.f * 0.5f, aVar.g));
        float f2 = max * 0.5f;
        arrayList.add(i(ch6, aVar.j, f2, aVar.f * 0.5f, aVar.g));
        arrayList.add(i(ch6, aVar.j, f2, (-aVar.f) * 0.5f, aVar.g));
        return arrayList;
    }

    public static ArrayList e(@Nullable ch6 ch6, a aVar) {
        float min = (float) ((int) (Math.min(aVar.e, aVar.f) * aVar.i * 0.5f));
        ArrayList arrayList = new ArrayList();
        PointF i = i(ch6, aVar.j, (-aVar.e) * 0.5f, ((-aVar.f) * 0.5f) + min, aVar.g);
        arrayList.add(i);
        float f = (float) ((int) (0.4387f * min));
        arrayList.add(i(ch6, aVar.j, (-aVar.e) * 0.5f, ((-aVar.f) * 0.5f) + f, aVar.g));
        arrayList.add(new PointF(i.x, i.y));
        PointF i2 = i(ch6, aVar.j, (-aVar.e) * 0.5f, (aVar.f * 0.5f) - min, aVar.g);
        arrayList.add(i2);
        arrayList.add(new PointF(i2.x, i2.y));
        arrayList.add(i(ch6, aVar.j, (-aVar.e) * 0.5f, (aVar.f * 0.5f) - f, aVar.g));
        PointF i3 = i(ch6, aVar.j, ((-aVar.e) * 0.5f) + min, aVar.f * 0.5f, aVar.g);
        arrayList.add(i3);
        arrayList.add(i(ch6, aVar.j, ((-aVar.e) * 0.5f) + f, aVar.f * 0.5f, aVar.g));
        arrayList.add(new PointF(i3.x, i3.y));
        PointF i4 = i(ch6, aVar.j, (aVar.e * 0.5f) - min, aVar.f * 0.5f, aVar.g);
        arrayList.add(i4);
        arrayList.add(new PointF(i4.x, i4.y));
        arrayList.add(i(ch6, aVar.j, (aVar.e * 0.5f) - f, aVar.f * 0.5f, aVar.g));
        PointF i5 = i(ch6, aVar.j, aVar.e * 0.5f, (aVar.f * 0.5f) - min, aVar.g);
        arrayList.add(i5);
        arrayList.add(i(ch6, aVar.j, aVar.e * 0.5f, (aVar.f * 0.5f) - f, aVar.g));
        arrayList.add(new PointF(i5.x, i5.y));
        PointF i6 = i(ch6, aVar.j, aVar.e * 0.5f, ((-aVar.f) * 0.5f) + min, aVar.g);
        arrayList.add(i6);
        arrayList.add(new PointF(i6.x, i6.y));
        arrayList.add(i(ch6, aVar.j, aVar.e * 0.5f, ((-aVar.f) * 0.5f) + f, aVar.g));
        PointF i7 = i(ch6, aVar.j, (aVar.e * 0.5f) - min, (-aVar.f) * 0.5f, aVar.g);
        arrayList.add(i7);
        arrayList.add(i(ch6, aVar.j, (aVar.e * 0.5f) - f, (-aVar.f) * 0.5f, aVar.g));
        arrayList.add(new PointF(i7.x, i7.y));
        PointF i8 = i(ch6, aVar.j, ((-aVar.e) * 0.5f) + min, (-aVar.f) * 0.5f, aVar.g);
        arrayList.add(i8);
        arrayList.add(new PointF(i8.x, i8.y));
        arrayList.add(i(ch6, aVar.j, ((-aVar.e) * 0.5f) + f, (-aVar.f) * 0.5f, aVar.g));
        return arrayList;
    }

    public static a f(ch6 ch6, MeicamRegionInfo meicamRegionInfo, ipa ipa) {
        return g(ch6, meicamRegionInfo, ipa, ipa.D(ipa), null);
    }

    public static a g(ch6 ch6, MeicamRegionInfo meicamRegionInfo, ipa ipa, BaseVideoClipEffect baseVideoClipEffect, EditableVideoClipInfo editableVideoClipInfo) {
        int i;
        int i2;
        int P = ipa.P();
        Size G = ipa.G();
        int height = ch6.t().getHeight();
        long B = ch6.B() - ipa.getInPoint();
        float j = j(baseVideoClipEffect, B, "Scale X", 1.0f);
        float j2 = j(baseVideoClipEffect, B, "Scale Y", 1.0f);
        float j3 = j(baseVideoClipEffect, B, "Rotation", 0.0f);
        float j4 = j(baseVideoClipEffect, B, "Trans X", 0.0f);
        float j5 = j(baseVideoClipEffect, B, "Trans Y", 0.0f);
        if (G == null) {
            i = 0;
            i2 = 0;
        } else if (P % 2 == 1) {
            i = G.getHeight();
            i2 = G.getWidth();
        } else {
            i = G.getWidth();
            i2 = G.getHeight();
        }
        float y = (float) ch6.y();
        float w = (float) ch6.w();
        if (height != 0) {
            float f = w / ((float) height);
            j4 *= f;
            j5 *= f;
        }
        a aVar = new a();
        float f2 = j * y;
        aVar.f6246a = f2;
        float f3 = j2 * w;
        aVar.b = f3;
        if (i == 0 || i2 == 0) {
            aVar.c = f2;
            aVar.d = f3;
        } else {
            float f4 = (float) i;
            float f5 = f4 * f3;
            float f6 = (float) i2;
            float f7 = f6 * f2;
            if (f5 > f7) {
                aVar.c = f2;
                aVar.d = f7 / f4;
            } else {
                aVar.c = f5 / f6;
                aVar.d = f3;
            }
        }
        float min = Math.min(aVar.c / 2.0f, aVar.d / 2.0f);
        aVar.e = Math.max(1.0f, meicamRegionInfo.getHorizontalScaleRatio() * min);
        aVar.f = Math.max(1.0f, meicamRegionInfo.getVerticalScaleRatio() * min);
        aVar.h = -j3;
        aVar.g = (meicamRegionInfo.getRotation() - j3) + ((float) (P * 90));
        aVar.i = meicamRegionInfo.getCornerRatio();
        aVar.k = new PointF((y * 0.5f) + j4, (w * 0.5f) - j5);
        float min2 = Math.min(0.5f, Math.max(-0.5f, meicamRegionInfo.getHorizontalTranslationRatio())) * aVar.c;
        float min3 = Math.min(0.5f, Math.max(-0.5f, meicamRegionInfo.getVerticalTranslationRatio())) * aVar.d;
        double d = (double) ((float) ((((double) aVar.h) * 3.141592653589793d) / 180.0d));
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        PointF pointF = aVar.k;
        aVar.j = new PointF(((min2 * cos) - (min3 * sin)) + pointF.x, kk.a(min3, cos, min2 * sin, pointF.y));
        return aVar;
    }

    public static ArrayList h(ch6 ch6, a aVar) {
        float min = Math.min(aVar.e / 282.0f, aVar.f / 270.0f);
        ArrayList arrayList = new ArrayList();
        PointF i = i(ch6, aVar.j, 0.0f * min, 86.321f * min, aVar.g);
        arrayList.add(i);
        arrayList.add(new PointF(i.x, i.y));
        arrayList.add(new PointF(i.x, i.y));
        float f = 131.513f * min;
        PointF i2 = i(ch6, aVar.j, -78.979996f * min, f, aVar.g);
        arrayList.add(i2);
        arrayList.add(new PointF(i2.x, i2.y));
        float f2 = 133.93399f * min;
        arrayList.add(i(ch6, aVar.j, -83.478f * min, f2, aVar.g));
        float f3 = 125.08301f * min;
        PointF i3 = i(ch6, aVar.j, -87.831f * min, f3, aVar.g);
        arrayList.add(i3);
        float f4 = 130.108f * min;
        arrayList.add(i(ch6, aVar.j, -88.743f * min, f4, aVar.g));
        arrayList.add(new PointF(i3.x, i3.y));
        float f5 = 36.003006f * min;
        PointF i4 = i(ch6, aVar.j, -69.256f * min, f5, aVar.g);
        arrayList.add(i4);
        arrayList.add(new PointF(i4.x, i4.y));
        arrayList.add(new PointF(i4.x, i4.y));
        float f6 = -25.147003f * min;
        PointF i5 = i(ch6, aVar.j, -136.643f * min, f6, aVar.g);
        arrayList.add(i5);
        arrayList.add(new PointF(i5.x, i5.y));
        float f7 = -28.676003f * min;
        arrayList.add(i(ch6, aVar.j, -140.335f * min, f7, aVar.g));
        float f8 = -35.551003f * min;
        PointF i6 = i(ch6, aVar.j, -133.263f * min, f8, aVar.g);
        arrayList.add(i6);
        float f9 = -34.865997f * min;
        arrayList.add(i(ch6, aVar.j, -138.324f * min, f9, aVar.g));
        arrayList.add(new PointF(i6.x, i6.y));
        float f10 = -45.413002f * min;
        PointF i7 = i(ch6, aVar.j, -42.803f * min, f10, aVar.g);
        arrayList.add(i7);
        arrayList.add(new PointF(i7.x, i7.y));
        arrayList.add(new PointF(i7.x, i7.y));
        float f11 = -128.398f * min;
        PointF i8 = i(ch6, aVar.j, -5.470001f * min, f11, aVar.g);
        arrayList.add(i8);
        arrayList.add(new PointF(i8.x, i8.y));
        float f12 = -133.0f * min;
        arrayList.add(i(ch6, aVar.j, -3.2539978f * min, f12, aVar.g));
        PointF i9 = i(ch6, aVar.j, 5.470001f * min, f11, aVar.g);
        arrayList.add(i9);
        arrayList.add(i(ch6, aVar.j, 3.2539978f * min, f12, aVar.g));
        arrayList.add(new PointF(i9.x, i9.y));
        PointF i10 = i(ch6, aVar.j, 42.802994f * min, f10, aVar.g);
        arrayList.add(i10);
        arrayList.add(new PointF(i10.x, i10.y));
        arrayList.add(new PointF(i10.x, i10.y));
        PointF i11 = i(ch6, aVar.j, 133.263f * min, f8, aVar.g);
        arrayList.add(i11);
        arrayList.add(new PointF(i11.x, i11.y));
        arrayList.add(i(ch6, aVar.j, 138.324f * min, f9, aVar.g));
        PointF i12 = i(ch6, aVar.j, 136.643f * min, f6, aVar.g);
        arrayList.add(i12);
        arrayList.add(i(ch6, aVar.j, 140.33499f * min, f7, aVar.g));
        arrayList.add(new PointF(i12.x, i12.y));
        PointF i13 = i(ch6, aVar.j, 69.257f * min, f5, aVar.g);
        arrayList.add(i13);
        arrayList.add(new PointF(i13.x, i13.y));
        arrayList.add(new PointF(i13.x, i13.y));
        PointF i14 = i(ch6, aVar.j, 87.83099f * min, f3, aVar.g);
        arrayList.add(i14);
        arrayList.add(new PointF(i14.x, i14.y));
        arrayList.add(i(ch6, aVar.j, 88.743f * min, f4, aVar.g));
        PointF i15 = i(ch6, aVar.j, 78.979996f * min, f, aVar.g);
        arrayList.add(i15);
        arrayList.add(i(ch6, aVar.j, min * 83.478f, f2, aVar.g));
        arrayList.add(new PointF(i15.x, i15.y));
        return arrayList;
    }

    public static PointF i(@Nullable ch6 ch6, PointF pointF, float f, float f2, float f3) {
        double d = (double) ((float) ((((double) f3) * 3.141592653589793d) / 180.0d));
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        float f4 = ((f * cos) - (f2 * sin)) + pointF.x;
        float f5 = (f2 * cos) + (f * sin) + pointF.y;
        if (ch6 == null) {
            return new PointF(f4, f5);
        }
        return ch6.N(new PointF(f4, f5));
    }

    public static float j(BaseVideoClipEffect baseVideoClipEffect, long j, String str, float f) {
        if (baseVideoClipEffect == null) {
            return f;
        }
        if (baseVideoClipEffect.hasKeyframe()) {
            return baseVideoClipEffect.getFloatValAtTime(str, j);
        }
        if (baseVideoClipEffect instanceof MeicamBackgroundStoryboard) {
            return baseVideoClipEffect.getLocalFloatValue(str);
        }
        return baseVideoClipEffect.getFloatValue(str);
    }
}
