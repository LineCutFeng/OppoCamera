package com.oplus.dmp.sdk.aiask;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.RemoteException;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.onb;
import com.oplus.aiunit.vision.s13;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.DMPAbilityService;
import com.oplus.dmp.sdk.GlobalContext;
import com.oplus.dmp.sdk.IApiCallback;
import com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback;
import com.oplus.dmp.sdk.aiask.PrepareState;
import com.oplus.dmp.sdk.aiask.data.QueryIntent;
import com.oplus.dmp.sdk.aiask.data.QueryScope;
import com.oplus.dmp.sdk.aiask.data.Reference;
import com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent;
import com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback;
import com.oplus.dmp.sdk.aiask.route.DmpRouteManager;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* compiled from: AIAskManager.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 A2\u00020\u0001:\u0001AB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\u001e\u0010\u0015\u001a\u00020\u00112\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0016\u0010\u0019\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001aH@¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u0019\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH@¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0013H\u0016J\u0010\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u0018H\u0002J\u0010\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\bH\u0016J\b\u0010*\u001a\u00020\u0011H\u0016J&\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020-2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010)\u001a\u0004\u0018\u00010.J\u0010\u0010/\u001a\u00020\u00112\u0006\u0010#\u001a\u00020$H\u0016J&\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020-2\f\u00103\u001a\b\u0012\u0004\u0012\u00020504H\u0016JH\u00106\u001a\u00020\u00112\u0006\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020-2\u0006\u00107\u001a\u0002082\f\u00103\u001a\b\u0012\u0004\u0012\u000205042\f\u00109\u001a\b\u0012\u0004\u0012\u000205042\n\b\u0001\u0010:\u001a\u0004\u0018\u00010-H\u0016J\u0010\u0010;\u001a\u00020\u00112\u0006\u0010<\u001a\u000208H\u0016J\u0010\u0010=\u001a\u00020\u00132\u0006\u00101\u001a\u00020-H\u0016J\u0010\u0010>\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u0018H\u0016J\u0012\u0010?\u001a\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010@\u001a\u00020\u0011*\u00020\u00182\f\u00103\u001a\b\u0012\u0004\u0012\u00020504H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/AIAskManager;", "Lcom/oplus/dmp/sdk/aiask/interfaces/DmpAIAskAgent;", "()V", "abilityService", "Lcom/oplus/dmp/sdk/DMPAbilityService;", "job", "Lkotlinx/coroutines/Job;", "mDmpAIAskCallback", "Lcom/oplus/dmp/sdk/aiask/interfaces/DmpAIAskCallback;", "getMDmpAIAskCallback", "()Lcom/oplus/dmp/sdk/aiask/interfaces/DmpAIAskCallback;", "setMDmpAIAskCallback", "(Lcom/oplus/dmp/sdk/aiask/interfaces/DmpAIAskCallback;)V", "mainScope", "Lkotlinx/coroutines/CoroutineScope;", "scope", "checkAIAskState", "", "checkDMPCheckFeature", "", "checkDMPSupportFeature", "downloadModelCallback", "dmpAIAskCallback", "extra", "Landroid/os/Bundle;", "getAIAskState", "Lcom/oplus/dmp/sdk/aiask/AIAskState;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAIAskVersion", "", "init", "jumpToDestination", "reference", "Lcom/oplus/dmp/sdk/aiask/data/Reference;", "windowing", "reStartAIAsk", "bundle", "registerDmpAIAskCallback", Constants.METHOD_CALLBACK, "release", "remoteCall", "method", "", "Lcom/oplus/dmp/sdk/IApiCallback;", "shareReference", "sniffingAIAsk", AIAskManager.KEY_AI_SEARCH_QUERY_ID, AIAskManager.KEY_QUERY, "queryScope", "", "Lcom/oplus/dmp/sdk/aiask/data/QueryScope;", "startAIAsk", AIAskManager.KEY_AI_SEARCH_PROBE_ROUND, "", AIAskManager.KEY_AI_SEARCH_PREFER_SCOPE, "queryIntent", "statusHandle", "stateCode", "stopAIAsk", AIAskManager.ABILITY_NAME_TRACE_EVENT, "unregisterDmpAIAskCallback", "putQueryScopeFlags", "Companion", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAIAskManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIAskManager.kt\ncom/oplus/dmp/sdk/aiask/AIAskManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,499:1\n1#2:500\n13309#3,2:501\n*S KotlinDebug\n*F\n+ 1 AIAskManager.kt\ncom/oplus/dmp/sdk/aiask/AIAskManager\n*L\n208#1:501,2\n*E\n"})
/* loaded from: classes5.dex */
public final class AIAskManager implements DmpAIAskAgent {
    public static final String ABILITY_NAME_AI_ASK = "doAiAsk";
    public static final String ABILITY_NAME_AI_ASK_AUTH = "doAIAskAuth";
    public static final String ABILITY_NAME_AI_MODEL_DOWNLOAD = "downloadModel";
    public static final String ABILITY_NAME_AI_SEARCH_API_AUTH = "doAISearchAuth";
    public static final String ABILITY_NAME_CHECK_AI_ASK_READY = "doAiAskCheckReady";
    public static final String ABILITY_NAME_CREATE_INDEX = "doCreateIndex";
    public static final String ABILITY_NAME_LOG_IN = "doLogInAiAsk";
    public static final String ABILITY_NAME_REGISTER_AI_ASK_SWITCH_CALLBACK = "doRegisterAiAsk";
    public static final String ABILITY_NAME_REQUEST_PERMISSION = "doRequestPermission";
    public static final String ABILITY_NAME_SNIFFING_AI_ASK = "doSniffingAiAsk";
    public static final String ABILITY_NAME_STOP_AI_ASK = "doStopAiAsk";
    public static final String ABILITY_NAME_TRACE_EVENT = "traceEvent";
    public static final String ABILITY_NAME_UNREGISTER_AI_ASK_SWITCH_CALLBACK = "doUnRegisterAiAsk";
    private static final String ARG_AI_SEARCH_CALENDAR_ACCESS = "calendarAccess";
    private static final String ARG_AI_SEARCH_FILE_ACCESS = "fileAccess";
    private static final String ARG_AI_SEARCH_MEMORY_ACCESS = "memoryAccess";
    private static final String ARG_AI_SEARCH_NODE_ACCESS = "noteAccess";
    private static final String ARG_AI_SEARCH_PICTURE_ACCESS = "pictureAccess";
    private static final String ARG_AI_SEARCH_SETTINGS_ACCESS = "settingsAccess";
    private static final String ARG_AI_SEARCH_SMS_ACCESS = "smsAccess";
    private static final String ARG_AI_SEARCH_THIRD_FILE_ACCESS = "thirdFileAccess";
    private static final String ARG_AI_SEARCH_TODO_ACCESS = "todoAccess";
    public static final String DMP_AI_ASK_CHECK_FEATURE_KEY = "aiask_check_enable";
    public static final String DMP_AI_ASK_FEATURE_KEY = "aiask_enable";
    public static final String DMP_PACKAGE_NAME = "com.oplus.dmp";
    private static final int DOWNLOAD_MODEL_STATE_END = 5;
    private static final int DOWNLOAD_MODEL_STATE_FINISHED = 4;
    private static final int DOWNLOAD_MODEL_STATE_PROGRESS = 3;
    private static final int DOWNLOAD_MODEL_STATE_SETUP = 2;
    private static final int DOWNLOAD_MODEL_STATE_START = 1;
    public static final String KEY_AI_ASK_QUERY_INTENT = "userQueryIntent";
    public static final String KEY_AI_ASK_REQUEST_FRAME = "requestFrame";
    public static final String KEY_AI_ASK_VERSION_CODE = "AiAskVersionCode";
    public static final String KEY_AI_SEARCH_ACTION_INTENT = "actionIntent";
    public static final String KEY_AI_SEARCH_ACTION_INTENTS = "actionIntents";
    public static final String KEY_AI_SEARCH_CALLER = "caller";
    public static final String KEY_AI_SEARCH_CONTENT = "content";
    public static final String KEY_AI_SEARCH_CURRENT_TIME_STAMP = "currentTimeStamp";
    public static final String KEY_AI_SEARCH_DOC_INFO = "docInfo";
    public static final String KEY_AI_SEARCH_ERROR_CODE = "errorCode";
    public static final String KEY_AI_SEARCH_ERROR_CODE_PROGRESS = "errorCodeProgress";
    public static final String KEY_AI_SEARCH_ERROR_MSG = "errorMsg";
    public static final String KEY_AI_SEARCH_IS_COMPLETED = "isCompleted";
    public static final String KEY_AI_SEARCH_PREFER_SCOPE = "preferScope";
    public static final String KEY_AI_SEARCH_PROBE_ROUND = "probeRound";
    public static final String KEY_AI_SEARCH_QUERY_ID = "queryId";
    public static final String KEY_AI_SEARCH_SUPPORT_NO_OCR = "noOcrAccess";
    public static final String KEY_DOWNLOAD_MODEL_ERROR_CODE = "errorCode";
    public static final String KEY_DOWNLOAD_MODEL_ERROR_MESSAGE = "errorMessage";
    public static final String KEY_DOWNLOAD_MODEL_STATE = "state";
    public static final String KEY_QUERY = "query";
    public static final String KEY_QUERY_PARAMS = "queryParams";
    private static final String TAG = "AIAskManager";
    public static final long TIMEOUT_JUDGE_SUPPORT = 3000;
    public static final String TRACE_EVENT_CATEGORY = "buriedCategory";
    public static final String TRACE_EVENT_CATEGORY_DISPLAY_RESULT = "DisplayResult";
    public static final String TRACE_EVENT_CATEGORY_RESULT_RESPONSE = "ResultResponse";
    public static final String TRACE_EVENT_KEY_DURATION_TIME = "durationTime";
    public static final String TRACE_EVENT_KEY_ERROR_MESSAGE = "errorMessage";
    public static final String TRACE_EVENT_KEY_EXCEPTION_ERROR_CODE = "StateChangedErrorCode";
    public static final String TRACE_EVENT_KEY_EXPAND = "expand";
    public static final String TRACE_EVENT_KEY_FIRST_WORD_DURATION = "firstWordDuration";
    public static final String TRACE_EVENT_KEY_QUERY_LIST_OPERATE = "queryListOperate";
    public static final String TRACE_EVENT_KEY_REFERENCE_OPERATE = "referenceOperate";
    public static final String TRACE_EVENT_KEY_RESULT_CODE = "resultCode";
    public static final String TRACE_EVENT_KEY_SUMMARY_OPERATE = "summaryOperate";
    public static final String TRACE_EVENT_STATE_CHANGED_EXCEPTION = "StateChangedExceptionEvent";
    private static volatile AIAskManager instance;
    private static Bundle lastFailedQuery;
    private final DMPAbilityService abilityService;
    private final Job job;
    private DmpAIAskCallback mDmpAIAskCallback;
    private final CoroutineScope mainScope;
    private CoroutineScope scope;
    public static final Companion Companion = new Companion(null);
    private static final AtomicInteger remoteRequestFrame = new AtomicInteger(0);

