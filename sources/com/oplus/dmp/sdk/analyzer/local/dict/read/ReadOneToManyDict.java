package com.oplus.dmp.sdk.analyzer.local.dict.read;

import com.oplus.dmp.sdk.analyzer.local.dict.read.ReadOneToManyDict;
import com.oplus.dmp.sdk.analyzer.local.dict.reader.AbstractReader;
import com.oplus.dmp.sdk.common.exception.IllegalArgumentException;
import com.oplus.dmp.sdk.common.log.Logger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import java.util.stream.Collectors;

/* loaded from: classes5.dex */
public class ReadOneToManyDict extends AbstractReadDict<HashMap<String, List<String>>> {
    private static final String DEFAULT_SPLIT_REGEX = "\\s+";
    private static final String TAG = "ReadOneToManyDict";
    private final Pattern mSplitPattern;

    public ReadOneToManyDict(AbstractReader abstractReader) {
        this(abstractReader, DEFAULT_SPLIT_REGEX);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$handleLine$0(String str, String str2) {
        return !str2.equals(str);
    }

    public ReadOneToManyDict(AbstractReader abstractReader, String str) {
        super(new HashMap(), abstractReader);
        try {
            this.mSplitPattern = Pattern.compile(str);
        } catch (PatternSyntaxException e) {
            Logger.w(TAG, e.getMessage(), new Object[0]);
            throw new IllegalArgumentException("split regex has syntax exception : " + e.getMessage(), 20);
        }
    }

    public void clear(HashMap<String, List<String>> hashMap) {
        hashMap.clear();
    }

    public void handleLine(String str, HashMap<String, List<String>> hashMap) {
        String[] split = this.mSplitPattern.split(str.trim());
        if (split.length >= 2) {
            String str2 = split[0];
            if (!hashMap.containsKey(str2)) {
                hashMap.put(str2, (List) Arrays.stream(split).filter(new Predicate(str2) { // from class: com.oplus.aiunit.vision.mfi

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ String f7164a;

                    {
                        this.f7164a = r1;
                    }

                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return ReadOneToManyDict.lambda$handleLine$0(this.f7164a, (String) obj);
                    }
                }).collect(Collectors.toList()));
            }
        }
    }
}
