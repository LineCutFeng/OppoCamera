package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudServerConfig;
import com.heytap.cloudkit.libcommon.provider.CloudAcrossProcDataProvider;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.FunctionScopeRsp;
import com.heytap.cloudkit.libsync.service.ReportDbInfo;
import com.oplus.aiunit.vision.id3;
import com.videoeditor.requestconverter.utils.TextUtil;
import com.videoeditor.requestconverter.utils.UriUtils;

/* compiled from: CloudAcrossProcSpMgr.java */
/* loaded from: classes6.dex */
public final class jd3 {
    public static ContentResolver a() {
        ContentResolver contentResolver;
        Context context = tsb.b;
        if (context == null || (contentResolver = context.getContentResolver()) == null) {
            return null;
        }
        return contentResolver;
    }

    public static FunctionScopeRsp b() {
        FunctionScopeRsp functionScopeRsp;
        long j;
        String f = f(c());
        if (TextUtils.isEmpty(f) || (functionScopeRsp = (FunctionScopeRsp) t65.c(FunctionScopeRsp.class, f)) == null) {
            return null;
        }
        CloudServerConfig cloudServerConfig = (CloudServerConfig) t65.c(CloudServerConfig.class, f(CloudAcrossProcDataProvider.CLOUD_SP_KEY_SERVER_CONFIG));
        if (cloudServerConfig != null) {
            j = cloudServerConfig.stateCacheTtlMillSeconds;
        } else {
            j = TextUtil.ONE_DAY;
        }
        if (System.currentTimeMillis() - functionScopeRsp.getCurrentSaveTime() < j) {
            return functionScopeRsp;
        }
        el3.h("CloudAcrossProcSpMgr", "delete FunctionScopeRsp when expired");
        h(null);
        return null;
    }

    public static String c() {
        return fq.a(id3.a.f5451a.d().f3641a, "_", CloudDeviceInfoUtil.getDeviceRegionMark(tsb.b));
    }

    public static int d(int i, CloudDataType cloudDataType, String str) {
        ContentResolver a2 = a();
        if (a2 == null) {
            return i;
        }
        Bundle a3 = yn.a(CloudAcrossProcDataProvider.BUNDLE_KEY_SP_KEY, str);
        a3.putString(CloudAcrossProcDataProvider.BUNDLE_KEY_SP_DATA_TYPE, cloudDataType.getType());
        try {
            Bundle l = l(a2, CloudAcrossProcDataProvider.METHOD_GET_INT, a3, CloudAcrossProcDataProvider.METHOD_GET_INT);
            if (l == null) {
                el3.b("CloudAcrossProcSpMgr", "getInt  result is null, defaultValue:" + i);
                return i;
            }
            int i2 = l.getInt(CloudAcrossProcDataProvider.BUNDLE_KEY_SP_VALUE);
            el3.d("CloudAcrossProcSpMgr", "getInt, PId: " + Process.myPid() + ", key: " + str + ", value: " + i2);
            return i2;
        } catch (Exception e) {
            el3.b("CloudAcrossProcSpMgr", "getString error " + e.toString());
            return i;
        }
    }

    public static ReportDbInfo e() {
        return (ReportDbInfo) t65.c(ReportDbInfo.class, f(CloudAcrossProcDataProvider.CLOUD_SP_KEY_REPORT_META_DB_INFO));
    }

    public static String f(String str) {
        ContentResolver a2 = a();
        if (a2 == null) {
            return null;
        }
        try {
            Bundle l = l(a2, CloudAcrossProcDataProvider.METHOD_GET_STRING, yn.a(CloudAcrossProcDataProvider.BUNDLE_KEY_SP_KEY, str), CloudAcrossProcDataProvider.METHOD_GET_STRING);
            if (l == null) {
                el3.b("CloudAcrossProcSpMgr", "getString methodName:getString, result is null");
                return null;
            }
            String string = l.getString(CloudAcrossProcDataProvider.BUNDLE_KEY_SP_VALUE);
            if (!CloudAcrossProcDataProvider.CLOUD_SP_KEY_RSA_PUB_KEY.equalsIgnoreCase(str)) {
                el3.d("CloudAcrossProcSpMgr", "getString, PId: " + Process.myPid() + ", key: " + str + ", value: " + string);
            }
            return string;
        } catch (Exception e) {
            el3.b("CloudAcrossProcSpMgr", "getString error " + e);
            return null;
        }
    }

    public static Uri g() {
        String a2 = eq.a(tsb.b.getPackageName(), ".CloudAcrossProcDataProvider");
        return Uri.parse(UriUtils.CONTENT_PREFIX + a2 + "/CallMETHOD");
    }

