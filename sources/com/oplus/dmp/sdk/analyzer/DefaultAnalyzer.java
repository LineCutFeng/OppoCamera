package com.oplus.dmp.sdk.analyzer;

import android.os.Bundle;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.jfc;
import com.oplus.aiunit.vision.n95;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.dmp.sdk.GlobalContext;
import com.oplus.dmp.sdk.analyzer.bean.AnalyzedResult;
import com.oplus.dmp.sdk.analyzer.bean.AnalyzedTerm;
import com.oplus.dmp.sdk.analyzer.bean.TimeRange;
import com.oplus.dmp.sdk.analyzer.local.LocalAnalyzer;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeEntity;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerCollection;
import com.oplus.dmp.sdk.analyzer.tokenizer.Normalizer;
import com.oplus.dmp.sdk.common.exception.ParseException;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.common.utils.GsonHelper;
import com.oplus.dmp.sdk.connector.AnalyzeServiceProxy;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

/* loaded from: classes5.dex */
public class DefaultAnalyzer implements IAnalyzer {
    private static final String BUNDLE_KEY_CUSTOM_TIME_EXTRACT = "custom_time_extract";
    private static final int CUSTOM_TIME_CANCEL_YEAR_AND_MONTH_TIME_LIMIT = 1002;
    private static final int CUSTOM_TIME_CANCEL_YEAR_TIME_LIMIT = 1001;
    private static final String METHOD_ANALYZE = "query_analyze";
    private static final String REQUEST_NORMALIZER_KEY = "normalizers";
    private static final String REQUEST_QUERIES_KEY = "queries";
    private static final String SDK_SOURCE = "sdk";
    private static final String SOURCE_KEY = "source";
    private static final String TAG = "DefaultAnalyzer";
    private static final String TIME_TAG = "time";
    private static final String TIME_WORD_CLZ = "t";
    private static final List<Normalizer> DEFAULT_NORMALIZER = new ArrayList<Normalizer>() { // from class: com.oplus.dmp.sdk.analyzer.DefaultAnalyzer.1
        {
            add(Normalizer.TO_SIMPLIFIED_CHINESE);
            add(Normalizer.TO_LOWER);
        }
    };
    private static final Type QUERIES_ANALYZE_RESULT_TYPE = new TypeToken<List<List<AnalyzedTerm>>>() { // from class: com.oplus.dmp.sdk.analyzer.DefaultAnalyzer.2
    }.getType();
    private static final Type TIME_RANGE_RESULT_TYPE = new TypeToken<List<List<TimeRange>>>() { // from class: com.oplus.dmp.sdk.analyzer.DefaultAnalyzer.3
    }.getType();
    private static final Type TIME_ENTITY_RESULT_TYPE = new TypeToken<List<List<TimeEntity>>>() { // from class: com.oplus.dmp.sdk.analyzer.DefaultAnalyzer.4
    }.getType();
    private final AnalyzeServiceProxy mRemoteConn = new AnalyzeServiceProxy();
    public final LocalAnalyzer mLocalAnalyzer = new LocalAnalyzer();

