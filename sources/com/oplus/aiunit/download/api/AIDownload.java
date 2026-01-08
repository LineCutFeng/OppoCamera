package com.oplus.aiunit.download.api;

import android.annotation.SuppressLint;
import android.content.Context;
import com.oplus.aiunit.core.data.ServiceType;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.download.core.AIDownloadImpl;
import com.oplus.aiunit.download.core.DownloadListener;
import com.oplus.channel.client.data.Action;
import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0007J\b\u0010\u000b\u001a\u00020\bH\u0007J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0007J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J8\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0011H\u0007J \u0010\u001a\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0007J\u0018\u0010\u001d\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J \u0010 \u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/download/api/AIDownload;", "", "()V", "TAG", "", "aiDownloadImpl", "Lcom/oplus/aiunit/download/core/AIDownloadImpl;", "cancelAll", "", "cancelByName", "name", Action.LIFE_CIRCLE_VALUE_DESTROY, "getDownloadService", "Lcom/oplus/aiunit/core/data/ServiceType;", "context", "Landroid/content/Context;", "isDownloadSupport", "", "isDownloading", "isIDListSupport", "queryByName", "listener", "Lcom/oplus/aiunit/download/core/DownloadListener;", "sceneOrDetect", "", "autoBind", "register", "groupName", "removeOnly", "start", SearchProtocol.ARG_REQUEST, "Lcom/oplus/aiunit/download/api/DownloadRequest;", "startWithEventId", "eventID", "aiunit.sdk.download_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
@SourceDebugExtension({"SMAP\nAIDownload.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIDownload.kt\ncom/oplus/aiunit/download/api/AIDownload\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
/* loaded from: classes6.dex */
public final class AIDownload {
    private static final String TAG = "AIDownload";
    public static final AIDownload INSTANCE = new AIDownload();
    private static AIDownloadImpl aiDownloadImpl = new AIDownloadImpl();

    private AIDownload() {
    }

    @JvmStatic
    public static final void cancelAll() {
        aiDownloadImpl.cancelAll();
    }

    @JvmStatic
    public static final void cancelByName(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        aiDownloadImpl.cancel(str);
    }

    @JvmStatic
    public static final void destroy() {
        aiDownloadImpl.destroy();
    }

    @JvmStatic
    public static final ServiceType getDownloadService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
        if (acquireServiceType != ServiceType.NONE && AIProtocol.isGlobalDep(AIProtocol.getServiceProtocol(context, acquireServiceType.getPkgName()))) {
            return acquireServiceType;
        }
        return null;
    }

    @JvmStatic
    public static final boolean isDownloadSupport(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceType downloadService = getDownloadService(context);
        if (downloadService == null || downloadService == ServiceType.NONE) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean isDownloading(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return aiDownloadImpl.isDownloading(str);
    }

    @JvmStatic
    public static final boolean isIDListSupport(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (AIProtocol.getServiceProtocol(context) >= 143) {
            return true;
        }
        return false;
    }

    @JvmStatic
    @JvmOverloads
    public static final void queryByName(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "name");
        queryByName$default(context, str, null, 0, false, 28, null);
    }

    public static /* synthetic */ void queryByName$default(Context context, String str, DownloadListener downloadListener, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            downloadListener = null;
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        if ((i2 & 16) != 0) {
            z = false;
        }
        queryByName(context, str, downloadListener, i, z);
    }

    @JvmStatic
    public static final void register(Context context, String str, DownloadListener downloadListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "groupName");
        Intrinsics.checkNotNullParameter(downloadListener, "listener");
        ServiceType downloadService = getDownloadService(context);
        if (downloadService == null || downloadService == ServiceType.NONE) {
            AILog.e(TAG, "register " + str + " fail by service not support!");
            downloadListener.onFail(124);
            return;
        }
        aiDownloadImpl.register(str, downloadListener);
    }

    @JvmStatic
    public static final void removeOnly(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        aiDownloadImpl.removeRequest(str);
    }

    @JvmStatic
    public static final void start(Context context, DownloadRequest downloadRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadRequest, SearchProtocol.ARG_REQUEST);
        if (!downloadRequest.isValid()) {
            DownloadListener downloadListener = downloadRequest.getDownloadListener();
            if (downloadListener != null) {
                downloadListener.onFail(125);
                return;
            }
            return;
        }
        ServiceType downloadService = getDownloadService(context);
        if (downloadService == null || downloadService == ServiceType.NONE) {
            AILog.e(TAG, "start " + downloadRequest + " fail by service not support!");
            DownloadListener downloadListener2 = downloadRequest.getDownloadListener();
            if (downloadListener2 != null) {
                downloadListener2.onFail(124);
                return;
            }
            return;
        }
        if (!AIProtocol.isAISelf(context).getFirst().booleanValue()) {
            downloadRequest.setEventId$aiunit_sdk_download_release("APP_CALL");
        }
        aiDownloadImpl.start(context, downloadRequest, downloadService);
    }

    @JvmStatic
    public static final void startWithEventId(Context context, DownloadRequest downloadRequest, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadRequest, SearchProtocol.ARG_REQUEST);
        Intrinsics.checkNotNullParameter(str, "eventID");
        if (AIProtocol.isAISelf(context).getFirst().booleanValue()) {
            downloadRequest.setEventId$aiunit_sdk_download_release(str);
            start(context, downloadRequest);
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final void queryByName(Context context, String str, DownloadListener downloadListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "name");
        queryByName$default(context, str, downloadListener, 0, false, 24, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void queryByName(Context context, String str, DownloadListener downloadListener, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "name");
        queryByName$default(context, str, downloadListener, i, false, 16, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void queryByName(Context context, String str, DownloadListener downloadListener, int i, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "name");
        ServiceType downloadService = getDownloadService(context);
        if (downloadService == null || downloadService == ServiceType.NONE) {
            AILog.e(TAG, "queryByName service not support!");
            if (downloadListener != null) {
                downloadListener.onQuery(null);
                return;
            }
            return;
        }
        aiDownloadImpl.query(context, str, downloadListener, i, downloadService, z);
    }
}
