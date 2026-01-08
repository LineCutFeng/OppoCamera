package com.baidu.mapapi.map;

import android.os.Bundle;
import android.util.Log;
import androidx.core.view.ViewCompat;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.d;
import java.util.List;

/* loaded from: classes.dex */
public final class PolylineOptions extends OverlayOptions {
    private int C;
    private int D;
    private boolean F;
    private List<LatLng> b;
    private List<Integer> c;
    private List<Integer> d;
    private BitmapDescriptor f;
    private List<BitmapDescriptor> g;
    int j;
    Bundle n;

    /* renamed from: a  reason: collision with root package name */
    private int f699a = ViewCompat.MEASURED_STATE_MASK;
    private float e = 5.0f;
    private boolean h = true;
    private boolean i = false;
    boolean k = true;
    private boolean l = false;
    private boolean m = true;
    private int o = 0;
    private LineJoinType p = LineJoinType.LineJoinRound;
    private LineCapType q = LineCapType.LineCapButt;
    private boolean r = true;
    private ThinAndSmoothAlgorithm s = ThinAndSmoothAlgorithm.DOUGLAS_PEUCKER;
    private float t = 4.0f;
    private ThinAndSmoothAlgorithm u = ThinAndSmoothAlgorithm.BEZIER_SMOOTH;
    private float v = 16.0f;
    private boolean w = false;
    private boolean x = false;
    private LineDirectionCross180 y = LineDirectionCross180.NONE;
    private LineBloomType z = LineBloomType.NONE;
    private float A = 5.0f;
    private int B = 1;
    private LineBloomDirection E = LineBloomDirection.BloomAround;

    /* loaded from: classes.dex */
    public enum LineBloomType {
        NONE,
        GradientA,
        BLUR
    }

    /* loaded from: classes.dex */
    public enum LineCapType {
        LineCapButt,
        LineCapRound,
        LineCapSQUARE
    }

    /* loaded from: classes.dex */
    public enum LineDirectionCross180 {
        NONE,
        FROM_EAST_TO_WEST,
        FROM_WEST_TO_EAST
    }

    /* loaded from: classes.dex */
    public enum LineJoinType {
        LineJoinBevel,
        LineJoinMiter,
        LineJoinRound,
        LineJoinBerzier
    }

    private Polyline a(Polyline polyline) {
        polyline.d = this.k;
        polyline.R = this.y;
        polyline.h = this.b;
        polyline.m = this.e;
        polyline.C = this.x;
        List<Integer> list = this.d;
        if (list == null || list.size() == 0) {
            throw new IllegalStateException("BDMapSDKException: colors array can not be null");
        }
        List<LatLng> list2 = this.b;
        if (list2 == null || list2.size() == 0) {
            throw new IllegalStateException("BDMapSDKException: mPoints array can not be null");
        }
        int[] iArr = new int[this.d.size()];
        int i = 0;
        for (Integer num : this.d) {
            iArr[i] = num.intValue();
            i++;
        }
        polyline.k = iArr;
        return polyline;
    }

    public PolylineOptions bloomAlpha(int i) {
        if (i > 255 || i < 0) {
            i = 255;
        }
        this.D = i;
        return this;
    }

    public PolylineOptions bloomType(LineBloomType lineBloomType) {
        this.z = lineBloomType;
        return this;
    }

    public PolylineOptions bloomWidth(int i) {
        if (i < 0) {
            i = 0;
        }
        this.C = i;
        return this;
    }

    public PolylineOptions clickable(boolean z) {
        this.m = z;
        return this;
    }

    public PolylineOptions color(int i) {
        this.f699a = i;
        return this;
    }

