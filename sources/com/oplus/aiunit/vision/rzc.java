package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MetadataRecoveryProcessor.kt */
/* loaded from: classes9.dex */
public final class rzc extends Lambda implements Function0<String> {
    final /* synthetic */ a $imageDB;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rzc(a aVar) {
        super(0);
        this.$imageDB = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return q62.a(que.b, this.$imageDB.F, new StringBuilder("[getMatchedMapByFilePath] deleteById conflict item: imageDB="));
    }
}
