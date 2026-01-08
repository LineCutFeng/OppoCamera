package com.oplus.dmp.sdk.analyzer.local.dict.entity;

import androidx.annotation.NonNull;
import com.oplus.dmp.sdk.analyzer.local.dict.ICacheEmpty;
import java.io.Serializable;
import java.util.HashSet;

/* loaded from: classes5.dex */
public class SimpleTermDictEntity implements Serializable, ICacheEmpty, Cloneable {
    private static final long serialVersionUID = 9062505138796909825L;
    private int mMaxLength;
    private HashSet<String> mTermDict;

    public SimpleTermDictEntity(HashSet<String> hashSet, int i) {
        this.mTermDict = hashSet;
        this.mMaxLength = i;
    }

    public int getMaxLength() {
        return this.mMaxLength;
    }

    public HashSet<String> getTermDict() {
        return this.mTermDict;
    }

    @Override // com.oplus.dmp.sdk.analyzer.local.dict.ICacheEmpty
    public boolean isEmpty() {
        HashSet<String> hashSet = this.mTermDict;
        if (hashSet == null || hashSet.isEmpty() || this.mMaxLength == 0) {
            return true;
        }
        return false;
    }

    public void setMaxLength(int i) {
        this.mMaxLength = i;
    }

    public void setTermDict(HashSet<String> hashSet) {
        this.mTermDict = hashSet;
    }

    @Override // java.lang.Object
    @NonNull
    public SimpleTermDictEntity clone() {
        try {
            SimpleTermDictEntity simpleTermDictEntity = (SimpleTermDictEntity) super.clone();
            simpleTermDictEntity.mTermDict = (HashSet) this.mTermDict.clone();
            simpleTermDictEntity.mMaxLength = this.mMaxLength;
            return simpleTermDictEntity;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
