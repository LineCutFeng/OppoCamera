package com.oplus.aiunit.download.api;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcelable;
import com.client.platform.opensdk.pay.download.resource.LanUtils;
import com.oplus.aiunit.core.data.ParamsKt;
import com.oplus.aiunit.download.core.Command;
import com.oplus.aiunit.download.core.DownloadListener;
import com.oplus.aiunit.download.utls.DownloadConstantsKt;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 ]2\u00020\u0001:\u0001]B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010U\u001a\u000201J\u0006\u0010V\u001a\u00020\u0012J\r\u0010W\u001a\u00020\u0012H\u0000¢\u0006\u0002\bXJ\u0006\u0010Y\u001a\u00020!J\u0006\u0010Z\u001a\u00020\u0005J\u0006\u0010[\u001a\u00020!J\b\u0010\\\u001a\u00020\u0012H\u0016R.\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020!X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R\u001a\u0010)\u001a\u00020!X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R$\u0010-\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u0012@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0014\"\u0004\b/\u0010\u0016R\u001c\u00100\u001a\u0004\u0018\u000101X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u000107X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001e\u0010<\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u0012@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0014R\u001a\u0010>\u001a\u00020\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0014\"\u0004\b@\u0010\u0016R\u001a\u0010A\u001a\u00020!X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010#\"\u0004\bC\u0010%R\u001a\u0010D\u001a\u00020!X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010#\"\u0004\bF\u0010%R\u001a\u0010G\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010L\u001a\u00020MX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR.\u0010R\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\b\"\u0004\bT\u0010\n¨\u0006^"}, d2 = {"Lcom/oplus/aiunit/download/api/DownloadRequest;", "", "()V", "allowAutoDownloads", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getAllowAutoDownloads", "()Ljava/util/ArrayList;", "setAllowAutoDownloads", "(Ljava/util/ArrayList;)V", "command", "Lcom/oplus/aiunit/download/core/Command;", "getCommand", "()Lcom/oplus/aiunit/download/core/Command;", "setCommand", "(Lcom/oplus/aiunit/download/core/Command;)V", "detectName", "", "getDetectName", "()Ljava/lang/String;", "setDetectName", "(Ljava/lang/String;)V", "detectNames", "getDetectNames", "setDetectNames", "downloadListener", "Lcom/oplus/aiunit/download/core/DownloadListener;", "getDownloadListener", "()Lcom/oplus/aiunit/download/core/DownloadListener;", "setDownloadListener", "(Lcom/oplus/aiunit/download/core/DownloadListener;)V", "enableCellular", "", "getEnableCellular", "()Z", "setEnableCellular", "(Z)V", "enableProgressCallback", "getEnableProgressCallback", "setEnableProgressCallback", "enableProgressUI", "getEnableProgressUI", "setEnableProgressUI", "<set-?>", "eventId", "getEventId", "setEventId$aiunit_sdk_download_release", "extras", "Landroid/os/Bundle;", "getExtras", "()Landroid/os/Bundle;", "setExtras", "(Landroid/os/Bundle;)V", Constants.MessagerConstants.INTENT_KEY, "Landroid/app/PendingIntent;", "getIntent", "()Landroid/app/PendingIntent;", "setIntent", "(Landroid/app/PendingIntent;)V", "requestId", "getRequestId", "sceneName", "getSceneName", "setSceneName", "silence", "getSilence", "setSilence", "skipConfirmUI", "getSkipConfirmUI", "setSkipConfirmUI", "state", "getState", "()I", "setState", "(I)V", "terms", "Lcom/oplus/aiunit/download/api/CustomTerms;", "getTerms", "()Lcom/oplus/aiunit/download/api/CustomTerms;", "setTerms", "(Lcom/oplus/aiunit/download/api/CustomTerms;)V", "unitIds", "getUnitIds", "setUnitIds", "buildBody", "getName", "getOrBuildRequestId", "getOrBuildRequestId$aiunit_sdk_download_release", "isComplete", "isSceneOrDetect", "isValid", "toString", "Companion", "aiunit.sdk.download_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDownloadRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadRequest.kt\ncom/oplus/aiunit/download/api/DownloadRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1#2:194\n*E\n"})
/* loaded from: classes6.dex */
public final class DownloadRequest {
    public static final Companion Companion = new Companion(null);
    public static final String PARAM_KEY_DOWNLOAD_ALIAS_NAME = "ai::download::key::alias_name";
    public static final String PARAM_KEY_DOWNLOAD_ALLOW_AUTO = "ai::download::key::allow_auto_downloads";
    public static final String PARAM_KEY_DOWNLOAD_COMPLETE = "ai::download::key::term_download_complete";
    public static final String PARAM_KEY_DOWNLOAD_DESCRIPTION = "ai::download::key::description";
    public static final String PARAM_KEY_DOWNLOAD_DOWNLOADING = "ai::download::key::term_downloading";
    public static final String PARAM_KEY_DOWNLOAD_ENABLE_CELLULAR = "ai::download::key::enable_cellular";
    public static final String PARAM_KEY_DOWNLOAD_ENABLE_PROGRESS_CALLBACK = "ai::download::key::enable_progress_callback";
    public static final String PARAM_KEY_DOWNLOAD_ENABLE_PROGRESS_UI = "ai::download::key::enable_progress_ui";
    public static final String PARAM_KEY_DOWNLOAD_EVENT_ID = "ai::download::key::event_id";
    public static final String PARAM_KEY_DOWNLOAD_FAIL_RETRY = "ai::download::key::term_download_retry";
    public static final String PARAM_KEY_DOWNLOAD_INSTALL_FAIL_RETRY = "ai::download::key::term_install_retry";
    public static final String PARAM_KEY_DOWNLOAD_PACKAGE_NAME = "ai::download::key::package_name";
    public static final String PARAM_KEY_DOWNLOAD_PENDING_INTENT = "ai::download::key::pending_intent";
    public static final String PARAM_KEY_DOWNLOAD_REQUEST_ID = "ai::download::key::request_id";
    public static final String PARAM_KEY_DOWNLOAD_SILENCE = "ai::download::key::silence";
    public static final String PARAM_KEY_DOWNLOAD_SKIP_CONFIRM_UI = "ai::download::key::skip_confirm_ui";
    public static final String PARAM_KEY_DOWNLOAD_TITLE = "ai::download::key::title";
    private ArrayList<Integer> allowAutoDownloads;
    private ArrayList<String> detectNames;
    private DownloadListener downloadListener;
    private boolean enableCellular;
    private boolean enableProgressCallback;
    private Bundle extras;
    private PendingIntent intent;
    private boolean silence;
    private boolean skipConfirmUI;
    private ArrayList<Integer> unitIds;
    private String sceneName = "";
    private String detectName = "";
    private CustomTerms terms = new CustomTerms();
    private boolean enableProgressUI = true;
    private String eventId = "";
    private String requestId = "";
    private int state = -1;
    private Command command = Command.DOWNLOAD;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/download/api/DownloadRequest$Companion;", "", "()V", "PARAM_KEY_DOWNLOAD_ALIAS_NAME", "", "PARAM_KEY_DOWNLOAD_ALLOW_AUTO", "PARAM_KEY_DOWNLOAD_COMPLETE", "PARAM_KEY_DOWNLOAD_DESCRIPTION", "PARAM_KEY_DOWNLOAD_DOWNLOADING", "PARAM_KEY_DOWNLOAD_ENABLE_CELLULAR", "PARAM_KEY_DOWNLOAD_ENABLE_PROGRESS_CALLBACK", "PARAM_KEY_DOWNLOAD_ENABLE_PROGRESS_UI", "PARAM_KEY_DOWNLOAD_EVENT_ID", "PARAM_KEY_DOWNLOAD_FAIL_RETRY", "PARAM_KEY_DOWNLOAD_INSTALL_FAIL_RETRY", "PARAM_KEY_DOWNLOAD_PACKAGE_NAME", "PARAM_KEY_DOWNLOAD_PENDING_INTENT", "PARAM_KEY_DOWNLOAD_REQUEST_ID", "PARAM_KEY_DOWNLOAD_SILENCE", "PARAM_KEY_DOWNLOAD_SKIP_CONFIRM_UI", "PARAM_KEY_DOWNLOAD_TITLE", "buildRequest", "Lcom/oplus/aiunit/download/api/DownloadRequest;", TtmlNode.TAG_BODY, "Landroid/os/Bundle;", "aiunit.sdk.download_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final DownloadRequest buildRequest(Bundle bundle) {
            PendingIntent pendingIntent;
            Command command;
            Intrinsics.checkNotNullParameter(bundle, TtmlNode.TAG_BODY);
            DownloadRequest downloadRequest = new DownloadRequest();
            String string = bundle.getString(ParamsKt.PARAM_KEY_SCENE_NAME, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            downloadRequest.setSceneName(string);
            String string2 = bundle.getString("package::unit_name", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            downloadRequest.setDetectName(string2);
            downloadRequest.setTerms(CustomTerms.Companion.buildTerms(bundle));
            downloadRequest.setEnableProgressUI(bundle.getBoolean(DownloadRequest.PARAM_KEY_DOWNLOAD_ENABLE_PROGRESS_UI, false));
            downloadRequest.setEnableProgressCallback(bundle.getBoolean(DownloadRequest.PARAM_KEY_DOWNLOAD_ENABLE_PROGRESS_CALLBACK, false));
            downloadRequest.setEnableCellular(bundle.getBoolean(DownloadRequest.PARAM_KEY_DOWNLOAD_ENABLE_CELLULAR, false));
            downloadRequest.setSilence(bundle.getBoolean(DownloadRequest.PARAM_KEY_DOWNLOAD_SILENCE, false));
            Parcelable parcelable = bundle.getParcelable(DownloadRequest.PARAM_KEY_DOWNLOAD_PENDING_INTENT);
            if (parcelable instanceof PendingIntent) {
                pendingIntent = (PendingIntent) parcelable;
            } else {
                pendingIntent = null;
            }
            downloadRequest.setIntent(pendingIntent);
            String string3 = bundle.getString(DownloadRequest.PARAM_KEY_DOWNLOAD_REQUEST_ID, "");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            downloadRequest.requestId = string3;
            String string4 = bundle.getString(DownloadRequest.PARAM_KEY_DOWNLOAD_EVENT_ID, "");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            downloadRequest.setEventId$aiunit_sdk_download_release(string4);
            try {
                String string5 = bundle.getString(DownloadConstantsKt.PARAM_KEY_DOWNLOAD_REQUEST_COMMAND, LanUtils.US.DOWNLOAD);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                command = Command.valueOf(string5);
            } catch (Throwable unused) {
                command = Command.DOWNLOAD;
            }
            downloadRequest.setCommand(command);
            downloadRequest.setExtras(bundle);
            downloadRequest.setSkipConfirmUI(bundle.getBoolean(DownloadRequest.PARAM_KEY_DOWNLOAD_SKIP_CONFIRM_UI, false));
            if (bundle.containsKey(ParamsKt.PARAM_KEY_UNIT_ID_LIST)) {
                downloadRequest.setUnitIds(bundle.getIntegerArrayList(ParamsKt.PARAM_KEY_UNIT_ID_LIST));
            }
            if (bundle.containsKey(ParamsKt.PARAM_KEY_DETECT_LIST)) {
                downloadRequest.setDetectNames(bundle.getStringArrayList(ParamsKt.PARAM_KEY_DETECT_LIST));
            }
            if (bundle.containsKey(DownloadRequest.PARAM_KEY_DOWNLOAD_ALLOW_AUTO)) {
                downloadRequest.setAllowAutoDownloads(bundle.getIntegerArrayList(DownloadRequest.PARAM_KEY_DOWNLOAD_ALLOW_AUTO));
            }
            return downloadRequest;
        }
    }

    @JvmStatic
    public static final DownloadRequest buildRequest(Bundle bundle) {
        return Companion.buildRequest(bundle);
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00c2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.os.Bundle buildBody() {
        /*
            r5 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            android.os.Bundle r1 = r5.extras
            if (r1 == 0) goto L_0x000c
            r0.putAll(r1)
        L_0x000c:
            java.lang.String r1 = r5.sceneName
            int r1 = r1.length()
            r2 = 1
            r3 = 0
            if (r1 <= 0) goto L_0x0018
            r1 = r2
            goto L_0x0019
        L_0x0018:
            r1 = r3
        L_0x0019:
            if (r1 == 0) goto L_0x0023
            java.lang.String r1 = r5.sceneName
            java.lang.String r4 = "package::scene_name"
        L_0x001f:
            r0.putString(r4, r1)
            goto L_0x0035
        L_0x0023:
            java.lang.String r1 = r5.detectName
            int r1 = r1.length()
            if (r1 <= 0) goto L_0x002d
            r1 = r2
            goto L_0x002e
        L_0x002d:
            r1 = r3
        L_0x002e:
            if (r1 == 0) goto L_0x0035
            java.lang.String r1 = r5.detectName
            java.lang.String r4 = "package::unit_name"
            goto L_0x001f
        L_0x0035:
            java.lang.String r1 = r5.getName()
            java.lang.String r4 = "ai::key::download::group_name"
            r0.putString(r4, r1)
            com.oplus.aiunit.download.core.Command r1 = r5.command
            java.lang.String r1 = r1.name()
            java.lang.String r4 = "ai::download::key::request_command"
            r0.putString(r4, r1)
            com.oplus.aiunit.download.api.CustomTerms r1 = r5.terms
            r1.fillBody(r0)
            android.app.PendingIntent r1 = r5.intent
            java.lang.String r4 = "ai::download::key::pending_intent"
            r0.putParcelable(r4, r1)
            boolean r1 = r5.enableProgressUI
            java.lang.String r4 = "ai::download::key::enable_progress_ui"
            r0.putBoolean(r4, r1)
            boolean r1 = r5.enableProgressCallback
            java.lang.String r4 = "ai::download::key::enable_progress_callback"
            r0.putBoolean(r4, r1)
            boolean r1 = r5.silence
            java.lang.String r4 = "ai::download::key::silence"
            r0.putBoolean(r4, r1)
            java.lang.String r1 = r5.requestId
            java.lang.String r4 = "ai::download::key::request_id"
            r0.putString(r4, r1)
            java.lang.String r1 = r5.eventId
            java.lang.String r4 = "ai::download::key::event_id"
            r0.putString(r4, r1)
            boolean r1 = r5.enableCellular
            java.lang.String r4 = "ai::download::key::enable_cellular"
            r0.putBoolean(r4, r1)
            boolean r1 = r5.skipConfirmUI
            java.lang.String r4 = "ai::download::key::skip_confirm_ui"
            r0.putBoolean(r4, r1)
            java.util.ArrayList<java.lang.Integer> r1 = r5.unitIds
            if (r1 == 0) goto L_0x0093
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0091
            goto L_0x0093
        L_0x0091:
            r1 = r3
            goto L_0x0094
        L_0x0093:
            r1 = r2
        L_0x0094:
            if (r1 != 0) goto L_0x009d
            java.util.ArrayList<java.lang.Integer> r1 = r5.unitIds
            java.lang.String r4 = "package::unit_id_list"
            r0.putIntegerArrayList(r4, r1)
        L_0x009d:
            java.util.ArrayList<java.lang.String> r1 = r5.detectNames
            if (r1 == 0) goto L_0x00aa
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x00a8
            goto L_0x00aa
        L_0x00a8:
            r1 = r3
            goto L_0x00ab
        L_0x00aa:
            r1 = r2
        L_0x00ab:
            if (r1 != 0) goto L_0x00b4
            java.util.ArrayList<java.lang.String> r1 = r5.detectNames
            java.lang.String r4 = "package::detect_name_list"
            r0.putStringArrayList(r4, r1)
        L_0x00b4:
            java.util.ArrayList<java.lang.Integer> r1 = r5.allowAutoDownloads
            if (r1 == 0) goto L_0x00c0
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x00bf
            goto L_0x00c0
        L_0x00bf:
            r2 = r3
        L_0x00c0:
            if (r2 != 0) goto L_0x00c9
            java.util.ArrayList<java.lang.Integer> r5 = r5.allowAutoDownloads
            java.lang.String r1 = "ai::download::key::allow_auto_downloads"
            r0.putIntegerArrayList(r1, r5)
        L_0x00c9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.download.api.DownloadRequest.buildBody():android.os.Bundle");
    }

    public final ArrayList<Integer> getAllowAutoDownloads() {
        return this.allowAutoDownloads;
    }

    public final Command getCommand() {
        return this.command;
    }

    public final String getDetectName() {
        return this.detectName;
    }

    public final ArrayList<String> getDetectNames() {
        return this.detectNames;
    }

    public final DownloadListener getDownloadListener() {
        return this.downloadListener;
    }

    public final boolean getEnableCellular() {
        return this.enableCellular;
    }

    public final boolean getEnableProgressCallback() {
        return this.enableProgressCallback;
    }

    public final boolean getEnableProgressUI() {
        return this.enableProgressUI;
    }

    public final String getEventId() {
        return this.eventId;
    }

    public final Bundle getExtras() {
        return this.extras;
    }

    public final PendingIntent getIntent() {
        return this.intent;
    }

    public final String getName() {
        boolean z;
        boolean z2 = true;
        if (this.sceneName.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return this.sceneName;
        }
        if (this.detectName.length() <= 0) {
            z2 = false;
        }
        if (z2) {
            return this.detectName;
        }
        return "";
    }

    public final String getOrBuildRequestId$aiunit_sdk_download_release() {
        boolean z;
        if (this.requestId.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return this.requestId;
        }
        String format = new SimpleDateFormat("yyyyMMddHHmmssSSS", Locale.getDefault()).format(Calendar.getInstance().getTime());
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        this.requestId = format;
        return format;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public final boolean getSilence() {
        return this.silence;
    }

    public final boolean getSkipConfirmUI() {
        return this.skipConfirmUI;
    }

    public final int getState() {
        return this.state;
    }

    public final CustomTerms getTerms() {
        return this.terms;
    }

    public final ArrayList<Integer> getUnitIds() {
        return this.unitIds;
    }

    public final boolean isComplete() {
        int i = this.state;
        if (i == 6 || i == 7 || i == 8) {
            return true;
        }
        return false;
    }

    public final int isSceneOrDetect() {
        boolean z;
        boolean z2 = false;
        if (this.sceneName.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return 0;
        }
        if (this.detectName.length() > 0) {
            z2 = true;
        }
        if (z2) {
            return 1;
        }
        return -1;
    }

    public final boolean isValid() {
        if (isSceneOrDetect() >= 0) {
            return true;
        }
        return false;
    }

    public final void setAllowAutoDownloads(ArrayList<Integer> arrayList) {
        this.allowAutoDownloads = arrayList;
    }

    public final void setCommand(Command command) {
        Intrinsics.checkNotNullParameter(command, "<set-?>");
        this.command = command;
    }

    public final void setDetectName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.detectName = str;
    }

    public final void setDetectNames(ArrayList<String> arrayList) {
        this.detectNames = arrayList;
    }

    public final void setDownloadListener(DownloadListener downloadListener) {
        this.downloadListener = downloadListener;
    }

    public final void setEnableCellular(boolean z) {
        this.enableCellular = z;
    }

    public final void setEnableProgressCallback(boolean z) {
        this.enableProgressCallback = z;
    }

    public final void setEnableProgressUI(boolean z) {
        this.enableProgressUI = z;
    }

    public final void setEventId$aiunit_sdk_download_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eventId = str;
    }

    public final void setExtras(Bundle bundle) {
        this.extras = bundle;
    }

    public final void setIntent(PendingIntent pendingIntent) {
        this.intent = pendingIntent;
    }

    public final void setSceneName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sceneName = str;
    }

    public final void setSilence(boolean z) {
        this.silence = z;
    }

    public final void setSkipConfirmUI(boolean z) {
        this.skipConfirmUI = z;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public final void setTerms(CustomTerms customTerms) {
        Intrinsics.checkNotNullParameter(customTerms, "<set-?>");
        this.terms = customTerms;
    }

    public final void setUnitIds(ArrayList<Integer> arrayList) {
        this.unitIds = arrayList;
    }

    public String toString() {
        return "DownloadRequest(" + getName() + ", " + this.eventId + ", " + this.command + ')';
    }
}
