package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.asset.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExportReply.kt */
/* loaded from: classes8.dex */
public final class iz3 extends Lambda implements Function1<b, Map<String, Object>> {
    public static final iz3 INSTANCE = new iz3();

    public iz3() {
        super(1);
    }

    public final Map<String, Object> invoke(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "it");
        return new LinkedHashMap();
    }
}
