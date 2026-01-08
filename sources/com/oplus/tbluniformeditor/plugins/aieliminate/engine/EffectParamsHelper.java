package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.common.graphic.BitmapUtil;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.LayerInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class EffectParamsHelper {
    private static final int DEFAULT_EXTRACT_FLAG = -1;
    private static final int DEFAULT_EXTRACT_LAYER_SIZE_BITMAP_MAX_SIZE = 960;
    private static final String TAG = e93.d("EffectParamsHelper");
    private final EliminateClientManager mClientManager;

    public EffectParamsHelper(EliminateClientManager eliminateClientManager) {
        this.mClientManager = eliminateClientManager;
    }

    public static int[] getExtractBitmapSize(int i, int i2, int i3) {
        if (i3 == -1) {
            i3 = 960;
        }
        float max = ((float) i3) / ((float) Math.max(i, i2));
        return new int[]{(int) (((float) i) * max), (int) (((float) i2) * max)};
    }

    private Rect getExtractRect(List<List<Point>> list) {
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        int i3 = 0;
        int i4 = Integer.MAX_VALUE;
        for (List<Point> list2 : list) {
            for (Point point : list2) {
                i = Math.min(i, point.x);
                i4 = Math.min(i4, point.y);
                i2 = Math.max(i2, point.x);
                i3 = Math.max(i3, point.y);
            }
        }
        return new Rect(i, i4, i2, i3);
    }

    private List<float[]> pointToArray(List<List<Point>> list) {
        ArrayList arrayList = new ArrayList();
        for (List<Point> list2 : list) {
            float[] fArr = new float[list2.size() * 2];
            for (int i = 0; i < list2.size(); i++) {
                Point point = list2.get(i);
                int i2 = i * 2;
                fArr[i2] = (float) point.x;
                fArr[i2 + 1] = (float) point.y;
            }
            arrayList.add(fArr);
        }
        return arrayList;
    }

    public LayerInfo extractSelectedLayer(Bitmap bitmap, Bitmap bitmap2, boolean z, int i) {
        Bitmap bitmap3;
        if (i == -1) {
            i = 960;
        }
        int[] extractBitmapSize = getExtractBitmapSize(bitmap.getWidth(), bitmap.getHeight(), i);
        if (!z || this.mClientManager.getCompleteClient().expendBitmap(bitmap2) == null) {
            bitmap3 = bitmap2;
        } else {
            bitmap3 = this.mClientManager.getCompleteClient().expendBitmap(bitmap2);
        }
        Bitmap d = BitmapUtil.d(extractBitmapSize[0], extractBitmapSize[1], Bitmap.Config.ARGB_8888);
        EliminateMaskHelper.extractLayersByMask(d, bitmap, bitmap3);
        List<List<Point>> detectContour = this.mClientManager.getContourClient().detectContour(d, extractBitmapSize[0], extractBitmapSize[1], 0);
        if (detectContour.isEmpty()) {
            cj0.f(TAG, "[extractSelectedLayer] expandPoints is empty", null);
            return null;
        }
        Rect extractRect = getExtractRect(detectContour);
        Bitmap e = BitmapUtil.e(d, extractRect);
        if (e == null) {
            String str = TAG;
            cj0.f(str, "[extractSelectedLayer] crop expandImage error, point:" + detectContour, null);
            return null;
        }
        d.recycle();
        Bitmap f = BitmapUtil.f(bitmap2, i, true);
        List<List<Point>> detectContour2 = this.mClientManager.getContourClient().detectContour(f, extractBitmapSize[0], extractBitmapSize[1], 0);
        if (detectContour2.isEmpty()) {
            cj0.f(TAG, "[extractSelectedLayer] maskPoints is empty", null);
            return null;
        }
        Bitmap e2 = BitmapUtil.e(f, extractRect);
        if (e2 == null) {
            String str2 = TAG;
            cj0.f(str2, "[extractSelectedLayer] crop mastImage error, point:" + detectContour2, null);
            return null;
        }
        Bitmap.Config config = e2.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ALPHA_8;
        if (config != config2) {
            e2 = e2.copy(config2, false);
        }
        if (f != null) {
            f.recycle();
        }
        LayerInfo layerInfo = new LayerInfo();
        layerInfo.setContentBitmap(e);
        layerInfo.setPoints(pointToArray(detectContour2));
        layerInfo.setMaskBitmap(e2);
        layerInfo.setMaskRect(new RectF((float) extractRect.left, (float) extractRect.top, (float) extractRect.right, (float) extractRect.bottom));
        return layerInfo;
    }
}
