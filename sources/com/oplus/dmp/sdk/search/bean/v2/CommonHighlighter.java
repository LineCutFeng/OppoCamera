package com.oplus.dmp.sdk.search.bean.v2;

import androidx.annotation.IntRange;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class CommonHighlighter extends Highlighter {
    public static final int ALL_SUB_STRING = 0;
    public static final Companion Companion = new Companion(null);
    public static final int FIRST_SUB_STRING = 1;
    public static final int MAX_TERM_LENGTH_SUB_STRING = 2;
    public static final int MAX_TERM_NUMBER_SUB_STRING = 3;

    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CommonHighlighter(String str, int i, int i2, boolean z, boolean z2, @IntRange(from = 0, to = 3) int i3) {
        super(null);
        Intrinsics.checkNotNullParameter(str, "field");
        super.setField(str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isEllipsis", z);
        jSONObject.put("isMatchPinYin", z2);
        jSONObject.put("cutSubStringType", i3);
        jSONObject.put("prefixCount", i);
        jSONObject.put("suffixCount", i2);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        super.setParams(jSONObject2);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public CommonHighlighter(String str) {
        this(str, 0, 0, true, true, 0);
        Intrinsics.checkNotNullParameter(str, "field");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public CommonHighlighter(String str, @IntRange(from = 0, to = 3) int i) {
        this(str, 0, 0, true, true, i);
        Intrinsics.checkNotNullParameter(str, "field");
    }
}