    public static void h(@Nullable FunctionScopeRsp functionScopeRsp) {
        if (functionScopeRsp == null) {
            k(c(), "");
            return;
        }
        functionScopeRsp.setCurrentSaveTime(System.currentTimeMillis());
        k(c(), t65.d(functionScopeRsp));
    }

    public static void i(int i, CloudDataType cloudDataType, String str) {
        ContentResolver a2 = a();
        if (a2 != null) {
            Bundle a3 = yn.a(CloudAcrossProcDataProvider.BUNDLE_KEY_SP_KEY, str);
            a3.putString(CloudAcrossProcDataProvider.BUNDLE_KEY_SP_DATA_TYPE, cloudDataType.getType());
            a3.putInt(CloudAcrossProcDataProvider.BUNDLE_KEY_SP_VALUE, i);
            el3.d("CloudAcrossProcSpMgr", "setInt, PId: " + Process.myPid() + ", key: " + str + ", value: " + i + ", " + cloudDataType);
            l(a2, CloudAcrossProcDataProvider.METHOD_SET_INT, a3, CloudAcrossProcDataProvider.METHOD_SET_INT);
        }
    }

    public static void j(@Nullable ReportDbInfo reportDbInfo) {
        if (reportDbInfo == null) {
            k(CloudAcrossProcDataProvider.CLOUD_SP_KEY_REPORT_META_DB_INFO, "");
        } else {
            k(CloudAcrossProcDataProvider.CLOUD_SP_KEY_REPORT_META_DB_INFO, t65.d(reportDbInfo));
        }
    }

    public static void k(String str, String str2) {
        ContentResolver a2 = a();
        if (a2 != null) {
            Bundle bundle = new Bundle();
            bundle.putString(CloudAcrossProcDataProvider.BUNDLE_KEY_SP_KEY, str);
            bundle.putString(CloudAcrossProcDataProvider.BUNDLE_KEY_SP_VALUE, str2);
            if (!CloudAcrossProcDataProvider.CLOUD_SP_KEY_RSA_PUB_KEY.equalsIgnoreCase(str)) {
                el3.d("CloudAcrossProcSpMgr", "setString, PId: " + Process.myPid() + ", key: " + str + ", value: " + str2);
            }
            l(a2, CloudAcrossProcDataProvider.METHOD_SET_STRING, bundle, CloudAcrossProcDataProvider.METHOD_SET_STRING);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0021 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: android.content.ContentProviderClient */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: android.content.ContentProviderClient */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: android.content.ContentProviderClient */
    /* JADX WARN: Multi-variable type inference failed */
    public static Bundle l(ContentResolver contentResolver, String str, Bundle bundle, String str2) {
        Throwable th;
        ContentProviderClient contentProviderClient;
        DeadObjectException e;
        ContentProviderClient contentProviderClient2;
        RemoteException e2;
        Exception e3;
        try {
            contentProviderClient = 0;
        } catch (Throwable th2) {
            contentProviderClient = contentResolver;
            th = th2;
        }
        try {
            contentProviderClient2 = contentResolver.acquireUnstableContentProviderClient(g());
            if (contentProviderClient2 == null) {
                if (contentProviderClient2 != null) {
                    contentProviderClient2.close();
                }
                return null;
            }
            try {
                Bundle call = contentProviderClient2.call(str, null, bundle);
                contentProviderClient2.close();
                return call;
            } catch (DeadObjectException e4) {
                e = e4;
                el3.b("CloudAcrossProcSpMgr", str2 + " Provider died but we survive: " + e.getMessage());
                if (contentProviderClient2 != null) {
                    contentProviderClient2.close();
                }
                return null;
            } catch (RemoteException e5) {
                e2 = e5;
                el3.b("CloudAcrossProcSpMgr", str2 + " Remote call failed: " + e2);
                if (contentProviderClient2 != null) {
                    contentProviderClient2.close();
                }
                return null;
            } catch (Exception e6) {
                e3 = e6;
                el3.b("CloudAcrossProcSpMgr", str2 + " error " + e3);
                if (contentProviderClient2 != null) {
                    contentProviderClient2.close();
                }
                return null;
            }
        } catch (DeadObjectException e7) {
            e = e7;
            contentProviderClient2 = null;
        } catch (RemoteException e8) {
            e2 = e8;
            contentProviderClient2 = null;
        } catch (Exception e9) {
            e3 = e9;
            contentProviderClient2 = null;
        } catch (Throwable th3) {
            th = th3;
            if (contentProviderClient != 0) {
                contentProviderClient.close();
            }
            throw th;
        }
    }
}
