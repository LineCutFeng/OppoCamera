package com.oplus.cardwidget.compatibility;

import android.content.Context;
import android.os.Bundle;
import com.oplus.cardwidget.util.Logger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/oplus/cardwidget/compatibility/AssistantScreenSelector;", "", "()V", "FLAG_SUPPORT_DEFAULT_CATEGORY", "", "FLAG_SUPPORT_RENDER", "KEY_META_DATA_ASSISTANT_SUPPORT", "", "KEY_META_DATA_ASSISTANT_SUPPORT_DEEPLINK", "KEY_META_DATA_UI_ENGINE_VERSION", "PACKAGE_NAME_ASSISTANT_SCREEN", "PACKAGE_NAME_SMART_ENGINE", "TAG", "getSmartEngineApkVersionCode", "context", "Landroid/content/Context;", "getUIEngineVersion", "isAssistantScreenSupportDeeplink", "", "isSupportCardWidget", "isSupportRender", "isSupportRenderDefaultCategory", "isSupportRequestCard", "queryAssistantMetaData", "Landroid/os/Bundle;", "queryAssistantSupportedFlag", "com.oplus.card.widget.cardwidget"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class AssistantScreenSelector {
    private static final int FLAG_SUPPORT_DEFAULT_CATEGORY = 8;
    private static final int FLAG_SUPPORT_RENDER = 4;
    public static final AssistantScreenSelector INSTANCE = new AssistantScreenSelector();
    private static final String KEY_META_DATA_ASSISTANT_SUPPORT = "oplus.cardwidget.support";
    private static final String KEY_META_DATA_ASSISTANT_SUPPORT_DEEPLINK = "oplus.assistantscreen.support.deeplink";
    private static final String KEY_META_DATA_UI_ENGINE_VERSION = "com.oplus.uiengine.version";
    private static final String PACKAGE_NAME_ASSISTANT_SCREEN = "com.coloros.assistantscreen";
    private static final String PACKAGE_NAME_SMART_ENGINE = "com.oplus.smartengine";
    private static final String TAG = "Compatibility.AssistantScreenSelector";

    private AssistantScreenSelector() {
    }

    private final int getSmartEngineApkVersionCode(Context context) {
        Object obj;
        int i = 0;
        try {
            i = context.getPackageManager().getPackageInfo(PACKAGE_NAME_SMART_ENGINE, 0).versionCode;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            Logger.INSTANCE.e(TAG, Intrinsics.stringPlus("getSmartEngineApkVersionCode getPackageInfo err! ", r4.getMessage()));
        }
        Logger.INSTANCE.i(TAG, Intrinsics.stringPlus("get SmartEngine versionCode: ", Integer.valueOf(i)));
        return i;
    }

    private final Bundle queryAssistantMetaData(Context context) {
        Bundle bundle;
        try {
            bundle = Result.m99constructorimpl(context.getPackageManager().getApplicationInfo(PACKAGE_NAME_ASSISTANT_SCREEN, 128).metaData);
        } catch (Throwable th) {
            bundle = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(bundle);
        if (r3 != null) {
            Logger.INSTANCE.e(TAG, Intrinsics.stringPlus("queryAssistantMetaData get ast metaData err! ", r3.getMessage()));
        }
        Bundle bundle2 = new Bundle();
        if (Result.m105isFailureimpl(bundle)) {
            bundle = bundle2;
        }
        return (Bundle) bundle;
    }

    private final int queryAssistantSupportedFlag(Context context) {
        return queryAssistantMetaData(context).getInt(KEY_META_DATA_ASSISTANT_SUPPORT, 0);
    }

    public final String getUIEngineVersion(Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        int smartEngineApkVersionCode = getSmartEngineApkVersionCode(context);
        Logger logger = Logger.INSTANCE;
        logger.d(TAG, Intrinsics.stringPlus("get uiEngine apk versionCode: ", Integer.valueOf(smartEngineApkVersionCode)));
        if (smartEngineApkVersionCode <= 0) {
            str = queryAssistantMetaData(context).getString(KEY_META_DATA_UI_ENGINE_VERSION, "");
        } else {
            str = String.valueOf(smartEngineApkVersionCode);
        }
        logger.d(TAG, Intrinsics.stringPlus("get UI Engine final version: ", str));
        Intrinsics.checkNotNullExpressionValue(str, "ret");
        return str;
    }

    public final boolean isAssistantScreenSupportDeeplink(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (queryAssistantMetaData(context).getInt(KEY_META_DATA_ASSISTANT_SUPPORT_DEEPLINK, 0) >= 1) {
            return true;
        }
        return false;
    }

    public final boolean isSupportCardWidget(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if ((queryAssistantSupportedFlag(context) & 1) == 1 || getSmartEngineApkVersionCode(context) > 0) {
            return true;
        }
        return false;
    }

    public final boolean isSupportRender(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = queryAssistantMetaData(context).getInt(KEY_META_DATA_ASSISTANT_SUPPORT, 0);
        Logger.INSTANCE.d(TAG, Intrinsics.stringPlus("isSupportRender, meta: ", Integer.valueOf(i)));
        if ((i & 4) == 4) {
            return true;
        }
        return false;
    }

    public final boolean isSupportRenderDefaultCategory(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = queryAssistantMetaData(context).getInt(KEY_META_DATA_ASSISTANT_SUPPORT, 0);
        Logger.INSTANCE.d(TAG, Intrinsics.stringPlus("isSupportRenderDefaultCategory, meta: ", Integer.valueOf(i)));
        if ((i & 8) == 8) {
            return true;
        }
        return false;
    }

    public final boolean isSupportRequestCard(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if ((queryAssistantSupportedFlag(context) & 2) != 0) {
            return true;
        }
        return false;
    }
}