    /* compiled from: AIAskManager.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010V\u001a\u00020JR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eXT¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eXT¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001eXT¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001eXT¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001eXT¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;XT¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010JX\u000e¢\u0006\u0002\n\u0000R*\u0010M\u001a\u0004\u0018\u00010L2\b\u0010K\u001a\u0004\u0018\u00010L8F@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0011\u0010R\u001a\u00020S¢\u0006\b\n\u0000\u001a\u0004\bT\u0010U¨\u0006W"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/AIAskManager$Companion;", "", "()V", "ABILITY_NAME_AI_ASK", "", "ABILITY_NAME_AI_ASK_AUTH", "ABILITY_NAME_AI_MODEL_DOWNLOAD", "ABILITY_NAME_AI_SEARCH_API_AUTH", "ABILITY_NAME_CHECK_AI_ASK_READY", "ABILITY_NAME_CREATE_INDEX", "ABILITY_NAME_LOG_IN", "ABILITY_NAME_REGISTER_AI_ASK_SWITCH_CALLBACK", "ABILITY_NAME_REQUEST_PERMISSION", "ABILITY_NAME_SNIFFING_AI_ASK", "ABILITY_NAME_STOP_AI_ASK", "ABILITY_NAME_TRACE_EVENT", "ABILITY_NAME_UNREGISTER_AI_ASK_SWITCH_CALLBACK", "ARG_AI_SEARCH_CALENDAR_ACCESS", "ARG_AI_SEARCH_FILE_ACCESS", "ARG_AI_SEARCH_MEMORY_ACCESS", "ARG_AI_SEARCH_NODE_ACCESS", "ARG_AI_SEARCH_PICTURE_ACCESS", "ARG_AI_SEARCH_SETTINGS_ACCESS", "ARG_AI_SEARCH_SMS_ACCESS", "ARG_AI_SEARCH_THIRD_FILE_ACCESS", "ARG_AI_SEARCH_TODO_ACCESS", "DMP_AI_ASK_CHECK_FEATURE_KEY", "DMP_AI_ASK_FEATURE_KEY", "DMP_PACKAGE_NAME", "DOWNLOAD_MODEL_STATE_END", "", "DOWNLOAD_MODEL_STATE_FINISHED", "DOWNLOAD_MODEL_STATE_PROGRESS", "DOWNLOAD_MODEL_STATE_SETUP", "DOWNLOAD_MODEL_STATE_START", "KEY_AI_ASK_QUERY_INTENT", "KEY_AI_ASK_REQUEST_FRAME", "KEY_AI_ASK_VERSION_CODE", "KEY_AI_SEARCH_ACTION_INTENT", "KEY_AI_SEARCH_ACTION_INTENTS", "KEY_AI_SEARCH_CALLER", "KEY_AI_SEARCH_CONTENT", "KEY_AI_SEARCH_CURRENT_TIME_STAMP", "KEY_AI_SEARCH_DOC_INFO", "KEY_AI_SEARCH_ERROR_CODE", "KEY_AI_SEARCH_ERROR_CODE_PROGRESS", "KEY_AI_SEARCH_ERROR_MSG", "KEY_AI_SEARCH_IS_COMPLETED", "KEY_AI_SEARCH_PREFER_SCOPE", "KEY_AI_SEARCH_PROBE_ROUND", "KEY_AI_SEARCH_QUERY_ID", "KEY_AI_SEARCH_SUPPORT_NO_OCR", "KEY_DOWNLOAD_MODEL_ERROR_CODE", "KEY_DOWNLOAD_MODEL_ERROR_MESSAGE", "KEY_DOWNLOAD_MODEL_STATE", "KEY_QUERY", "KEY_QUERY_PARAMS", "TAG", "TIMEOUT_JUDGE_SUPPORT", "", "TRACE_EVENT_CATEGORY", "TRACE_EVENT_CATEGORY_DISPLAY_RESULT", "TRACE_EVENT_CATEGORY_RESULT_RESPONSE", "TRACE_EVENT_KEY_DURATION_TIME", "TRACE_EVENT_KEY_ERROR_MESSAGE", "TRACE_EVENT_KEY_EXCEPTION_ERROR_CODE", "TRACE_EVENT_KEY_EXPAND", "TRACE_EVENT_KEY_FIRST_WORD_DURATION", "TRACE_EVENT_KEY_QUERY_LIST_OPERATE", "TRACE_EVENT_KEY_REFERENCE_OPERATE", "TRACE_EVENT_KEY_RESULT_CODE", "TRACE_EVENT_KEY_SUMMARY_OPERATE", "TRACE_EVENT_STATE_CHANGED_EXCEPTION", "instance", "Lcom/oplus/dmp/sdk/aiask/AIAskManager;", "<set-?>", "Landroid/os/Bundle;", "lastFailedQuery", "getLastFailedQuery", "()Landroid/os/Bundle;", "setLastFailedQuery", "(Landroid/os/Bundle;)V", "remoteRequestFrame", "Ljava/util/concurrent/atomic/AtomicInteger;", "getRemoteRequestFrame", "()Ljava/util/concurrent/atomic/AtomicInteger;", "getInstance", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAIAskManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIAskManager.kt\ncom/oplus/dmp/sdk/aiask/AIAskManager$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,499:1\n1#2:500\n*E\n"})
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AIAskManager getInstance() {
            AIAskManager aIAskManager = AIAskManager.instance;
            if (aIAskManager == null) {
                synchronized (this) {
                    aIAskManager = AIAskManager.instance;
                    if (aIAskManager == null) {
                        aIAskManager = new AIAskManager(null);
                        AIAskManager.instance = aIAskManager;
                    }
                }
            }
            return aIAskManager;
        }

        public final synchronized Bundle getLastFailedQuery() {
            return AIAskManager.lastFailedQuery;
        }

        public final AtomicInteger getRemoteRequestFrame() {
            return AIAskManager.remoteRequestFrame;
        }

        public final synchronized void setLastFailedQuery(Bundle bundle) {
            AIAskManager.lastFailedQuery = bundle;
        }

        private Companion() {
        }
    }

    /* compiled from: AIAskManager.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QueryScope.values().length];
            try {
                iArr[QueryScope.SETTINGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QueryScope.DOCUMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QueryScope.THIRD_FILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QueryScope.PICTURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[QueryScope.NOTE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[QueryScope.MEMORY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[QueryScope.CALENDAR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[QueryScope.TODO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ AIAskManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final boolean checkDMPCheckFeature() {
        try {
            ApplicationInfo applicationInfo = GlobalContext.getContext().getPackageManager().getApplicationInfo("com.oplus.dmp", 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                return bundle.getBoolean(DMP_AI_ASK_CHECK_FEATURE_KEY, false);
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            Logger.e(TAG, e.getMessage(), new Object[0]);
            return false;
        }
    }

    private final boolean checkDMPSupportFeature() {
        try {
            ApplicationInfo applicationInfo = GlobalContext.getContext().getPackageManager().getApplicationInfo("com.oplus.dmp", 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                return bundle.getBoolean(DMP_AI_ASK_FEATURE_KEY, false);
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            Logger.e(TAG, e.getMessage(), new Object[0]);
            return false;
        }
    }

    private final void downloadModelCallback(DmpAIAskCallback dmpAIAskCallback, Bundle bundle) {
        if (dmpAIAskCallback == null) {
            dmpAIAskCallback = this.mDmpAIAskCallback;
        }
        Logger.d(TAG, "downloadModelCallback " + bundle, new Object[0]);
        String str = "";
        if (bundle == null) {
            if (dmpAIAskCallback != null) {
                dmpAIAskCallback.onAIAskStateChanged(new ExceptionState(-6));
            }
            if (dmpAIAskCallback != null) {
                dmpAIAskCallback.onResultResponse(str, "code: -6 msg: remote no msg", true);
                return;
            }
            return;
        }
        int i = bundle.getInt("state");
        Logger.d(TAG, bic.a("downloadModel state=", i), new Object[0]);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        remoteCall$default(this, ABILITY_NAME_CHECK_AI_ASK_READY, null, DmpCheckStateResponseCallback.Companion.getInstance().setUp(ABILITY_NAME_CHECK_AI_ASK_READY, dmpAIAskCallback), 2, null);
                        return;
                    } else if (i == 5) {
                        int i2 = bundle.getInt("errorCode");
                        String string = bundle.getString("errorMessage");
                        if (string != null) {
                            str = string;
                        }
                        Logger.e(TAG, dl2.a("download model error code:", i2, " msg: ", str), new Object[0]);
                        if (dmpAIAskCallback != null) {
                            dmpAIAskCallback.onAIAskStateChanged(new PrepareState(PrepareState.PrepareStateEnum.STATE_NO_MODEL));
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
            } else if (dmpAIAskCallback != null) {
                dmpAIAskCallback.onAIAskStateChanged(new PrepareState(PrepareState.PrepareStateEnum.STATE_INSTALLING));
                return;
            } else {
                return;
            }
        }
        if (dmpAIAskCallback != null) {
            dmpAIAskCallback.onAIAskStateChanged(new PrepareState(PrepareState.PrepareStateEnum.STATE_MODEL_DOWNLOADING));
        }
    }

    public static /* synthetic */ void downloadModelCallback$default(AIAskManager aIAskManager, DmpAIAskCallback dmpAIAskCallback, Bundle bundle, int i, Object obj) {
        if ((i & 1) != 0) {
            dmpAIAskCallback = null;
        }
        aIAskManager.downloadModelCallback(dmpAIAskCallback, bundle);
    }

