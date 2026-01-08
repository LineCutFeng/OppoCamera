package com.atlas.statistic.util;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SecurityKeysHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0012\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class SecurityKeysHelper$iV$2 extends Lambda implements Function0<byte[]> {
    public static final SecurityKeysHelper$iV$2 INSTANCE = new SecurityKeysHelper$iV$2();

    public SecurityKeysHelper$iV$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final byte[] invoke() {
        return SecurityKeysHelper.INSTANCE.generateRandom16byte();
    }
}
