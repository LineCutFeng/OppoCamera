package com.oplus.aiunit.auth;

import android.app.Application;
import android.content.Context;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.core.utils.AIUtil;
import com.oplus.aiunit.core.utils.AuthUtil;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.vision.bse;
import com.oplus.aiunit.vision.jr4;
import com.oplus.aiunit.vision.kw2;
import com.oplus.aiunit.vision.m9e;
import com.oplus.aiunit.vision.n9e;
import com.oplus.aiunit.vision.qd1;
import com.oplus.channel.client.utils.Constants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J%\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u0012\u001a\u00020\bJ\n\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\u0014\u001a\u00020\bH\u0002J\u0012\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0016\u001a\u00020\bH\u0007J\u0006\u0010\u0017\u001a\u00020\bJ\u0012\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0016\u001a\u00020\bH\u0007J\b\u0010\u0019\u001a\u00020\bH\u0002J\u0006\u0010\u001a\u001a\u00020\bJ\u0006\u0010\u001b\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/auth/AuthClient;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ocsApi", "Lcom/oplus/aiunit/auth/OcsApi;", "authInner", "", "authOcs", "Lkotlin/Result;", Constants.METHOD_CALLBACK, "Lcom/oplus/aiunit/auth/AuthCallback;", "authOcs-IoAF18A", "(Lcom/oplus/aiunit/auth/AuthCallback;)Ljava/lang/Object;", "authenticate", "", "authorize", "checkSignPermission", "initOcs", "isAIUnitVersionSupported", "isAuthSucceed", "strict", "isOcsAuthMode", "isOcsAuthSucceed", "isOcsVersionSupported", "isSupportOcs", "release", "Companion", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAuthClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthClient.kt\ncom/oplus/aiunit/auth/AuthClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,188:1\n1#2:189\n*E\n"})
/* loaded from: classes6.dex */
public final class AuthClient {
    public static final Companion Companion = new Companion(null);
    private static final int MIN_VERSION_CODE_AIUNIT_SUPPORT_OCS = 1300006;
    private static final int OCS_MIN_VERSION_SUPPORTED = 3002001;
    private static final String OCS_PACKAGE_NAME_1 = "com.oplus.ocs";
    private static final String OCS_PACKAGE_NAME_2 = "com.coloros.ocs.opencapabilityservice";
    private static final String TAG = "AuthClient";
    private final Context context;
    private OcsApi ocsApi;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/auth/AuthClient$Companion;", "", "()V", "MIN_VERSION_CODE_AIUNIT_SUPPORT_OCS", "", "OCS_MIN_VERSION_SUPPORTED", "OCS_PACKAGE_NAME_1", "", "OCS_PACKAGE_NAME_2", "TAG", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AuthClient(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final boolean authInner(Context context) {
        return AuthUtil.checkSelfAuthenticatePermission(context);
    }

    /* renamed from: authOcs-IoAF18A  reason: not valid java name */
    private final Object m44authOcsIoAF18A(AuthCallback authCallback) {
        Object obj;
        ErrorCode errorCode;
        try {
            Result.Companion companion = Result.Companion;
            OcsApi initOcs = initOcs();
            if (initOcs != null) {
                initOcs.addOnConnectionSucceedListener((n9e) new qd1(authCallback));
                initOcs.addOnConnectionFailedListener((m9e) new kw2(authCallback, this));
            } else {
                initOcs = null;
            }
            obj = Result.m99constructorimpl(initOcs);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            AILog.e(TAG, "authOcs err. " + r0.getClass().getSimpleName() + " -> " + r0.getMessage());
            if ((r0 instanceof ReflectiveOperationException) || (r0 instanceof LinkageError)) {
                errorCode = ErrorCode.KErrorClassNotFound;
            } else {
                errorCode = ErrorCode.kErrorAuthorizeFail;
            }
            authCallback.onFail(errorCode.value());
        }
        return obj;
    }

    /* access modifiers changed from: private */
    public static final void authOcs_IoAF18A$lambda$5$lambda$4$lambda$2(AuthCallback authCallback) {
        Intrinsics.checkNotNullParameter(authCallback, "$callback");
        AILog.i(TAG, "authOcs success.");
        authCallback.onSuccess();
    }

    /* access modifiers changed from: private */
    public static final void authOcs_IoAF18A$lambda$5$lambda$4$lambda$3(AuthCallback authCallback, AuthClient authClient, jr4 jr4) {
        Intrinsics.checkNotNullParameter(authCallback, "$callback");
        Intrinsics.checkNotNullParameter(authClient, "this$0");
        StringBuilder sb = new StringBuilder("authOcs fail ");
        sb.append(jr4.f6009a);
        sb.append(". ");
        int i = jr4.f6009a;
        sb.append(bse.e(i));
        AILog.e(TAG, sb.toString());
        authCallback.onFail(i);
        authClient.release();
    }

    private final OcsApi initOcs() {
        Context context = this.context;
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        if (this.ocsApi == null) {
            Intrinsics.checkNotNull(context);
            OcsApi ocsApi = new OcsApi(context, true, 207);
            this.ocsApi = ocsApi;
            ocsApi.release();
        }
        OcsApi ocsApi2 = this.ocsApi;
        if (ocsApi2 == null) {
            return null;
        }
        ocsApi2.initialize();
        return ocsApi2;
    }

    private final boolean isAIUnitVersionSupported() {
        if (AIUtil.getVersionCode(this.context, "com.oplus.aiunit") >= MIN_VERSION_CODE_AIUNIT_SUPPORT_OCS) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean isAuthSucceed$default(AuthClient authClient, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return authClient.isAuthSucceed(z);
    }

    public static /* synthetic */ boolean isOcsAuthSucceed$default(AuthClient authClient, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return authClient.isOcsAuthSucceed(z);
    }

    private final boolean isOcsVersionSupported() {
        if (AIUtil.getVersionCode(this.context, "com.oplus.ocs") >= 3002001 || AIUtil.getVersionCode(this.context, OCS_PACKAGE_NAME_2) >= 3002001) {
            return true;
        }
        return false;
    }

    public final void authenticate(AuthCallback authCallback) {
        Intrinsics.checkNotNullParameter(authCallback, Constants.METHOD_CALLBACK);
        if (!AIProtocol.isDeviceSupported(this.context)) {
            authCallback.onFail(ErrorCode.kErrorDeviceNotSupported.value());
            AILog.w(TAG, "authenticate device not supported!");
        } else if (isOcsAuthMode()) {
            m44authOcsIoAF18A(authCallback);
        } else if (authInner(this.context)) {
            authCallback.onSuccess();
        } else {
            authCallback.onFail(ErrorCode.kErrorAuthorizeFail.value());
        }
    }

    public final void authorize(AuthCallback authCallback) {
        Intrinsics.checkNotNullParameter(authCallback, Constants.METHOD_CALLBACK);
        authenticate(authCallback);
    }

    public final boolean checkSignPermission() {
        return AuthUtil.checkSelfAuthenticatePermission(this.context);
    }

    @JvmOverloads
    public final boolean isAuthSucceed() {
        return isAuthSucceed$default(this, false, 1, null);
    }

    public final boolean isOcsAuthMode() {
        return !AuthUtil.isInnerAuth(this.context);
    }

    @JvmOverloads
    public final boolean isOcsAuthSucceed() {
        return isOcsAuthSucceed$default(this, false, 1, null);
    }

    public final boolean isSupportOcs() {
        if (!isOcsVersionSupported() || !isAIUnitVersionSupported()) {
            return false;
        }
        return true;
    }

    public final void release() {
        OcsApi ocsApi = this.ocsApi;
        if (ocsApi != null) {
            ocsApi.release();
        }
        this.ocsApi = null;
    }

    @JvmOverloads
    public final boolean isAuthSucceed(boolean z) {
        return isOcsAuthMode() ? isOcsAuthSucceed(z) : checkSignPermission();
    }

    @JvmOverloads
    public final boolean isOcsAuthSucceed(boolean z) {
        OcsApi ocsApi = this.ocsApi;
        if (!(ocsApi != null ? ocsApi.isAuthSucceed() : false)) {
            return false;
        }
        if (!z || !AIProtocol.isAISubSys(AIProtocol.getServiceProtocol(this.context))) {
            return true;
        }
        boolean isAuthSucceed = AISettings.isAuthSucceed(this.context);
        if (isAuthSucceed) {
            return isAuthSucceed;
        }
        release();
        return isAuthSucceed;
    }
}