    private final void putQueryScopeFlags(Bundle bundle, List<? extends QueryScope> list) {
        QueryScope[] values = QueryScope.values();
        for (QueryScope queryScope : values) {
            switch (WhenMappings.$EnumSwitchMapping$0[queryScope.ordinal()]) {
                case 1:
                    bundle.putBoolean(ARG_AI_SEARCH_SETTINGS_ACCESS, list.contains(queryScope));
                    break;
                case 2:
                    bundle.putBoolean(ARG_AI_SEARCH_FILE_ACCESS, list.contains(queryScope));
                    break;
                case 3:
                    bundle.putBoolean(ARG_AI_SEARCH_THIRD_FILE_ACCESS, list.contains(queryScope));
                    break;
                case 4:
                    bundle.putBoolean(ARG_AI_SEARCH_PICTURE_ACCESS, list.contains(queryScope));
                    break;
                case 5:
                    bundle.putBoolean(ARG_AI_SEARCH_NODE_ACCESS, list.contains(queryScope));
                    break;
                case 6:
                    bundle.putBoolean(ARG_AI_SEARCH_MEMORY_ACCESS, list.contains(queryScope));
                    break;
                case 7:
                    bundle.putBoolean(ARG_AI_SEARCH_CALENDAR_ACCESS, list.contains(queryScope));
                    break;
                case 8:
                    bundle.putBoolean(ARG_AI_SEARCH_TODO_ACCESS, list.contains(queryScope));
                    break;
            }
        }
    }

