package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LoadingStage.kt */
/* loaded from: classes9.dex */
public final class cub extends Lambda implements Function0<String> {
    final /* synthetic */ xah<Object, Object> $context;
    final /* synthetic */ z55<Object> $newSnapshot;
    final /* synthetic */ z55<Object> $snapshot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cub(xah<Object, Object> xah, z55<Object> z55, z55<Object> z552) {
        super(0);
        this.$context = xah;
        this.$snapshot = z55;
        this.$newSnapshot = z552;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[process] Attention ! data range not match loading range , pls check totalCount of data source , loading range : " + this.$context.b + " , data range : " + this.$snapshot.c + ", newSnapshot data range : " + this.$newSnapshot.c;
    }
}
