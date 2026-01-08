package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GslbMachine.kt */
/* loaded from: classes6.dex */
public final class ig9 extends Lambda implements Function1<ul4, Boolean> {
    final /* synthetic */ int $cmd;
    final /* synthetic */ long $version;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ig9(int i, long j) {
        super(1);
        this.$cmd = i;
        this.$version = j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(ul4 ul4) {
        return Boolean.valueOf(invoke(ul4));
    }

    public final boolean invoke(ul4 ul4) {
        Intrinsics.checkNotNullParameter(ul4, "it");
        if (ul4.f10847a == this.$cmd) {
            if (ul4.b <= this.$version) {
                return true;
            }
        }
        return false;
    }
}
