package com.oplus.aiunit.aikit.base.aisdk.common;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes6.dex */
public final class BaseClient$cancelRequestSet$2 extends Lambda implements Function0<Set<String>> {
    public static final BaseClient$cancelRequestSet$2 INSTANCE = new BaseClient$cancelRequestSet$2();

    public BaseClient$cancelRequestSet$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Set<String> invoke() {
        return Collections.synchronizedSet(new HashSet());
    }
}
