package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import com.oplus.ocs.base.common.api.a;

/* compiled from: DisplayClientBuilder.java */
/* loaded from: classes11.dex */
public final class tl5 extends a.AbstractC1053a {
    @Override // com.oplus.ocs.base.common.api.a.AbstractC1053a
    public final a.e buildClient(Context context, Looper looper, jc3 jc3, Object obj) {
        Log.d("DisplayClientBuilder", "buildClient");
        return new sl5(context, looper);
    }
}
