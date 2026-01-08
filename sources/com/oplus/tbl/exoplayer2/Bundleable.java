package com.oplus.tbl.exoplayer2;

import android.os.Bundle;

@Deprecated
/* loaded from: classes11.dex */
public interface Bundleable {

    @Deprecated
    /* loaded from: classes11.dex */
    public interface Creator<T extends Bundleable> {
        T fromBundle(Bundle bundle);
    }

    Bundle toBundle();
}
