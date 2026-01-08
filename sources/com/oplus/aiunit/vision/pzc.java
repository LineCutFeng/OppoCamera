package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MetadataRecoveryProcessor.kt */
/* loaded from: classes9.dex */
public final class pzc extends Lambda implements Function1<Long, List<a>> {
    public static final pzc INSTANCE = new pzc();

    public pzc() {
        super(1);
    }

    public final List<a> invoke(Long l) {
        Intrinsics.checkNotNullParameter(l, "it");
        return new ArrayList();
    }
}
