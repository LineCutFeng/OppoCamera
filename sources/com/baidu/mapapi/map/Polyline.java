package com.baidu.mapapi.map;

import android.os.Bundle;
import android.util.Log;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.map.PolylineOptions;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.d;
import com.baidu.mapsdkplatform.comapi.map.f;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmBaseLine;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.BmGradientLine;
import com.baidu.platform.comapi.bmsdk.BmPolyline;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;
import com.baidu.platform.comapi.bmsdk.b;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyleOption;
import com.oplus.aiunit.vision.uic;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class Polyline extends Overlay {
    int D;
    int E;
    private BmBaseLine J;
    private BmLineStyle K;
    private BmGeoElement L;
    Animation O;
    int g;
    List<LatLng> h;
    int[] i;
    List<Integer> j;
    int[] k;
    List<Integer> l;
    BitmapDescriptor r;
    BmBitmapResource s;
    List<BitmapDescriptor> t;
    List<BmBitmapResource> u;
    float m = 5.0f;
    boolean n = false;
    boolean o = false;
    boolean p = true;
    boolean q = true;
    int v = 0;
    boolean w = true;
    ThinAndSmoothAlgorithm x = ThinAndSmoothAlgorithm.DOUGLAS_PEUCKER;
    float y = 4.0f;
    ThinAndSmoothAlgorithm z = ThinAndSmoothAlgorithm.BEZIER_SMOOTH;
    float A = 16.0f;
    boolean B = false;
    boolean C = false;
    float F = 5.0f;
    int G = 1;
    boolean H = false;
    LineBloomDirection I = LineBloomDirection.BloomAround;
    private List<BmGeoElement> M = null;
    private List<BmLineStyle> N = null;
    PolylineOptions.LineCapType P = PolylineOptions.LineCapType.LineCapButt;
    PolylineOptions.LineJoinType Q = PolylineOptions.LineJoinType.LineJoinRound;
    PolylineOptions.LineDirectionCross180 R = PolylineOptions.LineDirectionCross180.NONE;
    PolylineOptions.LineBloomType S = PolylineOptions.LineBloomType.NONE;

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f697a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[PolylineOptions.LineCapType.values().length];
            b = iArr;
            try {
                iArr[PolylineOptions.LineCapType.LineCapButt.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[PolylineOptions.LineCapType.LineCapRound.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[PolylineOptions.LineCapType.LineCapSQUARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[PolylineOptions.LineJoinType.values().length];
            f697a = iArr2;
            try {
                iArr2[PolylineOptions.LineJoinType.LineJoinBevel.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f697a[PolylineOptions.LineJoinType.LineJoinMiter.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f697a[PolylineOptions.LineJoinType.LineJoinRound.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public Polyline() {
        this.type = d.polyline;
    }

    private static void a(int[] iArr, Bundle bundle) {
        if (iArr != null && iArr.length > 0) {
            bundle.putIntArray("color_array", iArr);
            bundle.putInt("total", 1);
        }
    }

    private Bundle b(boolean z, String str) {
        if (z) {
            Bundle a2 = uic.a("total", 1);
            int i = this.v;
            String str2 = i == 1 ? "CircleDashTexture.png" : i == 2 ? "lineDash_Rectangle.png" : "lineDashTexture.png";
            if (str == null) {
                str = str2;
            }
            BitmapDescriptor fromAsset = BitmapDescriptorFactory.fromAsset(str);
            if (fromAsset != null) {
                a2.putBundle("texture_0", fromAsset.a());
            }
            return a2;
        }
        Bundle bundle = new Bundle();
        int i2 = 0;
        for (int i3 = 0; i3 < this.t.size(); i3++) {
            if (this.t.get(i3) != null) {
                bundle.putBundle("texture_" + String.valueOf(i2), this.t.get(i3).a());
                i2++;
            }
        }
        bundle.putInt("total", i2);
        return bundle;
    }

    private static void c(int[] iArr, Bundle bundle) {
        if (iArr != null && iArr.length > 0) {
            bundle.putIntArray("color_indexs", iArr);
        }
    }

    private static void d(int[] iArr, Bundle bundle) {
        if (iArr != null && iArr.length > 0) {
            bundle.putIntArray("traffic_array", iArr);
        }
    }

    public void cancelAnimation() {
        if (this.O != null && OverlayUtil.isOverlayUpgrade()) {
            this.O.bmAnimation.cancel();
            this.f.b();
        }
    }

    public int getBloomAlpha() {
        return this.E;
    }

    public int getBloomBlurTimes() {
        return this.G;
    }

    public float getBloomGradientASpeed() {
        return this.F;
    }

    public int getBloomWidth() {
        int i = this.D;
        if (i == 0) {
            return (int) (this.m * 2.0f);
        }
        return i;
    }

    public int getColor() {
        return this.g;
    }

    public int[] getColorList() {
        return this.k;
    }

    public int getDottedLineType() {
        return this.v;
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem getDrawItem() {
        return this.J;
    }

    public PolylineOptions.LineBloomType getLineBloomType() {
        return this.S;
    }

    public PolylineOptions.LineCapType getLineCapType() {
        return this.P;
    }

    public PolylineOptions.LineDirectionCross180 getLineDirectionCross180() {
        return this.R;
    }

    public PolylineOptions.LineJoinType getLineJoinType() {
        return this.Q;
    }

    public List<LatLng> getPoints() {
        return this.h;
    }

    public BitmapDescriptor getTexture() {
        return this.r;
    }

    public float getWidth() {
        return this.m;
    }

    public boolean isClickable() {
        return this.q;
    }

    public boolean isDottedLine() {
        return this.n;
    }

    public boolean isFocus() {
        return this.o;
    }

    public boolean isGeodesic() {
        return this.B;
    }

    public boolean isGradient() {
        return this.C;
    }

    public boolean isIsKeepScale() {
        return this.p;
    }

    public boolean isThined() {
        return this.w;
    }

    public void pauseAnimation() {
        if (this.O != null && OverlayUtil.isOverlayUpgrade()) {
            this.O.bmAnimation.pause();
            this.f.b();
        }
    }

    public void resumeAnimation() {
        if (this.O != null && OverlayUtil.isOverlayUpgrade()) {
            this.O.bmAnimation.resume();
            this.f.b();
        }
    }

    public void setAnimation(Animation animation) {
        BmAnimation bmAnimation;
        if (animation != null) {
            this.O = animation;
            if (OverlayUtil.isOverlayUpgrade() && (bmAnimation = this.O.bmAnimation) != null) {
                this.J.a(bmAnimation);
                this.f.b();
            }
        }
    }

    public void setBloomAlpha(int i) {
        if (i > 255 || i < 0) {
            i = 255;
        }
        this.E = i;
        if (OverlayUtil.isOverlayUpgrade()) {
            this.J.b((float) i);
            this.f.b();
            return;
        }
        this.listener.c(this);
    }

    public void setBloomBlurTimes(int i) {
        if (i > 10) {
            i = 10;
        }
        if (i < 1) {
            i = 1;
        }
        this.G = i;
        if (OverlayUtil.isOverlayUpgrade()) {
            this.J.e(i);
            this.f.b();
            return;
        }
        this.listener.c(this);
    }

    public void setBloomGradientASpeed(float f) {
        if (f < 1.0f) {
            f = 1.0f;
        }
        if (f > 10.0f) {
            f = 10.0f;
        }
        this.F = f;
        if (OverlayUtil.isOverlayUpgrade()) {
            this.J.c(f);
            this.f.b();
            return;
        }
        this.listener.c(this);
    }

    public void setBloomWidth(int i) {
        if (i < 0) {
            i = 0;
        }
        this.D = i;
        if (OverlayUtil.isOverlayUpgrade()) {
            this.J.d((float) i);
            this.f.b();
            return;
        }
        this.listener.c(this);
    }

    public void setClickable(boolean z) {
        if (this.q != z) {
            this.q = z;
            if (OverlayUtil.isOverlayUpgrade()) {
                this.J.a(z);
                this.f.b();
                return;
            }
            this.listener.c(this);
        }
    }

    public void setColor(int i) {
        BmLineStyle bmLineStyle;
        this.g = i;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
        } else if (!this.C && this.r == null && this.t == null && this.L != null && (bmLineStyle = this.K) != null) {
            bmLineStyle.a(this.g);
            this.f.b();
        }
    }

    public void setColorList(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("BDMapSDKException: colorList can not empty");
        }
        this.k = iArr;
        if (OverlayUtil.isOverlayUpgrade() && this.r == null && this.t == null) {
            int i = 0;
            if (this.C) {
                this.l.clear();
                int[] iArr2 = this.k;
                int length = iArr2.length;
                while (i < length) {
                    this.l.add(Integer.valueOf(iArr2[i]));
                    i++;
                }
                for (int size = this.l.size(); size < this.h.size(); size++) {
                    List<Integer> list = this.l;
                    list.add(list.get(list.size() - 1));
                }
                this.L.a(1, this.l);
                this.f.b();
            } else if (this.M != null && this.N != null) {
                this.l.clear();
                for (int i2 : this.k) {
                    this.l.add(Integer.valueOf(i2));
                }
                for (int size2 = this.l.size(); size2 < this.h.size() - 1; size2++) {
                    List<Integer> list2 = this.l;
                    list2.add(list2.get(list2.size() - 1));
                }
                while (i < this.N.size()) {
                    this.N.get(i).a(this.l.get(i).intValue());
                    i++;
                }
                this.f.b();
            }
        }
    }

    public void setDottedLine(boolean z) {
        if (this.n != z) {
            this.n = z;
            if (!OverlayUtil.isOverlayUpgrade()) {
                this.listener.c(this);
            } else if (!this.C && this.r == null && this.t == null) {
                BmLineStyle bmLineStyle = this.K;
                if (bmLineStyle != null) {
                    if (this.n) {
                        setDottedBitmapResource(bmLineStyle, this.v);
                        this.K.c(5);
                    } else {
                        bmLineStyle.b(0);
                        this.K.a();
                    }
                }
                List<BmLineStyle> list = this.N;
                if (list != null) {
                    if (this.n) {
                        for (BmLineStyle bmLineStyle2 : list) {
                            setDottedBitmapResource(bmLineStyle2, this.v);
                            bmLineStyle2.c(5);
                        }
                    } else {
                        for (int i = 0; i < this.N.size(); i++) {
                            this.N.get(i).b(0);
                            this.N.get(i).a();
                        }
                    }
                }
                this.f.b();
            }
        }
    }

    public void setDottedLineType(PolylineDottedLineType polylineDottedLineType) {
        this.v = polylineDottedLineType.ordinal();
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
        } else if (this.n && !this.C && this.r == null && this.t == null) {
            BmLineStyle bmLineStyle = this.K;
            if (bmLineStyle != null) {
                setDottedBitmapResource(bmLineStyle, this.v);
                this.K.c(5);
            }
            List<BmLineStyle> list = this.N;
            if (list != null) {
                for (BmLineStyle bmLineStyle2 : list) {
                    setDottedBitmapResource(bmLineStyle2, this.v);
                    bmLineStyle2.c(5);
                }
            }
            this.f.b();
        }
    }

    public void setFocus(boolean z) {
        this.o = z;
        this.listener.c(this);
    }

    public void setGeodesic(boolean z) {
        this.B = z;
        this.listener.c(this);
    }

    public void setGradient(boolean z) {
        this.C = z;
        this.listener.c(this);
    }

    public void setIndexs(int[] iArr) {
        List<BmLineStyle> list;
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("BDMapSDKException: indexList can not empty");
        }
        this.i = iArr;
        if (!(!OverlayUtil.isOverlayUpgrade() || this.t == null || (list = this.N) == null || this.M == null)) {
            list.clear();
            this.M.clear();
            this.J.c();
            List<Integer> list2 = this.j;
            if (list2 != null) {
                list2.clear();
            } else {
                this.j = new ArrayList();
            }
            int size = this.h.size() - 1;
            int i = 0;
            for (int i2 : iArr) {
                this.j.add(Integer.valueOf(i2));
            }
            for (int length = iArr.length; length < size; length++) {
                this.j.add(Integer.valueOf(iArr[iArr.length - 1]));
            }
            ArrayList arrayList = new ArrayList();
            Bundle bundle = new Bundle();
            a(this.h, this.R, bundle);
            if (bundle.containsKey("x_array") && bundle.containsKey("y_array")) {
                double[] doubleArray = bundle.getDoubleArray("x_array");
                double[] doubleArray2 = bundle.getDoubleArray("y_array");
                for (int i3 = 0; i3 < doubleArray.length; i3++) {
                    arrayList.add(new b(doubleArray[i3], doubleArray2[i3]));
                }
            }
            int intValue = this.j.get(0).intValue();
            while (i < size) {
                int i4 = i;
                while (i4 < size && intValue == this.j.get(i4).intValue()) {
                    i4++;
                }
                ArrayList arrayList2 = new ArrayList();
                while (i <= i4) {
                    arrayList2.add(arrayList.get(i));
                    i++;
                }
                BmGeoElement bmGeoElement = new BmGeoElement();
                BmLineStyle bmLineStyle = new BmLineStyle();
                bmLineStyle.a(this.m);
                bmLineStyle.a(new BmBitmapResource(this.t.get(intValue).getBitmap()));
                bmGeoElement.a(bmLineStyle);
                bmGeoElement.a(arrayList2);
                this.M.add(bmGeoElement);
                this.J.a(bmGeoElement);
                this.N.add(bmLineStyle);
                if (i4 < size) {
                    intValue = this.j.get(i4).intValue();
                }
                i = i4;
            }
            this.f.b();
        }
    }

    public void setIsKeepScale(boolean z) {
        this.p = z;
    }

    public void setLineBloomDirection(LineBloomDirection lineBloomDirection) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.I = lineBloomDirection;
            this.J.h(lineBloomDirection.ordinal());
            this.f.b();
        }
    }

    public void setLineBloomType(PolylineOptions.LineBloomType lineBloomType) {
        this.S = lineBloomType;
        if (OverlayUtil.isOverlayUpgrade()) {
            this.J.i(lineBloomType.ordinal());
            this.f.b();
            return;
        }
        this.listener.c(this);
    }

    public void setLineCapType(PolylineOptions.LineCapType lineCapType) {
        this.P = lineCapType;
        if (OverlayUtil.isOverlayUpgrade()) {
            this.J.l(a(this.P));
            this.J.f(a(this.P));
            this.f.b();
            return;
        }
        this.listener.c(this);
    }

    public void setLineDirectionCross180(PolylineOptions.LineDirectionCross180 lineDirectionCross180) {
        this.R = lineDirectionCross180;
    }

    public void setLineJoinType(PolylineOptions.LineJoinType lineJoinType) {
        this.Q = lineJoinType;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
        } else if (!isGeodesic()) {
            this.J.g(a(this.Q));
            this.f.b();
        }
    }

    public void setPoints(List<LatLng> list) {
        List<LatLng> list2;
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        } else if (list.size() < 2) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than 2 or more than 10000");
        } else if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
        } else if (OverlayUtil.isOverlayUpgrade()) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            if (!this.B || list.size() != 2) {
                list2 = list;
            } else {
                list2 = f.b(list.get(0), list.get(1));
            }
            a(list2, arrayList, this.R);
            if (this.C) {
                if (list.size() > this.h.size()) {
                    for (int size = this.l.size(); size < list.size(); size++) {
                        List<Integer> list3 = this.l;
                        list3.add(list3.get(list3.size() - 1));
                    }
                    this.L.a(1, this.l);
                }
                if (list.size() < this.h.size()) {
                    this.l.subList(list.size(), this.l.size()).clear();
                    this.L.a(1, this.l);
                }
                this.L.a(arrayList);
                this.h = list;
                this.f.b();
                return;
            }
            if (this.t != null) {
                int size2 = list.size() - 1;
                if (list.size() > this.h.size()) {
                    for (int length = this.i.length; length < size2; length++) {
                        List<Integer> list4 = this.j;
                        int[] iArr = this.i;
                        list4.add(Integer.valueOf(iArr[iArr.length - 1]));
                    }
                }
                if (list.size() < this.h.size()) {
                    this.j.subList(list.size(), this.j.size()).clear();
                    for (int size3 = list.size() - 1; size3 < this.M.size(); size3++) {
                        this.J.b(this.M.get(size3));
                    }
                    this.M.subList(list.size() - 1, this.M.size()).clear();
                }
                int intValue = this.j.get(0).intValue();
                int i2 = 0;
                while (i < size2) {
                    int i3 = i;
                    while (i3 < size2 && intValue == this.j.get(i3).intValue()) {
                        i3++;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    while (i <= i3) {
                        arrayList2.add(arrayList.get(i));
                        i++;
                    }
                    int i4 = i2 + 1;
                    this.M.get(i2).a(arrayList2);
                    if (i3 < size2) {
                        intValue = this.j.get(i3).intValue();
                    }
                    i = i3;
                    i2 = i4;
                }
            } else if (this.k != null) {
                if (list.size() > this.h.size()) {
                    for (int size4 = this.l.size(); size4 < list.size() - 1; size4++) {
                        List<Integer> list5 = this.l;
                        list5.add(list5.get(list5.size() - 1));
                    }
                }
                if (list.size() < this.h.size()) {
                    this.l.subList(list.size(), this.l.size()).clear();
                    for (int size5 = list.size() - 1; size5 < this.M.size(); size5++) {
                        this.J.b(this.M.get(size5));
                    }
                    this.M.subList(list.size() - 1, this.M.size()).clear();
                }
                ArrayList arrayList3 = new ArrayList();
                for (int i5 = 1; i5 < list.size(); i5++) {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(arrayList.get(i5 - 1));
                    arrayList4.add(arrayList.get(i5));
                    arrayList3.add(arrayList4);
                }
                while (i < arrayList3.size()) {
                    if (i < this.h.size() - 1) {
                        this.M.get(i).a((List) arrayList3.get(i));
                    } else {
                        BmGeoElement bmGeoElement = new BmGeoElement();
                        bmGeoElement.a((List) arrayList3.get(i));
                        this.M.add(bmGeoElement);
                        this.J.a(bmGeoElement);
                    }
                    i++;
                }
            } else {
                this.L.a(arrayList);
            }
            this.h = list;
            this.f.b();
        } else {
            this.h = list;
            this.listener.c(this);
        }
    }

    public void setSmoothAlgorithm(ThinAndSmoothAlgorithm thinAndSmoothAlgorithm) {
        this.z = thinAndSmoothAlgorithm;
        if (OverlayUtil.isOverlayUpgrade()) {
            this.J.k(this.z.getValue());
            this.f.b();
        }
    }

    public void setSmoothFactor(float f) {
        if (f > 0.0f) {
            this.A = f;
        }
        if (OverlayUtil.isOverlayUpgrade()) {
            this.J.e(this.A);
            this.f.b();
        }
    }

    public void setTexture(BitmapDescriptor bitmapDescriptor) {
        this.r = bitmapDescriptor;
        if (OverlayUtil.isOverlayUpgrade()) {
            BmBitmapResource bmBitmapResource = new BmBitmapResource(bitmapDescriptor.getBitmap());
            this.s = bmBitmapResource;
            BmLineStyle bmLineStyle = this.K;
            if (bmLineStyle != null) {
                bmLineStyle.a(bmBitmapResource);
            }
            this.f.b();
            return;
        }
        this.listener.c(this);
    }

    public void setTextureList(List<BitmapDescriptor> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("BDMapSDKException: textureList can not empty");
        } else if (!OverlayUtil.isOverlayUpgrade()) {
            this.t = list;
        } else if (this.t != null) {
            List<BmBitmapResource> list2 = this.u;
            if (list2 != null) {
                list2.clear();
            }
            if (this.u == null) {
                this.u = new ArrayList();
            }
            for (int i = 0; i < list.size(); i++) {
                this.u.add(new BmBitmapResource(list.get(i).getBitmap()));
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.N.size(); i3++) {
                int intValue = this.j.get(i2).intValue();
                this.N.get(i3).a(new BmBitmapResource(list.get(intValue).getBitmap()));
                while (i2 < this.j.size() && intValue == this.j.get(i2).intValue()) {
                    i2++;
                }
            }
            this.t = list;
            this.f.b();
        }
    }

    public void setThinAlgorithm(ThinAndSmoothAlgorithm thinAndSmoothAlgorithm) {
        this.x = thinAndSmoothAlgorithm;
        if (OverlayUtil.isOverlayUpgrade()) {
            this.J.m(this.x.getValue());
            this.f.b();
        }
    }

    public void setThinFactor(float f) {
        if (f > 0.0f) {
            this.y = f;
        }
        if (OverlayUtil.isOverlayUpgrade()) {
            this.J.f(this.y);
            this.f.b();
        }
    }

    public void setThined(boolean z) {
        this.w = z;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.c(this);
        }
    }

    public void setTrackBackwardStyle(LineStyle lineStyle) {
        if (lineStyle != null && OverlayUtil.isOverlayUpgrade()) {
            this.L.a(new BmLineStyleOption(256, lineStyle.f659a));
            this.f.b();
        }
    }

    public void setTrackBackwardStyles(List<LineStyle> list) {
        if (!(list == null || list.isEmpty() || !OverlayUtil.isOverlayUpgrade() || this.M == null || list.size() != this.M.size())) {
            for (int i = 0; i < list.size(); i++) {
                this.M.get(i).a(new BmLineStyleOption(256, list.get(i).f659a));
            }
            this.f.b();
        }
    }

    public void setTrackForwardStyle(LineStyle lineStyle) {
        if (lineStyle != null && OverlayUtil.isOverlayUpgrade()) {
            this.L.a(new BmLineStyleOption(128, lineStyle.f659a));
            this.f.b();
        }
    }

    public void setTrackForwardStyles(List<LineStyle> list) {
        if (!(list == null || list.isEmpty() || !OverlayUtil.isOverlayUpgrade() || this.M == null || list.size() != this.M.size())) {
            for (int i = 0; i < list.size(); i++) {
                this.M.get(i).a(new BmLineStyleOption(128, list.get(i).f659a));
            }
            this.f.b();
        }
    }

    public void setWidth(int i) {
        if (i > 0) {
            this.m = (float) i;
            if (OverlayUtil.isOverlayUpgrade()) {
                BmLineStyle bmLineStyle = this.K;
                if (bmLineStyle != null) {
                    bmLineStyle.a(this.m);
                }
                List<BmLineStyle> list = this.N;
                if (list != null) {
                    for (BmLineStyle bmLineStyle2 : list) {
                        bmLineStyle2.a(this.m);
                    }
                }
                this.f.b();
                return;
            }
            this.listener.c(this);
        }
    }

    public void startAnimation() {
        if (this.O != null && OverlayUtil.isOverlayUpgrade()) {
            this.O.bmAnimation.start();
            this.f.b();
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        List<LatLng> list;
        int[] iArr;
        int[] iArr2;
        if (this.C) {
            this.J = new BmGradientLine();
        } else {
            this.J = new BmPolyline();
        }
        this.J.a(this);
        setDrawItem(this.J);
        super.toDrawItem();
        List<LatLng> list2 = this.h;
        if (list2 == null || list2.size() < 2) {
            throw new IllegalStateException("BDMapSDKException: when you add Polyline, you must at least supply 2 points");
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if (!this.B || this.h.size() != 2) {
            list = this.h;
        } else {
            list = f.b(this.h.get(0), this.h.get(1));
        }
        a(list, arrayList, this.R);
        this.J.c(this.H);
        this.J.g(a(this.Q));
        this.J.l(a(this.P));
        this.J.f(a(this.P));
        this.J.i(this.S.ordinal());
        this.J.d(((float) this.D) / 2.0f);
        this.J.h(this.I.ordinal());
        this.J.d((float) (this.D / 2));
        this.J.b((float) this.E);
        this.J.e(this.G);
        this.J.c(this.F);
        this.J.j(this.R.ordinal());
        this.J.a(this.q);
        if (!this.C || (iArr2 = this.k) == null || iArr2.length <= 0) {
            if (this.B) {
                this.w = false;
                this.C = false;
            }
            if (this.w) {
                this.J.m(this.x.getValue());
                float f = this.y;
                if (f > 0.0f) {
                    this.J.f(f);
                }
                if (this.S == PolylineOptions.LineBloomType.NONE) {
                    this.J.k(this.z.getValue());
                    this.J.e(this.A);
                }
            }
            List<BitmapDescriptor> list3 = this.t;
            if (list3 != null && !list3.isEmpty()) {
                this.M = new ArrayList();
                this.N = new ArrayList();
                this.u = new ArrayList();
                int size = this.h.size() - 1;
                this.j = new ArrayList();
                int i2 = 0;
                while (true) {
                    iArr = this.i;
                    if (i2 >= iArr.length) {
                        break;
                    }
                    this.j.add(Integer.valueOf(iArr[i2]));
                    i2++;
                }
                for (int length = iArr.length; length < size; length++) {
                    List<Integer> list4 = this.j;
                    int[] iArr3 = this.i;
                    list4.add(Integer.valueOf(iArr3[iArr3.length - 1]));
                }
                int intValue = this.j.get(0).intValue();
                while (i < size) {
                    int i3 = i;
                    while (i3 < size && intValue == this.j.get(i3).intValue()) {
                        i3++;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    while (i <= i3) {
                        arrayList2.add(arrayList.get(i));
                        i++;
                    }
                    BmGeoElement bmGeoElement = new BmGeoElement();
                    BmLineStyle bmLineStyle = new BmLineStyle();
                    bmLineStyle.a(this.m);
                    BmBitmapResource bmBitmapResource = new BmBitmapResource(this.t.get(intValue).getBitmap());
                    this.u.add(bmBitmapResource);
                    bmLineStyle.a(bmBitmapResource);
                    bmGeoElement.a(bmLineStyle);
                    bmGeoElement.a(arrayList2);
                    this.M.add(bmGeoElement);
                    this.J.a(bmGeoElement);
                    this.N.add(bmLineStyle);
                    if (i3 < size) {
                        intValue = this.j.get(i3).intValue();
                    }
                    i = i3;
                }
            } else if (this.k != null) {
                this.l = new ArrayList();
                int i4 = 0;
                while (true) {
                    int[] iArr4 = this.k;
                    if (i4 >= iArr4.length) {
                        break;
                    }
                    this.l.add(Integer.valueOf(iArr4[i4]));
                    i4++;
                }
                for (int size2 = this.l.size(); size2 < this.h.size() - 1; size2++) {
                    List<Integer> list5 = this.l;
                    list5.add(list5.get(list5.size() - 1));
                }
                ArrayList arrayList3 = new ArrayList();
                this.M = new ArrayList();
                this.N = new ArrayList();
                for (int i5 = 1; i5 < this.h.size(); i5++) {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(arrayList.get(i5 - 1));
                    arrayList4.add(arrayList.get(i5));
                    arrayList3.add(arrayList4);
                }
                while (i < arrayList3.size()) {
                    BmGeoElement bmGeoElement2 = new BmGeoElement();
                    BmLineStyle bmLineStyle2 = new BmLineStyle();
                    bmLineStyle2.a(this.m);
                    if (this.n) {
                        setDottedBitmapResource(bmLineStyle2, this.v);
                        bmLineStyle2.c(5);
                    }
                    bmLineStyle2.a(this.l.get(i).intValue());
                    bmGeoElement2.a(bmLineStyle2);
                    bmGeoElement2.a((List) arrayList3.get(i));
                    this.M.add(bmGeoElement2);
                    this.N.add(bmLineStyle2);
                    this.J.a(bmGeoElement2);
                    i++;
                }
            } else {
                BmGeoElement bmGeoElement3 = new BmGeoElement(0);
                this.L = bmGeoElement3;
                bmGeoElement3.a(arrayList);
                BmLineStyle bmLineStyle3 = new BmLineStyle();
                this.K = bmLineStyle3;
                bmLineStyle3.a(this.m);
                BitmapDescriptor bitmapDescriptor = this.r;
                if (bitmapDescriptor != null) {
                    BmBitmapResource bmBitmapResource2 = new BmBitmapResource(bitmapDescriptor.getBitmap());
                    this.s = bmBitmapResource2;
                    this.K.a(bmBitmapResource2);
                } else {
                    this.K.a(this.g);
                    if (this.n) {
                        setDottedBitmapResource(this.K, this.v);
                        this.K.c(5);
                    }
                }
                this.L.a(this.K);
                this.J.a(this.L);
            }
            return this.J;
        }
        BmGeoElement bmGeoElement4 = new BmGeoElement(0);
        this.L = bmGeoElement4;
        bmGeoElement4.a(arrayList);
        this.l = new ArrayList();
        while (true) {
            int[] iArr5 = this.k;
            if (i >= iArr5.length) {
                break;
            }
            this.l.add(Integer.valueOf(iArr5[i]));
            i++;
        }
        for (int size3 = this.l.size(); size3 < this.h.size(); size3++) {
            List<Integer> list6 = this.l;
            list6.add(list6.get(list6.size() - 1));
        }
        this.L.a(1, this.l);
        BmLineStyle bmLineStyle4 = new BmLineStyle();
        this.K = bmLineStyle4;
        bmLineStyle4.a(this.m);
        this.L.a(this.K);
        this.J.a(this.L);
        return this.J;
    }

    private static int a(PolylineOptions.LineJoinType lineJoinType) {
        int i = a.f697a[lineJoinType.ordinal()];
        if (i == 1) {
            return 2048;
        }
        if (i != 2) {
            return i != 3 ? 2048 : 4096;
        }
        return 8192;
    }

    private static int a(PolylineOptions.LineCapType lineCapType) {
        int i = a.b[lineCapType.ordinal()];
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 2 : 8;
        }
        return 4;
    }

    @Override // com.baidu.mapapi.map.Overlay
    public Bundle a(Bundle bundle) {
        super.a(bundle);
        List<LatLng> list = this.h;
        if (list == null || list.size() < 2) {
            throw new IllegalStateException("BDMapSDKException: when you add Polyline, you must at least supply 2 points");
        }
        GeoPoint ll2mc = CoordUtil.ll2mc(this.h.get(0));
        bundle.putDouble("location_x", ll2mc.getLongitudeE6());
        bundle.putDouble("location_y", ll2mc.getLatitudeE6());
        bundle.putInt("width", (int) this.m);
        bundle.putInt("isClickable", this.q ? 1 : 0);
        bundle.putInt("lineBloomType", this.S.ordinal());
        bundle.putInt("lineBloomWidth", this.D);
        bundle.putInt("lineBloomAlpha", this.E);
        bundle.putFloat("lineBloomGradientASPeed", this.F);
        bundle.putInt("lineBloomBlurTimes", this.G);
        bundle.putInt("isHighPrecision", this.H ? 1 : 0);
        if (this.C) {
            return b(bundle);
        }
        if (this.B && this.h.size() == 2) {
            this.h = f.b(this.h.get(0), this.h.get(1));
        }
        a(this.h, this.R, bundle);
        Overlay.d(this.g, bundle);
        d(this.i, bundle);
        a(this.k, bundle);
        int[] iArr = this.i;
        if (iArr != null && iArr.length > 0 && iArr.length > this.h.size() - 1) {
            Log.e("baidumapsdk", "the size of textureIndexs is larger than the size of points");
        }
        bundle.putInt("dotline", this.n ? 1 : 0);
        bundle.putInt("focus", this.o ? 1 : 0);
        if (this.B) {
            this.w = false;
            this.C = false;
        }
        bundle.putInt("isThined", this.w ? 1 : 0);
        bundle.putInt("isGradient", this.C ? 1 : 0);
        bundle.putInt("lineJoinType", this.Q.ordinal());
        bundle.putInt("lineCapType", this.P.ordinal());
        bundle.putInt("lineDirectionCross180", this.R.ordinal());
        try {
            String str = "line_texture.png";
            if (this.r != null) {
                bundle.putInt("custom", 1);
                bundle.putBundle("image_info", a(false, (String) null));
            } else {
                if (this.n) {
                    bundle.putBundle("image_info", a(true, (String) null));
                    bundle.putInt("dotted_line_type", this.v);
                } else {
                    bundle.putBundle("image_info", a(true, str));
                }
                bundle.putInt("custom", 0);
            }
            if (this.t != null) {
                bundle.putInt("customlist", 1);
                bundle.putBundle("image_info_list", b(false, (String) null));
                bundle.putInt("dotline", 0);
            } else {
                if (this.n) {
                    str = null;
                }
                int[] iArr2 = this.k;
                if (iArr2 == null || iArr2.length <= 0) {
                    BitmapDescriptor bitmapDescriptor = this.r;
                    if (bitmapDescriptor != null) {
                        bundle.putBundle("image_info", bitmapDescriptor.a());
                        bundle.putInt("dotline", 0);
                    } else {
                        bundle.putBundle("image_info", a(true, str));
                    }
                } else {
                    bundle.putBundle("image_info_list", b(true, str));
                }
                bundle.putInt("customlist", 0);
            }
            bundle.putInt("keep", this.p ? 1 : 0);
        } catch (Exception unused) {
            Log.e("baidumapsdk", "load texture resource failed!");
            bundle.putInt("dotline", 0);
        }
        return bundle;
    }

    public void setWidth(float f) {
        if (f > 0.0f) {
            this.m = (f * 310.0f) / ((float) SysOSUtil.getDensityDpi());
            if (OverlayUtil.isOverlayUpgrade()) {
                BmLineStyle bmLineStyle = this.K;
                if (bmLineStyle != null) {
                    bmLineStyle.a(this.m);
                }
                List<BmLineStyle> list = this.N;
                if (list != null) {
                    for (BmLineStyle bmLineStyle2 : list) {
                        bmLineStyle2.a(this.m);
                    }
                }
                this.f.b();
                return;
            }
            this.listener.c(this);
        }
    }

    private Bundle b(Bundle bundle) {
        int[] iArr = this.k;
        if (iArr == null) {
            throw new IllegalStateException("BDMapSDKException: colors array can not be null");
        } else if (iArr.length != 0) {
            b(iArr, bundle);
            a(this.h, this.R, bundle);
            int length = this.k.length;
            int[] iArr2 = new int[length];
            for (int i = 0; i < length; i++) {
                iArr2[i] = i;
            }
            int size = this.h.size();
            int[] iArr3 = this.k;
            if (size == iArr3.length) {
                iArr2[iArr3.length - 1] = iArr3.length - 2;
            }
            c(iArr2, bundle);
            return bundle;
        } else {
            throw new IllegalStateException("BDMapSDKException: colors array size can not be Equal to zero");
        }
    }

    private static void b(int[] iArr, Bundle bundle) {
        if (iArr != null && iArr.length > 0) {
            bundle.putIntArray("color_array", iArr);
        }
    }

    private Bundle a(boolean z, String str) {
        if (z) {
            int i = this.v;
            String str2 = i == 1 ? "CircleDashTexture.png" : i == 2 ? "lineDash_Rectangle.png" : "lineDashTexture.png";
            if (str == null) {
                str = str2;
            }
            BitmapDescriptor fromAsset = BitmapDescriptorFactory.fromAsset(str);
            if (fromAsset != null) {
                return fromAsset.a();
            }
        }
        return this.r.a();
    }

    private static void a(List<LatLng> list, PolylineOptions.LineDirectionCross180 lineDirectionCross180, Bundle bundle) {
        LatLng latLng;
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i = 0; i < size; i++) {
            LatLng latLng2 = list.get(i);
            if (lineDirectionCross180 == PolylineOptions.LineDirectionCross180.FROM_EAST_TO_WEST) {
                double d = latLng2.longitude;
                if (d < 0.0d) {
                    latLng = new LatLng(latLng2.latitude, d + 360.0d);
                    latLng2 = latLng;
                    GeoPoint ll2mc = CoordUtil.ll2mc(latLng2);
                    dArr[i] = ll2mc.getLongitudeE6();
                    dArr2[i] = ll2mc.getLatitudeE6();
                }
            }
            if (lineDirectionCross180 == PolylineOptions.LineDirectionCross180.FROM_WEST_TO_EAST) {
                double d2 = latLng2.longitude;
                if (d2 > 0.0d) {
                    latLng = new LatLng(latLng2.latitude, d2 - 360.0d);
                    latLng2 = latLng;
                }
            }
            GeoPoint ll2mc = CoordUtil.ll2mc(latLng2);
            dArr[i] = ll2mc.getLongitudeE6();
            dArr2[i] = ll2mc.getLatitudeE6();
        }
        bundle.putDoubleArray("x_array", dArr);
        bundle.putDoubleArray("y_array", dArr2);
    }

    private static void a(List<LatLng> list, List<b> list2, PolylineOptions.LineDirectionCross180 lineDirectionCross180) {
        LatLng latLng;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            LatLng latLng2 = list.get(i);
            if (lineDirectionCross180 == PolylineOptions.LineDirectionCross180.FROM_EAST_TO_WEST) {
                double d = latLng2.longitude;
                if (d < 0.0d) {
                    latLng = new LatLng(latLng2.latitude, d + 360.0d);
                    latLng2 = latLng;
                    GeoPoint ll2mc = CoordUtil.ll2mc(latLng2);
                    list2.add(new b(ll2mc.getLongitudeE6(), ll2mc.getLatitudeE6()));
                }
            }
            if (lineDirectionCross180 == PolylineOptions.LineDirectionCross180.FROM_WEST_TO_EAST) {
                double d2 = latLng2.longitude;
                if (d2 > 0.0d) {
                    latLng = new LatLng(latLng2.latitude, d2 - 360.0d);
                    latLng2 = latLng;
                }
            }
            GeoPoint ll2mc = CoordUtil.ll2mc(latLng2);
            list2.add(new b(ll2mc.getLongitudeE6(), ll2mc.getLatitudeE6()));
        }
    }
}
