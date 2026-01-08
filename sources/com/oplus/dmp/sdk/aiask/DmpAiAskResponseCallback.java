package com.oplus.dmp.sdk.aiask;

import android.os.Bundle;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.xr4;
import com.oplus.aiunit.vision.ydo;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.aiask.ExceptionState;
import com.oplus.dmp.sdk.aiask.RuntimeState;
import com.oplus.dmp.sdk.aiask.data.ReferenceFactory;
import com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback;
import com.oplus.dmp.sdk.aiask.util.TraceEventProcessor;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: DmpAiAskResponseCallback.kt */
@Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0014\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/DmpAiAskResponseCallback;", "Lcom/oplus/dmp/sdk/aiask/DmpResponseCallback;", "()V", "TAG", "", Constants.METHOD_CALLBACK, "Lcom/oplus/dmp/sdk/aiask/interfaces/DmpAIAskCallback;", "dummyDmpAIAskCallback", "com/oplus/dmp/sdk/aiask/DmpAiAskResponseCallback$dummyDmpAIAskCallback$1", "Lcom/oplus/dmp/sdk/aiask/DmpAiAskResponseCallback$dummyDmpAIAskCallback$1;", "method", "onResult", "", "code", "", "result", "extra", "Landroid/os/Bundle;", "setUp", "aiAskCallback", "tearDown", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DmpAiAskResponseCallback extends DmpResponseCallback {
    private static final String TAG = "DmpAiAskResponseCallback";
    private static DmpAIAskCallback callback;
    private static DmpAiAskResponseCallback$dummyDmpAIAskCallback$1 dummyDmpAIAskCallback;
    public static final DmpAiAskResponseCallback INSTANCE = new DmpAiAskResponseCallback();
    private static String method = "";

    static {
        DmpAiAskResponseCallback$dummyDmpAIAskCallback$1 dmpAiAskResponseCallback$dummyDmpAIAskCallback$1 = new DmpAiAskResponseCallback$dummyDmpAIAskCallback$1();
        dummyDmpAIAskCallback = dmpAiAskResponseCallback$dummyDmpAIAskCallback$1;
        callback = dmpAiAskResponseCallback$dummyDmpAIAskCallback$1;
    }

    private DmpAiAskResponseCallback() {
    }

    public static /* synthetic */ DmpAiAskResponseCallback setUp$default(DmpAiAskResponseCallback dmpAiAskResponseCallback, String str, DmpAIAskCallback dmpAIAskCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            dmpAIAskCallback = null;
        }
        return dmpAiAskResponseCallback.setUp(str, dmpAIAskCallback);
    }

    @Override // com.oplus.dmp.sdk.IApiCallback
    public void onResult(int i, String str, Bundle bundle) {
        Integer num;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        String string;
        String string2;
        String string3;
        if (bundle != null) {
            num = Integer.valueOf(bundle.getInt("errorCode"));
        } else {
            num = null;
        }
        if (bundle != null) {
            str2 = bundle.getString("errorMsg");
        } else {
            str2 = null;
        }
        String str6 = str2;
        if (bundle == null || (string3 = bundle.getString(AIAskManager.KEY_AI_SEARCH_QUERY_ID)) == null) {
            str3 = "";
        } else {
            str3 = string3;
        }
        if (bundle == null || (string2 = bundle.getString("content")) == null) {
            str4 = "";
        } else {
            str4 = string2;
        }
        if (bundle == null || (string = bundle.getString(AIAskManager.KEY_AI_SEARCH_DOC_INFO)) == null) {
            str5 = "";
        } else {
            str5 = string;
        }
        if (bundle != null) {
            z = bundle.getBoolean(AIAskManager.KEY_AI_SEARCH_IS_COMPLETED);
        } else {
            z = false;
        }
        String str7 = method;
        String pii = Logger.pii(str);
        String pii2 = Logger.pii(str4);
        String pii3 = Logger.pii(str5);
        StringBuilder sb = new StringBuilder();
        sb.append(str7);
        sb.append("  dmp code: ");
        sb.append(i);
        sb.append(", dmp msg: ");
        sb.append(pii);
        sb.append(", ai code: ");
        sb.append(num);
        sb.append(", \n                |ai msg: ");
        sb.append(str6);
        ydo.a(sb, ", queryId:", str3, " content:", pii2);
        sb.append(", \n                |isCompleted: ");
        sb.append(z);
        sb.append("\n                |docInfo:");
        sb.append(pii3);
        Logger.d(TAG, StringsKt.Y(sb.toString()), new Object[0]);
        if (i == -5 || i == -4) {
            String str8 = method;
            String pii4 = Logger.pii(str);
            StringBuilder b = xr4.b("local error method:", str8, " dmp api call error ", i, " msg: ");
            b.append(pii4);
            Logger.w(TAG, b.toString(), new Object[0]);
            callback.onAIAskStateChanged(new ExceptionState(i));
            callback.onResultResponse("", "code: " + num + " msg: " + str6, z);
        } else if (i != 0) {
            String str9 = method;
            String pii5 = Logger.pii(str);
            StringBuilder b2 = xr4.b("method:", str9, " dmp api call error ", i, " msg: ");
            b2.append(pii5);
            Logger.w(TAG, b2.toString(), new Object[0]);
            callback.onAIAskStateChanged(new ExceptionState(i));
            callback.onResultResponse(str3, "code: " + num + " msg: " + str6, z);
        } else {
            ErrorCodeHandler makeHandlerChain = CommonStateHandler.Companion.makeHandlerChain(new CommonStateHandler(SetsKt.setOf(NotSupportState.INSTANCE.getState()), DmpAiAskResponseCallback$onResult$noSupportStateHandler$1.INSTANCE, null, 4, null), new CommonStateHandler(PrepareState.Companion.getPrepareStateMap().keySet(), DmpAiAskResponseCallback$onResult$prepareStateHandler$1.INSTANCE, null, 4, null), new CommonStateHandler(SetsKt.setOf(Integer.valueOf(ReadyState.INSTANCE.stateCode())), DmpAiAskResponseCallback$onResult$readyStateHandler$1.INSTANCE, null, 4, null), new CommonStateHandler(RuntimeState.Companion.getRuntimeMap().keySet(), new Function1<Integer, Unit>(str3, str4, z, str5, bundle) { // from class: com.oplus.dmp.sdk.aiask.DmpAiAskResponseCallback$onResult$runtimeStateHandler$1
                final /* synthetic */ String $content;
                final /* synthetic */ String $docInfo;
                final /* synthetic */ Bundle $extra;
                final /* synthetic */ boolean $isCompleted;
                final /* synthetic */ String $queryId;

                {
                    this.$queryId = r1;
                    this.$content = r2;
                    this.$isCompleted = r3;
                    this.$docInfo = r4;
                    this.$extra = r5;
                }

                public final void invoke(int i2) {
                    Bundle bundle2;
                    boolean z4 = false;
                    Logger.d("DmpAiAskResponseCallback", bic.a("sdk transparent RuntimeState ", i2), new Object[0]);
                    RuntimeState.RuntimeStateEnum runtimeStateEnum = RuntimeState.RuntimeStateEnum.STATE_LOADING;
                    if (i2 == runtimeStateEnum.getCode()) {
                        Logger.d("DmpAiAskResponseCallback", "stream refresh screen", new Object[0]);
                        DmpAiAskResponseCallback.callback.onResultResponse(this.$queryId, this.$content, false);
                        DmpAiAskResponseCallback.callback.onAIAskStateChanged(new RuntimeState(runtimeStateEnum));
                        return;
                    }
                    RuntimeState.RuntimeStateEnum runtimeStateEnum2 = RuntimeState.RuntimeStateEnum.STATE_FINISH;
                    if (i2 != runtimeStateEnum2.getCode()) {
                        RuntimeState.RuntimeStateEnum fromInt = RuntimeState.Companion.fromInt(i2);
                        if (fromInt != null) {
                            DmpAiAskResponseCallback.callback.onAIAskStateChanged(new RuntimeState(fromInt));
                        }
                    } else if (this.$isCompleted) {
                        if (!(this.$docInfo.length() > 0) || !(!StringsKt.isBlank(this.$docInfo))) {
                            if (this.$content.length() > 0) {
                                z4 = true;
                            }
                            if (z4 && (!StringsKt.isBlank(this.$content))) {
                                DmpAiAskResponseCallback.callback.onAIAskStateChanged(new RuntimeState(runtimeStateEnum2));
                            }
                        } else {
                            Bundle bundle3 = this.$extra;
                            ArrayList parcelableArrayList = (bundle3 == null || (bundle2 = bundle3.getBundle(AIAskManager.KEY_AI_SEARCH_ACTION_INTENTS)) == null) ? null : bundle2.getParcelableArrayList(AIAskManager.KEY_AI_SEARCH_ACTION_INTENTS);
                            DmpAIAskCallback dmpAIAskCallback = DmpAiAskResponseCallback.callback;
                            String str10 = this.$queryId;
                            ReferenceFactory referenceFactory = ReferenceFactory.INSTANCE;
                            dmpAIAskCallback.onReferenceResponse(str10, referenceFactory.createDatas(this.$docInfo, parcelableArrayList));
                            DmpAiAskResponseCallback.callback.onSuggestQueryResponse(this.$queryId, referenceFactory.createProbe(this.$docInfo));
                            DmpAiAskResponseCallback.callback.onResultResponse(this.$queryId, this.$content, true);
                            DmpAiAskResponseCallback.callback.onAIAskStateChanged(new RuntimeState(runtimeStateEnum2));
                            TraceEventProcessor.Companion.getInstance().getResultResponseEvent().setQueryListOperate(referenceFactory.createProbe(this.$docInfo).toString());
                        }
                        AIAskManager.Companion.setLastFailedQuery(null);
                    }
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num2) {
                    invoke(num2.intValue());
                    return Unit.INSTANCE;
                }
            }, null, 4, null), new CommonStateHandler(ExceptionState.ExceptionStateConst.Companion.getErrorCodes(), new Function1<Integer, Unit>(str6) { // from class: com.oplus.dmp.sdk.aiask.DmpAiAskResponseCallback$onResult$exceptionStateHandler$1
                final /* synthetic */ String $errorMsg;

                {
                    this.$errorMsg = r1;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num2) {
                    invoke(num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i2) {
                    String str10 = DmpAiAskResponseCallback.method;
                    String str11 = this.$errorMsg;
                    StringBuilder b3 = xr4.b("llm error ", str10, " return code ", i2, " msg: ");
                    b3.append(str11);
                    Logger.w("DmpAiAskResponseCallback", b3.toString(), new Object[0]);
                    DmpAiAskResponseCallback.callback.onAIAskStateChanged(new ExceptionState(i2));
                    if (i2 != 100101 && i2 != 107 && i2 != 100102 && i2 != 3000502 && i2 != 200001) {
                        AIAskManager.Companion.setLastFailedQuery(null);
                    }
                }
            }, null, 4, null));
            if (bundle == null) {
                callback.onAIAskStateChanged(new ExceptionState(-6));
                callback.onResultResponse("", "code: -6 msg: remote no msg", true);
            } else if (num != null) {
                if (!makeHandlerChain.handleErrorCode(num.intValue())) {
                    Logger.d(TAG, "not in status code chain, need special check " + num, new Object[0]);
                    if (num.intValue() == 0) {
                        if (z) {
                            if (str5.length() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2 || !(!StringsKt.isBlank(str5))) {
                                if (str4.length() > 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3 && (true ^ StringsKt.isBlank(str4))) {
                                    callback.onAIAskStateChanged(new RuntimeState(RuntimeState.RuntimeStateEnum.STATE_FINISH));
                                }
                            } else {
                                Bundle bundle2 = bundle.getBundle(AIAskManager.KEY_AI_SEARCH_ACTION_INTENTS);
                                if (bundle2 != null) {
                                    arrayList = bundle2.getParcelableArrayList(AIAskManager.KEY_AI_SEARCH_ACTION_INTENT);
                                } else {
                                    arrayList = null;
                                }
                                callback.onResultResponse(str3, str4, true);
                                DmpAIAskCallback dmpAIAskCallback = callback;
                                ReferenceFactory referenceFactory = ReferenceFactory.INSTANCE;
                                dmpAIAskCallback.onReferenceResponse(str3, referenceFactory.createDatas(str5, arrayList));
                                callback.onSuggestQueryResponse(str3, referenceFactory.createProbe(str5));
                                callback.onAIAskStateChanged(new RuntimeState(RuntimeState.RuntimeStateEnum.STATE_FINISH));
                            }
                        }
                        StringBuilder a2 = xdo.a("no defined errorCode ", method, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, Logger.pii(str4), SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                        a2.append(str6);
                        Logger.w(TAG, a2.toString(), new Object[0]);
                        return;
                    }
                    Logger.w(TAG, "unknown ai unit error " + num, new Object[0]);
                    callback.onAIAskStateChanged(new ExceptionState(100007));
                    TraceEventProcessor.Companion companion = TraceEventProcessor.Companion;
                    if (companion.getInstance().getDisplayResultEvent().getResultCode() != -4 && num.intValue() != 0) {
                        TraceEventProcessor instance = companion.getInstance();
                        int intValue = num.intValue();
                        if (str6 == null) {
                            str6 = "";
                        }
                        instance.pushDisplayResultFailEvent(intValue, str6);
                        return;
                    }
                    return;
                }
                Logger.d(TAG, method + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + num + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + str6 + " handle complete", new Object[0]);
            }
        }
    }

    public final DmpAiAskResponseCallback setUp(String str, DmpAIAskCallback dmpAIAskCallback) {
        Intrinsics.checkNotNullParameter(str, "method");
        method = str;
        if (dmpAIAskCallback == null) {
            dmpAIAskCallback = dummyDmpAIAskCallback;
        }
        callback = dmpAIAskCallback;
        return this;
    }

    public final void tearDown() {
        callback = dummyDmpAIAskCallback;
    }
}
