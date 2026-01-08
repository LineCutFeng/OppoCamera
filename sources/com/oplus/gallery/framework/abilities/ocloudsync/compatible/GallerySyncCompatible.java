package com.oplus.gallery.framework.abilities.ocloudsync.compatible;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.google.gson.JsonArray;
import com.heytap.cloud.sdk.account.Account;
import com.heytap.cloud.sdk.stream.BaseStreamAgentService;
import com.heytap.cloud.sdk.stream.StreamSyncFileParams;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.ixb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.tr3;
import com.oplus.aiunit.vision.z53;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GallerySyncCompatible.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/compatible/GallerySyncCompatible;", "Lcom/heytap/cloud/sdk/stream/BaseStreamAgentService;", "<init>", "()V", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GallerySyncCompatible extends BaseStreamAgentService {

    /* compiled from: GallerySyncCompatible.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ArrayList<StreamSyncFileParams> $arrayList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList<StreamSyncFileParams> arrayList) {
            super(0);
            this.$arrayList = arrayList;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return z53.b(this.$arrayList, new StringBuilder("onBatchDownloadResults, end. count="));
        }
    }

    /* compiled from: GallerySyncCompatible.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ GallerySyncCompatible this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(GallerySyncCompatible gallerySyncCompatible) {
            super(0);
            this.this$0 = gallerySyncCompatible;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCreate, this=" + this.this$0;
        }
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void A(String str, Uri uri, Account account) {
        Intrinsics.checkNotNullParameter(str, "opType");
        Intrinsics.checkNotNullParameter(uri, "backupResultUri");
        kg8.A("GallerySyncAgent", "processBackupResultFromServer, Uri.");
        super.A(str, uri, account);
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void B(String str, JsonArray jsonArray) {
        Intrinsics.checkNotNullParameter(str, "opType");
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        kg8.A("GallerySyncAgent", "processBackupResultFromServer, json. Empty data, opType = ".concat(str));
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final JsonArray E(String str, JsonArray jsonArray, Account account) {
        Intrinsics.checkNotNullParameter(str, "opType");
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        Intrinsics.checkNotNullParameter(account, "account");
        return jsonArray;
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final void I() {
        kg8.e("GallerySyncAgent", "getBatchDownloadFiles, anchor is null.", null);
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final void K(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "idList");
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final ArrayList<StreamSyncFileParams> L(ArrayList<StreamSyncFileParams> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "arrayList");
        return arrayList;
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final boolean M(ArrayList<StreamSyncFileParams> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "arrayList");
        kg8.i("GallerySyncAgent", new a(arrayList), 2);
        return true;
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final boolean N(ArrayList<StreamSyncFileParams> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "arrayList");
        kg8.A("GallerySyncAgent", "onBatchUploadResults, end. count=" + arrayList.size());
        return true;
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final void O(StreamSyncFileParams streamSyncFileParams) {
        Intrinsics.checkNotNullParameter(streamSyncFileParams, "params");
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final boolean P(StreamSyncFileParams streamSyncFileParams) {
        Intrinsics.checkNotNullParameter(streamSyncFileParams, "streamSyncFileParams");
        kg8.e("GallerySyncAgent", "onDownloadResult, anchor is null.", null);
        return true;
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final void Q(StreamSyncFileParams streamSyncFileParams) {
        Intrinsics.checkNotNullParameter(streamSyncFileParams, "streamSyncFileParams");
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final boolean R(StreamSyncFileParams streamSyncFileParams) {
        Intrinsics.checkNotNullParameter(streamSyncFileParams, "streamSyncFileParams");
        return true;
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final void S(StreamSyncFileParams streamSyncFileParams) {
        Intrinsics.checkNotNullParameter(streamSyncFileParams, "params");
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final boolean T(StreamSyncFileParams streamSyncFileParams) {
        Intrinsics.checkNotNullParameter(streamSyncFileParams, "streamSyncFileParams");
        return true;
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final Bundle c() {
        return null;
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final boolean d() {
        return false;
    }

    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(fileDescriptor, "fd");
        Intrinsics.checkNotNullParameter(printWriter, "writer");
        Intrinsics.checkNotNullParameter(strArr, Constants.MessagerConstants.ARGS_KEY);
        kg8 kg8 = kg8.f6299a;
        Intrinsics.checkNotNullParameter(printWriter, "pw");
        Intrinsics.checkNotNullParameter(strArr, Constants.MessagerConstants.ARGS_KEY);
        if (strArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            int i = 0;
            boolean z3 = false;
            while (i < strArr.length) {
                String str = strArr[i];
                if (str == null || str.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 || str.charAt(0) != '-') {
                    break;
                }
                i++;
                if (Intrinsics.areEqual(str, "-v")) {
                    kg8.b.e();
                    bi8.f2380a = true;
                    printWriter.println("sVerbose open...");
                    z3 = true;
                } else if (Intrinsics.areEqual(str, "-d")) {
                    bi8.f2380a = true;
                    printWriter.println("sDebug open...");
                } else {
                    printWriter.println("Unknown argument: " + str + "; use -h for help");
                }
            }
            printWriter.println("sDebug:" + bi8.f2380a + " sVerbose:" + z3);
        }
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final Bundle e() {
        return null;
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void f(String str) {
        Intrinsics.checkNotNullParameter(str, "s");
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final String i() {
        return FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM;
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final Bundle l(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return bundle;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: com.oplus.aiunit.vision.ixb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Throwable, java.lang.String[]] */
    @Override // com.heytap.cloud.sdk.AgentService
    public final int o() {
        Cursor c;
        ixb ixb = ixb.f5668a;
        Intrinsics.checkNotNullParameter(ixb, "localSyncDataVisitor");
        boolean z = false;
        if (!(ixb.a() == 0 || (c = ixb.c(new String[]{"_id"}, "local_file_status = 4 AND media_type = 1 AND _file_download_status = 2 AND is_trashed != 1", (th = 0), "_id ASC LIMIT 1")) == null)) {
            Cursor cursor = c;
            try {
                if (cursor.getCount() > 0) {
                    z = true;
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        if (z) {
            kg8.A("GallerySyncAgent", "isCanCloseSyncSwitch CloseFailed_DownloadOriginalFile");
            return -1;
        }
        kg8.A("GallerySyncAgent", "isCanCloseSyncSwitch CloseOk");
        return 1;
    }

    @Override // com.heytap.cloud.sdk.AgentService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        kg8.i("GallerySyncAgent", new b(this), 2);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        return 2;
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final boolean p() {
        boolean z;
        if (r8j.e(getApplicationContext(), tr3.f10479a, "key_syn_compatible_anchor", 0) > 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        kg8.A("GallerySyncAgent", "isLocalDataClear " + z2);
        return z2;
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void q() {
        kg8.e("GallerySyncAgent", "onLogin", null);
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void r() {
        kg8.e("GallerySyncAgent", "onLogout", null);
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final boolean s(String str) {
        Intrinsics.checkNotNullParameter(str, "s");
        return false;
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void t(String str) {
        Intrinsics.checkNotNullParameter(str, "s");
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void u(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        kg8.A("GallerySyncAgent", "onMetaDataBackupEnd");
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void v(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void w(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        kg8.e("GallerySyncAgent", "onMetaDataRecoveryEnd, mIsDirty", null);
        r8j.k(getApplicationContext(), tr3.f10479a, "key_syn_compatible_anchor", System.currentTimeMillis());
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void x(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        kg8.A("GallerySyncAgent", "onMetaDataRecoveryStart");
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void y(boolean z) {
        kg8.A("GallerySyncAgent", "onSyncSwitchStatusChange, switch open=" + z);
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void z(Bundle bundle, Account account) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        kg8.A("GallerySyncAgent", "processBackupResultFromServer, bundle.");
        super.z(bundle, account);
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final void J() {
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final void U() {
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void b() {
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void g() {
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void h() {
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void j() {
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void k() {
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void m() {
    }
}
