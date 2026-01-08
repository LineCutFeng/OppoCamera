package com.atlas.statistic.util;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SecurityKeysHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class SecurityKeysHelper$aes$2 extends Lambda implements Function0<String> {
    public static final SecurityKeysHelper$aes$2 INSTANCE = new SecurityKeysHelper$aes$2();

    public SecurityKeysHelper$aes$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return DigestHelper.base64Encode(SecurityKeysHelper.INSTANCE.generateRandom16byte(), 10);
    }
}
