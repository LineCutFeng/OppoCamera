package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IQueryFactory.kt */
/* loaded from: classes9.dex */
public final class tm0 extends Lambda implements Function0<String> {
    final /* synthetic */ int $scene;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tm0(int i) {
        super(0);
        this.$scene = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("getSqlGenerator: sceneId="), this.$scene, " need implement IAlbumSqlGenerator interface");
    }
}
