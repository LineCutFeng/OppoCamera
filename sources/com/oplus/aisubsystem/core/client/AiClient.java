package com.oplus.aisubsystem.core.client;

import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import androidx.collection.ArrayMap;
import androidx.core.app.NotificationCompat;
import com.oplus.aisubsystem.core.client.AiClient$clientCallback$2;
import com.oplus.aisubsystem.core.client.AiClient$connectionCallback$2;
import com.oplus.aisubsystem.core.client.AiClient$inferenceCallback$2;
import com.oplus.aisubsystem.core.client.IAiClient;
import com.oplus.aisubsystem.sdk.common.tasks.TaskExecutors;
import com.oplus.aisubsystem.sdk.common.utils.SDKLog;
import com.oplus.aiunit.core.AIUnit;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.callback.ConnectionCallback;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.callback.IInferenceCallback;
import com.oplus.aiunit.core.callback.IProcessCallback;
import com.oplus.aiunit.core.data.ParamsKt;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.protocol.common.FrameTag;
import com.oplus.aiunit.core.service.IServiceManager;
import com.oplus.aiunit.core.utils.AIUtil;
import com.oplus.aiunit.vision.vp1;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 q2\u00020\u00012\u00020\u0002:\u0003pqrB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u001cH\u0002J\b\u00104\u001a\u000205H\u0002J\u0012\u00106\u001a\u0004\u0018\u00010\u001c2\u0006\u00107\u001a\u000208H\u0002J\u001c\u00106\u001a\u0004\u0018\u00010\u001c2\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u0010:\u001a\u000202H\u0002J\u0017\u0010;\u001a\u0002H<\"\b\b\u0000\u0010<*\u000208H\u0014¢\u0006\u0002\u0010=J\u0017\u0010>\u001a\u0002H?\"\b\b\u0000\u0010?*\u00020@H\u0014¢\u0006\u0002\u0010AJ\b\u0010B\u001a\u000202H\u0016J\u0014\u0010C\u001a\u0002052\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u0010D\u001a\u00020EH\u0002J\u0012\u0010F\u001a\u0004\u0018\u00010\u001e2\u0006\u0010G\u001a\u00020\u0006H\u0002J\u0014\u0010H\u001a\u00020I2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u0010J\u001a\u00020EH\u0016J\b\u0010K\u001a\u00020LH\u0016J\b\u0010M\u001a\u00020LH\u0016J;\u0010N\u001a\u000202\"\b\b\u0000\u0010<*\u000208\"\b\b\u0001\u0010?*\u00020@2\u0006\u00107\u001a\u0002H<2\u0006\u0010O\u001a\u0002H?2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u001c¢\u0006\u0002\u0010PJ\u0012\u0010N\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010Q\u001a\u000202H\u0002J\b\u0010R\u001a\u00020SH\u0016J\b\u0010T\u001a\u00020SH\u0016J\u0010\u0010U\u001a\u0002022\u0006\u00103\u001a\u00020\u001cH\u0002J \u0010V\u001a\u0002022\u0006\u00107\u001a\u0002082\u0006\u0010O\u001a\u00020@2\u0006\u00103\u001a\u00020\u001cH\u0014J \u0010W\u001a\u0002022\u0006\u00107\u001a\u0002082\u0006\u0010O\u001a\u00020@2\u0006\u00103\u001a\u00020\u001cH\u0014J\u0012\u0010X\u001a\u0002022\b\u0010Y\u001a\u0004\u0018\u00010IH\u0016J/\u0010Z\u001a\u00020L\"\b\b\u0000\u0010<*\u000208\"\b\b\u0001\u0010?*\u00020@2\u0006\u00107\u001a\u0002H<2\u0006\u0010O\u001a\u0002H?¢\u0006\u0002\u0010[J;\u0010Z\u001a\u00020L\"\b\b\u0000\u0010<*\u000208\"\b\b\u0001\u0010?*\u00020@2\u0006\u00107\u001a\u0002H<2\u0006\u0010O\u001a\u0002H?2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u001c¢\u0006\u0002\u0010\\J\u0012\u0010Z\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u001cH\u0015J\u0010\u0010]\u001a\u0002022\u0006\u00103\u001a\u00020\u001cH\u0002J\u0010\u0010^\u001a\u0002022\u0006\u0010_\u001a\u00020\u000bH\u0016J\u0012\u0010`\u001a\u0002022\b\u0010Y\u001a\u0004\u0018\u00010IH\u0016J\u0010\u0010a\u001a\u0002022\u0006\u0010G\u001a\u00020\u0006H\u0002J \u0010b\u001a\u0002022\u0006\u00107\u001a\u0002082\u0006\u0010O\u001a\u00020@2\u0006\u00103\u001a\u00020\u001cH\u0004J!\u0010c\u001a\u0004\u0018\u0001Hd\"\u0004\b\u0000\u0010d2\f\u0010e\u001a\b\u0012\u0004\u0012\u0002Hd0f¢\u0006\u0002\u0010gJ.\u0010h\u001a\u0004\u0018\u0001Hd\"\u0004\b\u0000\u0010d2\b\b\u0002\u0010i\u001a\u00020S2\f\u0010e\u001a\b\u0012\u0004\u0012\u0002Hd0jH\b¢\u0006\u0002\u0010kJ\u0010\u0010l\u001a\u0002022\u0006\u0010Y\u001a\u00020IH\u0002J\u0012\u0010m\u001a\u0002022\b\u0010Y\u001a\u0004\u0018\u00010IH\u0016J\u0012\u0010n\u001a\u0002022\b\u0010Y\u001a\u0004\u0018\u00010IH\u0016J\u0010\u0010o\u001a\u0002022\u0006\u0010_\u001a\u00020\u000bH\u0016R\u001b\u0010\n\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u0004X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001c0\u001bX\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b!\u0010\u000f\u001a\u0004\b\u001f\u0010 R\u000e\u0010\"\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020%X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020%X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010(\u001a\u00020)8BX\u0002¢\u0006\f\n\u0004\b,\u0010\u000f\u001a\u0004\b*\u0010+R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0014\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100¨\u0006s"}, d2 = {"Lcom/oplus/aisubsystem/core/client/AiClient;", "Lcom/oplus/aiunit/core/base/AIContext;", "Lcom/oplus/aisubsystem/core/client/IAiClient;", "ctx", "Landroid/content/Context;", "oapApi", "", BusinessConstants.AI_RECALL_RESOURCE_SETTINGS, "Lcom/oplus/aisubsystem/core/client/AiSettings;", "(Landroid/content/Context;Ljava/lang/String;Lcom/oplus/aisubsystem/core/client/AiSettings;)V", "clientCallback", "Lcom/oplus/aisubsystem/core/client/AiClientCallback;", "getClientCallback", "()Lcom/oplus/aisubsystem/core/client/AiClientCallback;", "clientCallback$delegate", "Lkotlin/Lazy;", "clientCallbackList", "", "connectionCallback", "Lcom/oplus/aiunit/core/callback/ConnectionCallback;", "getConnectionCallback", "()Lcom/oplus/aiunit/core/callback/ConnectionCallback;", "connectionCallback$delegate", "context", "getContext", "()Landroid/content/Context;", "framePackageMap", "", "Lcom/oplus/aiunit/core/FramePackage;", "inferenceCallback", "Lcom/oplus/aiunit/core/callback/IInferenceCallback;", "getInferenceCallback", "()Lcom/oplus/aiunit/core/callback/IInferenceCallback;", "inferenceCallback$delegate", "initLatch", "Ljava/util/concurrent/CountDownLatch;", "isConnected", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isStarted", "isStopped", "manager", "Lcom/oplus/aiunit/core/service/IServiceManager;", "getManager", "()Lcom/oplus/aiunit/core/service/IServiceManager;", "manager$delegate", "getOapApi", "()Ljava/lang/String;", "getSettings", "()Lcom/oplus/aisubsystem/core/client/AiSettings;", "addFramePackageCache", "", "framePackage", "applyConfigPackage", "Lcom/oplus/aiunit/core/ConfigPackage;", "applyFramePackage", "inputSlot", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "inputFramePackage", "clearFramePackageCache", "createInputSlot", "I", "()Lcom/oplus/aiunit/core/base/FrameInputSlot;", "createOutputSlot", "O", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "()Lcom/oplus/aiunit/core/base/FrameOutputSlot;", com.oplus.channel.client.data.Action.LIFE_CIRCLE_VALUE_DESTROY, "getClientConfigPackage", "getClientExtras", "Landroid/os/Bundle;", "getClientInferenceCallback", "requestId", "getClientParamPackage", "Lcom/oplus/aiunit/core/ParamPackage;", "getRunningInfo", "getRunningType", "", "getUnitState", "infer", "outputSlot", "(Lcom/oplus/aiunit/core/base/FrameInputSlot;Lcom/oplus/aiunit/core/base/FrameOutputSlot;Lcom/oplus/aiunit/core/FramePackage;)V", "initState", "isActive", "", "isSupported", "onInferenceCallback", "postProcess", "preProcess", "prepare", "paramPackage", "process", "(Lcom/oplus/aiunit/core/base/FrameInputSlot;Lcom/oplus/aiunit/core/base/FrameOutputSlot;)I", "(Lcom/oplus/aiunit/core/base/FrameInputSlot;Lcom/oplus/aiunit/core/base/FrameOutputSlot;Lcom/oplus/aiunit/core/FramePackage;)I", "processInner", "registerUnitStatus", Constants.METHOD_CALLBACK, "release", "removeFramePackageCache", "restoreFrameUnit", "runAction", "R", TrackHelper.KEY_ACTION_NAME, "Lcom/oplus/aisubsystem/core/client/AiClient$Action;", "(Lcom/oplus/aisubsystem/core/client/AiClient$Action;)Ljava/lang/Object;", "runConnectedAction", "throwFailure", "Lkotlin/Function0;", "(ZLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "setAiSettings", "start", com.oplus.channel.client.data.Action.LIFE_CIRCLE_VALUE_STOP, "unregisterUnitStatus", "Action", "Companion", "InferenceCallback", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiClient.kt\ncom/oplus/aisubsystem/core/client/AiClient\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SDKLog.kt\ncom/oplus/aisubsystem/sdk/common/utils/SDKLog\n+ 5 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,900:1\n807#1,15:901\n807#1,15:916\n807#1,15:931\n807#1,15:946\n807#1,15:961\n807#1,8:988\n815#1,7:1002\n807#1,8:1009\n815#1,7:1023\n807#1,8:1030\n815#1,7:1044\n807#1,8:1051\n815#1,7:1065\n807#1,8:1072\n815#1,7:1086\n17#2,6:976\n17#2,6:982\n17#2,6:996\n17#2,6:1017\n17#2,6:1038\n17#2,6:1059\n17#2,6:1080\n17#2,6:1109\n1855#3,2:1093\n1855#3,2:1095\n136#4,4:1097\n136#4,4:1101\n48#5,4:1105\n*S KotlinDebug\n*F\n+ 1 AiClient.kt\ncom/oplus/aisubsystem/core/client/AiClient\n*L\n187#1:901,15\n198#1:916,15\n210#1:931,15\n221#1:946,15\n232#1:961,15\n313#1:988,8\n313#1:1002,7\n327#1:1009,8\n327#1:1023,7\n349#1:1030,8\n349#1:1044,7\n391#1:1051,8\n391#1:1065,7\n422#1:1072,8\n422#1:1086,7\n265#1:976,6\n285#1:982,6\n315#1:996,6\n329#1:1017,6\n351#1:1038,6\n395#1:1059,6\n425#1:1080,6\n835#1:1109,6\n562#1:1093,2\n637#1:1095,2\n663#1:1097,4\n671#1:1101,4\n682#1:1105,4\n*E\n"})
/* loaded from: classes6.dex */
public abstract class AiClient extends AIContext implements IAiClient {
    public static final Companion Companion = new Companion(null);
    private static final String FRAME_TYPE_INPUT;
    private static final String FRAME_TYPE_OUTPUT;
    private static final long MAX_AWAIT_TIME;
    private static final String PARAM_KEY_FRAME_TAG_GROUP;
    private static final String PARAM_KEY_JSON_RESULT;
    private static final String PARAM_KEY_JSON_SOURCE;
    private static final String PARAM_KEY_PROCESS_CANCELLING;
    private static final String PARAM_KEY_STATISTICS;
    private static final String PROCESS_CANCEL_CALLBACK;
    private static final String TAG;
    private final Lazy clientCallback$delegate;
    private final List<AiClientCallback> clientCallbackList;
    private final Lazy connectionCallback$delegate;
    private final Context context;
    private final Map<String, FramePackage> framePackageMap;
    private final Lazy inferenceCallback$delegate;
    private CountDownLatch initLatch;
    private final AtomicBoolean isConnected;
    private final AtomicBoolean isStarted;
    private final AtomicBoolean isStopped;
    private final Lazy manager$delegate;
    private final String oapApi;
    private final AiSettings settings;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001f\u0010\u0003\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ\r\u0010\t\u001a\u00028\u0000H&¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aisubsystem/core/client/AiClient$Action;", "R", "", "failure", "code", "Lcom/oplus/aiunit/core/protocol/common/ErrorCode;", NotificationCompat.CATEGORY_MESSAGE, "", "(Lcom/oplus/aiunit/core/protocol/common/ErrorCode;Ljava/lang/String;)Ljava/lang/Object;", "run", "()Ljava/lang/Object;", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public interface Action<R> {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class DefaultImpls {
            public static <R> R failure(Action<R> action, ErrorCode errorCode, String str) {
                Intrinsics.checkNotNullParameter(errorCode, "code");
                Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
                return null;
            }
        }

        R failure(ErrorCode errorCode, String str);

        R run();
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/oplus/aisubsystem/core/client/AiClient$Companion;", "", "()V", "FRAME_TYPE_INPUT", "", "FRAME_TYPE_OUTPUT", "MAX_AWAIT_TIME", "", "PARAM_KEY_FRAME_TAG_GROUP", "PARAM_KEY_JSON_RESULT", "PARAM_KEY_JSON_SOURCE", "PARAM_KEY_PROCESS_CANCELLING", "PARAM_KEY_STATISTICS", "PROCESS_CANCEL_CALLBACK", "TAG", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b¦\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u001a\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/oplus/aisubsystem/core/client/AiClient$InferenceCallback;", "Lcom/oplus/aiunit/core/callback/IInferenceCallback$Stub;", "inputSlot", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "outputSlot", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "(Lcom/oplus/aisubsystem/core/client/AiClient;Lcom/oplus/aiunit/core/base/FrameInputSlot;Lcom/oplus/aiunit/core/base/FrameOutputSlot;)V", "onInferenceCallback", "", "framePackage", "Lcom/oplus/aiunit/core/FramePackage;", "onInferenceFailure", "errCode", "", NotificationCompat.CATEGORY_MESSAGE, "", "onInferenceSuccess", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public abstract class InferenceCallback extends IInferenceCallback.Stub {
        private final FrameInputSlot inputSlot;
        private final FrameOutputSlot outputSlot;
        final /* synthetic */ AiClient this$0;

        public InferenceCallback(AiClient aiClient, FrameInputSlot frameInputSlot, FrameOutputSlot frameOutputSlot) {
            Intrinsics.checkNotNullParameter(frameInputSlot, "inputSlot");
            Intrinsics.checkNotNullParameter(frameOutputSlot, "outputSlot");
            this.this$0 = aiClient;
            this.inputSlot = frameInputSlot;
            this.outputSlot = frameOutputSlot;
        }

        @Override // com.oplus.aiunit.core.callback.IInferenceCallback
        public final void onInferenceCallback(FramePackage framePackage) {
            Unit unit;
            if (framePackage != null) {
                AiClient aiClient = this.this$0;
                aiClient.restoreFrameUnit(this.inputSlot, this.outputSlot, framePackage);
                aiClient.postProcess(this.inputSlot, this.outputSlot, framePackage);
                int intErrorCode = framePackage.getIntErrorCode();
                if (intErrorCode == ErrorCode.kErrorNone.value()) {
                    onInferenceSuccess(this.outputSlot);
                } else {
                    onInferenceFailure(intErrorCode, framePackage.getErrorMessage());
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                onInferenceFailure(ErrorCode.kErrorProcessFail.value(), "framePackage is null");
            }
        }

        public abstract void onInferenceFailure(int i, String str);

        public abstract void onInferenceSuccess(FrameOutputSlot frameOutputSlot);
    }

    public AiClient(Context context, String str, AiSettings aiSettings) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter(str, "oapApi");
        Intrinsics.checkNotNullParameter(aiSettings, BusinessConstants.AI_RECALL_RESOURCE_SETTINGS);
        this.oapApi = str;
        this.settings = aiSettings;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
        this.initLatch = new CountDownLatch(1);
        this.isConnected = new AtomicBoolean(false);
        this.isStarted = new AtomicBoolean(false);
        this.isStopped = new AtomicBoolean(false);
        this.framePackageMap = new ArrayMap();
        this.clientCallbackList = new CopyOnWriteArrayList();
        this.manager$delegate = LazyKt.lazy(AiClient$manager$2.INSTANCE);
        this.connectionCallback$delegate = LazyKt.lazy(new Function0<AiClient$connectionCallback$2.AnonymousClass1>(this) { // from class: com.oplus.aisubsystem.core.client.AiClient$connectionCallback$2
            final /* synthetic */ AiClient this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                final AiClient aiClient = this.this$0;
                return new ConnectionCallback() { // from class: com.oplus.aisubsystem.core.client.AiClient$connectionCallback$2.1
                    @Override // com.oplus.aiunit.core.callback.ConnectionCallback
                    public void onServiceConnect() {
                        SDKLog.i("AiClient", "onServiceConnect");
                        AiClient.access$isConnected$p(aiClient).set(true);
                        CountDownLatch access$getInitLatch$p = AiClient.access$getInitLatch$p(aiClient);
                        AiClient aiClient2 = aiClient;
                        synchronized (access$getInitLatch$p) {
                            AiClient.access$getInitLatch$p(aiClient2).countDown();
                            Unit unit = Unit.INSTANCE;
                        }
                    }

                    @Override // com.oplus.aiunit.core.callback.ConnectionCallback
                    public void onServiceConnectFailed(int i) {
                        SDKLog.w("AiClient", "onServiceConnectFailed: err = " + i);
                        AiClient.access$isConnected$p(aiClient).set(false);
                        AiClient.access$isStarted$p(aiClient).set(false);
                        CountDownLatch access$getInitLatch$p = AiClient.access$getInitLatch$p(aiClient);
                        AiClient aiClient2 = aiClient;
                        synchronized (access$getInitLatch$p) {
                            AiClient.access$getInitLatch$p(aiClient2).countDown();
                            Unit unit = Unit.INSTANCE;
                        }
                        AiClient.access$clearFramePackageCache(aiClient);
                    }

                    @Override // com.oplus.aiunit.core.callback.ConnectionCallback
                    public void onServiceDisconnect() {
                        SDKLog.i("AiClient", "onServiceDisconnect");
                        AiClient.access$isConnected$p(aiClient).set(false);
                        AiClient.access$isStarted$p(aiClient).set(false);
                        CountDownLatch access$getInitLatch$p = AiClient.access$getInitLatch$p(aiClient);
                        AiClient aiClient2 = aiClient;
                        synchronized (access$getInitLatch$p) {
                            AiClient.access$getInitLatch$p(aiClient2).countDown();
                            Unit unit = Unit.INSTANCE;
                        }
                        AiClient.access$clearFramePackageCache(aiClient);
                    }
                };
            }
        });
        this.clientCallback$delegate = LazyKt.lazy(new Function0<AiClient$clientCallback$2.AnonymousClass1>(this) { // from class: com.oplus.aisubsystem.core.client.AiClient$clientCallback$2
            final /* synthetic */ AiClient this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                String oapApi = this.this$0.getOapApi();
                final AiClient aiClient = this.this$0;
                return new AiClientCallback(oapApi) { // from class: com.oplus.aisubsystem.core.client.AiClient$clientCallback$2.1
                    @Override // com.oplus.aisubsystem.core.client.AiClientCallback
                    public void onDestroy() {
                        AiClient.access$isStarted$p(aiClient).set(false);
                        aiClient.destroyConfigPackage();
                        AiClient.access$clearFramePackageCache(aiClient);
                        SDKLog.i("AiClient", "onDestroy: oap api = " + aiClient.getOapApi());
                        for (AiClientCallback aiClientCallback : AiClient.access$getClientCallbackList$p(aiClient)) {
                            aiClientCallback.onDestroy();
                        }
                    }

                    @Override // com.oplus.aisubsystem.core.client.AiClientCallback
                    public void onFailure(int i, String str2) {
                        AiClient.access$isStarted$p(aiClient).set(false);
                        aiClient.destroyConfigPackage();
                        SDKLog.e("AiClient", "onFailure: oap api = " + aiClient.getOapApi() + ", err = " + i + ", msg = " + str2);
                        HashMap hashMap = new HashMap();
                        Map access$getFramePackageMap$p = AiClient.access$getFramePackageMap$p(aiClient);
                        AiClient aiClient2 = aiClient;
                        synchronized (access$getFramePackageMap$p) {
                            hashMap.putAll(AiClient.access$getFramePackageMap$p(aiClient2));
                            Unit unit = Unit.INSTANCE;
                        }
                        SDKLog.i("AiClient", "onFailure: allFramePackageMap size = " + hashMap.size());
                        AiClient aiClient3 = aiClient;
                        for (Map.Entry entry : hashMap.entrySet()) {
                            FramePackage framePackage = (FramePackage) entry.getValue();
                            framePackage.setIntErrorCode(i);
                            if (str2 != null) {
                                framePackage.setErrorMessage(str2);
                            }
                            AiClient.access$onInferenceCallback(aiClient3, framePackage);
                        }
                        for (AiClientCallback aiClientCallback : AiClient.access$getClientCallbackList$p(aiClient)) {
                            aiClientCallback.onFailure(i, str2);
                        }
                    }

                    @Override // com.oplus.aisubsystem.core.client.AiClientCallback
                    public void onStart() {
                        AiClient.access$isStarted$p(aiClient).set(true);
                        SDKLog.i("AiClient", "onStart: oap api = " + aiClient.getOapApi());
                        for (AiClientCallback aiClientCallback : AiClient.access$getClientCallbackList$p(aiClient)) {
                            aiClientCallback.onStart();
                        }
                    }

                    @Override // com.oplus.aisubsystem.core.client.AiClientCallback
                    public void onStop() {
                        AiClient.access$isStarted$p(aiClient).set(false);
                        aiClient.destroyConfigPackage();
                        AiClient.access$clearFramePackageCache(aiClient);
                        SDKLog.i("AiClient", "onStop: oap api = " + aiClient.getOapApi());
                        for (AiClientCallback aiClientCallback : AiClient.access$getClientCallbackList$p(aiClient)) {
                            aiClientCallback.onStop();
                        }
                    }
                };
            }
        });
        this.inferenceCallback$delegate = LazyKt.lazy(new Function0<AiClient$inferenceCallback$2.AnonymousClass1>(this) { // from class: com.oplus.aisubsystem.core.client.AiClient$inferenceCallback$2
            final /* synthetic */ AiClient this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                final AiClient aiClient = this.this$0;
                return new IInferenceCallback.Stub() { // from class: com.oplus.aisubsystem.core.client.AiClient$inferenceCallback$2.1
                    @Override // com.oplus.aiunit.core.callback.IInferenceCallback
                    public void onInferenceCallback(FramePackage framePackage) {
                        SDKLog.i("AiClient", "onInferenceCallback: oap api = " + aiClient.getOapApi());
                        if (framePackage != null) {
                            AiClient.access$onInferenceCallback(aiClient, framePackage);
                        }
                    }
                };
            }
        });
    }

    private final void addFramePackageCache(FramePackage framePackage) {
        boolean z;
        String paramStr = framePackage.getParamPackage().getParamStr(AiRequest.PARAM_KEY_REQUEST_ID);
        if (paramStr == null || StringsKt.isBlank(paramStr)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            paramStr = String.valueOf(framePackage.hashCode());
            framePackage.getParamPackage().setParam(AiRequest.PARAM_KEY_REQUEST_ID, paramStr);
        }
        synchronized (this.framePackageMap) {
            Map<String, FramePackage> map = this.framePackageMap;
            Intrinsics.checkNotNullExpressionValue(paramStr, "element");
            map.put(paramStr, framePackage);
            SDKLog.i(TAG, "addFramePackageCache: framePackageMap size = " + this.framePackageMap.size());
            Unit unit = Unit.INSTANCE;
        }
    }

    private final ConfigPackage applyConfigPackage() {
        ConfigPackage configPackage = getConfigPackage();
        if (configPackage != null) {
            return configPackage;
        }
        ConfigPackage createConfigPackage = createConfigPackage();
        createConfigPackage.getParamPackage().setParam(ParamsKt.PARAM_KEY_PACKAGE_NAME, this.context.getPackageName());
        createConfigPackage.getParamPackage().setParam(ParamsKt.PARAM_KEY_PACKAGE_VERSION, Integer.valueOf(AIUtil.getMyAppVersion(this.context)));
        createConfigPackage.getParamPackage().setParam(ParamsKt.PARAM_KEY_SDK_VERSION, Integer.valueOf(AIProtocol.getClientProtocol()));
        createConfigPackage.getParamPackage().setParam(ParamsKt.PARAM_KEY_SDK_VERSION_NAME, AIProtocol.INSTANCE.getSdkName());
        Intrinsics.checkNotNullExpressionValue(createConfigPackage, "apply(...)");
        return createConfigPackage;
    }

    private final FramePackage applyFramePackage(FrameInputSlot frameInputSlot) {
        frameInputSlot.setProcessCallback(new IProcessCallback.Stub(this) { // from class: com.oplus.aisubsystem.core.client.AiClient$applyFramePackage$2
            final /* synthetic */ AiClient this$0;

            {
                this.this$0 = r1;
            }

            @Override // com.oplus.aiunit.core.callback.IProcessCallback
            public String name() {
                return "process_cancel_callback";
            }

            /* JADX WARN: Type inference failed for: r2v3, types: [int, boolean] */
            /* JADX WARNING: Unknown variable types count: 1 */
            @Override // com.oplus.aiunit.core.callback.IProcessCallback
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public int onCallback(com.oplus.aiunit.core.ParamPackage r3) {
                /*
                    r2 = this;
                    com.oplus.aisubsystem.core.client.AiClient r2 = r2.this$0
                    java.util.concurrent.atomic.AtomicBoolean r2 = com.oplus.aisubsystem.core.client.AiClient.access$isStopped$p(r2)
                    boolean r2 = r2.get()
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "process cancelling: "
                    r0.<init>(r1)
                    r0.append(r2)
                    java.lang.String r0 = r0.toString()
                    java.lang.String r1 = "AiClient"
                    com.oplus.aisubsystem.sdk.common.utils.SDKLog.i(r1, r0)
                    if (r3 == 0) goto L_0x0028
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                    java.lang.String r0 = "package::process_cancelling"
                    r3.setParam(r0, r2)
                L_0x0028:
                    r2 = 0
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aisubsystem.core.client.AiClient$applyFramePackage$2.onCallback(com.oplus.aiunit.core.ParamPackage):int");
            }
        });
        if (frameInputSlot.getErrorCode() != ErrorCode.kErrorNone) {
            SDKLog.e(TAG, "some error occurs at input slot, with code " + frameInputSlot.getErrorCode());
            return null;
        }
        FramePackage applyFramePackage = applyFramePackage();
        if (applyFramePackage != null) {
            applyFramePackage.mergeParam(frameInputSlot.getCustomParam());
            applyFramePackage.mergeParam(getClientParamPackage(applyFramePackage));
        }
        return applyFramePackage;
    }

    public final void clearFramePackageCache() {
        synchronized (this.framePackageMap) {
            this.framePackageMap.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final AiClientCallback getClientCallback() {
        return (AiClientCallback) this.clientCallback$delegate.getValue();
    }

    private final ConfigPackage getClientConfigPackage(FramePackage framePackage) {
        IAIMessenger iAIMessenger;
        ParamPackage paramPackage;
        ConfigPackage applyConfigPackage = applyConfigPackage();
        if (framePackage == null || (paramPackage = framePackage.getParamPackage()) == null) {
            iAIMessenger = null;
        } else {
            iAIMessenger = (IAIMessenger) paramPackage.getParamCallbackDirectly(ParamsKt.PARAM_KEY_CLIENT_MESSENGER);
        }
        if (iAIMessenger != null) {
            applyConfigPackage.getParamPackage().setParam(ParamsKt.PARAM_KEY_CLIENT_MESSENGER, iAIMessenger);
        }
        return applyConfigPackage;
    }

    public static /* synthetic */ ConfigPackage getClientConfigPackage$default(AiClient aiClient, FramePackage framePackage, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                framePackage = null;
            }
            return aiClient.getClientConfigPackage(framePackage);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getClientConfigPackage");
    }

    private final Bundle getClientExtras() {
        return AIProtocol.getExtras(this.context);
    }

    public final IInferenceCallback getClientInferenceCallback(String str) {
        ParamPackage paramPackage;
        synchronized (this.framePackageMap) {
            FramePackage framePackage = this.framePackageMap.get(str);
            if (framePackage != null) {
                paramPackage = framePackage.getParamPackage();
            } else {
                paramPackage = null;
            }
            Unit unit = Unit.INSTANCE;
        }
        if (paramPackage != null) {
            return (IInferenceCallback) paramPackage.getParamCallbackDirectly(AiRequest.PARAM_KEY_CLIENT_INFERENCE_CALLBACK);
        }
        return null;
    }

    private final ParamPackage getClientParamPackage(FramePackage framePackage) {
        ParamPackage paramPackage = new ParamPackage();
        ConfigPackage clientConfigPackage = getClientConfigPackage(framePackage);
        paramPackage.mergeParam(clientConfigPackage.getParamPackage());
        paramPackage.setParam(ParamsKt.PARAM_KEY_PACKAGE_NAME, this.context.getPackageName());
        paramPackage.setParam(ParamsKt.PARAM_KEY_PACKAGE_VERSION, Integer.valueOf(AIUtil.getMyAppVersion(this.context)));
        paramPackage.setParam(ParamsKt.PARAM_KEY_SDK_VERSION, Integer.valueOf(AIProtocol.getClientProtocol()));
        paramPackage.setParam(ParamsKt.PARAM_KEY_SDK_VERSION_NAME, AIProtocol.INSTANCE.getSdkName());
        paramPackage.setParam(ParamsKt.PARAM_KEY_DETECTOR_EXTRAS, getClientExtras());
        paramPackage.setParam("package::unit_name", this.oapApi);
        paramPackage.setParam(ParamsKt.PARAM_KEY_CLIENT_PID, Integer.valueOf(Process.myPid()));
        paramPackage.setParam(ParamsKt.PARAM_KEY_CLIENT_UID, Integer.valueOf(Process.myUid()));
        paramPackage.setParam(ParamsKt.PARAM_KEY_CLIENT_PACKAGE_NAME, this.context.getPackageName());
        paramPackage.setParam(ParamsKt.PARAM_INIT_START_TIME, Long.valueOf(System.currentTimeMillis()));
        paramPackage.setParam(ParamsKt.PARAM_KEY_UNIT_LISTENER, getClientCallback());
        paramPackage.setParamParcelable(ParamsKt.PARAM_KEY_CONFIG_PACKAGE, clientConfigPackage);
        return paramPackage;
    }

    public static /* synthetic */ ParamPackage getClientParamPackage$default(AiClient aiClient, FramePackage framePackage, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                framePackage = null;
            }
            return aiClient.getClientParamPackage(framePackage);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getClientParamPackage");
    }

    private final ConnectionCallback getConnectionCallback() {
        return (ConnectionCallback) this.connectionCallback$delegate.getValue();
    }

    private final IInferenceCallback getInferenceCallback() {
        return (IInferenceCallback) this.inferenceCallback$delegate.getValue();
    }

    private final IServiceManager getManager() {
        return (IServiceManager) this.manager$delegate.getValue();
    }

    public static /* synthetic */ void infer$default(AiClient aiClient, FrameInputSlot frameInputSlot, FrameOutputSlot frameOutputSlot, FramePackage framePackage, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                framePackage = null;
            }
            aiClient.infer(frameInputSlot, frameOutputSlot, framePackage);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: infer");
    }

    public final synchronized void initState() {
        if (!this.isConnected.get()) {
            synchronized (this.initLatch) {
                if (this.initLatch.getCount() <= 0) {
                    this.initLatch = new CountDownLatch(1);
                }
                Unit unit = Unit.INSTANCE;
            }
            AIUnit.Companion.init(this.context, getConnectionCallback(), SDKLog.INSTANCE.getDebugMode());
            Result.Companion companion = Result.Companion;
            Throwable r0 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Boolean.valueOf(this.initLatch.await(3000, TimeUnit.MILLISECONDS))));
            if (r0 != null) {
                SDKLog.e(TAG, "initState: connect wait exception: " + r0);
            }
        }
        SDKLog.i(TAG, "initState: isConnected = " + this.isConnected);
    }

    public final void onInferenceCallback(FramePackage framePackage) {
        String paramStr = framePackage.getParamPackage().getParamStr(AiRequest.PARAM_KEY_REQUEST_ID);
        Job unused = BuildersKt__Builders_commonKt.launch$default(TaskExecutors.Companion.getInstance().getCoroutineScope(), new CoroutineExceptionHandler(CoroutineExceptionHandler.Key, this, paramStr) { // from class: com.oplus.aisubsystem.core.client.AiClient$onInferenceCallback$$inlined$CoroutineExceptionHandler$1
            final /* synthetic */ String $requestId$inlined;
            final /* synthetic */ AiClient this$0;

            {
                this.this$0 = r2;
                this.$requestId$inlined = r3;
            }

            @Override // kotlinx.coroutines.CoroutineExceptionHandler
            public void handleException(CoroutineContext coroutineContext, Throwable th) {
                SDKLog.e("AiClient", "onInferenceCallback", th);
                AiClient aiClient = this.this$0;
                Intrinsics.checkNotNull(this.$requestId$inlined);
                AiClient.access$removeFramePackageCache(aiClient, this.$requestId$inlined);
            }
        }, null, new AiClient$onInferenceCallback$2(this, paramStr, framePackage, null), 2, null);
    }

    public static /* synthetic */ int process$default(AiClient aiClient, FrameInputSlot frameInputSlot, FrameOutputSlot frameOutputSlot, FramePackage framePackage, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                framePackage = null;
            }
            return aiClient.process(frameInputSlot, frameOutputSlot, framePackage);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: process");
    }

    private final void processInner(FramePackage framePackage) {
        ErrorCode errorCode = framePackage.getErrorCode();
        ErrorCode errorCode2 = ErrorCode.kErrorNone;
        if (errorCode != errorCode2) {
            SDKLog.e(TAG, "processInner: existing error occurred already, code = " + framePackage.getErrorCode());
            return;
        }
        try {
            this.isStopped.set(false);
            int process = getManager().process(framePackage);
            if (process != errorCode2.value() && framePackage.getParamInt(ParamsKt.PARAM_KEY_PROCESS_RETRY) == 1) {
                SDKLog.i(TAG, "processInner: need to retry process, code = " + process);
                process = getManager().process(framePackage);
            }
            SDKLog.i(TAG, "processInner: code = " + process);
        } catch (RemoteException e) {
            SDKLog.e(TAG, "processInner: remote dead = " + e);
            framePackage.setErrorCode(ErrorCode.kErrorRemoteDead);
        }
    }

    public final void removeFramePackageCache(String str) {
        synchronized (this.framePackageMap) {
            this.framePackageMap.remove(str);
        }
    }

    private final <R> R runConnectedAction(boolean z, Function0<? extends R> function0) {
        R r;
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            initState();
            if (!this.isConnected.get()) {
                SDKLog.w(TAG, "runAction failed: service not connected!");
                obj = null;
            } else {
                obj = function0.invoke();
            }
            r = (R) Result.m99constructorimpl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            r = (R) Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(r);
        if (r5 != null) {
            SDKLog.e(TAG, "runAction failed with exception: ", r5);
        }
        if (z) {
            ResultKt.throwOnFailure(r);
        } else if (Result.m105isFailureimpl(r)) {
            return null;
        }
        return r;
    }

    public static /* synthetic */ Object runConnectedAction$default(AiClient aiClient, boolean z, Function0 function0, int i, Object obj) {
        Object obj2;
        Object obj3;
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            try {
                Result.Companion companion = Result.Companion;
                aiClient.initState();
                if (!aiClient.isConnected.get()) {
                    SDKLog.w(TAG, "runAction failed: service not connected!");
                    obj3 = null;
                } else {
                    obj3 = function0.invoke();
                }
                obj2 = Result.m99constructorimpl(obj3);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj2);
            if (r3 != null) {
                SDKLog.e(TAG, "runAction failed with exception: ", r3);
            }
            if (z) {
                ResultKt.throwOnFailure(obj2);
            } else if (Result.m105isFailureimpl(obj2)) {
                return null;
            }
            return obj2;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: runConnectedAction");
    }

    private final void setAiSettings(ParamPackage paramPackage) {
        Integer runningType = getSettings().getRunningType();
        if (runningType != null) {
            paramPackage.setParam(AiRequest.PARAM_KEY_RUNNING_TYPE, Integer.valueOf(runningType.intValue()));
        }
        Integer runningId = getSettings().getRunningId();
        if (runningId != null) {
            paramPackage.setParam(AiRequest.PARAM_KEY_RUNNING_ID, Integer.valueOf(runningId.intValue()));
        }
    }

    public <I extends FrameInputSlot> I createInputSlot() {
        return (I) new FrameInputSlot(this);
    }

    public <O extends FrameOutputSlot> O createOutputSlot() {
        return (O) new FrameOutputSlot(this);
    }

    @Override // com.oplus.aisubsystem.core.client.IAiClient
    public void destroy() {
        SDKLog.i(TAG, "destroy: " + this.oapApi);
        if (!this.isStopped.get()) {
            IAiClient.DefaultImpls.stop$default(this, null, 1, null);
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getOapApi() {
        return this.oapApi;
    }

    @Override // com.oplus.aisubsystem.core.client.IAiClient
    public Bundle getRunningInfo() {
        Object obj;
        Bundle bundle;
        checkMainThread();
        Bundle bundle2 = null;
        try {
            Result.Companion companion = Result.Companion;
            initState();
            if (!this.isConnected.get()) {
                SDKLog.w(TAG, "runAction failed: service not connected!");
                bundle = null;
            } else {
                SDKLog.d(TAG, "getRunningInfo: runAction for " + this.oapApi);
                bundle = AIUnit.Companion.getUnstableRunningInfo$default(AIUnit.Companion, this.context, this.oapApi, null, 4, null);
            }
            obj = Result.m99constructorimpl(bundle);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            SDKLog.e(TAG, "runAction failed with exception: ", r1);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bundle2 = obj;
        }
        Bundle bundle3 = bundle2;
        if (bundle3 == null) {
            return new Bundle();
        }
        return bundle3;
    }

    @Override // com.oplus.aisubsystem.core.client.IAiClient
    public int getRunningType() {
        Object obj;
        Integer num;
        checkMainThread();
        Integer num2 = null;
        try {
            Result.Companion companion = Result.Companion;
            initState();
            if (!this.isConnected.get()) {
                SDKLog.w(TAG, "runAction failed: service not connected!");
                num = null;
            } else {
                SDKLog.d(TAG, "getRunningType: runAction for " + this.oapApi);
                num = Integer.valueOf(AIUnit.Companion.getUnstableRunningInfo$default(AIUnit.Companion, this.context, this.oapApi, null, 4, null).getInt(ParamsKt.PARAM_KEY_DETECT_DATA_RUN_TYPE));
            }
            obj = Result.m99constructorimpl(num);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            SDKLog.e(TAG, "runAction failed with exception: ", r1);
        }
        if (!Result.m105isFailureimpl(obj)) {
            num2 = obj;
        }
        Integer num3 = num2;
        if (num3 != null) {
            return num3.intValue();
        }
        return -1;
    }

    public AiSettings getSettings() {
        return this.settings;
    }

    @Override // com.oplus.aisubsystem.core.client.IAiClient
    public int getUnitState() {
        Object obj;
        Integer num;
        checkMainThread();
        Integer num2 = null;
        try {
            Result.Companion companion = Result.Companion;
            initState();
            if (!this.isConnected.get()) {
                SDKLog.w(TAG, "runAction failed: service not connected!");
                num = null;
            } else {
                SDKLog.d(TAG, "getUnitState: runAction for " + this.oapApi);
                num = Integer.valueOf(AIUnit.Companion.getUnitState(this.context, this.oapApi, getClientExtras()));
            }
            obj = Result.m99constructorimpl(num);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            SDKLog.e(TAG, "runAction failed with exception: ", r1);
        }
        if (!Result.m105isFailureimpl(obj)) {
            num2 = obj;
        }
        Integer num3 = num2;
        if (num3 != null) {
            return num3.intValue();
        }
        return 0;
    }

    @Override // com.oplus.aisubsystem.core.client.IAiClient
    public void infer(FramePackage framePackage) {
        Object obj;
        Unit unit;
        checkMainThread();
        try {
            Result.Companion companion = Result.Companion;
            initState();
            if (!this.isConnected.get()) {
                SDKLog.w(TAG, "runAction failed: service not connected!");
                unit = null;
            } else {
                SDKLog.d(TAG, "infer: runAction for " + this.oapApi);
                long currentTimeMillis = System.currentTimeMillis();
                if (framePackage != null) {
                    framePackage.getParamPackage().mergeParam(getClientParamPackage(framePackage));
                    framePackage.getParamPackage().setParam(ParamsKt.PARAM_KEY_INFERENCE_CALLBACK, getInferenceCallback());
                    addFramePackageCache(framePackage);
                    SDKLog.d(TAG, "infer: ParamPackage extra param = " + framePackage.getParamPackage().getParamExtra());
                    getManager().infer(framePackage);
                }
                SDKLog.i(TAG, "infer: costTime = " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 != null) {
            SDKLog.e(TAG, "runAction failed with exception: ", r9);
        }
        Result.m105isFailureimpl(obj);
    }

    @Override // com.oplus.aisubsystem.core.client.IAiClient
    public boolean isActive() {
        Object obj;
        Boolean bool;
        checkMainThread();
        Boolean bool2 = null;
        try {
            Result.Companion companion = Result.Companion;
            initState();
            if (!this.isConnected.get()) {
                SDKLog.w(TAG, "runAction failed: service not connected!");
                bool = null;
            } else {
                SDKLog.d(TAG, "isActive: runAction for " + this.oapApi);
                bool = Boolean.valueOf(getManager().isActive(getClientParamPackage$default(this, null, 1, null)));
            }
            obj = Result.m99constructorimpl(bool);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            SDKLog.e(TAG, "runAction failed with exception: ", r1);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bool2 = obj;
        }
        Boolean bool3 = bool2;
        if (bool3 != null) {
            return bool3.booleanValue();
        }
        return false;
    }

    @Override // com.oplus.aisubsystem.core.client.IAiClient
    public boolean isSupported() {
        Object obj;
        Boolean bool;
        checkMainThread();
        Boolean bool2 = null;
        try {
            Result.Companion companion = Result.Companion;
            initState();
            if (!this.isConnected.get()) {
                SDKLog.w(TAG, "runAction failed: service not connected!");
                bool = null;
            } else {
                SDKLog.d(TAG, "isSupported: runAction for " + this.oapApi);
                bool = Boolean.valueOf(AIUnit.Companion.isDetectSupported(this.context, this.oapApi, getClientExtras()));
            }
            obj = Result.m99constructorimpl(bool);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            SDKLog.e(TAG, "runAction failed with exception: ", r1);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bool2 = obj;
        }
        Boolean bool3 = bool2;
        if (bool3 != null) {
            return bool3.booleanValue();
        }
        return false;
    }

    public void postProcess(FrameInputSlot frameInputSlot, FrameOutputSlot frameOutputSlot, FramePackage framePackage) {
        String str;
        Intrinsics.checkNotNullParameter(frameInputSlot, "inputSlot");
        Intrinsics.checkNotNullParameter(frameOutputSlot, "outputSlot");
        Intrinsics.checkNotNullParameter(framePackage, "framePackage");
        SDKLog.i(TAG, "postProcess: " + this.oapApi);
        SDKLog.i(TAG, "postProcess: read some data from share memory = " + framePackage.readInOutBigDataFromShareMemory());
        framePackage.clearJsonMemory();
        frameOutputSlot.setFramePackage(framePackage);
        frameOutputSlot.setJsonResult(framePackage.getParamStr("package::json_result"));
        frameOutputSlot.setStatistics(framePackage.getParamStr(PARAM_KEY_STATISTICS));
        try {
            frameOutputSlot.clearBitmaps();
            Map<Integer, FrameTag> outputTags = FrameTag.getOutputTags(framePackage.getParamStr(PARAM_KEY_FRAME_TAG_GROUP));
            int frameListSize = frameOutputSlot.getFrameListSize();
            for (int i = 0; i < frameListSize; i++) {
                FrameTag frameTag = outputTags.get(Integer.valueOf(i));
                if (frameTag == null) {
                    str = "postProcess: invalid frame tag for " + i;
                } else {
                    FrameUnit frameUnit = frameOutputSlot.getFrameUnit(i);
                    if (frameUnit == null) {
                        str = "postProcess: invalid src unit after process";
                    } else {
                        List<FrameTag.FrameFragment> fragments = frameTag.getFragments();
                        Intrinsics.checkNotNull(fragments);
                        if (!fragments.isEmpty()) {
                            for (FrameTag.FrameFragment frameFragment : fragments) {
                                frameOutputSlot.convertBitmap(new FrameUnit(frameUnit, frameFragment));
                            }
                        } else {
                            Integer num = frameTag.packageOrder;
                            Intrinsics.checkNotNullExpressionValue(num, "packageOrder");
                            FrameUnit frameUnit2 = framePackage.getFrameUnit(num.intValue());
                            if (frameUnit2 == null) {
                                SDKLog.e(TAG, "postProcess: invalid dest unit after process");
                            } else {
                                frameUnit.move(frameUnit2);
                                frameOutputSlot.convertBitmap(frameUnit);
                            }
                        }
                    }
                }
                SDKLog.e(TAG, str);
                break;
            }
        } finally {
            frameInputSlot.cleanAutoFrameUnit();
            frameOutputSlot.cleanAutoFrameUnit();
        }
    }

    public void preProcess(FrameInputSlot frameInputSlot, FrameOutputSlot frameOutputSlot, FramePackage framePackage) {
        int i;
        Intrinsics.checkNotNullParameter(frameInputSlot, "inputSlot");
        Intrinsics.checkNotNullParameter(frameOutputSlot, "outputSlot");
        Intrinsics.checkNotNullParameter(framePackage, "framePackage");
        SDKLog.i(TAG, "preProcess: " + this.oapApi);
        String jsonSource = frameInputSlot.getJsonSource();
        if (jsonSource != null) {
            SDKLog.d(TAG, "preProcess: jsonSource = ".concat(jsonSource));
            framePackage.setParam("package::json_source", jsonSource);
        }
        int frameListSize = frameInputSlot.getFrameListSize();
        SDKLog.d(TAG, "preProcess: frame list size = " + frameListSize);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < frameListSize) {
            FrameUnit frameUnit = frameInputSlot.getFrameUnit(i2);
            if (frameUnit != null) {
                if (frameUnit.isFragment() || frameUnit.isFragmentParent()) {
                    FrameUnit findFragmentParent = frameInputSlot.findFragmentParent(frameUnit);
                    List<FrameUnit> findFragmentChildList = frameInputSlot.findFragmentChildList(frameUnit);
                    FrameTag frameTag = new FrameTag(Integer.valueOf(framePackage.getFrameUnitList().size()), Integer.valueOf(i2), FRAME_TYPE_INPUT, findFragmentParent.getTag());
                    arrayList.add(frameTag);
                    framePackage.setFrameUnit(i2, findFragmentParent);
                    if (findFragmentChildList != null) {
                        int i3 = 0;
                        for (FrameUnit frameUnit2 : findFragmentChildList) {
                            findFragmentParent.setData(frameUnit2.getData(), i3);
                            frameTag.addChildFrameUnit(frameUnit2, i3);
                            i3 += frameUnit2.getFrameSize();
                        }
                    }
                    if (findFragmentChildList != null) {
                        i = findFragmentChildList.size();
                    } else {
                        i = 0;
                    }
                    i2 += i + 1;
                } else {
                    framePackage.setFrameUnit(i2, frameUnit);
                    arrayList.add(new FrameTag(Integer.valueOf(i2), Integer.valueOf(i2), FRAME_TYPE_INPUT, frameUnit.getTag()));
                    i2++;
                }
            }
        }
        int size = framePackage.getFrameUnitList().size();
        int frameListSize2 = frameOutputSlot.getFrameListSize();
        for (int i4 = 0; i4 < frameListSize2; i4++) {
            FrameUnit frameUnit3 = frameOutputSlot.getFrameUnit(i4);
            if (frameUnit3 != null) {
                int i5 = size + i4;
                framePackage.setFrameUnit(i5, frameUnit3);
                arrayList.add(new FrameTag(Integer.valueOf(i5), Integer.valueOf(i4), FRAME_TYPE_OUTPUT, frameUnit3.getTag()));
            } else {
                SDKLog.e(TAG, "output frame index " + i4 + " is null");
                framePackage.setErrorCode(ErrorCode.kErrorParamLengthMismatch);
                return;
            }
        }
        framePackage.setParam(PARAM_KEY_FRAME_TAG_GROUP, FrameTag.listToJson(arrayList).toString());
        SDKLog.i(TAG, "preProcess: move some data to share memory = " + framePackage.moveInOutBigDataToShareMemory());
    }

    @Override // com.oplus.aisubsystem.core.client.IAiClient
    public void prepare(ParamPackage paramPackage) {
        Object obj;
        Unit unit;
        checkMainThread();
        try {
            Result.Companion companion = Result.Companion;
            initState();
            if (!this.isConnected.get()) {
                SDKLog.w(TAG, "runAction failed: service not connected!");
                unit = null;
            } else {
                SDKLog.d(TAG, "prepare: runAction for " + this.oapApi);
                long currentTimeMillis = System.currentTimeMillis();
                getManager().prepare(paramPackage);
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                SDKLog.i(TAG, "prepare: costTime = " + currentTimeMillis2 + " ms");
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            SDKLog.e(TAG, "runAction failed with exception: ", r5);
        }
        Result.m105isFailureimpl(obj);
    }

    public final <I extends FrameInputSlot, O extends FrameOutputSlot> int process(I i, O o) {
        Intrinsics.checkNotNullParameter(i, "inputSlot");
        Intrinsics.checkNotNullParameter(o, "outputSlot");
        return process(i, o, null);
    }

    @Override // com.oplus.aisubsystem.core.client.IAiClient
    public void registerUnitStatus(AiClientCallback aiClientCallback) {
        Intrinsics.checkNotNullParameter(aiClientCallback, Constants.METHOD_CALLBACK);
        if (!this.clientCallbackList.contains(aiClientCallback)) {
            this.clientCallbackList.add(aiClientCallback);
        }
    }

    @Override // com.oplus.aisubsystem.core.client.IAiClient
    public void release(ParamPackage paramPackage) {
        Object obj;
        Unit unit;
        checkMainThread();
        try {
            Result.Companion companion = Result.Companion;
            initState();
            if (!this.isConnected.get()) {
                SDKLog.w(TAG, "runAction failed: service not connected!");
                unit = null;
            } else {
                SDKLog.d(TAG, "release: runAction for " + this.oapApi);
                long currentTimeMillis = System.currentTimeMillis();
                getManager().release(paramPackage);
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                SDKLog.i(TAG, "release: costTime = " + currentTimeMillis2 + " ms");
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            SDKLog.e(TAG, "runAction failed with exception: ", r5);
        }
        Result.m105isFailureimpl(obj);
    }

    public final void restoreFrameUnit(FrameInputSlot frameInputSlot, FrameOutputSlot frameOutputSlot, FramePackage framePackage) {
        Intrinsics.checkNotNullParameter(frameInputSlot, "inputSlot");
        Intrinsics.checkNotNullParameter(frameOutputSlot, "outputSlot");
        Intrinsics.checkNotNullParameter(framePackage, "framePackage");
        int frameListSize = frameInputSlot.getFrameListSize();
        SDKLog sDKLog = SDKLog.INSTANCE;
        if (sDKLog.isLogOn() || sDKLog.getDebugMode()) {
            SDKLog.printI(TAG, "restoreFrameUnit: inputFrameListSize = " + frameListSize);
        }
        for (int i = 0; i < frameListSize; i++) {
            FrameUnit frameUnit = frameInputSlot.getFrameUnit(i);
            if (frameUnit != null) {
                framePackage.restoreParcelableFrameUnit(frameUnit);
            }
        }
        int frameListSize2 = frameOutputSlot.getFrameListSize();
        SDKLog sDKLog2 = SDKLog.INSTANCE;
        if (sDKLog2.isLogOn() || sDKLog2.getDebugMode()) {
            SDKLog.printI(TAG, "restoreFrameUnit: outputFrameListSize = " + frameListSize2);
        }
        for (int i2 = 0; i2 < frameListSize2; i2++) {
            FrameUnit frameUnit2 = frameOutputSlot.getFrameUnit(i2);
            if (frameUnit2 != null) {
                framePackage.restoreParcelableFrameUnit(frameUnit2);
            }
        }
    }

    public final <R> R runAction(Action<R> action) {
        Intrinsics.checkNotNullParameter(action, TrackHelper.KEY_ACTION_NAME);
        checkMainThread();
        try {
            Result.Companion companion = Result.Companion;
            initState();
            if (!this.isConnected.get()) {
                SDKLog.w(TAG, "runAction failed: service not connected!");
                return action.failure(ErrorCode.kErrorInvalidServiceState, "service not connected");
            }
            applyConfigPackage();
            long currentTimeMillis = System.currentTimeMillis();
            R run = action.run();
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            SDKLog.i(TAG, "runAction: " + this.oapApi + " cost time " + currentTimeMillis2 + " ms");
            return run;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c == null) {
                return null;
            }
            ErrorCode errorCode = ErrorCode.kErrorProcessFail;
            action.failure(errorCode, "runAction failed: " + c.getMessage());
            SDKLog.e(TAG, "runAction", c);
            return null;
        }
    }

    @Override // com.oplus.aisubsystem.core.client.IAiClient
    public void start(ParamPackage paramPackage) {
        if (!this.isStarted.get()) {
            SDKLog.i(TAG, "start: need to start " + this.oapApi);
            ParamPackage clientParamPackage$default = getClientParamPackage$default(this, null, 1, null);
            setAiSettings(clientParamPackage$default);
            if (paramPackage != null) {
                clientParamPackage$default.mergeParam(paramPackage);
            }
            long currentTimeMillis = System.currentTimeMillis();
            prepare(clientParamPackage$default);
            SDKLog.i(TAG, "start: costTime = " + (System.currentTimeMillis() - currentTimeMillis));
            return;
        }
        SDKLog.i(TAG, "start: has been started!");
        getClientCallback().onStart();
    }

    @Override // com.oplus.aisubsystem.core.client.IAiClient
    public void stop(ParamPackage paramPackage) {
        SDKLog.i(TAG, "stop: oap api = " + this.oapApi + ", isConnected = " + this.isConnected + ", isStarted = " + this.isStarted);
        ParamPackage clientParamPackage$default = getClientParamPackage$default(this, null, 1, null);
        setAiSettings(clientParamPackage$default);
        if (paramPackage != null) {
            clientParamPackage$default.mergeParam(paramPackage);
        }
        long currentTimeMillis = System.currentTimeMillis();
        release(clientParamPackage$default);
        SDKLog.i(TAG, "stop: costTime = " + (System.currentTimeMillis() - currentTimeMillis));
        AIUnit.Companion.remove(getConnectionCallback());
        this.isConnected.set(false);
        getClientCallback().onStop();
        this.clientCallbackList.clear();
        this.isStopped.set(true);
    }

    @Override // com.oplus.aisubsystem.core.client.IAiClient
    public void unregisterUnitStatus(AiClientCallback aiClientCallback) {
        Intrinsics.checkNotNullParameter(aiClientCallback, Constants.METHOD_CALLBACK);
        this.clientCallbackList.remove(aiClientCallback);
    }

    public /* synthetic */ AiClient(Context context, String str, AiSettings aiSettings, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? AiSettings.Companion.build() : aiSettings);
    }

    private final FramePackage applyFramePackage(FrameInputSlot frameInputSlot, FramePackage framePackage) {
        if (framePackage == null) {
            return applyFramePackage(frameInputSlot);
        }
        framePackage.mergeParam(frameInputSlot.getCustomParam());
        framePackage.mergeParam(getClientParamPackage(framePackage));
        return framePackage;
    }

    public final <I extends FrameInputSlot, O extends FrameOutputSlot> void infer(I i, O o, FramePackage framePackage) {
        Object obj;
        Unit unit;
        ParamPackage paramPackage;
        Intrinsics.checkNotNullParameter(i, "inputSlot");
        Intrinsics.checkNotNullParameter(o, "outputSlot");
        checkMainThread();
        try {
            Result.Companion companion = Result.Companion;
            initState();
            if (!this.isConnected.get()) {
                SDKLog.w(TAG, "runAction failed: service not connected!");
                unit = null;
            } else {
                SDKLog.d(TAG, "infer: runAction for " + this.oapApi);
                FramePackage applyFramePackage = applyFramePackage(i, framePackage);
                if (!(applyFramePackage == null || (paramPackage = applyFramePackage.getParamPackage()) == null)) {
                    paramPackage.setParam(ParamsKt.PARAM_KEY_INFERENCE_CALLBACK, getInferenceCallback());
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (applyFramePackage != null) {
                    preProcess(i, o, applyFramePackage);
                    addFramePackageCache(applyFramePackage);
                    getManager().infer(applyFramePackage);
                }
                SDKLog.i(TAG, "infer: costTime = " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            SDKLog.e(TAG, "runAction failed with exception: ", r6);
        }
        Result.m105isFailureimpl(obj);
    }

    public final <I extends FrameInputSlot, O extends FrameOutputSlot> int process(I i, O o, FramePackage framePackage) {
        Object obj;
        Integer num;
        Unit unit;
        Intrinsics.checkNotNullParameter(i, "inputSlot");
        Intrinsics.checkNotNullParameter(o, "outputSlot");
        checkMainThread();
        Integer num2 = null;
        try {
            Result.Companion companion = Result.Companion;
            initState();
            if (!this.isConnected.get()) {
                SDKLog.w(TAG, "runAction failed: service not connected!");
                num = null;
            } else {
                SDKLog.d(TAG, "infer: runProcess for " + this.oapApi);
                int value = ErrorCode.kErrorNone.value();
                long currentTimeMillis = System.currentTimeMillis();
                FramePackage applyFramePackage = applyFramePackage(i, framePackage);
                if (applyFramePackage != null) {
                    preProcess(i, o, applyFramePackage);
                    processInner(applyFramePackage);
                    postProcess(i, o, applyFramePackage);
                    value = applyFramePackage.getErrorCode().value();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    value = ErrorCode.kErrorInvalidParam.value();
                }
                i.cleanAutoFrameUnit();
                o.cleanAutoFrameUnit();
                if (applyFramePackage != null) {
                    applyFramePackage.clearJsonMemory();
                }
                SDKLog.i(TAG, "process: costTime = " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                num = Integer.valueOf(value);
            }
            obj = Result.m99constructorimpl(num);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            SDKLog.e(TAG, "runAction failed with exception: ", r7);
        }
        if (!Result.m105isFailureimpl(obj)) {
            num2 = obj;
        }
        Integer num3 = num2;
        return num3 != null ? num3.intValue() : ErrorCode.kErrorProcessFail.value();
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    @Deprecated(message = "No longer use", replaceWith = @ReplaceWith(expression = "infer", imports = {}))
    public void process(FramePackage framePackage) {
        infer(framePackage);
    }
}
