package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PluginSDKProxy.kt */
/* loaded from: classes9.dex */
public final class aeh extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;
    final /* synthetic */ String $metaProviderPath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aeh(String str, Throwable th) {
        super(0);
        this.$metaProviderPath = str;
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getIPluginInfo], try registerPlugin with metaProviderPath error. metaProviderPath = ");
        sb.append(this.$metaProviderPath);
        sb.append(", errorMsg = ");
        return hb5.b(this.$it, sb);
    }
}
