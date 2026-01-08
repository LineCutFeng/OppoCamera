package com.oplus.dmp.sdk.analyzer.normalize;

import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.z53;
import com.oplus.dmp.sdk.analyzer.local.dict.manager.DictManager;
import com.oplus.dmp.sdk.common.log.Logger;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class NormalizeCreator {
    public static List<INormalize> create(int i) {
        ArrayList arrayList = new ArrayList();
        if ((i & 64) > 0) {
            arrayList.add(new EmojiNormalize());
        }
        if ((i & 128) > 0) {
            arrayList.add(new PunctuationNormalize());
        }
        if ((i & 16) > 0) {
            arrayList.add(new TrimNormalize());
        }
        if ((i & 1) > 0) {
            arrayList.add(new LowerToUpperNormalize());
        }
        if ((i & 2) > 0) {
            arrayList.add(new UpperToLowerNormalize());
        }
        if ((i & 4) > 0) {
            arrayList.add(new SimplifiedNormalize(DictManager.getInstance().getTraditionalSimplifiedTable()));
        }
        if ((i & 8) > 0) {
            arrayList.add(new FullToHalfNormalize());
        }
        if ((i & 32) > 0) {
            arrayList.add(new DeleteMoreSpaceNormalize());
        }
        Logger.d("NormalizeCreator", z53.b(arrayList, be8.a("normalize types: ", i, "normalize size: ")), new Object[0]);
        return arrayList;
    }
}
