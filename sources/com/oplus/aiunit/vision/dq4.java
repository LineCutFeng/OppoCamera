package com.oplus.aiunit.vision;

import android.text.TextUtils;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ConfigAddress.kt */
/* loaded from: classes8.dex */
public final class dq4 extends Lambda implements Function1<String, Boolean> {
    public static final dq4 INSTANCE = new dq4();

    public dq4() {
        super(1);
    }

    public final Boolean invoke(String str) {
        return Boolean.valueOf(TextUtils.isEmpty(str));
    }
}
