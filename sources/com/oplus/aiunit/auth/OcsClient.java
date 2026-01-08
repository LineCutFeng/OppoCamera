package com.oplus.aiunit.auth;

import android.content.Context;
import android.os.IBinder;
import android.os.Looper;
import com.oplus.ocs.base.common.api.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/auth/OcsClient;", "Lcom/oplus/ocs/base/common/api/c;", "Landroid/os/IBinder;", "Lcom/oplus/ocs/base/common/api/a$e;", "", "getClientName", "Landroid/content/Context;", "context", "Landroid/os/Looper;", "looper", "<init>", "(Landroid/content/Context;Landroid/os/Looper;)V", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class OcsClient extends c<IBinder> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OcsClient(Context context, Looper looper) {
        super(context, looper);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(looper, "looper");
    }

    @Override // com.oplus.ocs.base.common.api.BaseApiClient
    public String getClientName() {
        return "AI_CLIENT";
    }
}
