package com.oplus.stdmpp.pixelatesdk.biz;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import com.google.gson.JsonSyntaxException;
import com.oplus.aiunit.core.data.SceneName;
import com.oplus.aiunit.open.pixelate.PixelateClient;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.vision.cic;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.stdmpp.pixelatesdk.ParseException;
import com.oplus.stdmpp.pixelatesdk.ParseResult;
import com.oplus.stdmpp.pixelatesdk.SensitiveRegion;
import com.oplus.stdmpp.pixelatesdk.cmm.BaseRequestParam;
import com.oplus.stdmpp.pixelatesdk.cmm.BaseResponse;
import com.oplus.stdmpp.pixelatesdk.cmm.CmmHelper;
import com.oplus.stdmpp.pixelatesdk.cmm.Region;
import com.oplus.stdmpp.pixelatesdk.cmm.RegionRequestParam;
import com.oplus.stdmpp.pixelatesdk.cmm.RegionResponse;
import com.oplus.stdmpp.pixelatesdk.cmm.TypeRequestParam;
import com.oplus.stdmpp.pixelatesdk.cmm.TypeResponse;
import com.oplus.stdmpp.pixelatesdk.util.JsonUtil;
import com.oplus.stdmpp.pixelatesdk.util.LogUtil;
import com.oplus.stdmpp.pixelatesdk.util.SystemUtil;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class PixelateSdkProxy {
    private static final int AIUNIT_SUPPORT = 102;
    private static final String KEY_ACTIVITY = "activity";
    private static final String KEY_PACKAGE = "package";
    private static final int MIN_SERVICE_VERSION = 1;
    private static final int NOT_SUPPORT = 101;
    public static final int SKILL_VERSION_1 = 1;
    public static final int SKILL_VERSION_2 = 2;
    private static final int STDSP_SUPPORT = 100;
    private static final String TAG = "PixelateSdkProxy";
    private static ServiceConnection mConnection = new a();
    private static volatile PixelateSdkProxy sInstance = null;
    private static boolean stdSP = true;
    private PixelateClient client;
    private CmmHelper cmmHelper;
    private volatile boolean hasInit = false;
    private int apiVersion = 0;
    private int serviceVersion = 0;

    /* loaded from: classes11.dex */
    public class a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public final void onNullBinding(ComponentName componentName) {
            LogUtil.i(PixelateSdkProxy.TAG, "onNullBinding() start");
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            LogUtil.i(PixelateSdkProxy.TAG, "onServiceConnected() start");
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            LogUtil.i(PixelateSdkProxy.TAG, "onServiceDisconnected() start");
        }
    }

    private PixelateSdkProxy() {
    }

    public static PixelateSdkProxy getInstance() {
        if (sInstance != null) {
            return sInstance;
        }
        synchronized (PixelateSdkProxy.class) {
            sInstance = new PixelateSdkProxy();
        }
        return sInstance;
    }

    public static int getSupport(Context context) {
        boolean z;
        int i;
        LogUtil.i(TAG, "isSupport,start");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.oplus.stdsp", "com.oplus.stdmpp.pixelateservice.PixelateService"));
        intent.putExtra(NotificationCompat.CATEGORY_SERVICE, "pix");
        try {
            z = context.bindService(intent, mConnection, 1);
        } catch (Exception e) {
            LogUtil.e(TAG, "bindService() fail, no app or no permission" + e.getClass() + EventType.EventAssociationExtra.JOINT + e.getMessage());
            z = false;
        }
        if (z) {
            stdSP = true;
            try {
                context.unbindService(mConnection);
                LogUtil.i(TAG, "unBindService() success");
            } catch (Exception unused) {
                LogUtil.e(TAG, "unBindService() fail:10061");
            }
            i = 100;
        } else {
            stdSP = false;
            if (!SystemUtil.isAppFeatureSupport(context)) {
                LogUtil.e(TAG, "isSupport,isAppFeatureSupport is false");
                return 101;
            } else if (!AISettings.isGlobalDepSupported(context)) {
                LogUtil.e(TAG, "isSupport,isGlobalDepSupported() is false");
                i = 101;
            } else if (AISettings.getSceneData(context, SceneName.AI_PRIVACY_MOSAIC) != null) {
                return 102;
            } else {
                LogUtil.e(TAG, "isSupport,data is null");
                return 101;
            }
        }
        LogUtil.i(TAG, "isSupport,end status:" + i);
        return i;
    }

    private void initApiVersion() {
        String str;
        LogUtil.i(TAG, "initApiVersion(): start");
        String build = BaseRequestParam.build(BaseRequestParam.ACTION_GET_API_VERSION);
        LogUtil.d(TAG, "initApiVersion(): jsonReq " + build);
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (stdSP) {
                str = this.cmmHelper.request(null, build);
            } else {
                LogUtil.d(TAG, "initApiVersion(): isStdSP is false");
                str = this.client.request(null, build);
            }
            LogUtil.d(TAG, "initApiVersion(): jsonResp " + str);
            BaseResponse baseResponse = (BaseResponse) JsonUtil.fromJson(str, BaseResponse.class);
            LogUtil.i(TAG, "initApiVersion() done, request timeCost" + (System.currentTimeMillis() - currentTimeMillis));
            if (baseResponse == null) {
                throw new ParseException(ParseException.PROXY_ERROR_SERVICE_RESP_IS_NULL, "The error happened when initApiVersion");
            } else if (baseResponse.getCode() == 1) {
                int version = baseResponse.getVersion();
                if (version > 2) {
                    this.apiVersion = 2;
                } else {
                    this.apiVersion = version;
                }
                LogUtil.i(TAG, "initApiVersion() CURRENT_API_VERSION:2 apiVersion:" + this.apiVersion);
            } else {
                throw new ParseException(baseResponse.getCode(), baseResponse.getMessage());
            }
        } catch (JsonSyntaxException unused) {
            throw new ParseException(ParseException.PROXY_ERROR_SERVICE_RESP_IS_NOT_JSON, "The error happened when initApiVersion");
        }
    }

    private void initServiceInfo() {
        String str;
        LogUtil.i(TAG, "initServiceInfo(): start");
        String build = BaseRequestParam.build(BaseRequestParam.ACTION_GET_SEV_INFO);
        LogUtil.d(TAG, "initServiceInfo(): jsonReq " + build);
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (stdSP) {
                str = this.cmmHelper.request(null, build);
            } else {
                LogUtil.i(TAG, "initServiceInfo(): isStdSP is false");
                str = this.client.request(null, build);
            }
            LogUtil.i(TAG, "initServiceInfo(): jsonResp " + str);
            BaseResponse baseResponse = (BaseResponse) JsonUtil.fromJson(str, BaseResponse.class);
            LogUtil.i(TAG, "initServiceInfo() done, request timeCost:" + (System.currentTimeMillis() - currentTimeMillis));
            if (baseResponse == null) {
                throw new ParseException(ParseException.PROXY_ERROR_SERVICE_RESP_IS_NULL, "The error happened when initServiceInfo");
            } else if (baseResponse.getCode() == 1) {
                this.serviceVersion = baseResponse.getVersion();
                LogUtil.i(TAG, "initServiceInfo(): serviceVersion: " + this.serviceVersion);
                if (this.serviceVersion < 1) {
                    throw new ParseException(ParseException.PROXY_ERROR_SERVICE_NOT_SUPPORT, cic.a(new StringBuilder("Current serviceVersion is "), this.serviceVersion, ", the minimum is 1"));
                }
            } else {
                throw new ParseException(baseResponse.getCode(), baseResponse.getMessage());
            }
        } catch (JsonSyntaxException unused) {
            throw new ParseException(ParseException.PROXY_ERROR_SERVICE_RESP_IS_NOT_JSON, "The error happened when initServiceInfo");
        }
    }

    private boolean isMainThread() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return true;
        }
        return false;
    }

    private static boolean isServiceExists(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.oplus.stdsp", "com.oplus.stdmpp.pixelateservice.PixelateService"));
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            return false;
        }
        return true;
    }

    public boolean cancel() {
        LogUtil.i(TAG, "cancel(): start");
        if (this.apiVersion >= 2) {
            return this.cmmHelper.killService();
        }
        LogUtil.i(TAG, "cancel(): api <2, false");
        return false;
    }

    public int getServiceVersion() {
        return this.serviceVersion;
    }

    public boolean hasInit() {
        return this.hasInit;
    }

    public synchronized void init(Context context, TrackHelper trackHelper) {
        LogUtil.i(TAG, "init(): start");
        long currentTimeMillis = System.currentTimeMillis();
        if (this.hasInit) {
            if (trackHelper != null) {
                trackHelper.add(TrackHelper.KEY_SEV_VERSION, this.serviceVersion + "");
            }
            LogUtil.i(TAG, "init(): already done");
        } else if (!isMainThread()) {
            this.cmmHelper = new CmmHelper(context);
            this.client = new PixelateClient(context);
            initServiceInfo();
            initApiVersion();
            this.hasInit = true;
            long currentTimeMillis2 = System.currentTimeMillis();
            if (trackHelper != null) {
                trackHelper.add(TrackHelper.KEY_SEV_VERSION, this.serviceVersion + "");
            }
            LogUtil.i(TAG, "init() done, timeCost:" + (currentTimeMillis2 - currentTimeMillis));
        } else {
            throw new ParseException(ParseException.PROXY_ERROR_RUNNING_IN_MAIN_THREAD);
        }
    }

    public ParseResult requestImSensitiveRegions(Bitmap bitmap, String str, TrackHelper trackHelper, int i) {
        String str2;
        LogUtil.i(TAG, "requestImSensitiveRegions() start");
        trackHelper.add(TrackHelper.KEY_SEV_VERSION, this.serviceVersion + "");
        if (isMainThread()) {
            throw new ParseException(ParseException.PROXY_ERROR_RUNNING_IN_MAIN_THREAD);
        } else if (this.hasInit) {
            String build = RegionRequestParam.build(this.apiVersion, str, i);
            long currentTimeMillis = System.currentTimeMillis();
            LogUtil.d(TAG, "requestImSensitiveRegions(): jsonReq " + build);
            if (stdSP) {
                str2 = this.cmmHelper.request(bitmap, build);
            } else {
                LogUtil.d(TAG, "requestImSensitiveRegions(): isStdSP is false");
                str2 = this.client.request(bitmap, build);
            }
            LogUtil.d(TAG, "requestImSensitiveRegions(): jsonResp " + str2);
            LogUtil.i(TAG, "requestImSensitiveRegions(): timeCost " + (System.currentTimeMillis() - currentTimeMillis));
            try {
                RegionResponse regionResponse = (RegionResponse) JsonUtil.fromJson(str2, RegionResponse.class);
                if (regionResponse == null) {
                    throw new ParseException(ParseException.PROXY_ERROR_SERVICE_RESP_IS_NULL, "The error happened when requestImSensitiveRegions");
                } else if (regionResponse.getCode() == 1) {
                    List<Region> defaultRegions = regionResponse.getDefaultRegions();
                    List<Region> optionRegions = regionResponse.getOptionRegions();
                    if (defaultRegions == null || optionRegions == null) {
                        throw new ParseException(ParseException.PROXY_ERROR_REGION_RESP_IS_NULL);
                    }
                    ArrayList arrayList = new ArrayList();
                    int size = defaultRegions.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        arrayList.add(new SensitiveRegion(i2, defaultRegions.get(i2).getRect(), defaultRegions.get(i2).getType(), defaultRegions.get(i2).getPolygon()));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < optionRegions.size(); i3++) {
                        arrayList2.add(new SensitiveRegion(i3 + size, optionRegions.get(i3).getRect(), optionRegions.get(i3).getType(), optionRegions.get(i3).getPolygon()));
                    }
                    return new ParseResult(arrayList, arrayList2);
                } else {
                    throw new ParseException(regionResponse.getCode(), regionResponse.getMessage());
                }
            } catch (JsonSyntaxException unused) {
                throw new ParseException(ParseException.PROXY_ERROR_SERVICE_RESP_IS_NOT_JSON, "The error happened when requestImSensitiveRegions");
            }
        } else {
            throw new ParseException(ParseException.PROXY_ERROR_INIT_NOT_FINISHED);
        }
    }

    public String requestImType(Bitmap bitmap, Bundle bundle, TrackHelper trackHelper, int i) {
        String str;
        boolean z;
        String str2;
        String str3;
        LogUtil.i(TAG, "requestImType(): start");
        trackHelper.add(TrackHelper.KEY_SEV_VERSION, this.serviceVersion + "");
        long currentTimeMillis = System.currentTimeMillis();
        if (isMainThread()) {
            throw new ParseException(ParseException.PROXY_ERROR_RUNNING_IN_MAIN_THREAD);
        } else if (!this.hasInit) {
            throw new ParseException(ParseException.PROXY_ERROR_INIT_NOT_FINISHED);
        } else if (this.apiVersion >= 1) {
            if (bundle != null) {
                str2 = bundle.getString(KEY_PACKAGE);
                str = bundle.getString(KEY_ACTIVITY);
                z = true;
            } else {
                str = null;
                z = false;
                str2 = null;
            }
            String build = TypeRequestParam.build(this.apiVersion, z, str2, str, i);
            LogUtil.d(TAG, "requestImType(): jsonReq " + build);
            try {
                if (stdSP) {
                    str3 = this.cmmHelper.request(bitmap, build);
                } else {
                    LogUtil.d(TAG, "requestImType(): isStdSP is false");
                    str3 = this.client.request(bitmap, build);
                }
                LogUtil.d(TAG, "requestImType(): jsonResp " + str3);
                TypeResponse typeResponse = (TypeResponse) JsonUtil.fromJson(str3, TypeResponse.class);
                if (typeResponse == null) {
                    throw new ParseException(ParseException.PROXY_ERROR_SERVICE_RESP_IS_NULL, "The error happened when requestImType");
                } else if (typeResponse.getCode() == 1) {
                    String type = typeResponse.getType();
                    if (type != null) {
                        long currentTimeMillis2 = System.currentTimeMillis();
                        LogUtil.i(TAG, "requestImType(): done, timeCost:" + (currentTimeMillis2 - currentTimeMillis) + " type:" + type);
                        return type;
                    }
                    throw new ParseException(ParseException.PROXY_ERROR_TYPE_RESP_IS_NULL);
                } else {
                    throw new ParseException(typeResponse.getCode(), typeResponse.getMessage());
                }
            } catch (JsonSyntaxException unused) {
                throw new ParseException(ParseException.PROXY_ERROR_SERVICE_RESP_IS_NOT_JSON, "The error happened when requestImType");
            }
        } else {
            throw new ParseException(ParseException.PROXY_ERROR_API_VERSION_NOT_SUPPORT, "Current api version is " + this.apiVersion);
        }
    }

    public int requestSkillVersion(TrackHelper trackHelper) {
        String str;
        LogUtil.i(TAG, "requestSkillVersion(): start");
        trackHelper.add(TrackHelper.KEY_SEV_VERSION, this.serviceVersion + "");
        System.currentTimeMillis();
        if (isMainThread()) {
            throw new ParseException(ParseException.PROXY_ERROR_RUNNING_IN_MAIN_THREAD);
        } else if (this.hasInit) {
            int i = this.apiVersion;
            if (i < 1) {
                throw new ParseException(ParseException.PROXY_ERROR_API_VERSION_NOT_SUPPORT, "Current api version is " + this.apiVersion);
            } else if (i < 2) {
                return 1;
            } else {
                String build = BaseRequestParam.build("skill_version");
                LogUtil.d(TAG, "requestSkillVersion(): jsonReq " + build);
                try {
                    if (stdSP) {
                        str = this.cmmHelper.request(null, build);
                    } else {
                        LogUtil.d(TAG, "requestSkillVersion(): isStdSP is false");
                        str = this.client.request(null, build);
                    }
                    LogUtil.d(TAG, "requestSkillVersion(): jsonResp " + str);
                    BaseResponse baseResponse = (BaseResponse) JsonUtil.fromJson(str, BaseResponse.class);
                    if (baseResponse == null) {
                        throw new ParseException(ParseException.PROXY_ERROR_SERVICE_RESP_IS_NULL, "The error happened when requestSkillVersion");
                    } else if (baseResponse.getCode() == 1) {
                        LogUtil.i(TAG, "requestSkillVersion(): skill version" + baseResponse.getVersion());
                        return baseResponse.getVersion();
                    } else {
                        throw new ParseException(baseResponse.getCode(), baseResponse.getMessage());
                    }
                } catch (JsonSyntaxException unused) {
                    throw new ParseException(ParseException.PROXY_ERROR_SERVICE_RESP_IS_NOT_JSON, "The error happened when requestSkillVersion");
                }
            }
        } else {
            throw new ParseException(ParseException.PROXY_ERROR_INIT_NOT_FINISHED);
        }
    }
}
