package com.oplus.tbluniformeditor.plugins.watermark.data;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.ou8;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AiWatermarkMasterParams {
    private RectF mImageDisplayRect;
    private RectF mOverlayDisplayRect;
    private String mPluginName;
    private String mStyleId;
    private JSONObject mStyleJsonObject;

    public AiWatermarkMasterParams(String str, String str2, JSONObject jSONObject, RectF rectF, RectF rectF2) {
        this.mPluginName = str;
        this.mStyleId = str2;
        this.mStyleJsonObject = jSONObject;
        this.mOverlayDisplayRect = rectF;
        this.mImageDisplayRect = rectF2;
    }

    public RectF getImageDisplayRect() {
        return this.mImageDisplayRect;
    }

    public RectF getOverlayDisplayRect() {
        return this.mOverlayDisplayRect;
    }

    public String getPluginName() {
        return this.mPluginName;
    }

    public String getStyleId() {
        return this.mStyleId;
    }

    public JSONObject getmStyleJsonObject() {
        return this.mStyleJsonObject;
    }

    public boolean isAiMasterWatermark() {
        String str = this.mStyleId;
        if (str == null || str.isEmpty()) {
            return false;
        }
        return true;
    }

    public boolean isValidParamsForAddWatermark() {
        if (iyl.a(this.mStyleId) || this.mStyleJsonObject == null) {
            return false;
        }
        return true;
    }

    public boolean isValidParamsForRemoveWatermark() {
        if (iyl.a(this.mStyleId) || this.mStyleJsonObject == null || (this.mImageDisplayRect == null && this.mOverlayDisplayRect == null)) {
            return false;
        }
        return true;
    }

    public void setImageDisplayRect(RectF rectF) {
        this.mImageDisplayRect = rectF;
    }

    public void setOverlayDisplayRect(RectF rectF) {
        this.mOverlayDisplayRect = rectF;
    }

    public void setPluginName(String str) {
        this.mPluginName = str;
    }

    public void setStyleId(String str) {
        this.mStyleId = str;
    }

    public void setStyleJsonObject(JSONObject jSONObject) {
        this.mStyleJsonObject = jSONObject;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AiWatermarkMasterParams{pluginName='");
        sb.append(this.mPluginName);
        sb.append("', styleId='");
        sb.append(this.mStyleId);
        sb.append("', styleJsonObject=");
        sb.append(this.mStyleJsonObject);
        sb.append(", imageDisplayRect=");
        return ou8.a(sb, this.mImageDisplayRect, '}');
    }
}
