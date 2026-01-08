package com.oplus.dmp.sdk.analyzer.local.tokenizer;

import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.nx9;
import com.oplus.dmp.sdk.analyzer.bean.AnalyzedTerm;
import com.oplus.dmp.sdk.analyzer.local.tokenizer.entity.CutEntity;
import com.oplus.dmp.sdk.common.log.Logger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes5.dex */
public class MaxLengthMatchCutWord implements ICutWord {
    public static final String TAG = "MaxLengthMatchCutWord";
    private int mMaxLength;
    private HashSet<String> mTermDict;

    public MaxLengthMatchCutWord(HashSet<String> hashSet, int i) {
        this.mTermDict = hashSet;
        this.mMaxLength = i;
    }

    private int markCut(String str, boolean[] zArr, String str2, int i) {
        boolean z;
        int length = str2.length();
        if (length == 0 || i < 0) {
            Logger.i(TAG, "subStr ( " + str2 + " ) in sentence , len : " + length + " , in sentence startOfCut index : %d", Integer.valueOf(i));
            return 0;
        }
        int i2 = 0;
        while (true) {
            int indexOf = str.indexOf(str2, i);
            Logger.d(TAG, if3.a("subStr ( ", str2, " ) in sentence , index : %d"), Integer.valueOf(indexOf));
            if (indexOf == -1) {
                return i2;
            }
            int i3 = indexOf + length;
            int i4 = indexOf;
            while (true) {
                if (i4 >= i3) {
                    z = false;
                    break;
                } else if (zArr[i4]) {
                    z = true;
                    break;
                } else {
                    i4++;
                }
            }
            if (z) {
                Logger.d(TAG, "subStr ( " + str2 + " ) in sentence , nextStart : " + indexOf + " has cut", new Object[0]);
            } else {
                while (indexOf < i3) {
                    zArr[indexOf] = true;
                    indexOf++;
                }
                i2++;
            }
            i = i3;
        }
    }

    private List<String> unCutWord(String str, boolean[] zArr) {
        ArrayList arrayList = new ArrayList();
        int i = -1;
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (!zArr[i2]) {
                if (i == -1) {
                    i = i2;
                }
            } else if (i != -1) {
                String substring = str.substring(i, i2);
                Logger.d(TAG, "unCutWord : %s", substring);
                arrayList.add(substring);
                i = -1;
            }
        }
        if (i != -1) {
            String substring2 = str.substring(i);
            Logger.d(TAG, "lastUnCutWord : %s", substring2);
            arrayList.add(substring2);
        }
        return arrayList;
    }

    @Override // com.oplus.dmp.sdk.analyzer.local.tokenizer.ICutWord
    public CutEntity cut(String str) {
        String str2 = TAG;
        Logger.d(str2, "entry cut ,sentence : %s", str);
        int length = str.length();
        HashSet hashSet = new HashSet();
        int min = Math.min(length, this.mMaxLength);
        Logger.d(str2, cic.a(be8.a("sentence length : ", length, " , term max length : "), this.mMaxLength, " , finalMaxLength : %d"), Integer.valueOf(min));
        boolean[] zArr = new boolean[length];
        while (min > 0) {
            int i = 0;
            while (i <= length - min) {
                int i2 = i + min;
                int i3 = 0;
                int i4 = i;
                while (i4 < i2 && !zArr[i4]) {
                    i3++;
                    if (i3 == min) {
                        break;
                    }
                    i4++;
                }
                if (i3 != min) {
                    Logger.d(TAG, nx9.a("from start position : ", i, " , no continuous length : ", min, " subString"), new Object[0]);
                    i = i4 + 1;
                } else {
                    String substring = str.substring(i, i2);
                    if (!this.mTermDict.contains(substring)) {
                        Logger.d(TAG, "in the term dict do not contains subStr : %s", substring);
                        i++;
                    } else {
                        hashSet.add(AnalyzedTerm.buildDefaultInstance(substring, i));
                        markCut(str, zArr, substring, i);
                        i = i2;
                    }
                }
            }
            min--;
        }
        return new CutEntity(new HashSet(hashSet), unCutWord(str, zArr));
    }
}
