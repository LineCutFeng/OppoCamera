package com.oplus.dmp.sdk.search.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.oplus.dmp.sdk.common.exception.IllegalArgumentException;
import com.oplus.dmp.sdk.search.bean.SearchTerm;
import java.util.List;

/* loaded from: classes5.dex */
public class SubstringMatchRecallStrategyParam {
    @SerializedName("fieldNames")
    private List<String> mFieldNames;
    @SerializedName("fieldRelation")
    private FieldRelation mFieldRelation;
    @SerializedName("isSearchContent")
    private boolean mIsSearchContent;
    @SerializedName("keyword")
    private String mKeyword;
    @SerializedName("matchPattern")
    private SearchTerm.MatchPattern mMatchPattern;

    /* loaded from: classes5.dex */
    public enum FieldRelation {
        OR,
        AND
    }

    public SubstringMatchRecallStrategyParam(String str, String... strArr) {
        this(str, SearchTerm.MatchPattern.SUBSTRING, FieldRelation.OR, false, strArr);
    }

    public List<String> getFieldNames() {
        return this.mFieldNames;
    }

    public SubstringMatchRecallStrategyParam(String str, SearchTerm.MatchPattern matchPattern, FieldRelation fieldRelation, boolean z, String... strArr) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("keyword is empty in like recall strategy param", 17);
        } else if (matchPattern == null) {
            throw new IllegalArgumentException("matchPattern is null in like recall strategy param", 18);
        } else if (fieldRelation != null) {
            this.mFieldNames = List.of((Object[]) strArr);
            this.mFieldRelation = fieldRelation;
            this.mKeyword = str;
            this.mMatchPattern = matchPattern;
            this.mIsSearchContent = z;
        } else {
            throw new IllegalArgumentException("in the relation of field names list is null in like recall strategy param", 19);
        }
    }
}
