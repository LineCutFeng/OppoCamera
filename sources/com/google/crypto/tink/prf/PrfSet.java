package com.google.crypto.tink.prf;

import com.google.errorprone.annotations.Immutable;
import java.util.Map;

@Immutable
/* loaded from: classes6.dex */
public abstract class PrfSet {
    public byte[] computePrimary(byte[] bArr, int i) {
        return getPrfs().get(Integer.valueOf(getPrimaryId())).compute(bArr, i);
    }

    public abstract Map<Integer, Prf> getPrfs();

    public abstract int getPrimaryId();
}
