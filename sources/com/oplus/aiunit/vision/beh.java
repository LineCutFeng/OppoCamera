package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PluginSDKProxy.kt */
/* loaded from: classes9.dex */
public final class beh extends Lambda implements Function0<String> {
    final /* synthetic */ String $algoName;
    final /* synthetic */ String $metaProviderPath;
    final /* synthetic */ Ref.BooleanRef $registerSuccess;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public beh(String str, String str2, Ref.BooleanRef booleanRef) {
        super(0);
        this.$algoName = str;
        this.$metaProviderPath = str2;
        this.$registerSuccess = booleanRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[registerPlugin algoName] error, algoName = " + this.$algoName + ", try registerPlugin with metaProviderPath = " + this.$metaProviderPath + ", registerSuccess = " + this.$registerSuccess.element;
    }
}
