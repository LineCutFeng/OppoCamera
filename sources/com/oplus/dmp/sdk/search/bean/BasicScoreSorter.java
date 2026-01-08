package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Keep
/* loaded from: classes5.dex */
public final class BasicScoreSorter extends Sorter {
    public static final Companion Companion = new Companion(null);
    public static final String SCORE_FIELD_NAME = "score";
    private final String field = SearchParamConstant.UNUSED;

    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BasicScoreSorter() {
        super(null, 1, null);
    }
}
