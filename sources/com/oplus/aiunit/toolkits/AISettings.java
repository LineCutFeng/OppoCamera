package com.oplus.aiunit.toolkits;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.aiunit.core.data.DetectData;
import com.oplus.aiunit.core.data.DetectInfo;
import com.oplus.aiunit.core.data.DownloadType;
import com.oplus.aiunit.core.data.ParamsKt;
import com.oplus.aiunit.core.data.SceneData;
import com.oplus.aiunit.core.data.ServiceType;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.service.ProviderClient;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.core.utils.AIUtil;
import com.oplus.aiunit.core.utils.AuthUtil;
import com.oplus.aiunit.toolkits.IAICallback;
import com.oplus.aiunit.toolkits.callback.AuthorizeCallback;
import com.oplus.aiunit.toolkits.callback.RequestCallback;
import com.oplus.aiunit.toolkits.callback.SettingsCallback;
import com.oplus.aiunit.vision.a51;
import com.oplus.channel.client.utils.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DebugKt;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0002J.\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0007J\u0018\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\u0018\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\u0010\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J$\u0010 \u001a\u00020!2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0007J8\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0#2\u0006\u0010\u0013\u001a\u00020\u00142\u0016\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u00040%j\b\u0012\u0004\u0012\u00020\u0004`&2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0007J$\u0010'\u001a\u00020(2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0007J\u0010\u0010)\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J \u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u00040%j\b\u0012\u0004\u0012\u00020\u0004`&2\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J(\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00040%j\b\u0012\u0004\u0012\u00020\u0004`&2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010,\u001a\u00020-H\u0007J\u0018\u0010.\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\u0010\u0010/\u001a\u0002002\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J&\u00101\u001a\u0004\u0018\u0001022\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0007J$\u00104\u001a\u00020(2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0007J\u0018\u00105\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J$\u00106\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0007J\u000e\u00107\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u00108\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J$\u00109\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0007J$\u0010:\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0007J\u0010\u0010;\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0010\u0010<\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J$\u0010=\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010>\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0007J$\u0010?\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010>\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0007J\u0010\u0010@\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0010\u0010A\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0010\u0010B\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0018\u0010C\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\u0018\u0010D\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J \u0010E\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u0004H\u0007J2\u0010G\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0006\u0012\u0004\u0018\u00010!0H2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0007J\u0018\u0010I\u001a\u00020J2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J \u0010K\u001a\u00020L2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010M\u001a\u00020NH\u0007J\u001f\u0010O\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020PH\u0007¢\u0006\u0002\u0010QJ \u0010R\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010S\u001a\u00020\nH\u0007J*\u0010T\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u00172\b\b\u0002\u0010V\u001a\u00020\u0017H\u0003J \u0010W\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u0017H\u0007J\u0010\u0010X\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J*\u0010Y\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010Z\u001a\u0004\u0018\u00010\u00122\u0006\u0010[\u001a\u00020\u00042\u0006\u0010\\\u001a\u00020\u0004H\u0003J,\u0010]\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010^2\b\b\u0002\u0010_\u001a\u00020\u0017H\u0007J\u0010\u0010`\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0010\u0010a\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0018\u0010b\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010c\u001a\u00020\nH\u0007J$\u0010d\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010e\u001a\u00020\u0017H\u0007J*\u0010f\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0007J\u0018\u0010g\u001a\u00020L2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010M\u001a\u00020NH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006h"}, d2 = {"Lcom/oplus/aiunit/toolkits/AISettings;", "", "()V", "AIUNIT_SETTINGS_CLASS_NAME", "", "BOOT_GUIDE_CLASS_NAME", "FROM_PACKAGE", "LLM_SETTING_CLASS_NAME", "LOGIN_CLASS_NAME", "NOTICE_DIALOG", "", "NOTICE_DIALOG_OFFLINE", "NOTICE_DIALOG_ONLINE", "PRIVACY_CLASS_NAME", "SELECT_DIALOG", "SETTINGS_CLASS_NAME", "TAG", "buildHeaders", "Landroid/os/Bundle;", "context", "Landroid/content/Context;", "extras", "checkUpdate", "", "enableUI", Constants.METHOD_CALLBACK, "Lcom/oplus/aiunit/toolkits/callback/SettingsCallback;", "closeLocalDetectSwitch", "detectName", "dismissGuideDialog", "getAuthorizeStatus", "getAutoDownloadStatus", "getDetectData", "Lcom/oplus/aiunit/core/data/DetectData;", "getDetectDataList", "", "detectNames", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getDetectDownloadType", "Lcom/oplus/aiunit/core/data/DownloadType;", "getLLMQueueStatus", "getLLMSettingsList", "getLLMSettingsListByType", "type", "Lcom/oplus/aiunit/core/data/ServiceType;", "getLLMUserPreference", "getLastProvisionTimestamp", "", "getSceneData", "Lcom/oplus/aiunit/core/data/SceneData;", "sceneName", "getSceneDownloadType", "getSettingsStatus", "getUnitState", "isAISettingsAvailable", "isAuthSucceed", "isDetectAvailable", "isDetectSupported", "isGlobalDepSupported", "isLLMSettingsAvailable", "isOapAvailable", "oapApi", "isOapSupported", "isPrivacyAvailable", "isPrivacyUIVisible", "isRecordSummarySupported", "isUnitSupported", "isUserSettingAvailable", "prepareInnerModels", "soc", "queryDetectData", "Lkotlin/Pair;", "queryDetectInfo", "Lcom/oplus/aiunit/core/data/DetectInfo;", "registerContentObserver", "", "observer", "Landroid/database/ContentObserver;", "requestConfigurationUpdate", "Lcom/oplus/aiunit/toolkits/callback/RequestCallback;", "(Landroid/content/Context;Lcom/oplus/aiunit/toolkits/callback/RequestCallback;)Ljava/lang/Boolean;", "setLLMUserPreference", "value", "setLocalDetectSwitch", "enable", DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "setSettingsSilence", "startAIUnitSettingsPage", "startActivity", "bundle", "packageName", "className", "startAuthorizeGuide", "Lcom/oplus/aiunit/toolkits/callback/AuthorizeCallback;", "forceLogin", "startLLMGuidePage", "startLLMSettingsPage", "startNoticeGuide", "noticeDialogType", "startPrivacyGuide", "configLoad", "startSettingsGuide", "unregisterContentObserver", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAISettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AISettings.kt\ncom/oplus/aiunit/toolkits/AISettings\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1100:1\n1#2:1101\n1855#3,2:1102\n1855#3,2:1104\n1855#3,2:1106\n*S KotlinDebug\n*F\n+ 1 AISettings.kt\ncom/oplus/aiunit/toolkits/AISettings\n*L\n420#1:1102,2\n425#1:1104,2\n433#1:1106,2\n*E\n"})
/* loaded from: classes7.dex */
public final class AISettings {
    private static final String AIUNIT_SETTINGS_CLASS_NAME;
    private static final String BOOT_GUIDE_CLASS_NAME;
    private static final String FROM_PACKAGE;
    public static final AISettings INSTANCE = new AISettings();
    private static final String LLM_SETTING_CLASS_NAME;
    private static final String LOGIN_CLASS_NAME;
    private static final int NOTICE_DIALOG;
    public static final int NOTICE_DIALOG_OFFLINE;
    public static final int NOTICE_DIALOG_ONLINE;
    private static final String PRIVACY_CLASS_NAME;
    private static final int SELECT_DIALOG;
    private static final String SETTINGS_CLASS_NAME;
    private static final String TAG;

