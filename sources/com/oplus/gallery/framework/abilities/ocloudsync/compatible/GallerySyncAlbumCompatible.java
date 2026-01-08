package com.oplus.gallery.framework.abilities.ocloudsync.compatible;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.gson.JsonArray;
import com.heytap.cloud.sdk.account.Account;
import com.heytap.cloud.sdk.stream.BaseStreamAgentService;
import com.heytap.cloud.sdk.stream.StreamSyncFileParams;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.tr3;
import com.oplus.aiunit.vision.ut8;
import com.oplus.backup.sdk.common.utils.Constants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GallerySyncAlbumCompatible.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/compatible/GallerySyncAlbumCompatible;", "Lcom/heytap/cloud/sdk/stream/BaseStreamAgentService;", "<init>", "()V", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GallerySyncAlbumCompatible extends BaseStreamAgentService {

    /* compiled from: GallerySyncAlbumCompatible.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isLocalDataClear;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isLocalDataClear = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isLocalDataClear " + this.$isLocalDataClear;
        }
    }

    /* compiled from: GallerySyncAlbumCompatible.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $dataUri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Uri uri) {
            super(0);
            this.$dataUri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "processRecoveryDataFromServer, Uri. dataUri = " + this.$dataUri;
        }
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void A(String str, Uri uri, Account account) {
        Intrinsics.checkNotNullParameter(str, "opType");
        Intrinsics.checkNotNullParameter(uri, "backupResultUri");
        kg8.e("GallerySyncAlbumAgent", "processBackupResultFromServer, Uri.", null);
        super.A(str, uri, account);
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void B(String str, JsonArray jsonArray) {
        Intrinsics.checkNotNullParameter(str, "opType");
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        kg8.i("GallerySyncAlbumAgent", new ut8(jsonArray), 2);
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final Uri C(String str, Uri uri, Account account) {
        Intrinsics.checkNotNullParameter(str, "opType");
        Intrinsics.checkNotNullParameter(uri, "dataUri");
        kg8.i("GallerySyncAlbumAgent", new b(uri), 2);
        return super.C(str, uri, account);
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final Bundle D(Bundle bundle, Account account) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        kg8.e("GallerySyncAlbumAgent", "processRecoveryDataFromServer bundle.", null);
        return super.D(bundle, account);
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final JsonArray E(String str, JsonArray jsonArray, Account account) {
        Intrinsics.checkNotNullParameter(str, "opType");
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        kg8.e("GallerySyncAlbumAgent", "processRecoveryDataFromServer", null);
        return jsonArray;
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final void K(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "arrayList");
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final ArrayList<StreamSyncFileParams> L(ArrayList<StreamSyncFileParams> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "arrayList");
        return null;
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final boolean M(ArrayList<StreamSyncFileParams> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "arrayList");
        return false;
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final boolean N(ArrayList<StreamSyncFileParams> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "arrayList");
        return false;
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final void O(StreamSyncFileParams streamSyncFileParams) {
        Intrinsics.checkNotNullParameter(streamSyncFileParams, "streamSyncFileParams");
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final boolean P(StreamSyncFileParams streamSyncFileParams) {
        Intrinsics.checkNotNullParameter(streamSyncFileParams, "streamSyncFileParams");
        return false;
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final void Q(StreamSyncFileParams streamSyncFileParams) {
        Intrinsics.checkNotNullParameter(streamSyncFileParams, "streamSyncFileParams");
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final boolean R(StreamSyncFileParams streamSyncFileParams) {
        Intrinsics.checkNotNullParameter(streamSyncFileParams, "streamSyncFileParams");
        return false;
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final void S(StreamSyncFileParams streamSyncFileParams) {
        Intrinsics.checkNotNullParameter(streamSyncFileParams, "streamSyncFileParams");
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final boolean T(StreamSyncFileParams streamSyncFileParams) {
        Intrinsics.checkNotNullParameter(streamSyncFileParams, "streamSyncFileParams");
        return false;
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final Bundle c() {
        kg8.e("GallerySyncAlbumAgent", "getAllData", null);
        return new Bundle();
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final boolean d() {
        kg8.e("GallerySyncAlbumAgent", "getAppAuthorizationStatus", null);
        return true;
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final Bundle e() {
        kg8.e("GallerySyncAlbumAgent", "getDirtyData", null);
        return new Bundle();
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void f(String str) {
        Intrinsics.checkNotNullParameter(str, "s");
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final String i() {
        return "album_dir";
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final Bundle l(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return bundle;
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void m() {
        kg8.e("GallerySyncAlbumAgent", "hasDirtyData", null);
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final int o() {
        return 1;
    }

    @Override // com.heytap.cloud.sdk.AgentService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        kg8.e("GallerySyncAlbumAgent", "onCreate", null);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        return 2;
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final boolean p() {
        boolean z;
        if (r8j.e(getApplicationContext(), tr3.f10479a, "key_sync_album_compatible_anchor", 0) > 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        kg8.i("GallerySyncAlbumAgent", new a(z2), 2);
        return z2;
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final boolean s(String str) {
        Intrinsics.checkNotNullParameter(str, "configJson");
        kg8.e("GallerySyncAlbumAgent", "onConfigInfo", null);
        return true;
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void t(String str) {
        Intrinsics.checkNotNullParameter(str, "s");
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void u(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        kg8.e("GallerySyncAlbumAgent", "onMetaDataBackupEnd", null);
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void v(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        kg8.e("GallerySyncAlbumAgent", "onMetaDataBackupStart", null);
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void w(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        kg8.e("GallerySyncAlbumAgent", "onMetaDataRecoveryEnd", null);
        r8j.k(getApplicationContext(), tr3.f10479a, "key_sync_album_compatible_anchor", System.currentTimeMillis());
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void x(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        kg8.e("GallerySyncAlbumAgent", "onMetaDataRecoveryStart", null);
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void z(Bundle bundle, Account account) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        kg8.e("GallerySyncAlbumAgent", "processBackupResultFromServer, bundle.", null);
        super.z(bundle, account);
    }

    @Override // com.heytap.cloud.sdk.stream.BaseStreamAgentService
    public final void I() {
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
    public final void q() {
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void r() {
    }

    @Override // com.heytap.cloud.sdk.AgentService
    public final void y(boolean z) {
    }
}
