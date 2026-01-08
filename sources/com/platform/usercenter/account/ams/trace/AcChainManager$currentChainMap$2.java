package com.platform.usercenter.account.ams.trace;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AcChainManager.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/util/HashMap;", "", "Lcom/platform/usercenter/account/ams/trace/Chain;", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcChainManager$currentChainMap$2 extends Lambda implements Function0<HashMap<String, Chain>> {
    public static final AcChainManager$currentChainMap$2 INSTANCE = new AcChainManager$currentChainMap$2();

    public AcChainManager$currentChainMap$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final HashMap<String, Chain> invoke() {
        return new HashMap<>();
    }
}
