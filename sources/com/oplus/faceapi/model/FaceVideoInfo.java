package com.oplus.faceapi.model;

import android.graphics.PointF;
import android.graphics.Rect;
import com.oplus.aiunit.vision.tmc;

/* loaded from: classes5.dex */
public class FaceVideoInfo {
    public int age;
    public FaceAttrInfo attr_info;
    public float eyeDist;
    public byte[] feature;
    public int frame;
    public int groupId;
    public float pitch;
    public PointF[] points;
    public float quality;
    public long readableTime;
    public Rect rect;
    public float roll;
    public float score;
    public int sex;
    public long time;
    public float yaw;
    public int frameType = -1;
    public int face_count = 0;

    public String toString() {
        StringBuilder sb = new StringBuilder("FaceInfo(rect:");
        sb.append(this.rect);
        sb.append(" faceScore:");
        sb.append(this.score);
        sb.append(" groupId:");
        sb.append(this.groupId);
        sb.append(" quality:");
        sb.append(this.quality);
        sb.append(" frame:");
        sb.append(this.frame);
        sb.append(" time:");
        sb.append(this.time);
        sb.append("readableTime:");
        return tmc.a(sb, this.readableTime, " ms )");
    }
}