    private AISettings() {
    }

    private final Bundle buildHeaders(Context context, Bundle bundle) {
        Bundle extras = AIProtocol.getExtras(context);
        if (bundle != null) {
            extras.putAll(bundle);
        }
        return extras;
    }

    public static /* synthetic */ Bundle buildHeaders$default(AISettings aISettings, Context context, Bundle bundle, int i, Object obj) {
        if ((i & 2) != 0) {
            bundle = null;
        }
        return aISettings.buildHeaders(context, bundle);
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean checkUpdate(Context context, boolean z, SettingsCallback settingsCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        return checkUpdate$default(context, z, settingsCallback, null, 8, null);
    }

    public static /* synthetic */ boolean checkUpdate$default(Context context, boolean z, SettingsCallback settingsCallback, Bundle bundle, int i, Object obj) {
        if ((i & 8) != 0) {
            bundle = null;
        }
        return checkUpdate(context, z, settingsCallback, bundle);
    }

    @JvmStatic
    public static final boolean closeLocalDetectSwitch(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        return setLocalDetectSwitch(context, str, false, false);
    }

    @JvmStatic
    public static final boolean dismissGuideDialog(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        AILog.d(TAG, "dismissGuideDialog");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (!AIProtocol.isAIGCCloud(AIProtocol.getServiceProtocol(context, acquireServiceType.getPkgName()))) {
            AILog.e(TAG, "is not cloud, return false");
            return false;
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString("package::unit_name", str);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_DISMISS_SETTINGS_UI);
        Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, acquireServiceType, null, buildHeaders$default, null, 16, null);
        if (call$default == null || call$default.getInt(ParamsKt.PARAM_KEY_SETTINGS_UI_STATUS, 0) != 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final int getAuthorizeStatus(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        ServiceType lLMServiceType = AIProtocol.getLLMServiceType(context);
        if (lLMServiceType == ServiceType.NONE) {
            return -1;
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString("package::unit_name", str);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_GET_AUTHORIZE_STATUS);
        Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, lLMServiceType, null, buildHeaders$default, null, 16, null);
        if (call$default != null) {
            return call$default.getInt(ParamsKt.PARAM_KEY_AUTHORIZE_STATUS, -1);
        }
        return -1;
    }

    @JvmStatic
    public static final int getAutoDownloadStatus(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (acquireServiceType == ServiceType.NONE) {
            AILog.e(TAG, "getAutoDownloadStatus: no support service");
            return -1;
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_GET_AUTO_DOWNLOAD_STATUS);
        Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, acquireServiceType, null, buildHeaders$default, null, 16, null);
        if (call$default != null) {
            return call$default.getInt(ParamsKt.PARAM_KEY_AUTO_DOWNLOAD_STATUS, -1);
        }
        AILog.w(TAG, "getAutoDownloadStatus:result return null");
        return -1;
    }

    @JvmStatic
    @JvmOverloads
    public static final DetectData getDetectData(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        return getDetectData$default(context, str, null, 4, null);
    }

    public static /* synthetic */ DetectData getDetectData$default(Context context, String str, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        return getDetectData(context, str, bundle);
    }

    @JvmStatic
    public static final DownloadType getDetectDownloadType(Context context, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        int state = getDetectData(context, str, bundle).getState();
        if (state == 4) {
            return DownloadType.DOWNLOAD_NEW;
        }
        if (state != 6) {
            return DownloadType.DOWNLOAD_NONE;
        }
        return DownloadType.DOWNLOAD_LOST;
    }

    public static /* synthetic */ DownloadType getDetectDownloadType$default(Context context, String str, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        return getDetectDownloadType(context, str, bundle);
    }

