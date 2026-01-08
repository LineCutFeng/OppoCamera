package com.oplus.dmp.sdk.client;

import androidx.annotation.Nullable;
import com.oplus.dmp.sdk.index.IndexProxy;
import com.oplus.dmp.sdk.index.IndexProxyV2;
import com.oplus.dmp.sdk.index.IndexProxyV3;
import com.oplus.dmp.sdk.index.IndexProxyV4;
import com.oplus.dmp.sdk.index.IndexProxyV5;

/* loaded from: classes5.dex */
public class IndexProxyFactory {
    @Nullable
    public IndexProxy create(String str, int i) {
        if (i == 1) {
            return new IndexProxy(str);
        }
        if (i == 2) {
            return new IndexProxyV2(str);
        }
        if (i == 3) {
            return new IndexProxyV3(str);
        }
        if (i == 4) {
            return new IndexProxyV4(str);
        }
        if (i != 5) {
            return null;
        }
        return new IndexProxyV5(str);
    }
}
