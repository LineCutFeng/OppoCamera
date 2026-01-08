package com.heytap.cloudkit.libcommon.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.db.CloudDataBaseType;
import com.heytap.cloudkit.libcommon.db.CloudPublicBase;
import com.heytap.cloudkit.libcommon.db.track.CloudTrackEntity;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudServerConfig;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.ehc;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.fk3;
import com.oplus.aiunit.vision.nv3;
import com.oplus.aiunit.vision.pv3;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.xc3;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;

/* loaded from: classes6.dex */
public class CloudAcrossProcDataProvider extends ContentProvider {
    public static final String BUNDLE_KEY_SP_DATA_TYPE = "bundle_key_spdatatype";
    public static final String BUNDLE_KEY_SP_KEY = "bundle_key_spkey";
    public static final String BUNDLE_KEY_SP_VALUE = "bundle_key_spvalue";
    public static final String CLOUD_SP_KEY_DUID = "cloudkit_key_saved_duid";
    public static final String CLOUD_SP_KEY_GUID = "cloudkit_key_saved_guid";
    public static final String CLOUD_SP_KEY_LAST_CHECK_REPORT_TS = "cloudkit_key_last_log_check_report_ts";
    public static final String CLOUD_SP_KEY_LOG_CHECK_REPORT_COUNT = "cloudkit_key_log_check_report_count";
    public static final String CLOUD_SP_KEY_MAX_LOG_CHECK_REPORT_COUNT = "cloudkit_key_log_max_check_report_count";
    public static final String CLOUD_SP_KEY_OUID = "cloudkit_key_saved_ouid";
    public static final String CLOUD_SP_KEY_REPORT_META_DB_INFO = "cloudkit_key_need_report_meta_db_info";
    public static final String CLOUD_SP_KEY_RSA_PUB_KEY = "cloudkit_key_rsa_public_k";
    public static final String CLOUD_SP_KEY_SERVER_CONFIG = "cloudkit_key_server_config";
    public static final String CLOUD_SP_KEY_SHUTDOWN_SYNC = "cloudkit_key_shutdown_sync";
    public static final String CLOUD_SP_KEY_USERID = "cloud_sp_key_userid";
    private static final int CLOUD_TRACK_URI_CODE = 2;
    public static final String METHOD_GET_BOOLEAN = "getBoolean";
    public static final String METHOD_GET_INT = "getInt";
    public static final String METHOD_GET_LONG = "getLong";
    public static final String METHOD_GET_STRING = "getString";
    public static final String METHOD_SET_BOOLEAN = "setBoolean";
    public static final String METHOD_SET_INT = "setInt";
    public static final String METHOD_SET_LONG = "setLong";
    public static final String METHOD_SET_STRING = "setString";
    private static final String TAG = "CloudAcrossProcDataProvider";
    private UriMatcher mUriMatcher;

    private Bundle getBoolean(Bundle bundle) {
        boolean z;
        Bundle bundle2 = new Bundle();
        if (bundle == null) {
            el3.b(TAG, "getBooleankeyValue: extras == null ProcessId: " + Process.myPid());
            return null;
        }
        String string = bundle.getString(BUNDLE_KEY_SP_KEY);
        String a2 = CloudDataBase.k(CloudDataType.PUBLIC).h().a(string);
        if (TextUtils.isEmpty(a2)) {
            z = false;
        } else {
            z = Boolean.parseBoolean(a2);
        }
        bundle2.putBoolean(BUNDLE_KEY_SP_VALUE, z);
        el3.d(TAG, "getBooleankeyValue: , ProcessId: " + Process.myPid() + "," + string + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + z);
        return bundle2;
    }

    private Bundle getInt(Bundle bundle) {
        int i;
        if (bundle == null) {
            el3.b(TAG, "getIntkeyValue: extras == null  ProcessId: " + Process.myPid());
            return null;
        }
        Bundle bundle2 = new Bundle();
        String string = bundle.getString(BUNDLE_KEY_SP_KEY);
        String string2 = bundle.getString(BUNDLE_KEY_SP_DATA_TYPE);
        CloudDataType cloudDataType = CloudDataType.PRIVATE;
        if (!cloudDataType.getType().equals(string2)) {
            cloudDataType = CloudDataType.PUBLIC;
        }
        String a2 = CloudDataBase.k(cloudDataType).h().a(string);
        if (TextUtils.isEmpty(a2)) {
            i = 0;
        } else {
            i = Integer.valueOf(a2).intValue();
        }
        bundle2.putInt(BUNDLE_KEY_SP_VALUE, i);
        el3.d(TAG, "setLong keyValue: , ProcessId: " + Process.myPid() + "," + string + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + i + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + string2);
        return bundle2;
    }

