package com.baidu.mapapi.map;

import com.baidu.mapapi.model.LatLng;
import java.util.List;

/* loaded from: classes.dex */
public class GradientLineOptions extends OverlayOptions {

    /* renamed from: a  reason: collision with root package name */
    private List<LatLng> f644a;
    private List<Integer> b;
    private List<Integer> c;
    private int d = 5;
    private boolean e = true;
    private LineDirectionCross180 f = LineDirectionCross180.NONE;

    /* loaded from: classes.dex */
    public enum LineDirectionCross180 {
        NONE,
        FROM_EAST_TO_WEST,
        FROM_WEST_TO_EAST
    }

    public List<Integer> getColors() {
        return this.c;
    }

    public List<Integer> getIndexs() {
        return this.b;
    }

    public LineDirectionCross180 getLineDirectionCross180() {
        return this.f;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        GradientLine gradientLine = new GradientLine();
        gradientLine.j = this.d;
        gradientLine.d = this.e;
        gradientLine.k = this.f;
        List<LatLng> list = this.f644a;
        if (list == null || list.size() < 2) {
            throw new IllegalStateException("BDMapSDKException: when you add GradientLine, you must at least supply 2 points");
        }
        gradientLine.g = this.f644a;
        List<Integer> list2 = this.c;
        if (list2 == null) {
            throw new IllegalStateException("BDMapSDKException: colors list can not be null");
        } else if (list2.size() != 0) {
            int[] iArr = new int[this.c.size()];
            int i = 0;
            int i2 = 0;
            for (Integer num : this.c) {
                iArr[i2] = num.intValue();
                i2++;
            }
            gradientLine.i = iArr;
            List<Integer> list3 = this.b;
            if (list3 == null) {
                throw new IllegalStateException("BDMapSDKException: Indexs list can not be null");
            } else if (list3.size() != 0) {
                int[] iArr2 = new int[this.b.size()];
                for (Integer num2 : this.b) {
                    iArr2[i] = num2.intValue();
                    i++;
                }
                gradientLine.h = iArr2;
                return gradientLine;
            } else {
                throw new IllegalStateException("BDMapSDKException: Indexs list size can not be Equal to zero");
            }
        } else {
            throw new IllegalStateException("BDMapSDKException: colors list size can not be Equal to zero");
        }
    }

    public List<LatLng> getPoints() {
        return this.f644a;
    }

    public int getWidth() {
        return this.d;
    }

    public boolean isVisible() {
        return this.e;
    }

    public GradientLineOptions setColorIndex(List<Integer> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: indexs list can not be null");
        } else if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: indexs list can not contains null");
        } else if (list.size() != 0) {
            this.b = list;
            return this;
        } else {
            throw new IllegalStateException("BDMapSDKException: indexs list size can not be Equal to zero");
        }
    }

    public GradientLineOptions setColorsValues(List<Integer> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: colors list can not be null");
        } else if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: colors list can not contains null");
        } else if (list.size() != 0) {
            this.c = list;
            return this;
        } else {
            throw new IllegalStateException("BDMapSDKException: colors list list size can not be Equal to zero");
        }
    }

    public GradientLineOptions setLineDirectionCross180(LineDirectionCross180 lineDirectionCross180) {
        this.f = lineDirectionCross180;
        return this;
    }

    public GradientLineOptions setPoints(List<LatLng> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        } else if (list.size() < 2) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than 2");
        } else if (!list.contains(null)) {
            this.f644a = list;
            return this;
        } else {
            throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
        }
    }

    public GradientLineOptions setWidth(int i) {
        if (i > 0) {
            this.d = i;
        }
        return this;
    }

    public GradientLineOptions visible(boolean z) {
        this.e = z;
        return this;
    }
}
