package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.db.io.CloudSliceRule;
import com.heytap.cloudkit.libcommon.netrequest.CloudCommonService;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudIORoute;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudIORouteData;
import com.heytap.cloudkit.libcommon.netrequest.bean.GetRouteAndSliceRuleRequest;
import com.heytap.cloudkit.libsync.io.slicerule.CloudSliceRuleController;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: CloudIORouteController.java */
/* loaded from: classes6.dex */
public final class lj3 {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap f6795a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static a c = null;

    /* compiled from: CloudIORouteController.java */
    /* loaded from: classes6.dex */
    public interface a {
    }

    public static String a(CloudDataType cloudDataType) {
        String str = (String) f6795a.getOrDefault(cloudDataType, "");
        if (TextUtils.isEmpty(str)) {
            el3.b("CloudIORouteController", "getMgc is empty");
        }
        return str;
    }

    public static synchronized zfo b(CloudDataType cloudDataType, String str) {
        String str2;
        String str3;
        zfo zfo;
        synchronized (lj3.class) {
            ConcurrentHashMap concurrentHashMap = b;
            CloudIORoute cloudIORoute = (CloudIORoute) concurrentHashMap.get(str + "_" + cloudDataType.getType());
            if (cloudIORoute != null) {
                str2 = cloudIORoute.getPayloadData();
            } else {
                str2 = "";
            }
            if (TextUtils.isEmpty(str2)) {
                el3.b("CloudIORouteController", "getPayloadData error payloadData is empty");
            }
            if (cloudIORoute != null) {
                str3 = cloudIORoute.getPayloadDek();
            } else {
                str3 = "";
            }
            if (TextUtils.isEmpty(str3)) {
                el3.b("CloudIORouteController", "getPayloadDek error payloadDek is empty");
            }
            zfo = new zfo(str3, str2);
        }
        return zfo;
    }

    public static CloudBaseResponse c(CloudDataType cloudDataType, String str) {
        a aVar;
        try {
            CloudBaseResponse execute = CloudHttpProxy.execute(((CloudCommonService) xf3.a(CloudCommonService.class)).getRouteAndSliceRule(str, cloudDataType.getType(), new GetRouteAndSliceRuleRequest()));
            if (200 == execute.code) {
                CloudIORouteData cloudIORouteData = (CloudIORouteData) execute.data;
                CloudSliceRule cloudSliceRule = cloudIORouteData.sliceRule;
                if (cloudSliceRule == null || (aVar = c) == null) {
                    el3.b("CloudIORouteController", "refreshUserRouterAndSliceRule refresh fail, cloudSliceRule:" + cloudIORouteData.sliceRule + " cloudSliceRuleRefresh:" + c);
                } else {
                    ((rlc) aVar).getClass();
                    CloudSliceRuleController.saveSliceRule(cloudSliceRule);
                }
                CloudIORoute cloudIORoute = cloudIORouteData.userRoute;
                if (cloudIORoute != null) {
                    d(str, cloudDataType, cloudIORoute, "refreshUserRouterAndSliceRule");
                } else {
                    el3.b("CloudIORouteController", "refreshUserRouterAndSliceRule cloudUserRoute == null");
                }
            }
            return execute;
        } catch (Exception e) {
            el3.b("CloudIORouteController", "refreshUserRouterAndSliceRule exception " + e.getMessage());
            CloudBaseResponse cloudBaseResponse = new CloudBaseResponse();
            cloudBaseResponse.code = CloudHttpProxy.CloudProxyRspError.EXCEPTION.getError();
            cloudBaseResponse.errmsg = mz4.b(e, new StringBuilder("refreshUserRouterAndSliceRule is exception msg:"));
            return cloudBaseResponse;
        }
    }

    public static synchronized void d(String str, CloudDataType cloudDataType, CloudIORoute cloudIORoute, String str2) {
        synchronized (lj3.class) {
            if (TextUtils.isEmpty(str)) {
                el3.b("CloudIORouteController", "setCloudUserRoute module is null");
                return;
            }
            el3.d("CloudIORouteController", "setCloudUserRoute module" + str + ",cloudDataType:" + cloudDataType + ", sourceFrom:" + str2 + " setCloudUserRoute:" + cloudIORoute);
            ConcurrentHashMap concurrentHashMap = b;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("_");
            sb.append(cloudDataType.getType());
            concurrentHashMap.put(sb.toString(), cloudIORoute);
            if (TextUtils.isEmpty(cloudIORoute.getPayloadData())) {
                el3.b("CloudIORouteController", "setCloudUserRoute payloadData is empty");
            }
            if (TextUtils.isEmpty(cloudIORoute.getPayloadDek())) {
                el3.b("CloudIORouteController", "setCloudUserRoute payloadDek is empty");
            }
        }
    }
}
