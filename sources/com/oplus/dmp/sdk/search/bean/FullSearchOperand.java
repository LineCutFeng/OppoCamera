package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes5.dex */
public final class FullSearchOperand implements Operand {
    public static final FullSearchOperand INSTANCE = new FullSearchOperand();
    private static final SearchTerm searchTerm = new SearchTerm("full_query", Filter.UNUSED_FIELD);

    private FullSearchOperand() {
    }

    public final SearchTerm getSearchTerm() {
        return searchTerm;
    }
}
