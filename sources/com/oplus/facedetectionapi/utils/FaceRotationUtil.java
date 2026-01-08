package com.oplus.facedetectionapi.utils;

import android.graphics.PointF;
import android.graphics.Rect;
import com.oplus.facedetectionapi.model.FaceInfo;

/* loaded from: classes5.dex */
public class FaceRotationUtil {
    public static void rotateFaceInfo(FaceInfo faceInfo, int i, int i2, boolean z, int i3) {
        if (faceInfo != null) {
            rotateFaceRect(faceInfo.faceRect, i, i2, z, i3);
            int i4 = 0;
            int i5 = 0;
            while (true) {
                PointF[] pointFArr = faceInfo.facePoints;
                if (i5 < pointFArr.length) {
                    rotatePoints(pointFArr[i5], i, i2, z, i3);
                    i5++;
                }
            }
            while (true) {
                PointF[] pointFArr2 = faceInfo.faceMorePoints;
                if (i4 < pointFArr2.length) {
                    rotatePoints(pointFArr2[i4], i, i2, z, i3);
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public static void rotateFaceInfos(FaceInfo[] faceInfoArr, int i, int i2, boolean z, int i3) {
        if (!(faceInfoArr == null || faceInfoArr.length == 0)) {
            for (FaceInfo faceInfo : faceInfoArr) {
                rotateFaceInfo(faceInfo, i, i2, z, i3);
            }
        }
    }

    public static Rect rotateFaceRect(Rect rect, int i, int i2, boolean z, int i3) {
        if (i3 != 0) {
            if (i3 == 90) {
                int i4 = rect.left;
                rect.left = i2 - rect.bottom;
                int i5 = rect.right;
                rect.bottom = i5;
                rect.right = i2 - rect.top;
                rect.top = i4;
                if (z) {
                    rect.top = i - i5;
                    rect.bottom = i - i4;
                }
            } else if (i3 == 180) {
                rect.top = i2 - rect.top;
                rect.bottom = i2 - rect.bottom;
                if (!z) {
                    rect.left = i - rect.left;
                    rect.right = i - rect.right;
                }
            } else if (i3 == 270) {
                int i6 = rect.left;
                int i7 = rect.right;
                rect.bottom = i7;
                rect.top = i6;
                rect.left = i2 - (i2 - rect.top);
                rect.right = i2 - (i2 - rect.bottom);
                if (!z) {
                    rect.top = i - i7;
                    rect.bottom = i - i6;
                }
            }
        } else if (z) {
            rect.left = i - rect.left;
            rect.right = i - rect.right;
        }
        return rect;
    }

    public static PointF rotatePoints(PointF pointF, int i, int i2, boolean z, int i3) {
        if (i3 != 0) {
            if (i3 == 90) {
                float f = pointF.x;
                pointF.x = ((float) i2) - pointF.y;
                pointF.y = f;
                if (z) {
                    pointF.y = ((float) i) - f;
                }
            } else if (i3 == 180) {
                pointF.y = ((float) i2) - pointF.y;
                if (!z) {
                    pointF.x = ((float) i) - pointF.x;
                }
            } else if (i3 == 270) {
                float f2 = pointF.y;
                float f3 = pointF.x;
                pointF.y = f3;
                pointF.x = f2;
                if (!z) {
                    pointF.y = ((float) i) - f3;
                }
            }
        } else if (z) {
            pointF.x = ((float) i) - pointF.x;
        }
        return pointF;
    }
}
