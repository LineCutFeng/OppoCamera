package com.oplus.aisubsystem.core.client;

import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aisubsystem.sdk.common.utils.GsonUtilsKt;
import com.oplus.aisubsystem.sdk.common.utils.SDKLog;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.callback.IInferenceCallback;
import com.oplus.aiunit.core.callback.IProcessCallback;
import com.oplus.aiunit.core.data.ParamsKt;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.k90;
import com.oplus.channel.client.utils.Constants;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \t2\u00020\u0001:\u0002\t\nB\u0005¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/oplus/aisubsystem/core/client/AiRequest;", "", "()V", "framePackage", "Lcom/oplus/aiunit/core/FramePackage;", "getFramePackage", "()Lcom/oplus/aiunit/core/FramePackage;", "framePackage$delegate", "Lkotlin/Lazy;", "Companion", "RequestBuilder", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public class AiRequest {
    public static final Companion Companion = new Companion(null);
    public static final String PARAM_KEY_APP_FOREGROUND = "ai::key::app_foreground";
    public static final String PARAM_KEY_CLIENT_INFERENCE_CALLBACK = "package::client_inference_callback";
    public static final String PARAM_KEY_IMAGES_URI = "package::images_uri";
    public static final String PARAM_KEY_JSON_RESULT = "package::json_result";
    public static final String PARAM_KEY_JSON_SOURCE = "package::json_source";
    public static final String PARAM_KEY_PROCESS_CALLBACK_NAME = "callback::";
    public static final String PARAM_KEY_REQUEST_ID = "package::request_id";
    public static final String PARAM_KEY_RUNNING_ID = "package::running_id";
    public static final String PARAM_KEY_RUNNING_MAXIMUM_MEMORY = "package::running_maximum_memory";
    public static final String PARAM_KEY_RUNNING_TYPE = "package::running_type";
    public static final String PARAM_KEY_SURVIVAL_LIFECYCLE = "package::survival_lifecycle";
    public static final String PARAM_KEY_TEXTS_URI = "package::texts_uri";
    public static final String PARAM_KEY_TIMEOUT_TIME = "package::timeout_time";
    public static final String PARAM_KEY_USER_CLICK = "ai::key::user_click";
    private static final String TAG = "AiRequest";
    private final Lazy framePackage$delegate = LazyKt.lazy(AiRequest$framePackage$2.INSTANCE);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0013\u001a\u00020\u00142\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u0019H\bø\u0001\u0000R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\u001a"}, d2 = {"Lcom/oplus/aisubsystem/core/client/AiRequest$Companion;", "", "()V", "PARAM_KEY_APP_FOREGROUND", "", "PARAM_KEY_CLIENT_INFERENCE_CALLBACK", "PARAM_KEY_IMAGES_URI", "PARAM_KEY_JSON_RESULT", "PARAM_KEY_JSON_SOURCE", "PARAM_KEY_PROCESS_CALLBACK_NAME", "PARAM_KEY_REQUEST_ID", "PARAM_KEY_RUNNING_ID", "PARAM_KEY_RUNNING_MAXIMUM_MEMORY", "PARAM_KEY_RUNNING_TYPE", "PARAM_KEY_SURVIVAL_LIFECYCLE", "PARAM_KEY_TEXTS_URI", "PARAM_KEY_TIMEOUT_TIME", "PARAM_KEY_USER_CLICK", "TAG", "build", "Lcom/oplus/aisubsystem/core/client/AiRequest;", "block", "Lkotlin/Function1;", "Lcom/oplus/aisubsystem/core/client/AiRequest$RequestBuilder;", "", "Lkotlin/ExtensionFunctionType;", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final AiRequest build(Function1<? super RequestBuilder, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "block");
            RequestBuilder requestBuilder = new RequestBuilder();
            function1.invoke(requestBuilder);
            return requestBuilder.buildRequest(AiRequest.class);
        }
    }

    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ#\u0010\n\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u000e¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018J\u001a\u0010\u0019\u001a\u00020\u00002\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bJ\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u001cJ\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u001cJ\u000e\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u001cJ\u000e\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0015J\u000e\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u001cJ\u000e\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u0015J\u000e\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u001cJ\u000e\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u00020\u0015J\u000e\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u00020\u001cJ\u0014\u00102\u001a\u00020\u00002\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001d04J\u000e\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u000207R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u00068"}, d2 = {"Lcom/oplus/aisubsystem/core/client/AiRequest$RequestBuilder;", "", "()V", "paramPackage", "Lcom/oplus/aiunit/core/ParamPackage;", "getParamPackage", "()Lcom/oplus/aiunit/core/ParamPackage;", "addProcessCallback", Constants.METHOD_CALLBACK, "Lcom/oplus/aiunit/core/callback/IProcessCallback;", "buildRequest", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aisubsystem/core/client/AiRequest;", "clazz", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/oplus/aisubsystem/core/client/AiRequest;", "setAiSettings", "aiSettings", "Lcom/oplus/aisubsystem/core/client/AiSettings;", "setApiLevel", "apiLevel", "", "setClientMessenger", "messenger", "Lcom/oplus/aiunit/core/callback/IAIMessenger;", "setImagesUri", "images", "", "", "Landroid/net/Uri;", "setInferenceCallback", "Lcom/oplus/aiunit/core/callback/IInferenceCallback;", "setJsonResult", "jsonResult", "setJsonSource", "jsonSource", "setOapApi", "oapApi", "setOapId", "oapId", "setPackageName", "packageName", "setPackageVersion", "packageVersion", "setRequestId", "requestId", "setSdkVersion", "sdkVersion", "setSdkVersionName", "sdkVersionName", "setTextsUri", "texts", "", "setTimeout", RequestParamConstant.PARAM_KEY_TIME_OUT, "", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAiRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiRequest.kt\ncom/oplus/aisubsystem/core/client/AiRequest$RequestBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,219:1\n1855#2,2:220\n215#3,2:222\n*S KotlinDebug\n*F\n+ 1 AiRequest.kt\ncom/oplus/aisubsystem/core/client/AiRequest$RequestBuilder\n*L\n144#1:220,2\n160#1:222,2\n*E\n"})
    /* loaded from: classes6.dex */
    public static class RequestBuilder {
        private final ParamPackage paramPackage;

        public RequestBuilder() {
            ParamPackage paramPackage = new ParamPackage();
            paramPackage.setParam(AiRequest.PARAM_KEY_REQUEST_ID, UUID.randomUUID().toString());
            this.paramPackage = paramPackage;
        }

        public final RequestBuilder addProcessCallback(IProcessCallback iProcessCallback) {
            Object obj;
            Intrinsics.checkNotNullParameter(iProcessCallback, Constants.METHOD_CALLBACK);
            try {
                Result.Companion companion = Result.Companion;
                ParamPackage paramPackage = this.paramPackage;
                paramPackage.setParam(AiRequest.PARAM_KEY_PROCESS_CALLBACK_NAME + iProcessCallback.name(), iProcessCallback);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                SDKLog.e(AiRequest.TAG, "setProcessCallback", r4);
            }
            return this;
        }

        public final <T extends AiRequest> T buildRequest(Class<T> cls) {
            Object obj;
            Intrinsics.checkNotNullParameter(cls, "clazz");
            try {
                Result.Companion companion = Result.Companion;
                Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                T newInstance = declaredConstructor.newInstance(new Object[0]);
                newInstance.getFramePackage().mergeParam(this.paramPackage);
                obj = Result.m99constructorimpl(newInstance);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                SDKLog.e(AiRequest.TAG, "Error creating instance of ".concat(cls.getName()), r0);
            }
            ResultKt.throwOnFailure(obj);
            Intrinsics.checkNotNullExpressionValue(obj, "getOrThrow(...)");
            return (T) ((AiRequest) obj);
        }

        public final ParamPackage getParamPackage() {
            return this.paramPackage;
        }

        public final RequestBuilder setAiSettings(AiSettings aiSettings) {
            Intrinsics.checkNotNullParameter(aiSettings, "aiSettings");
            Integer runningType = aiSettings.getRunningType();
            if (runningType != null) {
                this.paramPackage.setParam(AiRequest.PARAM_KEY_RUNNING_TYPE, Integer.valueOf(runningType.intValue()));
            }
            Integer runningId = aiSettings.getRunningId();
            if (runningId != null) {
                this.paramPackage.setParam(AiRequest.PARAM_KEY_RUNNING_ID, Integer.valueOf(runningId.intValue()));
            }
            Long survivalLifecycle = aiSettings.getSurvivalLifecycle();
            if (survivalLifecycle != null) {
                this.paramPackage.setParam(AiRequest.PARAM_KEY_SURVIVAL_LIFECYCLE, Long.valueOf(survivalLifecycle.longValue()));
            }
            Long runningMaximumMemory = aiSettings.getRunningMaximumMemory();
            if (runningMaximumMemory != null) {
                this.paramPackage.setParam(AiRequest.PARAM_KEY_RUNNING_MAXIMUM_MEMORY, Long.valueOf(runningMaximumMemory.longValue()));
            }
            Boolean userClick = aiSettings.getUserClick();
            if (userClick != null) {
                this.paramPackage.setParam(AiRequest.PARAM_KEY_USER_CLICK, Boolean.valueOf(userClick.booleanValue()));
            }
            Boolean appForeground = aiSettings.getAppForeground();
            if (appForeground != null) {
                this.paramPackage.setParam(AiRequest.PARAM_KEY_APP_FOREGROUND, Boolean.valueOf(appForeground.booleanValue()));
            }
            return this;
        }

        public final RequestBuilder setApiLevel(int i) {
            this.paramPackage.setParam(ParamsKt.PARAM_KEY_API_LEVEL, Integer.valueOf(i));
            return this;
        }

        public final RequestBuilder setClientMessenger(IAIMessenger iAIMessenger) {
            Object obj;
            Intrinsics.checkNotNullParameter(iAIMessenger, "messenger");
            try {
                Result.Companion companion = Result.Companion;
                this.paramPackage.setParam(ParamsKt.PARAM_KEY_CLIENT_MESSENGER, iAIMessenger);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                SDKLog.e(AiRequest.TAG, "setClientCallback", r3);
            }
            return this;
        }

        public final RequestBuilder setImagesUri(Map<String, ? extends Uri> map) {
            Unit unit;
            Intrinsics.checkNotNullParameter(map, "images");
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, ? extends Uri> entry : map.entrySet()) {
                String uri = ((Uri) entry.getValue()).toString();
                Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
                hashMap.put(entry.getKey(), uri);
            }
            String json = GsonUtilsKt.toJson(hashMap);
            if (json != null) {
                this.paramPackage.setParam(AiRequest.PARAM_KEY_IMAGES_URI, json);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                SDKLog.e(AiRequest.TAG, "setImagesUri failed");
            }
            return this;
        }

        public final RequestBuilder setInferenceCallback(IInferenceCallback iInferenceCallback) {
            Object obj;
            Intrinsics.checkNotNullParameter(iInferenceCallback, Constants.METHOD_CALLBACK);
            try {
                Result.Companion companion = Result.Companion;
                this.paramPackage.setParam(AiRequest.PARAM_KEY_CLIENT_INFERENCE_CALLBACK, iInferenceCallback);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                SDKLog.e(AiRequest.TAG, "setInferenceCallback", r3);
            }
            return this;
        }

        public final RequestBuilder setJsonResult(String str) {
            Intrinsics.checkNotNullParameter(str, "jsonResult");
            this.paramPackage.setParam("package::json_result", str);
            return this;
        }

        public final RequestBuilder setJsonSource(String str) {
            Intrinsics.checkNotNullParameter(str, "jsonSource");
            this.paramPackage.setParam("package::json_source", str);
            return this;
        }

        public final RequestBuilder setOapApi(String str) {
            Intrinsics.checkNotNullParameter(str, "oapApi");
            this.paramPackage.setParam("package::unit_name", str);
            return this;
        }

        public final RequestBuilder setOapId(int i) {
            this.paramPackage.setParam("package::detector_type", Integer.valueOf(i));
            return this;
        }

        public final RequestBuilder setPackageName(String str) {
            Intrinsics.checkNotNullParameter(str, "packageName");
            this.paramPackage.setParam(ParamsKt.PARAM_KEY_PACKAGE_NAME, str);
            return this;
        }

        public final RequestBuilder setPackageVersion(int i) {
            this.paramPackage.setParam(ParamsKt.PARAM_KEY_PACKAGE_VERSION, Integer.valueOf(i));
            return this;
        }

        public final RequestBuilder setRequestId(String str) {
            Intrinsics.checkNotNullParameter(str, "requestId");
            this.paramPackage.setParam(AiRequest.PARAM_KEY_REQUEST_ID, str);
            return this;
        }

        public final RequestBuilder setSdkVersion(int i) {
            this.paramPackage.setParam(ParamsKt.PARAM_KEY_SDK_VERSION, Integer.valueOf(i));
            return this;
        }

        public final RequestBuilder setSdkVersionName(String str) {
            Intrinsics.checkNotNullParameter(str, "sdkVersionName");
            this.paramPackage.setParam(ParamsKt.PARAM_KEY_SDK_VERSION_NAME, str);
            return this;
        }

        public final RequestBuilder setTextsUri(List<? extends Uri> list) {
            Unit unit;
            ArrayList a2 = k90.a(list, "texts");
            for (Uri uri : list) {
                String uri2 = uri.toString();
                Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
                a2.add(uri2);
            }
            String json = GsonUtilsKt.toJson(a2);
            if (json != null) {
                this.paramPackage.setParam(AiRequest.PARAM_KEY_TEXTS_URI, json);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                SDKLog.e(AiRequest.TAG, "setTextsUri failed");
            }
            return this;
        }

        public final RequestBuilder setTimeout(long j) {
            this.paramPackage.setParam(AiRequest.PARAM_KEY_TIMEOUT_TIME, Long.valueOf(j));
            return this;
        }
    }

    @JvmStatic
    public static final AiRequest build(Function1<? super RequestBuilder, Unit> function1) {
        return Companion.build(function1);
    }

    public final FramePackage getFramePackage() {
        return (FramePackage) this.framePackage$delegate.getValue();
    }
}
