package com.oplus.dmp.sdk.querypreprocess.processor;

import androidx.annotation.NonNull;
import com.oplus.dmp.sdk.analyzer.local.dict.manager.DictManager;
import com.oplus.dmp.sdk.querypreprocess.ProcessedQuery;
import com.oplus.dmp.sdk.querypreprocess.QueryPreProcessContext;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes5.dex */
public class ErrorCorrectProcessor implements IQueryPreProcessor {
    @Override // com.oplus.dmp.sdk.querypreprocess.processor.IQueryPreProcessor
    public void process(@NonNull QueryPreProcessContext queryPreProcessContext) {
        List<String> list;
        HashMap<String, List<String>> errorCorrectDict = DictManager.getInstance().getErrorCorrectDict();
        if (!(errorCorrectDict == null || errorCorrectDict.isEmpty() || !errorCorrectDict.containsKey(queryPreProcessContext.getOriginalQuery()) || (list = errorCorrectDict.get(queryPreProcessContext.getOriginalQuery())) == null || list.isEmpty())) {
            for (String str : list) {
                queryPreProcessContext.addProcessedQuery(new ProcessedQuery(str, 2));
            }
        }
    }
}
