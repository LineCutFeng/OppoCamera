package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudMediaDataHelper.kt */
/* loaded from: classes8.dex */
public final class ml3 extends Lambda implements Function1<String, List<String>> {
    public static final ml3 INSTANCE = new ml3();

    public ml3() {
        super(1);
    }

    public final List<String> invoke(String str) {
        return vk4.b(str, "s");
    }
}
