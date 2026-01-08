package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaFlow.kt */
/* loaded from: classes9.dex */
public final class elc implements g4a<ykc> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.aiunit.vision.ykc>] */
    @Override // com.oplus.aiunit.vision.g4a
    public final e5i a(List<? extends ykc> list) {
        Intrinsics.checkNotNullParameter(list, "errorDataList");
        e5i cleanFileId = GallerySyncAgent.INSTANCE.cleanFileId(list, false);
        Intrinsics.checkNotNullExpressionValue(cleanFileId, "cleanFileId(...)");
        return cleanFileId;
    }
}