    @JvmStatic
    public static final int getLLMQueueStatus(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceType lLMServiceType = AIProtocol.getLLMServiceType(context);
        if (lLMServiceType == ServiceType.NONE) {
            return -1;
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_GET_LLM_QUEUE_STATUS);
        Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, lLMServiceType, null, buildHeaders$default, null, 16, null);
        if (call$default != null) {
            return call$default.getInt(ParamsKt.PARAM_KEY_LLM_QUEUE_STATUS, -1);
        }
        return -1;
    }

    @JvmStatic
    public static final ArrayList<String> getLLMSettingsList(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceType lLMServiceType = AIProtocol.getLLMServiceType(context);
        if (lLMServiceType == ServiceType.NONE) {
            return new ArrayList<>();
        }
        ArrayList<String> arrayList = null;
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_GET_LLM_SETTINGS);
        Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, lLMServiceType, null, buildHeaders$default, null, 16, null);
        if (call$default != null) {
            arrayList = call$default.getStringArrayList(ParamsKt.PARAM_KEY_LLM_SETTINGS_LIST);
        }
        if (arrayList == null) {
            return new ArrayList<>();
        }
        return arrayList;
    }

    @JvmStatic
    public static final ArrayList<String> getLLMSettingsListByType(Context context, ServiceType serviceType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serviceType, "type");
        ArrayList<String> arrayList = null;
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_GET_LLM_SETTINGS);
        Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, serviceType, null, buildHeaders$default, null, 16, null);
        if (call$default != null) {
            arrayList = call$default.getStringArrayList(ParamsKt.PARAM_KEY_LLM_SETTINGS_LIST);
        }
        if (arrayList == null) {
            return new ArrayList<>();
        }
        return arrayList;
    }

    @JvmStatic
    public static final int getLLMUserPreference(Context context, String str) {
        ServiceType lLMServiceType;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        if (!isLLMSettingsAvailable(context) || (lLMServiceType = AIProtocol.getLLMServiceType(context)) == ServiceType.NONE) {
            return -1;
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_GET_LLM_USER_PREFERENCE_SETTINGS);
        buildHeaders$default.putString("package::unit_name", str);
        Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, lLMServiceType, null, buildHeaders$default, null, 16, null);
        if (call$default != null) {
            return call$default.getInt(ParamsKt.PARAM_KEY_LLM_USER_PREFERENCE_RESULT);
        }
        return -1;
    }

    @JvmStatic
    public static final long getLastProvisionTimestamp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (acquireServiceType == ServiceType.NONE) {
            AILog.e(TAG, "getLastProvisionTimestamp: no support service");
            return 0;
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_GET_LAST_PROVISION_TIMESTAMP);
        Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, acquireServiceType, null, buildHeaders$default, null, 16, null);
        if (call$default != null) {
            return call$default.getLong(ParamsKt.PARAM_KEY_DETECT_CONFIG_LAST_UPDATE_TIME, 0);
        }
        AILog.w(TAG, "getLastProvisionTimestamp: result return null");
        return 0;
    }

    @JvmStatic
    @JvmOverloads
    public static final SceneData getSceneData(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "sceneName");
        return getSceneData$default(context, str, null, 4, null);
    }

    public static /* synthetic */ SceneData getSceneData$default(Context context, String str, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        return getSceneData(context, str, bundle);
    }

    @JvmStatic
    @JvmOverloads
    public static final DownloadType getSceneDownloadType(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "sceneName");
        return getSceneDownloadType$default(context, str, null, 4, null);
    }

    public static /* synthetic */ DownloadType getSceneDownloadType$default(Context context, String str, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        return getSceneDownloadType(context, str, bundle);
    }

    @JvmStatic
    public static final int getSettingsStatus(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (!AIProtocol.isAIGCCloud(AIProtocol.getServiceProtocol(context, acquireServiceType.getPkgName()))) {
            return -1;
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString("package::unit_name", str);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_GET_SETTINGS);
        Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, acquireServiceType, null, buildHeaders$default, null, 16, null);
        if (call$default != null) {
            return call$default.getInt(ParamsKt.PARAM_KEY_SETTINGS_STATUS, -1);
        }
        return -1;
    }

    @JvmStatic
    public static final int getUnitState(Context context, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        return getDetectData(context, str, bundle).getState();
    }

    public static /* synthetic */ int getUnitState$default(Context context, String str, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        return getUnitState(context, str, bundle);
    }

    @JvmStatic
    public static final boolean isAuthSucceed(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (AuthUtil.isInnerAuth(context)) {
            return AuthUtil.checkSelfAuthenticatePermission(context);
        }
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (!AIProtocol.isAISubSys(AIProtocol.getServiceProtocol(context, acquireServiceType.getPkgName()))) {
            return false;
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_AUTHENTICATE_CHECK);
        Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, acquireServiceType, null, buildHeaders$default, null, 16, null);
        if (call$default == null || call$default.getInt(ParamsKt.PARAM_KEY_ERROR_CODE) == ErrorCode.kErrorAuthorizeFail.value()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean isDetectAvailable(Context context, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        return getDetectData(context, str, bundle).isAvailable();
    }

    public static /* synthetic */ boolean isDetectAvailable$default(Context context, String str, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        return isDetectAvailable(context, str, bundle);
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
    public static final boolean isGlobalDepSupported(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (acquireServiceType != ServiceType.NONE) {
            return AIProtocol.isGlobalDep(AIProtocol.getServiceProtocol(context, acquireServiceType.getPkgName()));
        }
        return false;
    }

    @JvmStatic
    public static final boolean isLLMSettingsAvailable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (acquireServiceType != ServiceType.NONE && AIUtil.isLocalLLMSettingsUISupported(context, acquireServiceType.getPkgName()) && (!getLLMSettingsListByType(context, acquireServiceType).isEmpty())) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isOapAvailable(Context context, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "oapApi");
        return getDetectData(context, str, bundle).isAvailable();
    }

    public static /* synthetic */ boolean isOapAvailable$default(Context context, String str, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        return isOapAvailable(context, str, bundle);
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean isOapSupported(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "oapApi");
        return isOapSupported$default(context, str, null, 4, null);
    }

    public static /* synthetic */ boolean isOapSupported$default(Context context, String str, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        return isOapSupported(context, str, bundle);
    }

    @JvmStatic
    public static final boolean isPrivacyAvailable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (acquireServiceType == ServiceType.AIUNIT) {
            Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
            buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_CHECK_PRIVACY);
            Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, acquireServiceType, null, buildHeaders$default, null, 16, null);
            if (call$default != null) {
                return call$default.getBoolean(ParamsKt.PARAM_KEY_PRIVACY_STATUS, true);
            }
            return true;
        } else if (acquireServiceType == ServiceType.OCRSERVICE) {
            return true;
        } else {
            return false;
        }
    }

    @JvmStatic
    public static final boolean isPrivacyUIVisible(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceType lLMServiceType = AIProtocol.getLLMServiceType(context);
        if (lLMServiceType == ServiceType.NONE) {
            return false;
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_KEY_PRIVACY_UI_VISIBLE);
        Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, lLMServiceType, null, buildHeaders$default, null, 16, null);
        int i = -1;
        if (call$default != null) {
            i = call$default.getInt(ParamsKt.PARAM_KEY_SETTINGS_UI_STATUS, -1);
        }
        if (i == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isRecordSummarySupported(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (acquireServiceType != ServiceType.NONE) {
            return AIProtocol.isRecordSummary(AIProtocol.getServiceProtocol(context, acquireServiceType.getPkgName()));
        }
        return false;
    }

    @Deprecated(message = "No longer use", replaceWith = @ReplaceWith(expression = "isDetectSupported", imports = {}))
    @JvmStatic
    public static final boolean isUnitSupported(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        return AIProtocol.isUnitSupported(context, str);
    }

    @JvmStatic
    public static final boolean isUserSettingAvailable(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        int lLMQueueStatus = getLLMQueueStatus(context);
        int settingsStatus = getSettingsStatus(context, str);
        AILog.d(TAG, "lLMQueueStatus:" + lLMQueueStatus + " settingStatus:" + settingsStatus);
        if (settingsStatus == 1 && ((3 == lLMQueueStatus || -1 == lLMQueueStatus) && 1 == getAuthorizeStatus(context, str))) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final int prepareInnerModels(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        Intrinsics.checkNotNullParameter(str2, "soc");
        ServiceType lLMServiceType = AIProtocol.getLLMServiceType(context);
        if (lLMServiceType == ServiceType.NONE) {
            return -1;
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_PREPARE_INNER_MODEL);
        buildHeaders$default.putString("package::unit_name", str);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_CALL_SOC, str2);
        Bundle call = ProviderClient.Companion.call(context, lLMServiceType, null, buildHeaders$default, ParamsKt.METHOD_INNER_CALL);
        if (call != null) {
            return call.getInt(ParamsKt.PARAM_KEY_LLM_MODELS_STATUS, -1);
        }
        return -1;
    }

    @JvmStatic
    public static final Pair<Long, DetectData> queryDetectData(Context context, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        long j = 0;
        if (acquireServiceType == ServiceType.NONE) {
            AILog.w(TAG, "queryDetectData: service type not support!");
            return new Pair<>(0L, null);
        } else if (AIProtocol.isAIGCCloud(AIProtocol.getServiceProtocol(context, acquireServiceType.getPkgName()))) {
            Bundle buildHeaders = INSTANCE.buildHeaders(context, bundle);
            buildHeaders.putString("package::unit_name", str);
            buildHeaders.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_GET_DETECT_DATA);
            buildHeaders.putBoolean(ParamsKt.PARAM_KEY_NEED_CONFIG_UPDATE_TIME, true);
            Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, acquireServiceType, null, buildHeaders, null, 16, null);
            if (call$default != null) {
                j = call$default.getLong(ParamsKt.PARAM_KEY_DETECT_CONFIG_LAST_UPDATE_TIME, 0);
            } else {
                AILog.w(TAG, "queryDetectData: result return null");
            }
            Long valueOf = Long.valueOf(j);
            if (call$default == null) {
                call$default = new Bundle();
            }
            return new Pair<>(valueOf, new DetectData(str, call$default));
        } else if (AIProtocol.isUnitSupported(context, str)) {
            return new Pair<>(Long.valueOf(getLastProvisionTimestamp(context)), new DetectData(str, true));
        } else {
            AILog.w(TAG, "queryDetectData: " + str + " not support");
            return new Pair<>(Long.valueOf(getLastProvisionTimestamp(context)), new DetectData(str, false));
        }
    }

    public static /* synthetic */ Pair queryDetectData$default(Context context, String str, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        return queryDetectData(context, str, bundle);
    }

    @Deprecated(message = "No longer use", replaceWith = @ReplaceWith(expression = "getDetectData", imports = {}))
    @JvmStatic
    public static final DetectInfo queryDetectInfo(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        return getDetectData$default(context, str, null, 4, null).toDetectInfo();
    }

    @JvmStatic
    public static final void registerContentObserver(Context context, String str, ContentObserver contentObserver) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        Intrinsics.checkNotNullParameter(contentObserver, "observer");
        try {
            context.getContentResolver().registerContentObserver(Uri.withAppendedPath(a51.b.f1787a, "ai::settings::detect::" + str), false, contentObserver);
        } catch (Throwable th) {
            AILog.e(TAG, "registerContentObserver err. " + th.getMessage());
        }
    }

    @JvmStatic
    public static final Boolean requestConfigurationUpdate(Context context, RequestCallback requestCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestCallback, Constants.METHOD_CALLBACK);
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (acquireServiceType == ServiceType.NONE) {
            AILog.e(TAG, "getLastProvisionTimestamp: no support service");
            return null;
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_REQUEST_CONFIGURATION_UPDATE);
        buildHeaders$default.putBinder(ParamsKt.PARAM_KEY_COMMON_CALLBACK, new IAICallback.Stub(requestCallback) { // from class: com.oplus.aiunit.toolkits.AISettings$requestConfigurationUpdate$extras$1$1
            final /* synthetic */ RequestCallback $callback;

            {
                this.$callback = r1;
            }

            @Override // com.oplus.aiunit.toolkits.IAICallback
            public void onCall(Bundle bundle) {
                AILog.d("AISettings", "requestConfigurationUpdate onCall: " + bundle);
                RequestCallback requestCallback2 = this.$callback;
                if (bundle == null) {
                    requestCallback2.onResult(0);
                } else {
                    requestCallback2.onResult(bundle.getInt(ParamsKt.PARAM_KEY_REQUEST_CONFIG_UPDATE_RESULT, 0));
                }
            }
        });
        Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, acquireServiceType, null, buildHeaders$default, null, 16, null);
        if (call$default == null) {
            AILog.w(TAG, "requestConfigurationUpdate: result return null");
            return null;
        } else if (call$default.containsKey(ParamsKt.PARAM_KEY_CALL_STATUS)) {
            return Boolean.valueOf(call$default.getBoolean(ParamsKt.PARAM_KEY_CALL_STATUS, false));
        } else {
            AILog.w(TAG, "requestConfigurationUpdate:server not support");
            return null;
        }
    }

    @JvmStatic
    public static final int setLLMUserPreference(Context context, String str, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        if (!isLLMSettingsAvailable(context)) {
            return -1;
        }
        if (i < 0) {
            AILog.i(TAG, "setLLMUserPreference params error:  " + i);
            return -1;
        }
        ServiceType lLMServiceType = AIProtocol.getLLMServiceType(context);
        if (lLMServiceType == ServiceType.NONE) {
            return -1;
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_SET_LLM_USER_PREFERENCE_SETTINGS);
        buildHeaders$default.putString("package::unit_name", str);
        buildHeaders$default.putInt(ParamsKt.PARAM_KEY_LLM_USER_PREFERENCE_SETTINGS, i);
        Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, lLMServiceType, null, buildHeaders$default, null, 16, null);
        if (call$default != null) {
            return call$default.getInt(ParamsKt.PARAM_KEY_LLM_USER_PREFERENCE_RESULT);
        }
        return -1;
    }

    @JvmStatic
    private static final boolean setLocalDetectSwitch(Context context, String str, boolean z, boolean z2) {
        ServiceType lLMServiceType = AIProtocol.getLLMServiceType(context);
        if (lLMServiceType == ServiceType.NONE) {
            return false;
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_KEY_LOCAL_DETECT_SWITCH);
        buildHeaders$default.putString("package::unit_name", str);
        buildHeaders$default.putBoolean(ParamsKt.PARAM_KEY_SETTINGS_ENABLE, z);
        buildHeaders$default.putBoolean(ParamsKt.PARAM_KEY_LOCAL_DETECT_SWITCH_AUTO, z2);
        Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, lLMServiceType, null, buildHeaders$default, null, 16, null);
        if (call$default != null) {
            return call$default.getBoolean(ParamsKt.PARAM_KEY_LOCAL_DETECT_STATUS, false);
        }
        return false;
    }

    public static /* synthetic */ boolean setLocalDetectSwitch$default(Context context, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = true;
        }
        return setLocalDetectSwitch(context, str, z, z2);
    }

    @JvmStatic
    public static final int setSettingsSilence(Context context, String str, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (!AIProtocol.isAIGCCloud(AIProtocol.getServiceProtocol(context, acquireServiceType.getPkgName()))) {
            return -1;
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString("package::unit_name", str);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_SET_SETTINGS);
        buildHeaders$default.putBoolean(ParamsKt.PARAM_KEY_SETTINGS_ENABLE, z);
        buildHeaders$default.putBoolean(ParamsKt.PARAM_KEY_SETTINGS_GUIDE_ENABLE, false);
        Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, acquireServiceType, null, buildHeaders$default, null, 16, null);
        if (call$default != null) {
            return call$default.getInt(ParamsKt.PARAM_KEY_SETTINGS_STATUS, -1);
        }
        return -1;
    }

    @JvmStatic
    public static final boolean startAIUnitSettingsPage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AILog.d(TAG, "startAISPSettingsPage");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (AIProtocol.isGlobalDep(AIProtocol.getServiceProtocol(context, acquireServiceType.getPkgName()))) {
            return startActivity(context, null, acquireServiceType.getPkgName(), AIUNIT_SETTINGS_CLASS_NAME);
        }
        AILog.e(TAG, "is not support global dep, return false");
        return false;
    }

    @JvmStatic
    private static final boolean startActivity(Context context, Bundle bundle, String str, String str2) {
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(str, str2));
            intent.putExtra(ParamsKt.PARAM_KEY_ACTIVITY_INTENT_DATA, bundle);
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            context.startActivity(intent);
            return true;
        } catch (Throwable th) {
            AILog.e(TAG, "startActivity exception: " + th.getMessage());
            return false;
        }
    }

    @JvmStatic
    public static final boolean startAuthorizeGuide(Context context, String str, AuthorizeCallback authorizeCallback, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        AILog.d(TAG, "startAuthorizeGuide");
        ServiceType lLMServiceType = AIProtocol.getLLMServiceType(context);
        if (lLMServiceType == ServiceType.NONE) {
            AILog.e(TAG, "is not LLMService, return false");
            if (authorizeCallback != null) {
                authorizeCallback.onFail(ErrorCode.kErrorProtocol.value());
            }
            return false;
        }
        if (!z) {
            int authorizeStatus = getAuthorizeStatus(context, str);
            if (authorizeStatus == 1) {
                if (authorizeCallback != null) {
                    authorizeCallback.onSuccess();
                }
                return true;
            } else if (authorizeStatus == -1) {
                if (authorizeCallback != null) {
                    authorizeCallback.onFail(ErrorCode.kErrorCommunication.value());
                }
                return false;
            }
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString("package::unit_name", str);
        buildHeaders$default.putBoolean(ParamsKt.PARAM_KEY_AUTHORIZE_STATUS, z);
        buildHeaders$default.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_AUTHORIZE);
        if (authorizeCallback != null) {
            buildHeaders$default.putBinder(ParamsKt.PARAM_KEY_COMMON_CALLBACK, new IAICallback.Stub(authorizeCallback) { // from class: com.oplus.aiunit.toolkits.AISettings$startAuthorizeGuide$c$1
                final /* synthetic */ AuthorizeCallback $callback;

                {
                    this.$callback = r1;
                }

                @Override // com.oplus.aiunit.toolkits.IAICallback
                public void onCall(Bundle bundle) {
                    AILog.d("AISettings", "onCall " + bundle);
                    if (bundle == null) {
                        this.$callback.onFail(ErrorCode.kErrorCommunication.value());
                    } else if (bundle.getInt(ParamsKt.PARAM_KEY_AUTHORIZE_STATUS, -1) == 1) {
                        this.$callback.onSuccess();
                    } else {
                        this.$callback.onFail(bundle.getInt(ParamsKt.PARAM_KEY_AUTHORIZE_RESULT_CODE, ErrorCode.UNKNOWN.value()));
                    }
                }
            });
        }
        return startActivity(context, buildHeaders$default, lLMServiceType.getPkgName(), LOGIN_CLASS_NAME);
    }

    public static /* synthetic */ boolean startAuthorizeGuide$default(Context context, String str, AuthorizeCallback authorizeCallback, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return startAuthorizeGuide(context, str, authorizeCallback, z);
    }

    @JvmStatic
    public static final boolean startLLMGuidePage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AILog.d(TAG, "startLLMGuidePage()");
        ServiceType lLMServiceType = AIProtocol.getLLMServiceType(context);
        if (lLMServiceType == ServiceType.NONE) {
            AILog.e(TAG, "is not LLMService, return false");
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString(FROM_PACKAGE, context.getPackageName());
        return startActivity(context, bundle, lLMServiceType.getPkgName(), BOOT_GUIDE_CLASS_NAME);
    }

    @JvmStatic
    public static final boolean startLLMSettingsPage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AILog.d(TAG, "startLLMSettingsPage");
        ServiceType lLMServiceType = AIProtocol.getLLMServiceType(context);
        if (lLMServiceType != ServiceType.NONE) {
            return startActivity(context, null, lLMServiceType.getPkgName(), LLM_SETTING_CLASS_NAME);
        }
        AILog.e(TAG, "is not LLMService, return false");
        return false;
    }

    @JvmStatic
    public static final boolean startNoticeGuide(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        AILog.d(TAG, "startNoticeGuide()");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (!AIProtocol.isAIGCCloud(AIProtocol.getServiceProtocol(context, acquireServiceType.getPkgName()))) {
            AILog.e(TAG, "is not cloud, return false");
            return false;
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putBoolean(ParamsKt.PARAM_KEY_SETTINGS_ENABLE, false);
        buildHeaders$default.putBoolean(ParamsKt.PARAM_KEY_SETTINGS_GUIDE_ENABLE, false);
        buildHeaders$default.putInt(ParamsKt.PARAM_KEY_DIALOG_TYPE, 1);
        buildHeaders$default.putInt(ParamsKt.PARAM_KEY_NOTICE_DIALOG_TYPE, i);
        return startActivity(context, buildHeaders$default, acquireServiceType.getPkgName(), SETTINGS_CLASS_NAME);
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean startPrivacyGuide(Context context, SettingsCallback settingsCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        return startPrivacyGuide$default(context, settingsCallback, false, 4, null);
    }

    public static /* synthetic */ boolean startPrivacyGuide$default(Context context, SettingsCallback settingsCallback, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return startPrivacyGuide(context, settingsCallback, z);
    }

    @JvmStatic
    public static final boolean startSettingsGuide(Context context, String str, boolean z, SettingsCallback settingsCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        AILog.d(TAG, "startSettingsGuide()");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (!AIProtocol.isAIGCCloud(AIProtocol.getServiceProtocol(context, acquireServiceType.getPkgName()))) {
            AILog.e(TAG, "startSettingsGuide is not cloud, return false");
            return false;
        }
        Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
        buildHeaders$default.putString("package::unit_name", str);
        buildHeaders$default.putBoolean(ParamsKt.PARAM_KEY_SETTINGS_ENABLE, z);
        buildHeaders$default.putBoolean(ParamsKt.PARAM_KEY_SETTINGS_GUIDE_ENABLE, true);
        if (settingsCallback != null) {
            buildHeaders$default.putBinder(ParamsKt.PARAM_KEY_COMMON_CALLBACK, new IAICallback.Stub(settingsCallback) { // from class: com.oplus.aiunit.toolkits.AISettings$startSettingsGuide$c$1
                final /* synthetic */ SettingsCallback $callback;

                {
                    this.$callback = r1;
                }

                @Override // com.oplus.aiunit.toolkits.IAICallback
                public void onCall(Bundle bundle) {
                    AILog.d("AISettings", "onCall " + bundle);
                    if (bundle == null) {
                        this.$callback.onError(ErrorCode.kErrorCommunication.value());
                        return;
                    }
                    ErrorCode errorCode = ErrorCode.kErrorNone;
                    int i = bundle.getInt(ParamsKt.PARAM_KEY_ERROR_CODE, errorCode.value());
                    if (i != errorCode.value()) {
                        this.$callback.onError(i);
                        return;
                    }
                    int i2 = bundle.getInt(ParamsKt.PARAM_KEY_SETTINGS_CALLBACK_TYPE, 0);
                    SettingsCallback settingsCallback2 = this.$callback;
                    if (i2 == 0) {
                        settingsCallback2.onSwitch(bundle.getInt(ParamsKt.PARAM_KEY_SETTINGS_STATUS, -1));
                    } else {
                        settingsCallback2.onUI(bundle.getInt(ParamsKt.PARAM_KEY_SETTINGS_UI_STATUS, -1));
                    }
                }
            });
        }
        return startActivity(context, buildHeaders$default, acquireServiceType.getPkgName(), SETTINGS_CLASS_NAME);
    }

    @JvmStatic
    public static final void unregisterContentObserver(Context context, ContentObserver contentObserver) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentObserver, "observer");
        try {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        } catch (Throwable th) {
            AILog.e(TAG, "unregisterContentObserver err. " + th.getMessage());
        }
    }

    @SuppressLint({"NewApi"})
    public final List<DetectData> getDetectDataList(Context context, ArrayList<String> arrayList, Bundle bundle) {
        int i;
        ArrayList<Bundle> parcelableArrayList;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "detectNames");
        ArrayList arrayList2 = new ArrayList();
        if (AIProtocol.getServiceProtocol(context) >= 143) {
            ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
            Bundle buildHeaders = buildHeaders(context, bundle);
            buildHeaders.putStringArrayList(ParamsKt.PARAM_KEY_DETECT_LIST, arrayList);
            buildHeaders.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_GET_DETECT_DATA_LIST);
            Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, acquireServiceType, null, buildHeaders, null, 16, null);
            if (call$default != null) {
                i = call$default.getInt(ParamsKt.PARAM_KEY_ERROR_CODE, 0);
            } else {
                i = -1;
            }
            AILog.i(TAG, "getDetectDataList: code = " + i);
            if (i != ErrorCode.kErrorNone.value()) {
                for (String str : arrayList) {
                    arrayList2.add(getDetectData(context, str, bundle));
                }
            } else if (!(call$default == null || (parcelableArrayList = call$default.getParcelableArrayList(ParamsKt.PARAM_KEY_DETECT_DATA_LIST, Bundle.class)) == null)) {
                for (Bundle bundle2 : parcelableArrayList) {
                    String string = bundle2.getString("package::unit_name");
                    if (string == null || string.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        Intrinsics.checkNotNull(bundle2);
                        arrayList2.add(new DetectData(string, bundle2));
                    }
                }
            }
        } else {
            for (String str2 : arrayList) {
                arrayList2.add(getDetectData(context, str2, bundle));
            }
        }
        return arrayList2;
    }

    public final boolean isAISettingsAvailable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (acquireServiceType != ServiceType.NONE) {
            return AIUtil.isSettingsUISupported(context, acquireServiceType.getPkgName());
        }
        return false;
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean checkUpdate(Context context, boolean z, SettingsCallback settingsCallback, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        int serviceProtocol = AIProtocol.getServiceProtocol(context, acquireServiceType.getPkgName());
        if (!AIProtocol.isGlobalDep(serviceProtocol)) {
            if (AIProtocol.isAIGCEXP(serviceProtocol)) {
                startPrivacyGuide(context, settingsCallback, true);
            } else {
                AILog.e(TAG, "checkUpdate is not exp");
                if (settingsCallback != null) {
                    settingsCallback.onSwitch(0);
                }
                return false;
            }
        }
        if (isPrivacyUIVisible(context)) {
            if (settingsCallback != null) {
                settingsCallback.onError(ErrorCode.kErrorInProcessing.value());
            }
            return true;
        }
        Bundle buildHeaders = INSTANCE.buildHeaders(context, bundle);
        if (settingsCallback != null) {
            AISettings$checkUpdate$c$1 aISettings$checkUpdate$c$1 = new IAICallback.Stub(settingsCallback) { // from class: com.oplus.aiunit.toolkits.AISettings$checkUpdate$c$1
                final /* synthetic */ SettingsCallback $callback;

                {
                    this.$callback = r1;
                }

                @Override // com.oplus.aiunit.toolkits.IAICallback
                public void onCall(Bundle bundle2) {
                    AILog.d("AISettings", "onCall " + bundle2);
                    if (bundle2 == null) {
                        this.$callback.onError(ErrorCode.kErrorCommunication.value());
                        return;
                    }
                    ErrorCode errorCode = ErrorCode.kErrorNone;
                    int i = bundle2.getInt(ParamsKt.PARAM_KEY_ERROR_CODE, errorCode.value());
                    if (i != errorCode.value()) {
                        this.$callback.onError(i);
                        return;
                    }
                    int i2 = bundle2.getInt(ParamsKt.PARAM_KEY_SETTINGS_CALLBACK_TYPE, 0);
                    SettingsCallback settingsCallback2 = this.$callback;
                    if (i2 == 0) {
                        settingsCallback2.onSwitch(bundle2.getInt(ParamsKt.PARAM_KEY_SETTINGS_STATUS, -1));
                    } else {
                        settingsCallback2.onUI(bundle2.getInt(ParamsKt.PARAM_KEY_SETTINGS_UI_STATUS, -1));
                    }
                }
            };
            buildHeaders.putInt(ParamsKt.PARAM_KEY_DIALOG_TYPE, 1);
            buildHeaders.putBinder(ParamsKt.PARAM_KEY_COMMON_CALLBACK, aISettings$checkUpdate$c$1);
            buildHeaders.putBoolean(ParamsKt.PARAM_KEY_SETTINGS_GUIDE_ENABLE, z);
        }
        return startActivity(context, buildHeaders, acquireServiceType.getPkgName(), PRIVACY_CLASS_NAME);
    }

    @JvmStatic
    @JvmOverloads
    public static final DetectData getDetectData(Context context, String str, Bundle bundle) {
        DetectData detectData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (acquireServiceType == ServiceType.NONE) {
            detectData = new DetectData(str, false);
        } else if (AIProtocol.isAIGCCloud(AIProtocol.getServiceProtocol(context, acquireServiceType.getPkgName()))) {
            Bundle buildHeaders = INSTANCE.buildHeaders(context, bundle);
            buildHeaders.putString("package::unit_name", str);
            buildHeaders.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_GET_DETECT_DATA);
            Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, acquireServiceType, null, buildHeaders, null, 16, null);
            if (call$default == null) {
                call$default = new Bundle();
            }
            detectData = new DetectData(str, call$default);
        } else {
            detectData = AIProtocol.isUnitSupported(context, str) ? new DetectData(str, true) : new DetectData(str, false);
        }
        AILog.i(TAG, "getDetectData: " + detectData);
        return detectData;
    }

    @JvmStatic
    @JvmOverloads
    public static final SceneData getSceneData(Context context, String str, Bundle bundle) {
        SceneData sceneData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "sceneName");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (acquireServiceType != ServiceType.NONE && AIProtocol.isGlobalDep(AIProtocol.getServiceProtocol(context, acquireServiceType.getPkgName()))) {
            Bundle buildHeaders = INSTANCE.buildHeaders(context, bundle);
            buildHeaders.putString(ParamsKt.PARAM_KEY_SCENE_NAME, str);
            buildHeaders.putString(ParamsKt.PARAM_KEY_METHOD_COMMON_CALL, ParamsKt.PARAM_VALUE_METHOD_GET_SCENE_DATA);
            Bundle call$default = ProviderClient.Companion.call$default(ProviderClient.Companion, context, acquireServiceType, null, buildHeaders, null, 16, null);
            if (call$default != null) {
                sceneData = new SceneData().build(call$default);
                sceneData.setSceneName(str);
                AILog.i(TAG, "getSceneData: " + sceneData);
                return sceneData;
            }
        }
        sceneData = null;
        AILog.i(TAG, "getSceneData: " + sceneData);
        return sceneData;
    }

    @JvmStatic
    @JvmOverloads
    public static final DownloadType getSceneDownloadType(Context context, String str, Bundle bundle) {
        DownloadType downloadType;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "sceneName");
        SceneData sceneData = getSceneData(context, str, bundle);
        return (sceneData == null || (downloadType = sceneData.getDownloadType()) == null) ? DownloadType.DOWNLOAD_NONE : downloadType;
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean isDetectSupported(Context context, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        return getDetectData(context, str, bundle).isSupport();
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean isOapSupported(Context context, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "oapApi");
        return getDetectData(context, str, bundle).isSupport();
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean startPrivacyGuide(Context context, SettingsCallback settingsCallback, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isPrivacyAvailable(context)) {
            AILog.w(TAG, "startPrivacyGuide no need.");
            if (settingsCallback != null) {
                settingsCallback.onSwitch(1);
            }
            return false;
        }
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (!AIProtocol.isAIGCEXP(AIProtocol.getServiceProtocol(context, acquireServiceType.getPkgName()))) {
            AILog.e(TAG, "startPrivacyGuide is not exp");
            if (settingsCallback != null) {
                settingsCallback.onSwitch(0);
            }
            return false;
        } else if (isPrivacyUIVisible(context)) {
            if (settingsCallback != null) {
                settingsCallback.onError(ErrorCode.kErrorInProcessing.value());
            }
            return true;
        } else {
            Bundle buildHeaders$default = buildHeaders$default(INSTANCE, context, null, 2, null);
            if (settingsCallback != null) {
                AISettings$startPrivacyGuide$c$1 aISettings$startPrivacyGuide$c$1 = new IAICallback.Stub(settingsCallback) { // from class: com.oplus.aiunit.toolkits.AISettings$startPrivacyGuide$c$1
                    final /* synthetic */ SettingsCallback $callback;

                    {
                        this.$callback = r1;
                    }

                    @Override // com.oplus.aiunit.toolkits.IAICallback
                    public void onCall(Bundle bundle) {
                        AILog.d("AISettings", "onCall " + bundle);
                        if (bundle == null) {
                            this.$callback.onError(ErrorCode.kErrorCommunication.value());
                            return;
                        }
                        ErrorCode errorCode = ErrorCode.kErrorNone;
                        int i = bundle.getInt(ParamsKt.PARAM_KEY_ERROR_CODE, errorCode.value());
                        if (i != errorCode.value()) {
                            this.$callback.onError(i);
                            return;
                        }
                        int i2 = bundle.getInt(ParamsKt.PARAM_KEY_SETTINGS_CALLBACK_TYPE, 0);
                        SettingsCallback settingsCallback2 = this.$callback;
                        if (i2 == 0) {
                            settingsCallback2.onSwitch(bundle.getInt(ParamsKt.PARAM_KEY_SETTINGS_STATUS, -1));
                        } else {
                            settingsCallback2.onUI(bundle.getInt(ParamsKt.PARAM_KEY_SETTINGS_UI_STATUS, -1));
                        }
                    }
                };
                buildHeaders$default.putInt(ParamsKt.PARAM_KEY_DIALOG_TYPE, 0);
                buildHeaders$default.putBinder(ParamsKt.PARAM_KEY_COMMON_CALLBACK, aISettings$startPrivacyGuide$c$1);
                buildHeaders$default.putBoolean(ParamsKt.PARAM_KEY_PRIVACY_LOAD, z);
            }
            return startActivity(context, buildHeaders$default, acquireServiceType.getPkgName(), PRIVACY_CLASS_NAME);
        }
    }
}
