package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalSyncDataVisitor.kt */
/* loaded from: classes9.dex */
public final class bxb extends Lambda implements Function1<String, List<a>> {
    public static final bxb INSTANCE = new bxb();

    public bxb() {
        super(1);
    }

    public final List<a> invoke(String str) {
        return vk4.b(str, "it");
    }
}
