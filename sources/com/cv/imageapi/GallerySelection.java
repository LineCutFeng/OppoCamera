package com.cv.imageapi;

import android.util.Log;
import com.cv.imageapi.model.CvClassifyLabel;
import com.cv.imageapi.model.ImageInfo;
import com.cv.imageapi.model.SelectionLabelInfo;
import com.oplus.aiunit.vision.gb5;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public class GallerySelection {
    private final String TAG = "GallerySelection";
    private float lowIQAThreshold = 3.1f;
    private float highIQAThreshold = 3.4f;
    private final String version = "GallerySelection_v1.1.8";
    private HashMap<Integer, SelectionLabelInfo> selectionLabel = new HashMap<>();
    private HashMap<Integer, Float> topIQAThreshold = new HashMap<>();

    private boolean hasBlackOrMiddle(CvClassifyLabel[] cvClassifyLabelArr) {
        if (cvClassifyLabelArr == null || cvClassifyLabelArr.length == 0) {
            Log.e("GallerySelection", "label is null or empty!");
            return true;
        }
        int i = 0;
        for (CvClassifyLabel cvClassifyLabel : cvClassifyLabelArr) {
            if (!this.selectionLabel.containsKey(Integer.valueOf(cvClassifyLabel.mId))) {
                gb5.a(new StringBuilder(), cvClassifyLabel.mId, " is not include in this version!", "GallerySelection");
            } else if (this.selectionLabel.get(Integer.valueOf(cvClassifyLabel.mId)).isBlackLabel) {
                Log.i("GallerySelection", cvClassifyLabel.mId + " is black label!");
                return true;
            } else if (this.selectionLabel.get(Integer.valueOf(cvClassifyLabel.mId)).isMiddleLabel) {
                Log.i("GallerySelection", cvClassifyLabel.mId + " is middle label!");
                i++;
            }
        }
        if (i == cvClassifyLabelArr.length) {
            return true;
        }
        return false;
    }

    public HashMap<String, Float> contentFilter(HashMap<String, ImageInfo> hashMap, List<List<String>> list, List<List<Float>> list2) {
        float f;
        HashMap<String, Float> hashMap2 = new HashMap<>();
        if (hashMap.size() == 0 || list.size() != list2.size()) {
            Log.e("GallerySelection", "Invalid input!");
            return null;
        } else if (this.selectionLabel.size() == 0) {
            Log.e("GallerySelection", "black list not set!");
            return null;
        } else {
            int i = -1;
            for (List<String> list3 : list) {
                i++;
                float f2 = -1.0f;
                int i2 = -1;
                String str = null;
                for (String str2 : list3) {
                    i2++;
                    if (hashMap.containsKey(str2) && !hasBlackOrMiddle(hashMap.get(str2).label)) {
                        float floatValue = list2.get(i).get(i2).floatValue();
                        if (floatValue > f2) {
                            str = str2;
                            f2 = floatValue;
                        }
                    }
                }
                if (str != null) {
                    ImageInfo imageInfo = hashMap.get(str);
                    if (this.topIQAThreshold.containsKey(Integer.valueOf(imageInfo.topLabel))) {
                        f = Math.min(this.highIQAThreshold, Math.max(this.lowIQAThreshold, this.topIQAThreshold.get(Integer.valueOf(imageInfo.topLabel)).floatValue()));
                    } else {
                        gb5.a(new StringBuilder("top label "), imageInfo.topLabel, " not included in IQA threshold!", "GallerySelection");
                        f = this.lowIQAThreshold;
                    }
                    float f3 = imageInfo.iqaScore;
                    if (f3 < f) {
                        Log.i("GallerySelection", "iqa score " + imageInfo.iqaScore + " too low!");
                    } else {
                        hashMap2.put(str, Float.valueOf(f3));
                    }
                }
            }
            return hashMap2;
        }
    }

    public float getHighIQAThreshold() {
        return this.highIQAThreshold;
    }

    public float getLowIQAThreshold() {
        return this.lowIQAThreshold;
    }

    public int getTopLabel(CvClassifyLabel[] cvClassifyLabelArr) {
        if (cvClassifyLabelArr == null || cvClassifyLabelArr.length == 0) {
            Log.e("GallerySelection", "Label is empty!");
            return 0;
        }
        CvClassifyLabel cvClassifyLabel = cvClassifyLabelArr[0];
        int i = cvClassifyLabel.mId;
        if (i == 0) {
            return 0;
        }
        float f = cvClassifyLabel.mScore;
        for (int i2 = 1; i2 < cvClassifyLabelArr.length; i2++) {
            CvClassifyLabel cvClassifyLabel2 = cvClassifyLabelArr[i2];
            float f2 = cvClassifyLabel2.mScore;
            if (f2 > f) {
                i = cvClassifyLabel2.mId;
                f = f2;
            }
        }
        if (this.selectionLabel.size() == 0) {
            Log.e("GallerySelection", "black list not set!");
            return 0;
        } else if (!this.selectionLabel.containsKey(Integer.valueOf(i))) {
            Log.e("GallerySelection", i + " not in black list!");
            return 0;
        } else {
            Log.i("GallerySelection", "label " + i + " with max prob " + f);
            return this.selectionLabel.get(Integer.valueOf(i)).topLabelID;
        }
    }

    public String getVersion() {
        return "GallerySelection_v1.1.8";
    }

    public void setHighIQAThreshold(float f) {
        if (f <= this.lowIQAThreshold) {
            Log.e("GallerySelection", "high threshold must be higher than high threshold!");
        } else {
            this.highIQAThreshold = f;
        }
    }

    public void setLowIQAThreshold(float f) {
        if (f >= this.highIQAThreshold) {
            Log.e("GallerySelection", "low threshold must be lower than high threshold!");
        } else {
            this.lowIQAThreshold = f;
        }
    }

    public void setSelectionLabel(HashMap<Integer, SelectionLabelInfo> hashMap) {
        this.selectionLabel = hashMap;
        Log.i("GallerySelection", "total label " + this.selectionLabel.size());
    }

    public void setTopLabelQualityAvg(HashMap<Integer, Float> hashMap) {
        if (hashMap == null || hashMap.size() == 0) {
            Log.e("GallerySelection", "null or empty!");
        } else {
            this.topIQAThreshold = hashMap;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r11v3, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    public HashMap<String, Float> contentFilter(HashMap<String, ImageInfo> hashMap, List<List<String>> list, List<List<Float>> list2, HashMap<String, Boolean> hashMap2, HashMap<String, Boolean> hashMap3, HashMap<String, Boolean> hashMap4) {
        Iterator<List<String>> it;
        Iterator<String> it2;
        float f;
        HashMap<String, Float> hashMap5 = new HashMap<>();
        String str = null;
        if (hashMap.size() == 0 || list.size() != list2.size()) {
            Log.e("GallerySelection", "Invalid input!");
            return null;
        } else if (this.selectionLabel.size() == 0) {
            Log.e("GallerySelection", "black list not set!");
            return null;
        } else {
            Iterator<List<String>> it3 = list.iterator();
            int i = -1;
            while (it3.hasNext()) {
                int i2 = 1;
                i++;
                float f2 = -1.0f;
                int i3 = -1;
                for (Iterator<String> it4 = it3.next().iterator(); it4.hasNext(); it4 = it2) {
                    String next = it4.next();
                    i3 += i2;
                    Boolean bool = Boolean.FALSE;
                    hashMap2.put(next, bool);
                    hashMap3.put(next, bool);
                    hashMap4.put(next, bool);
                    if (hashMap.containsKey(next)) {
                        hashMap4.put(next, Boolean.valueOf(i2 ^ hasBlackOrMiddle(hashMap.get(next).label)));
                        if (this.topIQAThreshold.containsKey(Integer.valueOf(hashMap.get(next).topLabel))) {
                            it = it3;
                            it2 = it4;
                            f = Math.min(this.highIQAThreshold, Math.max(this.lowIQAThreshold, this.topIQAThreshold.get(Integer.valueOf(hashMap.get(next).topLabel)).floatValue()));
                        } else {
                            it = it3;
                            it2 = it4;
                            gb5.a(new StringBuilder("top label "), hashMap.get(next).topLabel, " not included in IQA threshold!", "GallerySelection");
                            f = this.lowIQAThreshold;
                        }
                        hashMap3.put(next, Boolean.valueOf(hashMap.get(next).iqaScore >= f));
                        if (hashMap4.get(next).booleanValue()) {
                            float floatValue = list2.get(i).get(i3).floatValue();
                            if (floatValue > f2) {
                                f2 = floatValue;
                                str = next;
                            }
                            i2 = 1;
                            it3 = it;
                        }
                    } else {
                        it = it3;
                        it2 = it4;
                    }
                    i2 = 1;
                    it3 = it;
                }
                if (str != null) {
                    hashMap2.put(str, Boolean.TRUE);
                    if (hashMap3.get(str).booleanValue()) {
                        hashMap5.put(str, Float.valueOf(hashMap.get(str).iqaScore));
                    }
                }
                str = null;
                it3 = it3;
            }
            return hashMap5;
        }
    }
}