    public PolylineOptions colorsValues(List<Integer> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: colors list can not be null");
        } else if (!list.contains(null)) {
            this.d = list;
            return this;
        } else {
            throw new IllegalArgumentException("BDMapSDKException: colors list can not contains null");
        }
    }

    public PolylineOptions customTexture(BitmapDescriptor bitmapDescriptor) {
        this.f = bitmapDescriptor;
        return this;
    }

    public PolylineOptions customTextureList(List<BitmapDescriptor> list) {
        if (list != null) {
            if (list.size() == 0) {
                Log.e("baidumapsdk", "custom texture list is empty,the texture will not work");
            }
            for (BitmapDescriptor bitmapDescriptor : list) {
                if (bitmapDescriptor == null) {
                    Log.e("baidumapsdk", "the custom texture item is null,it will be discard");
                }
            }
            this.g = list;
            return this;
        }
        throw new IllegalArgumentException("BDMapSDKException: customTexture list can not be null");
    }

    public PolylineOptions dottedLine(boolean z) {
        this.l = z;
        return this;
    }

    public PolylineOptions dottedLineType(PolylineDottedLineType polylineDottedLineType) {
        this.o = polylineDottedLineType.ordinal();
        return this;
    }

    public PolylineOptions extraInfo(Bundle bundle) {
        this.n = bundle;
        return this;
    }

    public PolylineOptions focus(boolean z) {
        this.h = z;
        return this;
    }

    public int getColor() {
        return this.f699a;
    }

    public BitmapDescriptor getCustomTexture() {
        return this.f;
    }

    public List<BitmapDescriptor> getCustomTextureList() {
        return this.g;
    }

    public Bundle getExtraInfo() {
        return this.n;
    }

    public LineBloomDirection getLineBloomDirection() {
        return this.E;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Polyline polyline = new Polyline();
        List<LatLng> list = this.b;
        if (list == null || list.size() < 2) {
            throw new IllegalStateException("BDMapSDKException: when you add polyline, you must at least supply 2 points");
        }
        polyline.S = this.z;
        polyline.I = this.E;
        polyline.D = this.C;
        polyline.E = this.D;
        polyline.F = this.A;
        polyline.G = this.B;
        boolean z = this.x;
        if (z) {
            polyline.type = d.gradientLine;
            return a(polyline);
        }
        polyline.d = this.k;
        polyline.n = this.l;
        polyline.c = this.j;
        polyline.e = this.n;
        polyline.h = this.b;
        polyline.g = this.f699a;
        polyline.m = this.e;
        polyline.r = this.f;
        polyline.t = this.g;
        polyline.o = this.h;
        polyline.p = this.i;
        polyline.q = this.m;
        polyline.w = this.r;
        polyline.x = this.s;
        polyline.y = this.t;
        polyline.z = this.u;
        polyline.A = this.v;
        polyline.B = this.w;
        polyline.C = z;
        polyline.v = this.o;
        polyline.Q = this.p;
        polyline.P = this.q;
        polyline.R = this.y;
        List<Integer> list2 = this.c;
        int i = 0;
        if (list2 != null && list2.size() > 0) {
            int[] iArr = new int[this.c.size()];
            int i2 = 0;
            for (Integer num : this.c) {
                iArr[i2] = num.intValue();
                i2++;
            }
            polyline.i = iArr;
        }
        List<Integer> list3 = this.d;
        if (list3 != null && list3.size() > 0) {
            int[] iArr2 = new int[this.d.size()];
            for (Integer num2 : this.d) {
                iArr2[i] = num2.intValue();
                i++;
            }
            polyline.k = iArr2;
        }
        polyline.H = this.F;
        return polyline;
    }

    public List<LatLng> getPoints() {
        return this.b;
    }

    public List<Integer> getTextureIndexs() {
        return this.c;
    }

    public float getWidth() {
        return this.e;
    }

    public int getZIndex() {
        return this.j;
    }

    public boolean isDottedLine() {
        return this.l;
    }

    public boolean isFocus() {
        return this.h;
    }

    public PolylineOptions isGeodesic(boolean z) {
        this.w = z;
        return this;
    }

    public PolylineOptions isGradient(boolean z) {
        this.x = z;
        return this;
    }

    public PolylineOptions isThined(boolean z) {
        this.r = z;
        return this;
    }

    public boolean isVisible() {
        return this.k;
    }

    public PolylineOptions keepScale(boolean z) {
        this.i = z;
        return this;
    }

    public PolylineOptions lineBloomDirection(LineBloomDirection lineBloomDirection) {
        this.E = lineBloomDirection;
        return this;
    }

    public PolylineOptions lineCapType(LineCapType lineCapType) {
        this.q = lineCapType;
        return this;
    }

    public PolylineOptions lineDirectionCross180(LineDirectionCross180 lineDirectionCross180) {
        this.y = lineDirectionCross180;
        return this;
    }

    public PolylineOptions lineJoinType(LineJoinType lineJoinType) {
        this.p = lineJoinType;
        return this;
    }

    public PolylineOptions points(List<LatLng> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        } else if (list.size() < 2) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than 2");
        } else if (!list.contains(null)) {
            this.b = list;
            return this;
        } else {
            throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
        }
    }

    public PolylineOptions setBloomBlurTimes(int i) {
        if (i < 1) {
            i = 1;
        }
        if (i > 10) {
            i = 10;
        }
        this.B = i;
        return this;
    }

    public PolylineOptions setBloomGradientASpeed(float f) {
        if (f < 1.0f) {
            f = 1.0f;
        }
        if (f > 10.0f) {
            f = 10.0f;
        }
        this.A = f;
        return this;
    }

    public PolylineOptions setHighPrecision(boolean z) {
        this.F = z;
        return this;
    }

    public PolylineOptions smoothAlgorithm(ThinAndSmoothAlgorithm thinAndSmoothAlgorithm) {
        this.u = thinAndSmoothAlgorithm;
        return this;
    }

    public PolylineOptions smoothFactor(float f) {
        if (f > 0.0f) {
            this.v = f;
        }
        return this;
    }

    public PolylineOptions textureIndex(List<Integer> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: indexs list can not be null");
        } else if (!list.contains(null)) {
            this.c = list;
            return this;
        } else {
            throw new IllegalArgumentException("BDMapSDKException: index list can not contains null");
        }
    }

    public PolylineOptions thinAlgorithm(ThinAndSmoothAlgorithm thinAndSmoothAlgorithm) {
        this.s = thinAndSmoothAlgorithm;
        return this;
    }

    public PolylineOptions thinFactor(float f) {
        if (f > 0.0f) {
            this.t = f;
        }
        return this;
    }

    public PolylineOptions visible(boolean z) {
        this.k = z;
        return this;
    }

    public PolylineOptions width(int i) {
        if (i > 0) {
            this.e = (float) i;
        }
        return this;
    }

    public PolylineOptions zIndex(int i) {
        this.j = i;
        return this;
    }

    public PolylineOptions width(float f) {
        if (f > 0.0f) {
            this.e = (f * 310.0f) / ((float) SysOSUtil.getDensityDpi());
        }
        return this;
    }
}
