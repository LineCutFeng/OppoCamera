package com.oplus.facedetectionapi.utils;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Log;
import com.oplus.facedetectionapi.model.FaceInfo;

/* loaded from: classes5.dex */
public class FaceDrawUtil {
    public static final boolean DEBUG = true;
    public static final String TAG = "FaceDrawUtil";

    public static void drawFace(Canvas canvas, FaceInfo faceInfo, Paint paint) {
        if (canvas == null || faceInfo == null) {
            Log.w("FaceDrawUtil", "drawFace canvas or faces is null !");
            return;
        }
        paint.setColor(-574147);
        drawFaceRect(canvas, faceInfo.faceRect, paint);
        for (int i = 0; i < faceInfo.facePoints.length; i++) {
            if (faceInfo.occlusion[i] != 0) {
                paint.setColor(-574147);
            } else {
                paint.setColor(-16776961);
            }
            PointF pointF = faceInfo.facePoints[i];
            canvas.drawPoint(pointF.x, pointF.y, paint);
        }
    }

    public static void drawFaceRect(Canvas canvas, Rect rect, Paint paint) {
        if (canvas != null) {
            canvas.drawRect(rect, paint);
        }
    }

    public static void drawFaces(Canvas canvas, FaceInfo[] faceInfoArr, Paint paint) {
        if (canvas == null || faceInfoArr == null) {
            Log.w("FaceDrawUtil", "drawFaces canvas or faces is null !");
            return;
        }
        for (FaceInfo faceInfo : faceInfoArr) {
            drawFace(canvas, faceInfo, paint);
        }
    }

    public static void drawPoints(Canvas canvas, PointF[] pointFArr, Paint paint) {
        if (canvas != null) {
            for (PointF pointF : pointFArr) {
                canvas.drawPoint(pointF.x, pointF.y, paint);
            }
        }
    }
}
