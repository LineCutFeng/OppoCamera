package com.oplus.aiunit.core.protocol;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import com.oplus.aiunit.core.data.AIConfig;
import com.oplus.aiunit.core.data.ConfigKt;
import com.oplus.aiunit.core.data.DetectInfo;
import com.oplus.aiunit.core.data.ParamsKt;
import com.oplus.aiunit.core.data.ServiceType;
import com.oplus.aiunit.core.service.ProviderClient;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.core.utils.AIUtil;
import com.oplus.aiunit.core.utils.ApiVersionUtils;
import com.oplus.aiunit.core.utils.AuthUtil;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.vision.b21;
import com.oplus.aiunit.vision.fmk;
import com.oplus.aiunit.vision.s3o;
import com.oplus.aiunit.vision.t3o;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.stdmpp.pixelatesdk.cmm.BaseRequestParam;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\b\u0010\u0019\u001a\u00020\u0004H\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0006\u0010\u001d\u001a\u00020\bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0018\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\bH\u0007J$\u0010!\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\b2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001bH\u0007J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0007J\u0010\u0010'\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0007J\u0010\u0010(\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0007J\u0010\u0010)\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0007J\u001c\u0010*\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00150+2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010,\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0007J\u0010\u0010-\u001a\u00020%2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u001a\u0010.\u001a\u00020%2\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010/\u001a\u00020\u0004H\u0007J$\u00100\u001a\u00020%2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\b2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001bH\u0007J\u0010\u00101\u001a\u00020%2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u00102\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0007J\u0010\u00103\u001a\u00020%2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u00104\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0007J\u0010\u00105\u001a\u00020%2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u00106\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0007J\u0018\u00107\u001a\u00020%2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\bH\u0007J0\u00108\u001a\u0002092\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\b2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020<0;2\b\b\u0002\u0010=\u001a\u00020%H\u0007J\u0018\u0010>\u001a\u00020?2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\bH\u0007J<\u0010@\u001a\u0002092\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\b2\u0006\u0010A\u001a\u00020\u00042\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001bH\u0007J\u0018\u0010F\u001a\u00020%2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/oplus/aiunit/core/protocol/AIProtocol;", "", "()V", "MIN_VERSION_CODE_AIUNIT_PUBLISH", "", "MIN_VERSION_CODE_AIUNIT_SUPPORT_QUERY", "PROTOCOL_AI_SUB_SYS", "PROTOCOL_META_KEY", "", "PROTOCOL_TEL_AI", "PROTOCOL_VERSION_AIGC_CLOUD", "PROTOCOL_VERSION_AIGC_EXP", "PROTOCOL_VERSION_AIGC_LOCAL", "PROTOCOL_VERSION_AIGC_SUMMARY_LOCAL", "PROTOCOL_VERSION_GLOBAL_DEP", "PROTOCOL_VERSION_RECORD_SUMMARY", "TAG", "observerMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/oplus/aiunit/core/protocol/AIProtocolObserver;", "serviceType", "Lcom/oplus/aiunit/core/data/ServiceType;", "acquireServiceType", "context", "Landroid/content/Context;", "getClientProtocol", "getExtras", "Landroid/os/Bundle;", "getLLMServiceType", "getSdkName", "getServicePackage", "getServiceProtocol", "compatPkg", "getUnitState", "detectName", "extras", "isAIGCCloud", "", "protocol", "isAIGCEXP", "isAIGCLocal", "isAIGCLocalSummary", "isAISelf", "Lkotlin/Pair;", "isAISubSys", "isAIUnitCompatSupported", "isAIUnitSupported", "minVersionCode", "isDetectSupported", "isDeviceSupported", "isGlobalDep", "isHardwareBitmapSupported", "isRecordSummary", "isRemoteSupportLLM", "isTelAI", "isUnitSupported", "onChange", "", "configList", "", "Lcom/oplus/aiunit/core/data/AIConfig;", GalleryOpenProvider.FORCE_QUERY, "queryDetectInfo", "Lcom/oplus/aiunit/core/data/DetectInfo;", "subscribe", BaseRequestParam.ACTION_GET_API_VERSION, "observer", "Lcom/oplus/aiunit/core/protocol/AIObserver;", "handler", "Landroid/os/Handler;", "unsubscribe", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAIProtocol.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIProtocol.kt\ncom/oplus/aiunit/core/protocol/AIProtocol\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,416:1\n1#2:417\n*E\n"})
/* loaded from: classes6.dex */
public final class AIProtocol {
    private static final int MIN_VERSION_CODE_AIUNIT_PUBLISH;
    private static final int MIN_VERSION_CODE_AIUNIT_SUPPORT_QUERY;
    public static final int PROTOCOL_AI_SUB_SYS;
    private static final String PROTOCOL_META_KEY;
    public static final int PROTOCOL_TEL_AI;
    public static final int PROTOCOL_VERSION_AIGC_CLOUD;
    public static final int PROTOCOL_VERSION_AIGC_EXP;
    public static final int PROTOCOL_VERSION_AIGC_LOCAL;
    public static final int PROTOCOL_VERSION_AIGC_SUMMARY_LOCAL;
    public static final int PROTOCOL_VERSION_GLOBAL_DEP;
    public static final int PROTOCOL_VERSION_RECORD_SUMMARY;
    private static final String TAG;
    private static volatile ServiceType serviceType;
    public static final AIProtocol INSTANCE = new AIProtocol();
    private static final ConcurrentHashMap<String, AIProtocolObserver> observerMap = new ConcurrentHashMap<>();

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ServiceType.values().length];
            try {
                iArr[ServiceType.AIUNIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ServiceType.OCRSERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AIProtocol() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x007c, code lost:
        if (r0 >= r4) goto L_0x007e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.core.data.ServiceType acquireServiceType(android.content.Context r4) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.oplus.aiunit.core.data.ServiceType r0 = com.oplus.aiunit.core.protocol.AIProtocol.serviceType
            if (r0 == 0) goto L_0x000a
            return r0
        L_0x000a:
            kotlin.Pair r0 = isAISelf(r4)
            java.lang.Object r1 = r0.getFirst()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x0021
            java.lang.Object r4 = r0.getSecond()
            com.oplus.aiunit.core.data.ServiceType r4 = (com.oplus.aiunit.core.data.ServiceType) r4
            return r4
        L_0x0021:
            r0 = 2
            r1 = 0
            r2 = 0
            boolean r0 = isAIUnitSupported$default(r4, r2, r0, r1)
            boolean r1 = isAIUnitCompatSupported(r4)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "acquireServiceType: isAIUnitSupport = "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r3 = ", isOcrSupport = "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "AIProtocol"
            com.oplus.aiunit.core.utils.AILog.d(r3, r2)
            if (r0 == 0) goto L_0x0081
            boolean r0 = com.oplus.aiunit.core.utils.ApiVersionUtils.isU()
            if (r0 == 0) goto L_0x0050
            goto L_0x007e
        L_0x0050:
            if (r1 == 0) goto L_0x007e
            java.lang.String r0 = "com.oplus.aiunit"
            int r0 = com.oplus.aiunit.core.utils.AIUtil.getVersionCode(r4, r0)
            java.lang.String r1 = "com.coloros.ocrservice"
            int r4 = com.oplus.aiunit.core.utils.AIUtil.getVersionCode(r4, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "acquireServiceType [ai = "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r2 = ", ocr = "
            r1.append(r2)
            r1.append(r4)
            r2 = 93
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.oplus.aiunit.core.utils.AILog.d(r3, r1)
            if (r0 < r4) goto L_0x0083
        L_0x007e:
            com.oplus.aiunit.core.data.ServiceType r4 = com.oplus.aiunit.core.data.ServiceType.AIUNIT
            goto L_0x0088
        L_0x0081:
            if (r1 == 0) goto L_0x0086
        L_0x0083:
            com.oplus.aiunit.core.data.ServiceType r4 = com.oplus.aiunit.core.data.ServiceType.OCRSERVICE
            goto L_0x0088
        L_0x0086:
            com.oplus.aiunit.core.data.ServiceType r4 = com.oplus.aiunit.core.data.ServiceType.NONE
        L_0x0088:
            com.oplus.aiunit.core.protocol.AIProtocol.serviceType = r4
            com.oplus.aiunit.core.data.ServiceType r4 = com.oplus.aiunit.core.protocol.AIProtocol.serviceType
            if (r4 != 0) goto L_0x0090
            com.oplus.aiunit.core.data.ServiceType r4 = com.oplus.aiunit.core.data.ServiceType.NONE
        L_0x0090:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.core.protocol.AIProtocol.acquireServiceType(android.content.Context):com.oplus.aiunit.core.data.ServiceType");
    }

    @JvmStatic
    public static final int getClientProtocol() {
        return 207;
    }

    @JvmStatic
    public static final Bundle getExtras(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundle = new Bundle();
        bundle.putInt(ParamsKt.PARAM_KEY_SDK_VERSION, getClientProtocol());
        bundle.putInt(ParamsKt.PARAM_KEY_CLIENT_PROTOCOL, getClientProtocol());
        bundle.putInt(ParamsKt.PARAM_KEY_API_LEVEL, 207);
        bundle.putString(ParamsKt.PARAM_KEY_SDK_VERSION_NAME, "2.0.7-betad58795f");
        bundle.putString(ParamsKt.PARAM_KEY_AUTH_STYLE, AuthUtil.getAuthStyle(context));
        bundle.putString(ParamsKt.PARAM_KEY_PACKAGE_NAME, context.getPackageName());
        bundle.putInt(ParamsKt.PARAM_KEY_CLIENT_PID, Process.myPid());
        bundle.putInt(ParamsKt.PARAM_KEY_CLIENT_UID, Process.myUid());
        bundle.putBoolean(ParamsKt.PARAM_KEY_DOWNLOAD_ENABLE, AIUtil.getDownloadEnable(context));
        bundle.putString(ParamsKt.PARAM_KEY_DOWNLOAD_GROUP, AIUtil.getDownloadGroup(context));
        bundle.putLong(ParamsKt.PARAM_KEY_PACKAGE_VERSION, (long) AIUtil.getMyAppVersion(context));
        bundle.putInt(ParamsKt.PARAM_CORE_SDK_VERSION, AIUtil.getCoreSdkVersion(context));
        return bundle;
    }

    @JvmStatic
    public static final ServiceType getLLMServiceType(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceType acquireServiceType = acquireServiceType(context);
        ServiceType serviceType2 = ServiceType.NONE;
        if (acquireServiceType == serviceType2 || !AIUtil.isLLMMetaSupported(context, acquireServiceType.getPkgName())) {
            return serviceType2;
        }
        return acquireServiceType;
    }

    @JvmStatic
    public static final String getServicePackage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = WhenMappings.$EnumSwitchMapping$0[acquireServiceType(context).ordinal()];
        if (i == 1) {
            return "com.oplus.aiunit";
        }
        if (i != 2) {
            return null;
        }
        return ConfigKt.OCRSERVICE_PACKAGE_NAME;
    }

    @JvmStatic
    public static final int getServiceProtocol(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String servicePackage = getServicePackage(context);
        if (servicePackage == null) {
            return -1;
        }
        return getServiceProtocol(context, servicePackage);
    }

    @JvmStatic
    public static final int getUnitState(Context context, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        return AISettings.getUnitState(context, str, bundle);
    }

    public static /* synthetic */ int getUnitState$default(Context context, String str, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        return getUnitState(context, str, bundle);
    }

    @JvmStatic
    public static final boolean isAIGCCloud(int i) {
        if (i >= 130) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isAIGCEXP(int i) {
        if (i >= 133) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isAIGCLocal(int i) {
        if (i >= 131) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isAIGCLocalSummary(int i) {
        if (i >= 132) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final Pair<Boolean, ServiceType> isAISelf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String packageName = context.getPackageName();
        if (Intrinsics.areEqual(packageName, "com.oplus.aiunit")) {
            return new Pair<>(Boolean.TRUE, ServiceType.AIUNIT);
        }
        if (Intrinsics.areEqual(packageName, ConfigKt.OCRSERVICE_PACKAGE_NAME)) {
            return new Pair<>(Boolean.TRUE, ServiceType.OCRSERVICE);
        }
        return new Pair<>(Boolean.FALSE, ServiceType.NONE);
    }

    @JvmStatic
    public static final boolean isAISubSys(int i) {
        if (i >= 200) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isAIUnitCompatSupported(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ApiVersionUtils.isP()) {
            return AIUtil.isMetaAIUnitSupported(context, ConfigKt.OCRSERVICE_PACKAGE_NAME);
        }
        AILog.e(TAG, "sdk version is below P!");
        return false;
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean isAIUnitSupported(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isAIUnitSupported$default(context, 0, 2, null);
    }

    public static /* synthetic */ boolean isAIUnitSupported$default(Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 400001;
        }
        return isAIUnitSupported(context, i);
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean isDetectSupported(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        return isDetectSupported$default(context, str, null, 4, null);
    }

    public static /* synthetic */ boolean isDetectSupported$default(Context context, String str, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        return isDetectSupported(context, str, bundle);
    }

    @JvmStatic
    public static final boolean isDeviceSupported(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isAIUnitSupported(context, 400001) || isAIUnitCompatSupported(context)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isGlobalDep(int i) {
        if (i >= 140) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isHardwareBitmapSupported(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AIUtil.isHardwareBitmapSupported(context);
    }

    @JvmStatic
    public static final boolean isRecordSummary(int i) {
        if (i >= 141) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isRemoteSupportLLM(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (getLLMServiceType(context) != ServiceType.NONE) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isTelAI(int i) {
        if (i >= 143) {
            return true;
        }
        return false;
    }

    @Deprecated(message = "no use", replaceWith = @ReplaceWith(expression = "isDetectSupported", imports = {}))
    @JvmStatic
    public static final boolean isUnitSupported(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        ServiceType acquireServiceType = acquireServiceType(context);
        if (acquireServiceType != ServiceType.NONE) {
            return ProviderClient.Companion.queryUnitSupported(context, str, acquireServiceType);
        }
        return false;
    }

    @JvmStatic
    @JvmOverloads
    public static final void onChange(Context context, String str, List<AIConfig> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        Intrinsics.checkNotNullParameter(list, "configList");
        onChange$default(context, str, list, false, 8, null);
    }

    public static /* synthetic */ void onChange$default(Context context, String str, List list, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        onChange(context, str, list, z);
    }

    @Deprecated(message = "No longer use", replaceWith = @ReplaceWith(expression = "AISettings.getDetectData", imports = {}))
    @JvmStatic
    public static final DetectInfo queryDetectInfo(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        return AISettings.getDetectData$default(context, str, null, 4, null).toDetectInfo();
    }

    @JvmStatic
    @JvmOverloads
    public static final void subscribe(Context context, String str, int i, AIObserver aIObserver, Handler handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        Intrinsics.checkNotNullParameter(aIObserver, "observer");
        Intrinsics.checkNotNullParameter(handler, "handler");
        subscribe$default(context, str, i, aIObserver, handler, null, 32, null);
    }

    public static /* synthetic */ void subscribe$default(Context context, String str, int i, AIObserver aIObserver, Handler handler, Bundle bundle, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            bundle = null;
        }
        subscribe(context, str, i, aIObserver, handler, bundle);
    }

    public static final void subscribe$lambda$3(AIObserver aIObserver) {
        Intrinsics.checkNotNullParameter(aIObserver, "$observer");
        aIObserver.onSubscribeResult(2);
    }

    public static final void subscribe$lambda$5(AIObserver aIObserver) {
        Intrinsics.checkNotNullParameter(aIObserver, "$observer");
        aIObserver.onSubscribeResult(3);
    }

    public static final void subscribe$lambda$6(AIObserver aIObserver) {
        Intrinsics.checkNotNullParameter(aIObserver, "$observer");
        aIObserver.onSubscribeResult(1);
    }

    public static final void subscribe$lambda$7(AIObserver aIObserver) {
        Intrinsics.checkNotNullParameter(aIObserver, "$observer");
        aIObserver.onSubscribeResult(4);
    }

    @JvmStatic
    public static final boolean unsubscribe(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        boolean z = false;
        if (!isTelAI(getServiceProtocol(context))) {
            return false;
        }
        ConcurrentHashMap<String, AIProtocolObserver> concurrentHashMap = observerMap;
        AIProtocolObserver aIProtocolObserver = concurrentHashMap.get(str);
        if (aIProtocolObserver != null) {
            aIProtocolObserver.unregister();
        }
        concurrentHashMap.remove(str);
        Bundle extras = getExtras(context);
        extras.putString(ParamsKt.PARAM_KEY_DETECT_NAME_NEW, str);
        extras.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_PROTOCOL);
        extras.putString(ParamsKt.PARAM_VALUE_SUB_METHOD, "unsubscribe");
        Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, acquireServiceType(context), null, extras, null, 16, null);
        if (call$default != null) {
            z = call$default.getBoolean(ParamsKt.PARAM_KEY_CALL_STATUS, false);
        }
        AILog.i(TAG, "unsubscribe " + str + ' ' + z);
        return z;
    }

    public final String getSdkName() {
        return "2.0.7-betad58795f";
    }

    @JvmStatic
    public static final int getServiceProtocol(Context context, String str) {
        int i;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "compatPkg");
        try {
            intOrNull = StringsKt.toIntOrNull(AIUtil.getMetaData(context, str, PROTOCOL_META_KEY));
        } catch (Exception unused) {
        }
        if (intOrNull != null) {
            i = intOrNull.intValue();
            AILog.i(TAG, "getServiceVersion = " + i + " for " + str);
            return i;
        }
        i = -1;
        AILog.i(TAG, "getServiceVersion = " + i + " for " + str);
        return i;
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean isAIUnitSupported(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ApiVersionUtils.isP()) {
            return AIUtil.getVersionCode(context, "com.oplus.aiunit") >= i;
        }
        AILog.e(TAG, "sdk version is below P!");
        return false;
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean isDetectSupported(Context context, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        return AISettings.isDetectSupported(context, str, bundle);
    }

    @JvmStatic
    @JvmOverloads
    public static final void onChange(Context context, String str, List<AIConfig> list, boolean z) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        Intrinsics.checkNotNullParameter(list, "configList");
        if (isAISelf(context).getFirst().booleanValue()) {
            AILog.i(TAG, "onChange " + str + ' ' + list);
            try {
                Result.Companion companion = Result.Companion;
                AIProtocolObserver.Companion.update$aiunit_sdk_toolkits_release(context, str, list, z);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                AILog.e(TAG, "onChange err. " + r2.getMessage());
            }
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final void subscribe(Context context, String str, int i, AIObserver aIObserver, Handler handler, Bundle bundle) {
        Handler handler2;
        Runnable runnable;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        Intrinsics.checkNotNullParameter(aIObserver, "observer");
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (!isTelAI(getServiceProtocol(context))) {
            handler.post(new b21(aIObserver, 2));
            return;
        }
        Bundle extras = getExtras(context);
        extras.putString(ParamsKt.PARAM_KEY_DETECT_NAME_NEW, str);
        extras.remove(ParamsKt.PARAM_KEY_API_LEVEL);
        extras.putInt(ParamsKt.PARAM_KEY_API_LEVEL, i);
        extras.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_PROTOCOL);
        extras.putString(ParamsKt.PARAM_VALUE_SUB_METHOD, "subscribe");
        if (bundle != null) {
            extras.putAll(bundle);
        }
        ConcurrentHashMap<String, AIProtocolObserver> concurrentHashMap = observerMap;
        AIProtocolObserver aIProtocolObserver = concurrentHashMap.get(str);
        if (aIProtocolObserver == null) {
            aIProtocolObserver = new AIProtocolObserver(context, str, aIObserver, handler);
            if (aIProtocolObserver.register(aIObserver)) {
                concurrentHashMap.put(str, aIProtocolObserver);
            } else {
                handler.post(new fmk(aIObserver, 1));
                return;
            }
        } else {
            aIProtocolObserver.add(aIObserver);
        }
        if (!aIProtocolObserver.subscribeEquals(extras)) {
            Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, acquireServiceType(context), null, extras, null, 16, null);
            if (Intrinsics.areEqual(call$default != null ? Boolean.valueOf(call$default.getBoolean(ParamsKt.PARAM_KEY_CALL_STATUS, false)) : null, Boolean.TRUE)) {
                AILog.i(TAG, "subscribe " + str + ' ' + i + " success");
                aIProtocolObserver.newSubscribe(extras);
                runnable = new s3o(aIObserver, 1);
                handler2 = handler;
            } else {
                handler2 = handler;
                AILog.e(TAG, "subscribe " + str + ' ' + i + " fail!");
                runnable = new t3o(aIObserver, 1);
            }
            handler2.post(runnable);
            return;
        }
        AILog.w(TAG, "subscribe " + str + ' ' + i + " equals skip!");
    }
}
