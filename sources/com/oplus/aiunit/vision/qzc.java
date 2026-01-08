package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: MetadataRecoveryProcessor.kt */
/* loaded from: classes9.dex */
public final class qzc extends Lambda implements Function1<String, List<a>> {
    public static final qzc INSTANCE = new qzc();

    public qzc() {
        super(1);
    }

    public final List<a> invoke(String str) {
        return vk4.b(str, "it");
    }
}
