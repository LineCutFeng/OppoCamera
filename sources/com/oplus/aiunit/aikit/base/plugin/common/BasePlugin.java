package com.oplus.aiunit.aikit.base.plugin.common;

import android.content.Context;
import android.os.Bundle;
import com.google.gson.Gson;
import com.oplus.aiunit.aikit.base.constants.RequestParamConstant;
import com.oplus.aiunit.aikit.base.request.BaseRequest;
import com.oplus.aiunit.aikit.base.utils.GlobalInfoUtils;
import com.oplus.aiunit.aikit.base.utils.ParserUtil;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.data.ParamsKt;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.open.framework.IAIPlugin;
import com.oplus.aiunit.plugin.base.util.PluginLog;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.vp1;
import com.oplus.orange.library.IPlugin;
import com.oplus.orange.plugin.ORuntime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.NotImplementedError;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nBasePlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasePlugin.kt\ncom/oplus/aiunit/aikit/base/plugin/common/BasePlugin\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,196:1\n215#2,2:197\n*S KotlinDebug\n*F\n+ 1 BasePlugin.kt\ncom/oplus/aiunit/aikit/base/plugin/common/BasePlugin\n*L\n109#1:197,2\n*E\n"})
/* loaded from: classes6.dex */
public abstract class BasePlugin implements IAIPlugin, IPlugin {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "BasePlugin";
    private static final String THREAD_NAME = "BasePlugin";
    private ConcurrentHashMap<String, BaseEngine> bizMap = new ConcurrentHashMap<>();
    private Context hostContext;
    private Context pluginContext;

    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final IAIMessenger getCurrentMessenger(FramePackage framePackage) {
        PluginLog.i("BasePlugin", "getCurrentMessenger");
        try {
            Result.Companion companion = Result.Companion;
            ParamPackage paramPackage = framePackage.getParamPackage();
            if (paramPackage != null) {
                return (IAIMessenger) paramPackage.getParamCallback(ParamsKt.PARAM_KEY_CLIENT_MESSENGER);
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                PluginLog.e("BasePlugin", "getCurrentMessenger, error", c);
            }
            return null;
        }
    }

    private final int innerHandleExpendMethod(FramePackage framePackage, String str, IAIMessenger iAIMessenger, BaseEngine baseEngine) {
        Unit unit;
        String requestId;
        String algorithmVersion;
        StringBuilder sb;
        if (str.equals(RequestParamConstant.METHOD_GET_PLUGIN_VERSION)) {
            algorithmVersion = baseEngine.getPluginVersion();
            framePackage.setJsonResultParam(algorithmVersion);
            sb = new StringBuilder("pluginVersion: ");
        } else if (str.equals(RequestParamConstant.METHOD_GET_ALGORITHM_VERSION)) {
            algorithmVersion = baseEngine.getAlgorithmVersion();
            framePackage.setJsonResultParam(algorithmVersion);
            sb = new StringBuilder("algorithmVersion: ");
        } else {
            if (str.equals(RequestParamConstant.METHOD_RELEASE)) {
                PluginLog.d("BasePlugin", "innerHandleMethod METHOD_RELEASE");
                this.bizMap.remove(baseEngine.getBizKey());
            } else if (Intrinsics.areEqual(RequestParamConstant.METHOD_REQUEST_CANCEL, str)) {
                BaseRequest baseRequest = (BaseRequest) ParserUtil.getDataFromFramePackage(framePackage, BaseRequest.class);
                if (baseRequest == null || (requestId = baseRequest.getRequestId()) == null) {
                    unit = null;
                } else {
                    baseEngine.saveCancelRequest$aiunit_sdk_base_release(requestId);
                    boolean cancelRequest = baseEngine.cancelRequest(requestId);
                    String requestId2 = baseRequest.getRequestId();
                    PluginLog.i("BasePlugin", "innerHandleMethod requestCancel requestId: " + requestId2 + "  cancelResult:" + cancelRequest);
                    framePackage.setJsonResultParam(new Gson().toJson(Boolean.valueOf(cancelRequest)));
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    PluginLog.i("BasePlugin", "innerHandleMethod requestCancel param error, return false ");
                    framePackage.setJsonResultParam(new Gson().toJson(Boolean.FALSE));
                }
            }
            return ErrorCode.kErrorNone.value();
        }
        sb.append(algorithmVersion);
        PluginLog.d("BasePlugin", sb.toString());
        return ErrorCode.kErrorNone.value();
    }

