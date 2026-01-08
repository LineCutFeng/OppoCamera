package com.oplus.dmp.sdk.querypreprocess.processor;

import androidx.annotation.NonNull;
import com.oplus.dmp.sdk.analyzer.normalize.LocalComposedNormalizer;
import com.oplus.dmp.sdk.querypreprocess.ProcessedQuery;
import com.oplus.dmp.sdk.querypreprocess.QueryPreProcessContext;

/* loaded from: classes5.dex */
public class LocalQueryNormalizeProcessor implements IQueryPreProcessor {
    public LocalComposedNormalizer mLocalComposedNormalizer;

    public LocalQueryNormalizeProcessor(int i) {
        this.mLocalComposedNormalizer = new LocalComposedNormalizer(i);
    }

    @Override // com.oplus.dmp.sdk.querypreprocess.processor.IQueryPreProcessor
    public void process(@NonNull QueryPreProcessContext queryPreProcessContext) {
        ProcessedQuery processedQuery;
        String normalize = this.mLocalComposedNormalizer.normalize(queryPreProcessContext.getProcessingQuery());
        queryPreProcessContext.setProcessingQuery(normalize);
        if (queryPreProcessContext.getOriginalQuery().equals(normalize)) {
            processedQuery = new ProcessedQuery(normalize);
        } else {
            processedQuery = new ProcessedQuery(normalize, 1);
        }
        queryPreProcessContext.addProcessedQuery(processedQuery);
    }
}
