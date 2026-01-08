package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.mask;

import com.baidu.mapauto.auth.net.a;
import com.google.gson.annotations.SerializedName;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.MeicamRegionInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class MeicamMaskRegionInfo {
    public static final int MASK_REGION_TYPE_CUBIC_CURVE = 2;
    public static final int MASK_REGION_TYPE_ELLIPSE2D = 3;
    public static final int MASK_REGION_TYPE_NONE = 0;
    public static final int MASK_REGION_TYPE_POLYGON = 1;
    private transient StringBuilder mStringBuilder;
    @SerializedName(a.b)
    @Deprecated
    private List<MeicamRegionInfo> mRegionInfoArrayTmp = new ArrayList();
    @SerializedName("mRegionInfoArray")
    private List<MeicamRegionInfo> mRegionInfoArray = new ArrayList();

    public void addRegionInfo(MeicamRegionInfo meicamRegionInfo) {
        List<MeicamRegionInfo> list = this.mRegionInfoArray;
        if (list != null && !list.contains(meicamRegionInfo)) {
            this.mRegionInfoArray.add(meicamRegionInfo);
        }
        this.mRegionInfoArrayTmp = this.mRegionInfoArray;
    }

    public List<MeicamRegionInfo> getRegionInfoArray() {
        List<MeicamRegionInfo> list = this.mRegionInfoArray;
        if (list == null || list.isEmpty()) {
            this.mRegionInfoArray = this.mRegionInfoArrayTmp;
        }
        if (this.mRegionInfoArray == null) {
            this.mRegionInfoArray = new ArrayList();
        }
        return this.mRegionInfoArray;
    }

    public String logTestIfNeed() {
        List<MeicamRegionInfo> list = this.mRegionInfoArray;
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb = this.mStringBuilder;
        if (sb == null) {
            this.mStringBuilder = new StringBuilder();
        } else {
            sb.delete(0, sb.length());
        }
        for (MeicamRegionInfo meicamRegionInfo : this.mRegionInfoArray) {
            StringBuilder sb2 = this.mStringBuilder;
            sb2.append(meicamRegionInfo.toString());
            sb2.append(Constants.DataMigration.SPLIT_TAG);
        }
        return this.mStringBuilder.toString();
    }

    public void removeRegionInfoByIndex(int i) {
        if (i >= 0 && i < this.mRegionInfoArray.size()) {
            this.mRegionInfoArray.remove(i);
        }
    }
}
