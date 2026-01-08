package com.oplus.aiunit.auth;

import android.content.Context;
import android.os.Looper;
import com.oplus.aiunit.vision.jc3;
import com.oplus.ocs.base.common.api.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ*\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/auth/OcsClientBuilder;", "Lcom/oplus/ocs/base/common/api/a$a;", "Lcom/oplus/ocs/base/common/api/a$e;", "Lcom/oplus/ocs/base/common/api/a$c$a;", "Landroid/content/Context;", "context", "Landroid/os/Looper;", "looper", "Lcom/oplus/aiunit/vision/jc3;", "clientSettings", "o", "buildClient", "<init>", "()V", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class OcsClientBuilder extends a.AbstractC1053a<a.e, a.c.C1054a> {
    public a.e buildClient(Context context, Looper looper, jc3 jc3, a.c.C1054a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(jc3, "clientSettings");
        return new OcsClient(context, looper);
    }
}
