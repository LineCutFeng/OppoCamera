package com.meishe.libait;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class NvsImageContentInfo {
    public static final int IMAGE_CONTENT_TYPE_HUMAN = 0;
    public static final int IMAGE_CONTENT_TYPE_UNDEFINED = -1;
    public int contentType = -1;
    public List<HumanInfo> humanInfoArray = new ArrayList();

    /* loaded from: classes6.dex */
    public static class FaceInfo {
        public Rect bbox;
        public ArrayList<Float> landmarks;

        public Rect getBbox() {
            return this.bbox;
        }

        public ArrayList<Float> getLandmarks() {
            return this.landmarks;
        }
    }

    /* loaded from: classes6.dex */
    public static class HumanInfo {
        public FaceInfo faceInfo;

        public FaceInfo getFaceInfo() {
            return this.faceInfo;
        }
    }

    public HumanInfo getHumanInfo(int i) {
        if (i < 0 || i >= this.humanInfoArray.size()) {
            return null;
        }
        return this.humanInfoArray.get(i);
    }
}
