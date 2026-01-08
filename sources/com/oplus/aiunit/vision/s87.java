package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: EnglishLabelCloudParser.kt */
/* loaded from: classes8.dex */
public final class s87 extends vhb {
    @Override // com.oplus.aiunit.vision.vhb, com.oplus.aiunit.vision.en
    public final String b(Context context, String[] strArr) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(strArr, "dictNames");
        String b = super.b(context, strArr);
        if (b == null || !(StringsKt__StringsKt.contains$default(b, "en_us.dic", false, 2, (Object) null))) {
            for (String str : strArr) {
                if (StringsKt__StringsJVMKt.endsWith$default(str, "en_us.dic", false, 2, null)) {
                    kg8.e("LDic_EnglishLabelCloudParser", "getDefaultLabelListDicFileName, find default dict : en_us.dic", null);
                    return str;
                }
            }
            return null;
        }
        kg8.e("LDic_EnglishLabelCloudParser", "getDefaultLabelListDicFileName default is english, return null", null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.vhb, com.oplus.aiunit.vision.en
    public final String g() {
        return "LDic_EnglishLabelCloudParser";
    }

    @Override // com.oplus.aiunit.vision.en
    public final boolean i() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.vhb
    public final bw8<akb> n(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        zhb.l.getClass();
        t87.d = 1;
        return super.n(context);
    }
}
