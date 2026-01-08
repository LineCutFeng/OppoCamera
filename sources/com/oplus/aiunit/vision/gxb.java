package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalSyncDataVisitor.kt */
/* loaded from: classes9.dex */
public final class gxb extends Lambda implements Function0<String> {
    final /* synthetic */ a $imageFile;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gxb(a aVar) {
        super(0);
        this.$imageFile = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return q62.a(que.b, this.$imageFile.F, new StringBuilder("getExpiredNeedDeleteMetaDataList, destData:"));
    }
}
