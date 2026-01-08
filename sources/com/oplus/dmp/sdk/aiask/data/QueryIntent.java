package com.oplus.dmp.sdk.aiask.data;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;

/* compiled from: QueryIntent.kt */
@Retention(RetentionPolicy.RUNTIME)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/QueryIntent;", "", "Companion", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public @interface QueryIntent {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String VALUE_QUERY_INTENT_QUESTION = "question";
    public static final String VALUE_QUERY_INTENT_SEARCH = "search";

    /* compiled from: QueryIntent.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/QueryIntent$Companion;", "", "()V", "VALUE_QUERY_INTENT_QUESTION", "", "VALUE_QUERY_INTENT_SEARCH", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String VALUE_QUERY_INTENT_QUESTION = "question";
        public static final String VALUE_QUERY_INTENT_SEARCH = "search";

        private Companion() {
        }
    }
}
