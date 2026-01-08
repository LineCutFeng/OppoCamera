package com.heytap.cloudkit.libcommon.db.io;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;
import com.heytap.cloudkit.libcommon.bean.io.LargeFileRules;
import com.oplus.aiunit.vision.mu7;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;

@Entity(tableName = "CloudSliceRule")
@Keep
/* loaded from: classes6.dex */
public class CloudSliceRule {
    @ColumnInfo(defaultValue = GalleryOpenProvider.STRING_FALSE, name = "enable_encryption")
    private boolean enableEncryption;
    @ColumnInfo(defaultValue = "", name = "large_file_rules")
    private String largeFileRulesJson;
    @ColumnInfo(name = "small_file_threshold")
    private long smallFileThreshold;
    @NonNull
    @PrimaryKey
    @ColumnInfo(defaultValue = "", name = "rule_id")
    private String ruleId = "";
    @ColumnInfo(defaultValue = "0", name = "time")
    private long time = 0;
    @SerializedName("largeFileRules")
    @Ignore
    private List<LargeFileRules> largeFileRules = new ArrayList();

    public List<LargeFileRules> getLargeFileRules() {
        return this.largeFileRules;
    }

    public String getLargeFileRulesJson() {
        return this.largeFileRulesJson;
    }

    public String getRuleId() {
        return this.ruleId;
    }

    public long getSmallFileThreshold() {
        return this.smallFileThreshold;
    }

    public long getTime() {
        return this.time;
    }

    public boolean isEnableEncryption() {
        return this.enableEncryption;
    }

    public void setEnableEncryption(boolean z) {
        this.enableEncryption = z;
    }

    public void setLargeFileRules(List<LargeFileRules> list) {
        this.largeFileRules = list;
    }

    public void setLargeFileRulesJson(String str) {
        this.largeFileRulesJson = str;
    }

    public void setRuleId(String str) {
        this.ruleId = str;
    }

    public void setSmallFileThreshold(long j) {
        this.smallFileThreshold = j;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CloudSliceRule{ruleId='");
        sb.append(this.ruleId);
        sb.append("', smallFileThreshold=");
        sb.append(this.smallFileThreshold);
        sb.append(", enableEncryption=");
        sb.append(this.enableEncryption);
        sb.append(", largeFileRulesJson='");
        sb.append(this.largeFileRulesJson);
        sb.append("', time=");
        return mu7.a(sb, this.time, '}');
    }
}
