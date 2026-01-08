package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MetadataBackupErrorProcessor.kt */
/* loaded from: classes9.dex */
public final class vyc extends Lambda implements Function0<String> {
    final /* synthetic */ ykc $metaData;
    final /* synthetic */ boolean $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vyc(ykc ykc, boolean z) {
        super(0);
        this.$metaData = ykc;
        this.$result = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("deleteLocalData, delete type clearCloudColumnsValue, file=");
        que que = que.b;
        xkc xkc = (xkc) this.$metaData.f11770a;
        xr4.c(que, xkc != null ? xkc.d() : null, sb, ",result:");
        sb.append(this.$result);
        return sb.toString();
    }
}
