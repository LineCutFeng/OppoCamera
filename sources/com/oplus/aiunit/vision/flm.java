package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: TrackAdapter.kt */
/* loaded from: classes6.dex */
public final class flm {
    public static String a(String str) {
        String trim = str.trim();
        if (!ot0.f) {
            yzb.a("QueryCorrection", "[correctByDict] not load CorrectionDict");
        } else {
            String str2 = trim;
            for (String str3 : ot0.c.keySet()) {
                if (str3.replace("﻿", "").toLowerCase(Locale.getDefault()).equals(trim)) {
                    str2 = (String) ot0.c.get(str3);
                }
            }
            yzb.a("QueryCorrection", "[correctByDict] query: " + trim + ", correctQuery: " + str2);
            trim = str2;
        }
        char[] charArray = trim.toCharArray();
        for (int i = 0; i < trim.length(); i++) {
            if (i != 0 && i < trim.length() - 1) {
                char c = charArray[i];
                if (c == 'o' || c == 'O') {
                    char c2 = charArray[i - 1];
                    char c3 = charArray[i + 1];
                    if ((c2 == '2' || c2 == '1') && c3 >= '0' && c3 <= '9') {
                        charArray[i] = '0';
                    }
                }
                if (c == 'I' || c == 'l' || c == '|') {
                    char c4 = charArray[i - 1];
                    char c5 = charArray[i + 1];
                    if (c4 >= '0' && c4 <= '9' && c5 >= '0' && c5 <= '9') {
                        charArray[i] = '1';
                    }
                }
            }
        }
        String valueOf = String.valueOf(charArray);
        yzb.a("QueryCorrection", "[correctByNumber] query: " + trim + ", correctQuery: " + valueOf);
        return valueOf;
    }

    public static final String b(String str) {
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(str, "$this$jsonReplace1");
        String str5 = StringsKt__StringsJVMKt.replace$default(str, "=", EventType.EventAssociationExtra.JOINT, false, 4, (Object) null);
        if (str5 == null || (str2 = StringsKt__StringsJVMKt.replace$default(str5, Constants.DataMigration.SPLIT_TAG, ",", false, 4, (Object) null)) == null || (str3 = StringsKt__StringsJVMKt.replace$default(str2, "\"[", "[", false, 4, (Object) null)) == null || (str4 = StringsKt__StringsJVMKt.replace$default(str3, "]\"", "]", false, 4, (Object) null)) == null) {
            return null;
        }
        return StringsKt__StringsJVMKt.replace$default(str4, "\\\"", "\"", false, 4, (Object) null);
    }
}
