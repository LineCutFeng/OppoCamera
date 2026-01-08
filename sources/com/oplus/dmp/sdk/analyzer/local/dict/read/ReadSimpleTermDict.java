package com.oplus.dmp.sdk.analyzer.local.dict.read;

import com.oplus.dmp.sdk.analyzer.local.dict.entity.SimpleTermDictEntity;
import com.oplus.dmp.sdk.analyzer.local.dict.reader.AbstractReader;
import com.oplus.dmp.sdk.common.exception.IllegalArgumentException;
import com.oplus.dmp.sdk.common.log.Logger;
import java.util.HashSet;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* loaded from: classes5.dex */
public class ReadSimpleTermDict extends AbstractReadDict<HashSet<String>> {
    private static final String DEFAULT_SPLIT_REGEX = "\\s+";
    private static final String TAG = "ReadSimpleTermDict";
    private int mMaxLength;
    private final Pattern mSplitPattern;
    private SimpleTermDictEntity mTermDictEntity;

    public ReadSimpleTermDict(AbstractReader abstractReader) {
        this(abstractReader, DEFAULT_SPLIT_REGEX);
    }

    public SimpleTermDictEntity getTermDictEntity() {
        return this.mTermDictEntity;
    }

    @Override // com.oplus.dmp.sdk.analyzer.local.dict.read.AbstractReadDict
    public boolean initDict() {
        boolean initDict = super.initDict();
        if (initDict) {
            this.mTermDictEntity = new SimpleTermDictEntity(getDict(), this.mMaxLength);
        }
        Logger.d(TAG, "dict max length:" + this.mMaxLength, new Object[0]);
        return initDict;
    }

    public ReadSimpleTermDict(AbstractReader abstractReader, String str) {
        super(new HashSet(), abstractReader);
        try {
            this.mSplitPattern = Pattern.compile(str);
        } catch (PatternSyntaxException e) {
            Logger.w(TAG, e.getMessage(), new Object[0]);
            throw new IllegalArgumentException("split regex has syntax exception : " + e.getMessage(), 22);
        }
    }

    public void clear(HashSet<String> hashSet) {
        hashSet.clear();
    }

    public void handleLine(String str, HashSet<String> hashSet) {
        String str2;
        String[] split = this.mSplitPattern.split(str.trim());
        if (split != null && split.length >= 1 && (str2 = split[0]) != null) {
            this.mMaxLength = Math.max(this.mMaxLength, str2.length());
            hashSet.add(str2);
        }
    }
}