    private final int innerHandleMethod(FramePackage framePackage, String str, IAIMessenger iAIMessenger) {
        PluginLog.d("BasePlugin", lda.b("innerHandleMethod methodType = ", str));
        int value = ErrorCode.kErrorNone.value();
        try {
            String paramStr = framePackage.getParamStr(RequestParamConstant.KEY_BIZ_KEY);
            PluginLog.d("BasePlugin", "innerHandleMethod bizKey = " + paramStr);
            if (paramStr == null) {
                return value;
            }
            BaseEngine baseEngine = this.bizMap.get(paramStr);
            if (baseEngine == null) {
                PluginLog.e("BasePlugin", "innerHandleMethod bizHelper is null");
                return ErrorCode.kErrorProcessFail.value();
            }
            int handleMethod = baseEngine.handleMethod(framePackage, str, iAIMessenger);
            if (handleMethod == -9999) {
                return innerHandleExpendMethod(framePackage, str, iAIMessenger, baseEngine);
            }
            return handleMethod;
        } catch (Exception e) {
            PluginLog.e("BasePlugin", "catch error:" + e + ".stackTraceToString()");
            return value;
        }
    }

    public int attach(ConfigPackage configPackage) {
        String str;
        ErrorCode errorCode;
        PluginLog.d("BasePlugin", "attach");
        if (configPackage == null) {
            PluginLog.e("BasePlugin", "configPackage is null");
            errorCode = ErrorCode.kErrorProcessFail;
        } else {
            Bundle detectorExtras = configPackage.getParamPackage().getDetectorExtras();
            if (detectorExtras == null || (str = detectorExtras.getString(RequestParamConstant.KEY_BIZ_KEY)) == null) {
                str = RequestParamConstant.DEFAULT_APP_TAG;
            }
            PluginLog.d("BasePlugin", "attach bizKey:".concat(str));
            BaseEngine onCreateEngine = onCreateEngine(str);
            PluginLog.d("BasePlugin", "onCreateBizHelper");
            this.bizMap.put(str, onCreateEngine);
            errorCode = ErrorCode.kErrorNone;
        }
        return errorCode.value();
    }

    public int detach(String str) {
        PluginLog.d("BasePlugin", "detach");
        return ErrorCode.kErrorNone.value();
    }

    public final ConcurrentHashMap<String, BaseEngine> getBizMap() {
        return this.bizMap;
    }

    public final Context getHostContext() {
        return this.hostContext;
    }

    public String getId() {
        return "";
    }

    public final Context getPluginContext() {
        return this.pluginContext;
    }

    public int getSdkCode() {
        return 0;
    }

    public String getSdkName() {
        return "";
    }

    public int getVersion() {
        return 0;
    }

    @Deprecated(message = "replace by onCreate(host, plugin, runtime)")
    public void onCreate(Context context, Context context2) {
        IPlugin.DefaultImpls.onCreate(this, context, context2);
    }

    public BaseEngine onCreateEngine(String str) {
        Intrinsics.checkNotNullParameter(str, "bizKey");
        throw new NotImplementedError("mustOverrideMethod() must be overridden");
    }

    public void onDestroy() {
        PluginLog.d("BasePlugin", "onDestroy");
        for (Map.Entry<String, BaseEngine> entry : this.bizMap.entrySet()) {
            PluginLog.d("BasePlugin", lda.b("releasing engine for bizKey: ", entry.getKey()));
            entry.getValue().release();
        }
        this.bizMap.clear();
    }

    public int process(FramePackage framePackage) {
        Object obj;
        PluginLog.d("BasePlugin", "process");
        if (framePackage == null) {
            PluginLog.d("BasePlugin", "framePackage is null!");
            return ErrorCode.UNKNOWN.value();
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(framePackage.getParamPackage().getParamStr(RequestParamConstant.KEY_METHOD_NAME));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            PluginLog.e("BasePlugin", "[process] get method type error", r2);
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            return ErrorCode.kErrorProcessFail.value();
        }
        PluginLog.i("BasePlugin", "[process], methodType is = ".concat(str));
        return innerHandleMethod(framePackage, str, getCurrentMessenger(framePackage));
    }

    public final void setBizMap(ConcurrentHashMap<String, BaseEngine> concurrentHashMap) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<set-?>");
        this.bizMap = concurrentHashMap;
    }

    public final void setHostContext(Context context) {
        this.hostContext = context;
    }

    public final void setPluginContext(Context context) {
        this.pluginContext = context;
    }

    public void onCreate(Context context, Context context2, ORuntime oRuntime) {
        Intrinsics.checkNotNullParameter(context, "host");
        Intrinsics.checkNotNullParameter(context2, "plugin");
        Intrinsics.checkNotNullParameter(oRuntime, "runtime");
        PluginLog.init(true);
        PluginLog.d("BasePlugin", "onCreate host:" + context + ", plugin:" + context2 + " with runtime");
        this.hostContext = context;
        this.pluginContext = context2;
        GlobalInfoUtils.setAppContext(context2.getApplicationContext());
    }
}