    private Bundle getLong(Bundle bundle) {
        long j;
        if (bundle == null) {
            el3.b(TAG, "getLong keyValue: extras == null  ProcessId: " + Process.myPid());
            return null;
        }
        Bundle bundle2 = new Bundle();
        String string = bundle.getString(BUNDLE_KEY_SP_KEY);
        String string2 = bundle.getString(BUNDLE_KEY_SP_DATA_TYPE);
        CloudDataType cloudDataType = CloudDataType.PRIVATE;
        if (!cloudDataType.getType().equals(string2)) {
            cloudDataType = CloudDataType.PUBLIC;
        }
        String a2 = CloudDataBase.k(cloudDataType).h().a(string);
        if (TextUtils.isEmpty(a2)) {
            j = 0;
        } else {
            j = Long.parseLong(a2);
        }
        bundle2.putLong(BUNDLE_KEY_SP_VALUE, j);
        el3.d(TAG, "getLong keyValue: , ProcessId: " + Process.myPid() + "," + string + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + j + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + string2);
        return bundle2;
    }

    private Bundle getString(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle == null) {
            el3.b(TAG, "getString extras == null");
            return null;
        }
        String string = bundle.getString(BUNDLE_KEY_SP_KEY);
        String a2 = CloudDataBase.k(CloudDataType.PUBLIC).h().a(string);
        bundle2.putString(BUNDLE_KEY_SP_VALUE, a2);
        if (!CLOUD_SP_KEY_RSA_PUB_KEY.equalsIgnoreCase(string)) {
            el3.d(TAG, "getCloudKeyValue: , ProcessId: " + Process.myPid() + "," + string + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + a2);
        }
        return bundle2;
    }

    private Uri insertTrack(ContentValues contentValues) {
        if (contentValues == null) {
            return null;
        }
        long c = ((CloudPublicBase) CloudDataBase.j(CloudDataBaseType.PUBLIC)).n().c(CloudTrackEntity.parseContentValue(contentValues));
        if (c <= 0) {
            return null;
        }
        el3.a(TAG, "insert track success row id = " + c);
        pv3 pv3 = pv3.a.f8700a;
        el3.a("CloudTrackUtils", "commit enableReport = " + pv3.c + ",forceUpload = false");
        if (pv3.c) {
            StringBuilder sb = new StringBuilder("commit mEnableRequestNet = ");
            nv3 nv3 = pv3.f8699a;
            sb.append(nv3.f7787a);
            sb.append("forceUpload = false");
            el3.a("CloudTrack", sb.toString());
            if (nv3.f7787a) {
                dv3.g(new Runnable() { // from class: com.oplus.aiunit.vision.lv3
                    public final /* synthetic */ boolean b = false;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        nv3 nv32 = nv3.this;
                        boolean z = this.b;
                        nv32.getClass();
                        CloudServerConfig cloudServerConfig = tsb.e;
                        if (cloudServerConfig == null) {
                            i = 300;
                        } else {
                            i = cloudServerConfig.minUploadCount;
                        }
                        if (z) {
                            nv3.a(i);
                            return;
                        }
                        int a2 = nv3.a.f7788a.a();
                        el3.a("CloudTrack", "commit queryCount = " + a2 + ",minTrackUploadCount = " + i);
                        if (a2 >= i) {
                            nv3.a(i);
                        }
                    }
                });
            }
        }
        return Uri.withAppendedPath(xc3.b(), String.valueOf(c));
    }

    private Bundle setBoolean(Bundle bundle) {
        if (bundle == null) {
            el3.b(TAG, "setBooleankeyValue extras == null");
            return null;
        }
        String string = bundle.getString(BUNDLE_KEY_SP_KEY);
        boolean z = bundle.getBoolean(BUNDLE_KEY_SP_VALUE);
        ehc.l(string, z, CloudDataType.PUBLIC);
        el3.d(TAG, "setBooleankeyValue: , ProcessId: " + Process.myPid() + "," + string + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + z);
        return new Bundle();
    }

    private Bundle setInt(Bundle bundle) {
        if (bundle == null) {
            el3.b(TAG, "setInt extras == null");
            return null;
        }
        String string = bundle.getString(BUNDLE_KEY_SP_KEY);
        int i = bundle.getInt(BUNDLE_KEY_SP_VALUE);
        String string2 = bundle.getString(BUNDLE_KEY_SP_DATA_TYPE);
        CloudDataType cloudDataType = CloudDataType.PRIVATE;
        if (!cloudDataType.getType().equals(string2)) {
            cloudDataType = CloudDataType.PUBLIC;
        }
        String valueOf = String.valueOf(i);
        fk3 fk3 = new fk3();
        fk3.a(string);
        fk3.b = valueOf;
        CloudDataBase.k(cloudDataType).h().c(fk3);
        el3.d(TAG, "setIntKeyValue: , ProcessId: " + Process.myPid() + "," + string + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + i + ",, " + string2);
        return new Bundle();
    }

    private Bundle setLong(Bundle bundle) {
        if (bundle == null) {
            el3.b(TAG, "setLong extras == null");
            return null;
        }
        String string = bundle.getString(BUNDLE_KEY_SP_KEY);
        long j = bundle.getLong(BUNDLE_KEY_SP_VALUE);
        String string2 = bundle.getString(BUNDLE_KEY_SP_DATA_TYPE);
        CloudDataType cloudDataType = CloudDataType.PRIVATE;
        if (!cloudDataType.getType().equals(string2)) {
            cloudDataType = CloudDataType.PUBLIC;
        }
        String valueOf = String.valueOf(j);
        fk3 fk3 = new fk3();
        fk3.a(string);
        fk3.b = valueOf;
        CloudDataBase.k(cloudDataType).h().c(fk3);
        el3.d(TAG, "setLong KeyValue: , ProcessId: " + Process.myPid() + "," + string + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + j + ",, " + string2);
        return new Bundle();
    }

    private Bundle setString(Bundle bundle) {
        if (bundle == null) {
            el3.b(TAG, "setStringKeyValue extras == null");
            return null;
        }
        String string = bundle.getString(BUNDLE_KEY_SP_KEY);
        String string2 = bundle.getString(BUNDLE_KEY_SP_VALUE);
        ehc.m(CloudDataType.PUBLIC, string, string2);
        if (!CLOUD_SP_KEY_RSA_PUB_KEY.equalsIgnoreCase(string)) {
            el3.d(TAG, "setStringKeyValue: , ProcessId: " + Process.myPid() + "," + string + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + string2);
        }
        return new Bundle();
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Bundle call(@NonNull String str, @Nullable String str2, @Nullable Bundle bundle) {
        el3.d(TAG, "CloudAcrossProcDataProvider: , ProcessId: " + Process.myPid() + ", method:" + str);
        if (METHOD_SET_STRING.equals(str)) {
            return setString(bundle);
        }
        if (METHOD_GET_STRING.equals(str)) {
            return getString(bundle);
        }
        if (METHOD_GET_BOOLEAN.equals(str)) {
            return getBoolean(bundle);
        }
        if (METHOD_SET_BOOLEAN.equals(str)) {
            return setBoolean(bundle);
        }
        if (METHOD_SET_INT.equals(str)) {
            return setInt(bundle);
        }
        if (METHOD_GET_INT.equals(str)) {
            return getInt(bundle);
        }
        if (METHOD_SET_LONG.equals(str)) {
            return setLong(bundle);
        }
        if (METHOD_GET_LONG.equals(str)) {
            return getLong(bundle);
        }
        return super.call(str, str2, bundle);
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        el3.a(TAG, "insert uri = " + uri);
        if (this.mUriMatcher.match(uri) == 2) {
            return insertTrack(contentValues);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        tsb.b = getContext();
        this.mUriMatcher = new UriMatcher(-1);
        this.mUriMatcher.addURI(xc3.b().getAuthority(), "/public/CloudTrackEntity", 2);
        el3.d(TAG, "CloudAcrossProcDataProvider onCreate: ProcessId:" + Process.myPid());
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}
