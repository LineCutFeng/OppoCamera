package com.oplus.dmp.sdk.querypreprocess;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class QueryPreProcessContext {
    @NonNull
    private final String originalQuery;
    @NonNull
    private String processingQuery;
    @Nullable
    private List<ProcessedQuery> results;

    public QueryPreProcessContext(@NonNull String str) {
        this.originalQuery = str;
        this.processingQuery = str;
    }

    public void addProcessedQuery(ProcessedQuery processedQuery) {
        if (this.results == null) {
            this.results = new ArrayList();
        }
        this.results.add(processedQuery);
    }

    @NonNull
    public String getOriginalQuery() {
        return this.originalQuery;
    }

    @NonNull
    public String getProcessingQuery() {
        return this.processingQuery;
    }

    public List<ProcessedQuery> getResults() {
        List<ProcessedQuery> list = this.results;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public void setProcessingQuery(@NonNull String str) {
        this.processingQuery = str;
    }
}