    private final void reStartAIAsk(Bundle bundle) {
        if (!checkDMPSupportFeature()) {
            DmpAIAskCallback dmpAIAskCallback = this.mDmpAIAskCallback;
            if (dmpAIAskCallback != null) {
                dmpAIAskCallback.onAIAskStateChanged(NotSupportState.INSTANCE);
            }
            Logger.e(TAG, "dmp not support ai ask feature", new Object[0]);
            return;
        }
        Logger.d(TAG, "remoteCall. method: reStartAIAsk, bundle: " + bundle, new Object[0]);
        Bundle bundle2 = bundle.getBundle(KEY_QUERY_PARAMS);
        if (bundle2 != null) {
            bundle2.putInt(KEY_AI_ASK_REQUEST_FRAME, remoteRequestFrame.getAndIncrement());
        }
        Unit unit = Unit.INSTANCE;
        remoteCall(ABILITY_NAME_AI_ASK, bundle, DmpAiAskResponseCallback.INSTANCE.setUp(ABILITY_NAME_AI_ASK, this.mDmpAIAskCallback));
    }

    public static /* synthetic */ void remoteCall$default(AIAskManager aIAskManager, String str, Bundle bundle, IApiCallback iApiCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            bundle = null;
        }
        if ((i & 4) != 0) {
            iApiCallback = null;
        }
        aIAskManager.remoteCall(str, bundle, iApiCallback);
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent
    public void checkAIAskState() {
        int i;
        DmpAIAskCallback dmpAIAskCallback = this.mDmpAIAskCallback;
        if (dmpAIAskCallback != null) {
            i = dmpAIAskCallback.hashCode();
        } else {
            i = 0;
        }
        Logger.d(TAG, onb.a("checkAIAskState [", i, "]"), new Object[0]);
        DmpAIAskCallback dmpAIAskCallback2 = this.mDmpAIAskCallback;
        if (dmpAIAskCallback2 != null) {
            registerDmpAIAskCallback(dmpAIAskCallback2);
        }
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent
    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "DmpAIAskCallback.onAIAskStateChanged", imports = {}))
    public Object getAIAskState(Context context, Continuation<? super AIAskState<?, ?>> continuation) {
        init(context);
        return getAIAskState(continuation);
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent
    public long getAIAskVersion() {
        Logger.i(TAG, "AI ASK version 1.1.8-betacf37202", new Object[0]);
        return Long.parseLong(BuildConfig.VERSION_CODE);
    }

    public final DmpAIAskCallback getMDmpAIAskCallback() {
        return this.mDmpAIAskCallback;
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent
    public void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalContext.setContext(context);
        Logger.init(true);
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent
    public void jumpToDestination(Reference reference, boolean z) {
        Intrinsics.checkNotNullParameter(reference, "reference");
        DmpRouteManager.jumpToDestination(reference, z);
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent
    public synchronized void registerDmpAIAskCallback(DmpAIAskCallback dmpAIAskCallback) {
        Intrinsics.checkNotNullParameter(dmpAIAskCallback, Constants.METHOD_CALLBACK);
        long aIAskVersion = getAIAskVersion();
        int hashCode = dmpAIAskCallback.hashCode();
        Logger.d(TAG, "sdk version " + aIAskVersion + " registerDmpAIAskCallback [" + hashCode + "]", new Object[0]);
        this.mDmpAIAskCallback = dmpAIAskCallback;
        if (!checkDMPSupportFeature()) {
            dmpAIAskCallback.onAIAskStateChanged(NotSupportState.INSTANCE);
            Logger.e(TAG, "dmp not support ai ask feature", new Object[0]);
            return;
        }
        DmpCheckStateResponseCallback.Companion companion = DmpCheckStateResponseCallback.Companion;
        remoteCall$default(this, ABILITY_NAME_CHECK_AI_ASK_READY, null, companion.getInstance().setUp(ABILITY_NAME_CHECK_AI_ASK_READY, dmpAIAskCallback), 2, null);
        remoteCall$default(this, ABILITY_NAME_REGISTER_AI_ASK_SWITCH_CALLBACK, null, companion.getInstance().setUp(ABILITY_NAME_REGISTER_AI_ASK_SWITCH_CALLBACK, dmpAIAskCallback), 2, null);
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent
    public void release() {
        this.abilityService.unbind();
        remoteCall$default(this, ABILITY_NAME_UNREGISTER_AI_ASK_SWITCH_CALLBACK, null, null, 2, null);
        Logger.i(TAG, "release all resource and unbind dmp service", new Object[0]);
    }

    public final void remoteCall(String str, Bundle bundle, IApiCallback iApiCallback) {
        Bundle bundle2;
        Intrinsics.checkNotNullParameter(str, "method");
        Logger.d(TAG, "remoteCall. method: " + str + ", bundle: " + bundle, new Object[0]);
        DmpAiAskResponseCallback up = DmpAiAskResponseCallback.INSTANCE.setUp(str, this.mDmpAIAskCallback);
        if (bundle == null) {
            Bundle bundle3 = new Bundle();
            bundle3.putString(KEY_AI_SEARCH_CALLER, GlobalContext.getPackageName());
            bundle3.putLong(KEY_AI_ASK_VERSION_CODE, getAIAskVersion());
            bundle2 = bundle3;
        } else {
            bundle2 = bundle;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.mainScope, null, null, new AIAskManager$remoteCall$1(this, str, bundle2, iApiCallback, up, null), 3, null);
    }

    public final void setMDmpAIAskCallback(DmpAIAskCallback dmpAIAskCallback) {
        this.mDmpAIAskCallback = dmpAIAskCallback;
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent
    public void shareReference(Reference reference) {
        Intrinsics.checkNotNullParameter(reference, "reference");
        DmpRouteManager.shareFile$default(reference, false, 2, null);
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent
    public void sniffingAIAsk(String str, String str2, List<? extends QueryScope> list) {
        Intrinsics.checkNotNullParameter(str, KEY_AI_SEARCH_QUERY_ID);
        Intrinsics.checkNotNullParameter(str2, KEY_QUERY);
        Intrinsics.checkNotNullParameter(list, "queryScope");
        Logger.d(TAG, "dummy->sniffingAIAsk:" + str2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + list, new Object[0]);
        try {
            Bundle bundle = new Bundle();
            bundle.putString(KEY_QUERY, str2);
            Bundle bundle2 = new Bundle();
            putQueryScopeFlags(bundle2, list);
            bundle2.putString(KEY_AI_SEARCH_QUERY_ID, str);
            Unit unit = Unit.INSTANCE;
            bundle.putBundle(KEY_QUERY_PARAMS, bundle2);
            bundle.putString(KEY_AI_SEARCH_CALLER, GlobalContext.getPackageName());
            bundle.putLong(KEY_AI_ASK_VERSION_CODE, getAIAskVersion());
            remoteCall(ABILITY_NAME_SNIFFING_AI_ASK, bundle, new IApiCallback.Stub(this, str) { // from class: com.oplus.dmp.sdk.aiask.AIAskManager$sniffingAIAsk$1
                final /* synthetic */ String $queryId;
                final /* synthetic */ AIAskManager this$0;

                {
                    this.this$0 = r1;
                    this.$queryId = r2;
                }

                @Override // com.oplus.dmp.sdk.IApiCallback
                public void onResult(int i, String str3, Bundle bundle3) {
                    Boolean bool;
                    Bundle bundle4;
                    if (bundle3 != null) {
                        bool = Boolean.valueOf(bundle3.getBoolean(AIAskManager.KEY_AI_SEARCH_IS_COMPLETED));
                    } else {
                        bool = null;
                    }
                    StringBuilder b = s13.b("doSniffingAiAsk code : ", i, " result ", str3, " extra: ");
                    b.append(bool);
                    boolean z = false;
                    Logger.d("AIAskManager", b.toString(), new Object[0]);
                    DmpAIAskCallback mDmpAIAskCallback = this.this$0.getMDmpAIAskCallback();
                    if (mDmpAIAskCallback != null) {
                        String str4 = this.$queryId;
                        if (bundle3 == null) {
                            bundle4 = new Bundle();
                        } else {
                            bundle4 = bundle3;
                        }
                        if (bundle3 != null) {
                            z = bundle3.getBoolean(AIAskManager.KEY_AI_SEARCH_IS_COMPLETED);
                        }
                        mDmpAIAskCallback.onSnifferAiAskResult(str4, bundle4, z);
                    }
                }
            });
        } catch (IllegalStateException unused) {
            DmpAIAskCallback dmpAIAskCallback = this.mDmpAIAskCallback;
            if (dmpAIAskCallback != null) {
                dmpAIAskCallback.onAIAskStateChanged(new ExceptionState(-5));
            }
        } catch (ConcurrentModificationException unused2) {
            DmpAIAskCallback dmpAIAskCallback2 = this.mDmpAIAskCallback;
            if (dmpAIAskCallback2 != null) {
                dmpAIAskCallback2.onAIAskStateChanged(new ExceptionState(-5));
            }
        }
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent
    public void startAIAsk(String str, String str2, int i, List<? extends QueryScope> list, List<? extends QueryScope> list2, @QueryIntent String str3) {
        Intrinsics.checkNotNullParameter(str, KEY_AI_SEARCH_QUERY_ID);
        Intrinsics.checkNotNullParameter(str2, KEY_QUERY);
        Intrinsics.checkNotNullParameter(list, "queryScope");
        Intrinsics.checkNotNullParameter(list2, KEY_AI_SEARCH_PREFER_SCOPE);
        if (!checkDMPSupportFeature()) {
            DmpAIAskCallback dmpAIAskCallback = this.mDmpAIAskCallback;
            if (dmpAIAskCallback != null) {
                dmpAIAskCallback.onAIAskStateChanged(NotSupportState.INSTANCE);
            }
            Logger.e(TAG, "dmp not support ai ask feature", new Object[0]);
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString(KEY_QUERY, str2);
            Bundle bundle2 = new Bundle();
            putQueryScopeFlags(bundle2, list);
            bundle2.putString(KEY_AI_SEARCH_QUERY_ID, str);
            bundle2.putInt(KEY_AI_SEARCH_PROBE_ROUND, i);
            bundle2.putString(KEY_AI_SEARCH_PREFER_SCOPE, CollectionsKt___CollectionsKt.joinToString$default(list2, ", ", null, null, 0, null, null, 62, null));
            bundle2.putInt(KEY_AI_ASK_REQUEST_FRAME, remoteRequestFrame.getAndIncrement());
            bundle2.putString(KEY_AI_ASK_QUERY_INTENT, str3);
            bundle2.putBoolean(KEY_AI_SEARCH_SUPPORT_NO_OCR, true);
            Unit unit = Unit.INSTANCE;
            bundle.putBundle(KEY_QUERY_PARAMS, bundle2);
            bundle.putString(KEY_AI_SEARCH_CALLER, GlobalContext.getPackageName());
            bundle.putLong(KEY_AI_ASK_VERSION_CODE, getAIAskVersion());
            lastFailedQuery = bundle;
            remoteCall(ABILITY_NAME_AI_ASK, bundle, DmpAiAskResponseCallback.INSTANCE.setUp(ABILITY_NAME_AI_ASK, this.mDmpAIAskCallback));
        } catch (IllegalStateException unused) {
            DmpAIAskCallback dmpAIAskCallback2 = this.mDmpAIAskCallback;
            if (dmpAIAskCallback2 != null) {
                dmpAIAskCallback2.onAIAskStateChanged(new ExceptionState(-5));
            }
        } catch (ConcurrentModificationException unused2) {
            DmpAIAskCallback dmpAIAskCallback3 = this.mDmpAIAskCallback;
            if (dmpAIAskCallback3 != null) {
                dmpAIAskCallback3.onAIAskStateChanged(new ExceptionState(-5));
            }
        }
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent
    public void statusHandle(int i) {
        if (i == PrepareState.PrepareStateEnum.STATE_NOT_AGREE_AI_UNIT.getCode()) {
            remoteCall$default(this, ABILITY_NAME_AI_SEARCH_API_AUTH, null, DmpCheckStateResponseCallback.Companion.getInstance().setUp(ABILITY_NAME_AI_SEARCH_API_AUTH, this.mDmpAIAskCallback), 2, null);
        } else if (i == PrepareState.PrepareStateEnum.STATE_NO_PERMISSION.getCode()) {
            remoteCall$default(this, ABILITY_NAME_REQUEST_PERMISSION, null, DmpCheckStateResponseCallback.Companion.getInstance().setUp(ABILITY_NAME_REQUEST_PERMISSION, this.mDmpAIAskCallback), 2, null);
        } else if (i == PrepareState.PrepareStateEnum.STATE_REQUIRE_LOGIN.getCode()) {
            remoteCall$default(this, ABILITY_NAME_LOG_IN, null, DmpCheckStateResponseCallback.Companion.getInstance().setUp(ABILITY_NAME_LOG_IN, this.mDmpAIAskCallback), 2, null);
        } else {
            boolean z = true;
            if (!(i == 107 || i == 100102 || i == 200001 || i == 3000502 || i == 100101)) {
                z = false;
            }
            if (z) {
                Bundle bundle = lastFailedQuery;
                if (bundle != null) {
                    reStartAIAsk(bundle);
                }
            } else if (i == PrepareState.PrepareStateEnum.STATE_NO_INDEX.getCode()) {
                remoteCall$default(this, ABILITY_NAME_CREATE_INDEX, null, DmpCheckStateResponseCallback.Companion.getInstance().setUp(ABILITY_NAME_CREATE_INDEX, this.mDmpAIAskCallback), 2, null);
            } else if (i == PrepareState.PrepareStateEnum.STATE_NO_MODEL.getCode()) {
                remoteCall$default(this, ABILITY_NAME_AI_MODEL_DOWNLOAD, null, new IApiCallback.Stub(this) { // from class: com.oplus.dmp.sdk.aiask.AIAskManager$statusHandle$2
                    final /* synthetic */ AIAskManager this$0;

                    {
                        this.this$0 = r1;
                    }

                    @Override // com.oplus.dmp.sdk.IApiCallback
                    public void onResult(int i2, String str, Bundle bundle2) {
                        if (i2 == 0) {
                            AIAskManager.downloadModelCallback$default(this.this$0, null, bundle2, 1, null);
                            return;
                        }
                        DmpAIAskCallback mDmpAIAskCallback = this.this$0.getMDmpAIAskCallback();
                        if (mDmpAIAskCallback != null) {
                            mDmpAIAskCallback.onAIAskStateChanged(new ExceptionState(i2));
                        }
                        Logger.e("AIAskManager", dl2.a("remote error ", i2, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, str), new Object[0]);
                    }
                }, 2, null);
            } else if (i == PrepareState.PrepareStateEnum.STATE_NOT_AGREE_AI_ASK.getCode()) {
                remoteCall$default(this, ABILITY_NAME_AI_ASK_AUTH, null, DmpCheckStateResponseCallback.Companion.getInstance().setUp(ABILITY_NAME_AI_ASK_AUTH, this.mDmpAIAskCallback), 2, null);
            }
        }
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent
    public boolean stopAIAsk(String str) {
        Intrinsics.checkNotNullParameter(str, KEY_AI_SEARCH_QUERY_ID);
        try {
            Bundle bundle = new Bundle();
            bundle.putString(KEY_AI_SEARCH_CALLER, GlobalContext.getContext().getPackageName());
            Bundle bundle2 = new Bundle();
            bundle2.putString(KEY_AI_SEARCH_QUERY_ID, str);
            bundle2.putInt(KEY_AI_ASK_REQUEST_FRAME, remoteRequestFrame.getAndIncrement());
            Unit unit = Unit.INSTANCE;
            bundle.putBundle(KEY_QUERY_PARAMS, bundle2);
            remoteCall$default(this, ABILITY_NAME_STOP_AI_ASK, bundle, null, 4, null);
            return true;
        } catch (RemoteException e) {
            Logger.e(TAG, lda.b("stopAiSearch failed: ", e.getMessage()), new Object[0]);
            return false;
        }
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent
    public void traceEvent(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        remoteCall$default(this, ABILITY_NAME_TRACE_EVENT, bundle, null, 4, null);
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent
    public synchronized void unregisterDmpAIAskCallback(DmpAIAskCallback dmpAIAskCallback) {
        int i;
        DmpAIAskCallback dmpAIAskCallback2 = this.mDmpAIAskCallback;
        if (dmpAIAskCallback2 != null) {
            i = dmpAIAskCallback2.hashCode();
        } else {
            i = 0;
        }
        Logger.d(TAG, "unregisterDmpAIAskCallback [" + i + "]", new Object[0]);
        if (dmpAIAskCallback == null || Intrinsics.areEqual(dmpAIAskCallback, this.mDmpAIAskCallback)) {
            this.mDmpAIAskCallback = null;
            DmpCheckStateResponseCallback.Companion.getInstance().tearDown();
            DmpAiAskResponseCallback.INSTANCE.tearDown();
        }
    }

    private AIAskManager() {
        this.mainScope = CoroutineScopeKt.MainScope();
        this.abilityService = new DMPAbilityService();
        this.job = JobKt.Job$default((Job) null, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object getAIAskState(kotlin.coroutines.Continuation<? super com.oplus.dmp.sdk.aiask.AIAskState<?, ?>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.oplus.dmp.sdk.aiask.AIAskManager$getAIAskState$2
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.oplus.dmp.sdk.aiask.AIAskManager$getAIAskState$2 r0 = (com.oplus.dmp.sdk.aiask.AIAskManager$getAIAskState$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.dmp.sdk.aiask.AIAskManager$getAIAskState$2 r0 = new com.oplus.dmp.sdk.aiask.AIAskManager$getAIAskState$2
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 == r4) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            long r0 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x0071
        L_0x002e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0036:
            long r0 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x0060
        L_0x003c:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r7.checkDMPSupportFeature()
            if (r8 != 0) goto L_0x0048
            com.oplus.dmp.sdk.aiask.NotSupportState r7 = com.oplus.dmp.sdk.aiask.NotSupportState.INSTANCE
            return r7
        L_0x0048:
            long r5 = java.lang.System.currentTimeMillis()
            boolean r7 = r7.checkDMPCheckFeature()
            if (r7 == 0) goto L_0x0063
            com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SycnCpDmpCheckState r7 = com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback.SycnCpDmpCheckState.INSTANCE
            r0.J$0 = r5
            r0.label = r4
            java.lang.Object r8 = r7.getCheckState(r0)
            if (r8 != r1) goto L_0x005f
            return r1
        L_0x005f:
            r0 = r5
        L_0x0060:
            com.oplus.dmp.sdk.aiask.AIAskState r8 = (com.oplus.dmp.sdk.aiask.AIAskState) r8
            goto L_0x0073
        L_0x0063:
            com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SyncDmpCheckState r7 = com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback.SyncDmpCheckState.INSTANCE
            r0.J$0 = r5
            r0.label = r3
            java.lang.Object r8 = r7.getCheckState(r0)
            if (r8 != r1) goto L_0x0070
            return r1
        L_0x0070:
            r0 = r5
        L_0x0071:
            com.oplus.dmp.sdk.aiask.AIAskState r8 = (com.oplus.dmp.sdk.aiask.AIAskState) r8
        L_0x0073:
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r0
            int r7 = r8.stateCode()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getAIAskState suspend: ["
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = "] durationState: ["
            r0.append(r7)
            r0.append(r2)
            java.lang.String r7 = "]"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "AIAskManager"
            com.oplus.dmp.sdk.common.log.Logger.d(r1, r7, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.dmp.sdk.aiask.AIAskManager.getAIAskState(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
