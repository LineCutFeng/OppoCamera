package com.oplus.aiunit.aikit.base.plugin.common;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes6.dex */
public final class BaseEngine$cancelRequestSet$2 extends Lambda implements Function0<Set<String>> {
    public static final BaseEngine$cancelRequestSet$2 INSTANCE = new BaseEngine$cancelRequestSet$2();

    public BaseEngine$cancelRequestSet$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Set<String> invoke() {
        return Collections.synchronizedSet(new HashSet());
    }
}
