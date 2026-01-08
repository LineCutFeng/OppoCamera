package com.oplus.dmp.sdk.querypreprocess;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cic;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

/* loaded from: classes5.dex */
public class ProcessedQuery {
    public static final int BLACK_LIST = 4;
    public static final int ERROR_CORRECT = 2;
    public static final int NORMALIZE = 1;
    public static final int NOT_RESULT = 0;
    public static final int SYNONYM = 3;
    @Nullable
    public Map<String, String> info;
    public int resultType;
    public String rewrittenQuery;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface ResultType {
    }

    public ProcessedQuery(String str) {
        this.rewrittenQuery = str;
        this.resultType = 0;
    }

    @Nullable
    public Map<String, String> getInfo() {
        return this.info;
    }

    public String getRewrittenQuery() {
        return this.rewrittenQuery;
    }

    public int getType() {
        return this.resultType;
    }

    public void setInfo(@Nullable Map<String, String> map) {
        this.info = map;
    }

    public void setRewrittenQuery(String str) {
        this.rewrittenQuery = str;
    }

    public void setType(int i) {
        this.resultType = i;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.rewrittenQuery);
        sb.append(", ");
        return cic.a(sb, this.resultType, "]");
    }

    public ProcessedQuery(String str, int i) {
        this.rewrittenQuery = str;
        this.resultType = i;
    }

    public ProcessedQuery(String str, int i, @Nullable Map<String, String> map) {
        this.rewrittenQuery = str;
        this.resultType = i;
        this.info = map;
    }
}
