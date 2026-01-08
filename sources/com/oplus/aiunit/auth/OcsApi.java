package com.oplus.aiunit.auth;

import com.oplus.aiunit.core.utils.AILog;
import com.oplus.ocs.base.common.AuthResult;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.common.api.a;
import com.oplus.ocs.base.common.api.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\f\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\f\u001a\u00020\u000bH\u0014J\u0012\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0006\u0010\u0010\u001a\u00020\tJ\u0006\u0010\u0011\u001a\u00020\u000bJ\u0006\u0010\u0012\u001a\u00020\u000bR\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/auth/OcsApi;", "Lcom/oplus/ocs/base/common/api/e;", "Lcom/oplus/ocs/base/common/api/a$c$a;", "Lcom/oplus/ocs/base/common/AuthResult;", "", "toAIStr", "", "getVersion", "p0", "", "hasFeature", "", "init", "Lcom/oplus/ocs/base/common/CapabilityInfo;", "capabilityInfo", "checkAuthResult", "isAuthSucceed", "initialize", "release", "versionCode", "I", "Landroid/content/Context;", "context", "authSwitchOn", "<init>", "(Landroid/content/Context;ZI)V", "Companion", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class OcsApi extends e<a.c.C1054a, OcsApi> {
    private static final String TAG = "OcsApi";
    private final int versionCode;
    public static final Companion Companion = new Companion(null);
    private static final a<a.c.C1054a> API = new a<>(new OcsClientBuilder(), new a.f());

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\u0010\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/auth/OcsApi$Companion;", "", "Lcom/oplus/ocs/base/common/api/a;", "Lcom/oplus/ocs/base/common/api/a$c$a;", "kotlin.jvm.PlatformType", "API", "Lcom/oplus/ocs/base/common/api/a;", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OcsApi(android.content.Context r8, boolean r9, int r10) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.oplus.ocs.base.common.api.a<com.oplus.ocs.base.common.api.a$c$a> r3 = com.oplus.aiunit.auth.OcsApi.API
            com.oplus.aiunit.vision.jc3 r5 = new com.oplus.aiunit.vision.jc3
            r8.getPackageName()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.<init>(r0)
            r4 = 0
            r1 = r7
            r2 = r8
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r7.versionCode = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.auth.OcsApi.<init>(android.content.Context, boolean, int):void");
    }

    private final String toAIStr(AuthResult authResult) {
        return "AuthResult(" + authResult.getPackageName() + ", " + authResult.getPid() + ", " + authResult.getErrrorCode() + ", " + authResult.getPermitBits() + ')';
    }

    @Override // com.oplus.ocs.base.common.api.BaseOplusApi
    public void checkAuthResult(CapabilityInfo capabilityInfo) {
        AuthResult authResult;
        boolean z;
        String str = null;
        if (capabilityInfo != null) {
            authResult = capabilityInfo.getAuthResult();
        } else {
            authResult = null;
        }
        if (authResult == null || authResult.getErrrorCode() != 1001) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb = new StringBuilder("checkAuthResult ");
        if (authResult != null) {
            str = toAIStr(authResult);
        }
        sb.append(str);
        sb.append(". ");
        sb.append(z);
        AILog.d(TAG, sb.toString());
    }

    @Override // com.oplus.ocs.base.common.api.BaseOplusApi
    public int getVersion() {
        return this.versionCode;
    }

    @Override // com.oplus.ocs.base.common.api.BaseOplusApi
    public boolean hasFeature(String str) {
        return true;
    }

    @Override // com.oplus.ocs.base.common.api.BaseOplusApi
    public void init() {
        AILog.d(TAG, "init");
    }

    public final void initialize() {
        addThis2Cache();
    }

    public final boolean isAuthSucceed() {
        AuthResult authResult = getAuthResult();
        if (authResult == null || authResult.getErrrorCode() != 1001) {
            return false;
        }
        return true;
    }

    public final void release() {
        releaseClientKey();
    }
}
