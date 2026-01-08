package com.oplus.dmp.sdk.search.bean.v2;

import com.oplus.aiunit.vision.z51;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FileHighlighter extends Highlighter {
    public static final String CONTENT_FIELD = "highlight";
    public static final Companion Companion = new Companion(null);
    public static final char PARAMS_DIVIDER = ',';
    public static final String TITLE_FIELD = "filename";

    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FileHighlighter(String str, int i, int i2) {
        super(null);
        Intrinsics.checkNotNullParameter(str, "field");
        super.setField(str);
        super.setParams(z51.b(i, ",", i2));
    }
}