    private static List<AnalyzedTerm> analyzeForTimeTerm(String str) {
        AnalyzedTerm analyzedTerm = new AnalyzedTerm(str, 0.0d, 0, 0, false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(analyzedTerm);
        return arrayList;
    }

    private Double averageWeight(List<AnalyzedTerm> list, int i, int i2) {
        int i3 = i2 - i;
        double d = 0.0d;
        if (i3 < 0) {
            return Double.valueOf(0.0d);
        }
        while (i <= i2) {
            d += list.get(i).getWeight();
            i++;
        }
        return Double.valueOf(d / ((double) (i3 + 1)));
    }

    private AnalyzedResult buildResult(List<AnalyzedTerm> list, String str, List<TimeEntity> list2) {
        if (list2 == null || list2.isEmpty()) {
            return buildResultWithLocalAnalyzer(list, str);
        }
        Logger.i(TAG, "use remote time analyzer", new Object[0]);
        return getAnalyzedResult(str, list, list2);
    }

    private AnalyzedResult buildResultWithLocalAnalyzer(List<AnalyzedTerm> list, String str) {
        TimeNerCollection detectorTime = this.mLocalAnalyzer.detectorTime(str);
        List<Pair<String, Boolean>> extractedQuery = detectorTime.getExtractedQuery();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < extractedQuery.size(); i++) {
            Pair<String, Boolean> pair = extractedQuery.get(i);
            if (((Boolean) pair.second).booleanValue()) {
                arrayList.add(toTimeTerm((String) pair.first));
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            list = mergeTerm(list, (AnalyzedTerm) it.next());
        }
        return getAnalyzedResult(str, list, detectorTime.getTimeNerInfos());
    }

    @NonNull
    private static Bundle getAnalyzeRequestBundle(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList(REQUEST_QUERIES_KEY, arrayList);
        bundle.putStringArrayList(REQUEST_NORMALIZER_KEY, arrayList2);
        bundle.putString(BusinessConstants.CALLING_PACKAGE_KEY, GlobalContext.getPackageName());
        bundle.putString("source", SDK_SOURCE);
        return bundle;
    }

    @NonNull
    private static AnalyzedResult getAnalyzedResult(String str, List<AnalyzedTerm> list, List<TimeEntity> list2) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            AnalyzedTerm analyzedTerm = list.get(i2);
            analyzedTerm.setTermPos(i2);
            analyzedTerm.setCharacterPos(i);
            i += analyzedTerm.getWord().length();
        }
        AnalyzedResult.AnalyzedQuery analyzedQuery = new AnalyzedResult.AnalyzedQuery(str, list, list2);
        AnalyzedResult analyzedResult = new AnalyzedResult();
        analyzedResult.setOriginalQueryAnalyzeResult(analyzedQuery);
        return analyzedResult;
    }

    private List<AnalyzedTerm> mergeTerm(List<AnalyzedTerm> list, AnalyzedTerm analyzedTerm) {
        boolean z;
        String word = analyzedTerm.getWord();
        if (word == null || word.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i = 0;
        while (i < size) {
            StringBuilder sb = new StringBuilder();
            for (int i2 = i; i2 < size; i2++) {
                sb.append(list.get(i2).getWord());
                if (sb.length() > analyzedTerm.getWord().length() || !word.startsWith(sb.toString())) {
                    break;
                } else if (sb.toString().equals(word)) {
                    analyzedTerm.setWeight(averageWeight(list, i, i2).doubleValue());
                    analyzedTerm.addTags(new ArrayList(list.get(i2).getTags()));
                    arrayList.add(analyzedTerm);
                    i = i2 + 1;
                    z = true;
                    break;
                }
            }
            z = false;
            if (!z) {
                arrayList.add(list.get(i));
                i++;
            }
        }
        return arrayList;
    }

    private static AnalyzedTerm toTimeTerm(String str) {
        AnalyzedTerm analyzedTerm = new AnalyzedTerm(str, 0.0d, 0, 0, false);
        analyzedTerm.setWordClass(TIME_WORD_CLZ);
        analyzedTerm.addTag(TIME_TAG);
        return analyzedTerm;
    }

    @Override // com.oplus.dmp.sdk.analyzer.IAnalyzer
    public AnalyzedResult analyze(String str) {
        return analyze(str, DEFAULT_NORMALIZER);
    }

    @Override // com.oplus.dmp.sdk.analyzer.IAnalyzer
    public AnalyzedResult analyze(String str, List<Normalizer> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        String[] analyze = this.mRemoteConn.analyze(getAnalyzeRequestBundle(arrayList, (ArrayList) list.stream().map(new jfc(1)).collect(Collectors.toCollection(new n95()))));
        if (analyze.length != 0) {
            List list2 = (List) GsonHelper.from(analyze[0], QUERIES_ANALYZE_RESULT_TYPE);
            if (list2 == null || list2.isEmpty()) {
                throw new ParseException("parse analyzed terms from remote response failed!");
            }
            List<AnalyzedTerm> list3 = (List) list2.get(0);
            List list4 = (List) GsonHelper.from(analyze[1], TIME_ENTITY_RESULT_TYPE);
            return buildResult(list3, str, (list4 == null || list4.isEmpty()) ? null : (List) list4.get(0));
        }
        throw new ParseException("parse analyzed terms from remote response failed!");
    }
}
