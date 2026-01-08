package com.oplus.gallery.framework.abilities.scan.memories;

import co.polarr.processing.entities.ResultItem;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ns7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class GroupingResult {
    public ResultItem mBestItem;
    public List<List<ResultItem>> mOptFiles = new ArrayList();
    public List<ResultItem> mBadFiles = new ArrayList();
    public List<ResultItem> mDroppedFiles = new ArrayList();

    public boolean available() {
        List<List<ResultItem>> list = this.mOptFiles;
        if (list == null || list.size() <= 0) {
            return false;
        }
        return true;
    }

    public void debug(String str, String str2) {
        try {
            List<List<ResultItem>> list = this.mOptFiles;
            if (list != null) {
                int i = 0;
                for (List<ResultItem> list2 : list) {
                    if (list2 != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str2);
                        sb.append("_opt, index=");
                        int i2 = i + 1;
                        sb.append(i);
                        sb.append(", count=");
                        sb.append(list2.size());
                        kg8.d(str, sb.toString());
                        Iterator<ResultItem> it = list2.iterator();
                        while (it.hasNext()) {
                            kg8.d(str, str2 + "_opt, feature: " + new FeatureResult(it.next()).toString());
                        }
                        i = i2;
                    }
                }
            }
            List<ResultItem> list3 = this.mBadFiles;
            if (list3 != null) {
                Iterator<ResultItem> it2 = list3.iterator();
                while (it2.hasNext()) {
                    kg8.d(str, str2 + "bad, feature: " + new FeatureResult(it2.next()).toString());
                }
            }
            List<ResultItem> list4 = this.mDroppedFiles;
            if (list4 != null) {
                Iterator<ResultItem> it3 = list4.iterator();
                while (it3.hasNext()) {
                    kg8.d(str, str2 + "dropped, feature: " + new FeatureResult(it3.next()).toString());
                }
            }
        } catch (Exception e) {
            kg8.d("GroupingResult", "debug, e=" + e);
        }
    }

    public FeatureResult getBestItem() {
        ResultItem resultItem = this.mBestItem;
        if (resultItem != null) {
            return new FeatureResult(resultItem);
        }
        return null;
    }

    public String getBestItemPath() {
        ResultItem resultItem = this.mBestItem;
        if (resultItem != null) {
            return new FeatureResult(resultItem).getFilePath();
        }
        return null;
    }

    public void getItems(Map<String, ns7> map) {
        Iterator<List<ResultItem>> it = this.mOptFiles.iterator();
        int i = 1;
        while (true) {
            int i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            List<ResultItem> next = it.next();
            if (next != null && next.size() > 0) {
                for (ResultItem resultItem : next) {
                    FeatureResult featureResult = new FeatureResult(resultItem);
                    int i3 = i2 + 1;
                    if (i2 == 0) {
                        featureResult.setInVideo(true);
                    }
                    featureResult.setTagId(i);
                    map.put(featureResult.getFilePath(), new ns7(featureResult.getRatingAll(), featureResult.getTagId(), featureResult.isInVideo()));
                    i2 = i3;
                }
            }
            i++;
        }
        List<ResultItem> list = this.mBadFiles;
        if (list != null) {
            for (ResultItem resultItem2 : list) {
                FeatureResult featureResult2 = new FeatureResult(resultItem2);
                featureResult2.setInVideo(false);
                featureResult2.setTagId(0);
                map.put(featureResult2.getFilePath(), new ns7(featureResult2.getRatingAll(), featureResult2.getTagId(), featureResult2.isInVideo()));
            }
        }
        List<ResultItem> list2 = this.mDroppedFiles;
        if (list2 != null) {
            for (ResultItem resultItem3 : list2) {
                FeatureResult featureResult3 = new FeatureResult(resultItem3);
                featureResult3.setInVideo(false);
                featureResult3.setTagId(0);
                map.put(featureResult3.getFilePath(), new ns7(featureResult3.getRatingAll(), featureResult3.getTagId(), featureResult3.isInVideo()));
            }
        }
    }
}
