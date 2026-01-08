package com.oplus.facedetectionapi.model;

import android.graphics.PointF;
import android.graphics.Rect;
import com.oplus.aiunit.vision.j61;
import java.io.Serializable;

/* loaded from: classes5.dex */
public class FaceInfo implements Serializable {
    private static final long serialVersionUID = 1;
    public int age;
    public Rect attributeFaceRect;
    public Rect detectionRect;
    public float eyeDist;
    public PointF[] faceMorePoints;
    public int faceOrientation;
    public PointF[] facePoints;
    public Rect faceRect;
    public float factorBeyond;
    public int factorInside;
    public float factorRoll;
    public int factorSingle;
    public float factorTiny;
    public float happyScore;
    public int id;
    public byte[] occlusion;
    public float pitch;
    public float roll;
    public float score;
    public float surpriseScore;
    public float yaw;
    public float factorSource = 1.0f;
    public int factorSpoof = 1;
    public float eyeOpenWidth = 0.0f;
    public float facePixelMean = 0.0f;

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("FaceInfo(");
        sb.append(this.faceRect);
        sb.append(", ");
        return j61.a(sb, this.score, ")");
    }

    @Override // java.lang.Object
    public FaceInfo clone() {
        FaceInfo faceInfo = new FaceInfo();
        Rect rect = new Rect();
        faceInfo.faceRect = rect;
        faceInfo.facePoints = new PointF[this.facePoints.length];
        rect.set(this.faceRect);
        Rect rect2 = new Rect();
        faceInfo.attributeFaceRect = rect2;
        rect2.set(this.attributeFaceRect);
        Rect rect3 = new Rect();
        faceInfo.detectionRect = rect3;
        rect3.set(this.detectionRect);
        int i = 0;
        int i2 = 0;
        while (true) {
            PointF[] pointFArr = faceInfo.facePoints;
            if (i2 >= pointFArr.length) {
                break;
            }
            pointFArr[i2] = new PointF();
            faceInfo.facePoints[i2].set(this.facePoints[i2]);
            i2++;
        }
        byte[] bArr = this.occlusion;
        if (bArr != null && bArr.length > 0) {
            byte[] bArr2 = new byte[bArr.length];
            faceInfo.occlusion = bArr2;
            byte[] bArr3 = this.occlusion;
            System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
        }
        faceInfo.faceMorePoints = new PointF[this.faceMorePoints.length];
        while (true) {
            PointF[] pointFArr2 = faceInfo.faceMorePoints;
            if (i < pointFArr2.length) {
                pointFArr2[i] = new PointF();
                faceInfo.faceMorePoints[i].set(this.faceMorePoints[i]);
                i++;
            } else {
                faceInfo.faceOrientation = this.faceOrientation;
                faceInfo.id = this.id;
                faceInfo.score = this.score;
                faceInfo.yaw = this.yaw;
                faceInfo.pitch = this.pitch;
                faceInfo.roll = this.roll;
                faceInfo.eyeDist = this.eyeDist;
                faceInfo.factorInside = this.factorInside;
                faceInfo.factorBeyond = this.factorBeyond;
                faceInfo.factorRoll = this.factorRoll;
                faceInfo.factorSingle = this.factorSingle;
                faceInfo.factorSource = this.factorSource;
                faceInfo.factorSpoof = this.factorSpoof;
                faceInfo.factorTiny = this.factorTiny;
                faceInfo.happyScore = this.happyScore;
                faceInfo.surpriseScore = this.surpriseScore;
                faceInfo.age = this.age;
                faceInfo.eyeOpenWidth = this.eyeOpenWidth;
                faceInfo.facePixelMean = this.facePixelMean;
                return faceInfo;
            }
        }
    }
}
