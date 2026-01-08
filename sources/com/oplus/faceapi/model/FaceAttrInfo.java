package com.oplus.faceapi.model;

import com.oplus.aiunit.vision.j61;

/* loaded from: classes5.dex */
public class FaceAttrInfo {
    public int age;
    public int attractive;
    public float avgPupilAvgCorner;
    public float avgPupilCenterOffset;
    public float beardScore;
    public float beauty;
    public int cover;
    public int emotion;
    public float emotionScore;
    public int expressionDetail;
    public float eyeGlassScore;
    public float eyeOpenScore;
    public float faceCoverExpression;
    public float faceCoverScore;
    public float faceExpressionScore;
    public float happyScore;
    public boolean hasBeard;
    public boolean hasEyeGlass;
    public boolean hasMask;
    public boolean hasSunGlass;
    public boolean isEyeOpen;
    public boolean isMouthOpen;
    public boolean isSmile;
    public float maskScore;
    public float maxPupilCenterOffset;
    public float maxPupilEdgeOffset;
    public float mouthDownHScore;
    public float mouthOpenInnerScore;
    public float mouthOpenOuterScore;
    public float mouthOpenScore;
    public int quality;
    public int qualityScore;
    public int race;
    public int sex;
    public float sexScore;
    public int skinLuma;
    public int skinQuality;
    public float smileScore;
    public float sunGlassScore;
    public float surpriseScore;
    public float visMouthRatio;

    /* loaded from: classes5.dex */
    public enum EmotionType {
        NEUTRAL(0),
        HAPPY(1),
        SAD(2),
        SURPRISE(3),
        FEAR(4),
        DISGUST(5),
        ANGRY(6);
        
        final int value;

        EmotionType(int i) {
            this.value = i;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FaceAttrInfo [age=");
        sb.append(this.age);
        sb.append(", sex=");
        sb.append(this.sex);
        sb.append(", sexScore=");
        sb.append(this.sexScore);
        sb.append(", attractive=");
        sb.append(this.attractive);
        sb.append(", hasEyeGlass=");
        sb.append(this.hasEyeGlass);
        sb.append(", eyeGlassScore=");
        sb.append(this.eyeGlassScore);
        sb.append(", hasSunGlass=");
        sb.append(this.hasSunGlass);
        sb.append(", sunGlassScore=");
        sb.append(this.sunGlassScore);
        sb.append(", isSmile=");
        sb.append(this.isSmile);
        sb.append(", smileScore=");
        sb.append(this.smileScore);
        sb.append(", hasMask=");
        sb.append(this.hasMask);
        sb.append(", maskScore=");
        sb.append(this.maskScore);
        sb.append(", race=");
        sb.append(this.race);
        sb.append(", isEyeOpen=");
        sb.append(this.isEyeOpen);
        sb.append(", eyeOpenScore=");
        sb.append(this.eyeOpenScore);
        sb.append(", isMouthOpen=");
        sb.append(this.isMouthOpen);
        sb.append(", mouthOpenScore=");
        sb.append(this.mouthOpenScore);
        sb.append(", hasBeard=");
        sb.append(this.hasBeard);
        sb.append(", beardScore=");
        sb.append(this.beardScore);
        sb.append(", emotion=");
        sb.append(this.emotion);
        sb.append(", emotionScore=");
        sb.append(this.emotionScore);
        sb.append(", happyScore=");
        sb.append(this.happyScore);
        sb.append(", surpriseScore=");
        sb.append(this.surpriseScore);
        sb.append(", beauty=");
        sb.append(this.beauty);
        sb.append(", faceExpressionScore=");
        sb.append(this.faceExpressionScore);
        sb.append(", qualityScore=");
        sb.append(this.qualityScore);
        sb.append(", mouthOpenInnerScore=");
        sb.append(this.mouthOpenInnerScore);
        sb.append(", mouthOpenOuterScore=");
        sb.append(this.mouthOpenOuterScore);
        sb.append(", visMouthRatio=");
        sb.append(this.visMouthRatio);
        sb.append(", maxPupilCenterOffset=");
        sb.append(this.maxPupilCenterOffset);
        sb.append(", avgPupilCenterOffset=");
        sb.append(this.avgPupilCenterOffset);
        sb.append(", maxPupilEdgeOffset=");
        sb.append(this.maxPupilEdgeOffset);
        sb.append(", avgPupilAvgCorner=");
        sb.append(this.avgPupilAvgCorner);
        sb.append(", mouthDownHScore=");
        sb.append(this.mouthDownHScore);
        sb.append(", expressionDetail=");
        sb.append(this.expressionDetail);
        sb.append(", faceCoverScore=");
        sb.append(this.faceCoverScore);
        sb.append(", faceCoverExpression=");
        return j61.a(sb, this.faceCoverExpression, "]");
    }
}
