package com.oplus.gallery.foundation.opengl.transform;

import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class AABBBox {
    public static final int LBX = 3;
    public static final int LBY = 4;
    public static final int LBZ = 5;
    public static final int LTX = 0;
    public static final int LTY = 1;
    public static final int LTZ = 2;
    private static final int POINT_DIMEN_COUNT = 3;
    private static final int POLYGON_POINT_COUNT = 4;
    public static final int RBX = 9;
    public static final int RBY = 10;
    public static final int RBZ = 11;
    public static final int RTX = 6;
    public static final int RTY = 7;
    public static final int RTZ = 8;
    private float[] mMappedPolygon;
    private RectF mOutBound;
    private float[] mPolygon;
    private final RectF mTempOutBound;

    public AABBBox() {
        this.mTempOutBound = new RectF();
        this.mPolygon = new float[12];
        this.mMappedPolygon = new float[12];
        this.mOutBound = new RectF();
    }

    private void copyPolygonToMappedPolygon() {
        int length = this.mPolygon.length;
        synchronized (this.mTempOutBound) {
            for (int i = 0; i < length; i++) {
                this.mMappedPolygon[i] = this.mPolygon[i];
            }
        }
    }

    public final float get(int i) {
        float f;
        if (i < 0 || i > 11) {
            throw new ArrayIndexOutOfBoundsException(String.format("position must between LTX(%d) and RBZ(%d), now is %d", 0, 11, Integer.valueOf(i)));
        }
        synchronized (this.mTempOutBound) {
            f = this.mMappedPolygon[i];
        }
        return f;
    }

    public PointF getCenterPoint() {
        float f = get(9) + get(3) + get(0);
        float f2 = get(4) + get(1);
        return new PointF((get(6) + f) / 4.0f, (get(7) + (get(10) + f2)) / 4.0f);
    }

    @Nullable
    public PointF getDiagonalIntersectionPoint() {
        return GeometryUtil.getIntersectionPoint(new Line(new PointF(get(0), get(1)), new PointF(get(9), get(10))), new Line(new PointF(get(3), get(4)), new PointF(get(6), get(7))));
    }

    public RectF getOutBound() {
        synchronized (this.mTempOutBound) {
            RectF rectF = this.mTempOutBound;
            rectF.left = Float.POSITIVE_INFINITY;
            rectF.right = Float.NEGATIVE_INFINITY;
            rectF.top = Float.POSITIVE_INFINITY;
            rectF.bottom = Float.NEGATIVE_INFINITY;
            int length = this.mMappedPolygon.length;
            for (int i = 0; i < length; i += 3) {
                RectF rectF2 = this.mTempOutBound;
                int i2 = i + 0;
                rectF2.left = Math.min(this.mMappedPolygon[i2], rectF2.left);
                RectF rectF3 = this.mTempOutBound;
                rectF3.right = Math.max(this.mMappedPolygon[i2], rectF3.right);
                RectF rectF4 = this.mTempOutBound;
                int i3 = i + 1;
                rectF4.top = Math.min(this.mMappedPolygon[i3], rectF4.top);
                RectF rectF5 = this.mTempOutBound;
                rectF5.bottom = Math.max(this.mMappedPolygon[i3], rectF5.bottom);
            }
            this.mOutBound.set(this.mTempOutBound);
        }
        return this.mOutBound;
    }

    public List<PointF> getPoints() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PointF(get(0), get(1)));
        arrayList.add(new PointF(get(3), get(4)));
        arrayList.add(new PointF(get(9), get(10)));
        arrayList.add(new PointF(get(6), get(7)));
        return arrayList;
    }

    public void mapByMatrix(Matrix matrix) {
        copyPolygonToMappedPolygon();
        synchronized (this.mTempOutBound) {
            matrix.map3DPoints(this.mMappedPolygon);
        }
    }

    public void set(RectF rectF) {
        set(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public void set(float f, float f2, float f3, float f4) {
        set(f, f2, 0.0f, f, f4, 0.0f, f3, f2, 0.0f, f3, f4, 0.0f);
    }

    public void set(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        float[] fArr = this.mPolygon;
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        fArr[3] = f4;
        fArr[4] = f5;
        fArr[5] = f6;
        fArr[6] = f7;
        fArr[7] = f8;
        fArr[8] = f9;
        fArr[9] = f10;
        fArr[10] = f11;
        fArr[11] = f12;
    }

    public AABBBox(RectF rectF) {
        this(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public AABBBox(float f, float f2, float f3, float f4) {
        this(f, f2, 0.0f, f, f4, 0.0f, f3, f2, 0.0f, f3, f4, 0.0f);
    }

    public AABBBox(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        this.mTempOutBound = new RectF();
        this.mPolygon = new float[12];
        this.mMappedPolygon = new float[12];
        this.mOutBound = new RectF();
        set(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12);
    }
}
