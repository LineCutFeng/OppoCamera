package com.oplus.dmp.sdk.aiask.util;

import android.os.Bundle;
import com.oplus.aiunit.vision.cm0;
import com.oplus.aiunit.vision.cx7;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.o58;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.yn;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TraceEventProcessor.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 02\u00020\u0001:\u00040123B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010&\u001a\u00020'J\u0016\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0012J\u0006\u0010,\u001a\u00020'J\u0006\u0010-\u001a\u00020'J\b\u0010.\u001a\u00020'H\u0002J\b\u0010/\u001a\u00020'H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001a\u0010\u001a\u001a\u00020\u001bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u00064"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor;", "", "()V", "displayResultEvent", "Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor$DisplayResultEvent;", "getDisplayResultEvent", "()Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor$DisplayResultEvent;", "setDisplayResultEvent", "(Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor$DisplayResultEvent;)V", "displayResultFinish", "", "pageEndTime", "", "getPageEndTime", "()J", "setPageEndTime", "(J)V", AIAskManager.KEY_AI_SEARCH_QUERY_ID, "", "getQueryId", "()Ljava/lang/String;", "setQueryId", "(Ljava/lang/String;)V", "resultFullDisplayTime", "getResultFullDisplayTime", "setResultFullDisplayTime", "resultResponseEvent", "Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor$ResultResponseEvent;", "getResultResponseEvent", "()Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor$ResultResponseEvent;", "setResultResponseEvent", "(Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor$ResultResponseEvent;)V", "stateChangedExceptionEvent", "Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor$StateChangedExceptionEvent;", "getStateChangedExceptionEvent", "()Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor$StateChangedExceptionEvent;", "setStateChangedExceptionEvent", "(Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor$StateChangedExceptionEvent;)V", "pushDisplayResult", "", "pushDisplayResultFailEvent", "errorCode", "", "errorMsg", "pushResultResponse", "pushStateChangedExceptionEvent", "resetDisplayResult", "resetResultResponse", "Companion", "DisplayResultEvent", "ResultResponseEvent", AIAskManager.TRACE_EVENT_STATE_CHANGED_EXCEPTION, "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TraceEventProcessor {
    private static final String TAG = "TraceEventProcessor";
    private static long startAiAskTime;
    private boolean displayResultFinish;
    private long pageEndTime;
    private long resultFullDisplayTime;
    public static final Companion Companion = new Companion(null);
    private static final Lazy<TraceEventProcessor> sInstance$delegate = LazyKt.lazy(TraceEventProcessor$Companion$sInstance$2.INSTANCE);
    private String queryId = "";
    private DisplayResultEvent displayResultEvent = new DisplayResultEvent(null, null, 0, 0, null, 31, null);
    private ResultResponseEvent resultResponseEvent = new ResultResponseEvent(null, null, false, false, null, null, 63, null);
    private StateChangedExceptionEvent stateChangedExceptionEvent = new StateChangedExceptionEvent(null, 0, 3, null);

    /* compiled from: TraceEventProcessor.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0011\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor$Companion;", "", "()V", "TAG", "", "sInstance", "Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor;", "getSInstance", "()Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor;", "sInstance$delegate", "Lkotlin/Lazy;", "startAiAskTime", "", "getStartAiAskTime", "()J", "setStartAiAskTime", "(J)V", "getInstance", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final TraceEventProcessor getSInstance() {
            return (TraceEventProcessor) TraceEventProcessor.sInstance$delegate.getValue();
        }

        public final TraceEventProcessor getInstance() {
            return getSInstance();
        }

        public final long getStartAiAskTime() {
            return TraceEventProcessor.startAiAskTime;
        }

        public final void setStartAiAskTime(long j) {
            TraceEventProcessor.startAiAskTime = j;
        }

        private Companion() {
        }
    }

    /* compiled from: TraceEventProcessor.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J;\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\bHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\t\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006&"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor$DisplayResultEvent;", "", AIAskManager.KEY_AI_SEARCH_QUERY_ID, "", AIAskManager.TRACE_EVENT_KEY_DURATION_TIME, AIAskManager.TRACE_EVENT_KEY_FIRST_WORD_DURATION, "", AIAskManager.TRACE_EVENT_KEY_RESULT_CODE, "", "errorMessage", "(Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;)V", "getDurationTime", "()Ljava/lang/String;", "setDurationTime", "(Ljava/lang/String;)V", "getErrorMessage", "setErrorMessage", "getFirstWordDuration", "()J", "setFirstWordDuration", "(J)V", "getQueryId", "setQueryId", "getResultCode", "()I", "setResultCode", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DisplayResultEvent {
        private String durationTime;
        private String errorMessage;
        private long firstWordDuration;
        private String queryId;
        private int resultCode;

        public DisplayResultEvent() {
            this(null, null, 0, 0, null, 31, null);
        }

        public static /* synthetic */ DisplayResultEvent copy$default(DisplayResultEvent displayResultEvent, String str, String str2, long j, int i, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = displayResultEvent.queryId;
            }
            if ((i2 & 2) != 0) {
                str2 = displayResultEvent.durationTime;
            }
            if ((i2 & 4) != 0) {
                j = displayResultEvent.firstWordDuration;
            }
            if ((i2 & 8) != 0) {
                i = displayResultEvent.resultCode;
            }
            if ((i2 & 16) != 0) {
                str3 = displayResultEvent.errorMessage;
            }
            return displayResultEvent.copy(str, str2, j, i, str3);
        }

        public final String component1() {
            return this.queryId;
        }

        public final String component2() {
            return this.durationTime;
        }

        public final long component3() {
            return this.firstWordDuration;
        }

        public final int component4() {
            return this.resultCode;
        }

        public final String component5() {
            return this.errorMessage;
        }

        public final DisplayResultEvent copy(String str, String str2, long j, int i, String str3) {
            Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID);
            Intrinsics.checkNotNullParameter(str2, AIAskManager.TRACE_EVENT_KEY_DURATION_TIME);
            Intrinsics.checkNotNullParameter(str3, "errorMessage");
            return new DisplayResultEvent(str, str2, j, i, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DisplayResultEvent)) {
                return false;
            }
            DisplayResultEvent displayResultEvent = (DisplayResultEvent) obj;
            if (Intrinsics.areEqual(this.queryId, displayResultEvent.queryId) && Intrinsics.areEqual(this.durationTime, displayResultEvent.durationTime) && this.firstWordDuration == displayResultEvent.firstWordDuration && this.resultCode == displayResultEvent.resultCode && Intrinsics.areEqual(this.errorMessage, displayResultEvent.errorMessage)) {
                return true;
            }
            return false;
        }

        public final String getDurationTime() {
            return this.durationTime;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final long getFirstWordDuration() {
            return this.firstWordDuration;
        }

        public final String getQueryId() {
            return this.queryId;
        }

        public final int getResultCode() {
            return this.resultCode;
        }

        public int hashCode() {
            return this.errorMessage.hashCode() + l65.a(this.resultCode, u8b.a(this.firstWordDuration, nl.b(this.durationTime, this.queryId.hashCode() * 31, 31), 31), 31);
        }

        public final void setDurationTime(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.durationTime = str;
        }

        public final void setErrorMessage(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.errorMessage = str;
        }

        public final void setFirstWordDuration(long j) {
            this.firstWordDuration = j;
        }

        public final void setQueryId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.queryId = str;
        }

        public final void setResultCode(int i) {
            this.resultCode = i;
        }

        public String toString() {
            String str = this.queryId;
            String str2 = this.durationTime;
            long j = this.firstWordDuration;
            int i = this.resultCode;
            String str3 = this.errorMessage;
            StringBuilder a2 = xdo.a("DisplayResultEvent(queryId=", str, ", durationTime=", str2, ", firstWordDuration=");
            a2.append(j);
            a2.append(", resultCode=");
            a2.append(i);
            return o58.a(a2, ", errorMessage=", str3, ")");
        }

        public DisplayResultEvent(String str, String str2, long j, int i, String str3) {
            cx7.a(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID, str2, AIAskManager.TRACE_EVENT_KEY_DURATION_TIME, str3, "errorMessage");
            this.queryId = str;
            this.durationTime = str2;
            this.firstWordDuration = j;
            this.resultCode = i;
            this.errorMessage = str3;
        }

        public /* synthetic */ DisplayResultEvent(String str, String str2, long j, int i, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? 0 : j, (i2 & 8) != 0 ? -1 : i, (i2 & 16) != 0 ? "" : str3);
        }
    }

    /* compiled from: TraceEventProcessor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b \b\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\u0015\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003JQ\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\nHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u000b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014¨\u0006*"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor$ResultResponseEvent;", "", AIAskManager.KEY_AI_SEARCH_QUERY_ID, "", AIAskManager.TRACE_EVENT_KEY_DURATION_TIME, AIAskManager.TRACE_EVENT_KEY_EXPAND, "", AIAskManager.TRACE_EVENT_KEY_SUMMARY_OPERATE, AIAskManager.TRACE_EVENT_KEY_REFERENCE_OPERATE, "", "", AIAskManager.TRACE_EVENT_KEY_QUERY_LIST_OPERATE, "(Ljava/lang/String;Ljava/lang/String;ZZLjava/util/Map;Ljava/lang/String;)V", "getDurationTime", "()Ljava/lang/String;", "setDurationTime", "(Ljava/lang/String;)V", "getExpand", "()Z", "setExpand", "(Z)V", "getQueryId", "setQueryId", "getQueryListOperate", "setQueryListOperate", "getReferenceOperate", "()Ljava/util/Map;", "setReferenceOperate", "(Ljava/util/Map;)V", "getSummaryOperate", "setSummaryOperate", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class ResultResponseEvent {
        private String durationTime;
        private boolean expand;
        private String queryId;
        private String queryListOperate;
        private Map<String, Integer> referenceOperate;
        private boolean summaryOperate;

        public ResultResponseEvent() {
            this(null, null, false, false, null, null, 63, null);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.oplus.dmp.sdk.aiask.util.TraceEventProcessor$ResultResponseEvent */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ResultResponseEvent copy$default(ResultResponseEvent resultResponseEvent, String str, String str2, boolean z, boolean z2, Map map, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = resultResponseEvent.queryId;
            }
            if ((i & 2) != 0) {
                str2 = resultResponseEvent.durationTime;
            }
            if ((i & 4) != 0) {
                z = resultResponseEvent.expand;
            }
            if ((i & 8) != 0) {
                z2 = resultResponseEvent.summaryOperate;
            }
            if ((i & 16) != 0) {
                map = resultResponseEvent.referenceOperate;
            }
            if ((i & 32) != 0) {
                str3 = resultResponseEvent.queryListOperate;
            }
            return resultResponseEvent.copy(str, str2, z, z2, map, str3);
        }

        public final String component1() {
            return this.queryId;
        }

        public final String component2() {
            return this.durationTime;
        }

        public final boolean component3() {
            return this.expand;
        }

        public final boolean component4() {
            return this.summaryOperate;
        }

        public final Map<String, Integer> component5() {
            return this.referenceOperate;
        }

        public final String component6() {
            return this.queryListOperate;
        }

        public final ResultResponseEvent copy(String str, String str2, boolean z, boolean z2, Map<String, Integer> map, String str3) {
            Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID);
            Intrinsics.checkNotNullParameter(str2, AIAskManager.TRACE_EVENT_KEY_DURATION_TIME);
            Intrinsics.checkNotNullParameter(map, AIAskManager.TRACE_EVENT_KEY_REFERENCE_OPERATE);
            Intrinsics.checkNotNullParameter(str3, AIAskManager.TRACE_EVENT_KEY_QUERY_LIST_OPERATE);
            return new ResultResponseEvent(str, str2, z, z2, map, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResultResponseEvent)) {
                return false;
            }
            ResultResponseEvent resultResponseEvent = (ResultResponseEvent) obj;
            if (Intrinsics.areEqual(this.queryId, resultResponseEvent.queryId) && Intrinsics.areEqual(this.durationTime, resultResponseEvent.durationTime) && this.expand == resultResponseEvent.expand && this.summaryOperate == resultResponseEvent.summaryOperate && Intrinsics.areEqual(this.referenceOperate, resultResponseEvent.referenceOperate) && Intrinsics.areEqual(this.queryListOperate, resultResponseEvent.queryListOperate)) {
                return true;
            }
            return false;
        }

        public final String getDurationTime() {
            return this.durationTime;
        }

        public final boolean getExpand() {
            return this.expand;
        }

        public final String getQueryId() {
            return this.queryId;
        }

        public final String getQueryListOperate() {
            return this.queryListOperate;
        }

        public final Map<String, Integer> getReferenceOperate() {
            return this.referenceOperate;
        }

        public final boolean getSummaryOperate() {
            return this.summaryOperate;
        }

        public int hashCode() {
            int a2 = rd5.a(this.summaryOperate, rd5.a(this.expand, nl.b(this.durationTime, this.queryId.hashCode() * 31, 31), 31), 31);
            return this.queryListOperate.hashCode() + ((this.referenceOperate.hashCode() + a2) * 31);
        }

        public final void setDurationTime(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.durationTime = str;
        }

        public final void setExpand(boolean z) {
            this.expand = z;
        }

        public final void setQueryId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.queryId = str;
        }

        public final void setQueryListOperate(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.queryListOperate = str;
        }

        public final void setReferenceOperate(Map<String, Integer> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.referenceOperate = map;
        }

        public final void setSummaryOperate(boolean z) {
            this.summaryOperate = z;
        }

        public String toString() {
            String str = this.queryId;
            String str2 = this.durationTime;
            boolean z = this.expand;
            boolean z2 = this.summaryOperate;
            Map<String, Integer> map = this.referenceOperate;
            String str3 = this.queryListOperate;
            StringBuilder a2 = xdo.a("ResultResponseEvent(queryId=", str, ", durationTime=", str2, ", expand=");
            cm0.b(a2, z, ", summaryOperate=", z2, ", referenceOperate=");
            a2.append(map);
            a2.append(", queryListOperate=");
            a2.append(str3);
            a2.append(")");
            return a2.toString();
        }

        public ResultResponseEvent(String str, String str2, boolean z, boolean z2, Map<String, Integer> map, String str3) {
            Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID);
            Intrinsics.checkNotNullParameter(str2, AIAskManager.TRACE_EVENT_KEY_DURATION_TIME);
            Intrinsics.checkNotNullParameter(map, AIAskManager.TRACE_EVENT_KEY_REFERENCE_OPERATE);
            Intrinsics.checkNotNullParameter(str3, AIAskManager.TRACE_EVENT_KEY_QUERY_LIST_OPERATE);
            this.queryId = str;
            this.durationTime = str2;
            this.expand = z;
            this.summaryOperate = z2;
            this.referenceOperate = map;
            this.queryListOperate = str3;
        }

        public /* synthetic */ ResultResponseEvent(String str, String str2, boolean z, boolean z2, Map map, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? new LinkedHashMap() : map, (i & 32) != 0 ? "" : str3);
        }
    }

    /* compiled from: TraceEventProcessor.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor$StateChangedExceptionEvent;", "", "currentTime", "", "errorCode", "", "(Ljava/lang/String;I)V", "getCurrentTime", "()Ljava/lang/String;", "setCurrentTime", "(Ljava/lang/String;)V", "getErrorCode", "()I", "setErrorCode", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class StateChangedExceptionEvent {
        private String currentTime;
        private int errorCode;

        public StateChangedExceptionEvent() {
            this(null, 0, 3, null);
        }

        public static /* synthetic */ StateChangedExceptionEvent copy$default(StateChangedExceptionEvent stateChangedExceptionEvent, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stateChangedExceptionEvent.currentTime;
            }
            if ((i2 & 2) != 0) {
                i = stateChangedExceptionEvent.errorCode;
            }
            return stateChangedExceptionEvent.copy(str, i);
        }

        public final String component1() {
            return this.currentTime;
        }

        public final int component2() {
            return this.errorCode;
        }

        public final StateChangedExceptionEvent copy(String str, int i) {
            Intrinsics.checkNotNullParameter(str, "currentTime");
            return new StateChangedExceptionEvent(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StateChangedExceptionEvent)) {
                return false;
            }
            StateChangedExceptionEvent stateChangedExceptionEvent = (StateChangedExceptionEvent) obj;
            if (Intrinsics.areEqual(this.currentTime, stateChangedExceptionEvent.currentTime) && this.errorCode == stateChangedExceptionEvent.errorCode) {
                return true;
            }
            return false;
        }

        public final String getCurrentTime() {
            return this.currentTime;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }

        public int hashCode() {
            return Integer.hashCode(this.errorCode) + (this.currentTime.hashCode() * 31);
        }

        public final void setCurrentTime(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.currentTime = str;
        }

        public final void setErrorCode(int i) {
            this.errorCode = i;
        }

        public String toString() {
            String str = this.currentTime;
            int i = this.errorCode;
            return "StateChangedExceptionEvent(currentTime=" + str + ", errorCode=" + i + ")";
        }

        public StateChangedExceptionEvent(String str, int i) {
            Intrinsics.checkNotNullParameter(str, "currentTime");
            this.currentTime = str;
            this.errorCode = i;
        }

        public /* synthetic */ StateChangedExceptionEvent(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? -1 : i);
        }
    }

    private final void resetDisplayResult() {
        this.displayResultEvent.setDurationTime("");
        this.displayResultEvent.setFirstWordDuration(0);
        this.displayResultEvent.setErrorMessage("");
    }

    private final void resetResultResponse() {
        this.resultResponseEvent.setDurationTime("");
        this.resultResponseEvent.setExpand(false);
        this.resultResponseEvent.setSummaryOperate(false);
        this.resultResponseEvent.setReferenceOperate(new LinkedHashMap());
        this.resultResponseEvent.setQueryListOperate("");
    }

    public final DisplayResultEvent getDisplayResultEvent() {
        return this.displayResultEvent;
    }

    public final long getPageEndTime() {
        return this.pageEndTime;
    }

    public final String getQueryId() {
        return this.queryId;
    }

    public final long getResultFullDisplayTime() {
        return this.resultFullDisplayTime;
    }

    public final ResultResponseEvent getResultResponseEvent() {
        return this.resultResponseEvent;
    }

    public final StateChangedExceptionEvent getStateChangedExceptionEvent() {
        return this.stateChangedExceptionEvent;
    }

    public final void pushDisplayResult() {
        if (!Intrinsics.areEqual(this.queryId, this.displayResultEvent.getQueryId())) {
            Bundle a2 = yn.a(AIAskManager.TRACE_EVENT_CATEGORY, AIAskManager.TRACE_EVENT_CATEGORY_DISPLAY_RESULT);
            a2.putString(AIAskManager.KEY_AI_SEARCH_QUERY_ID, this.displayResultEvent.getQueryId());
            a2.putString(AIAskManager.TRACE_EVENT_KEY_DURATION_TIME, this.displayResultEvent.getDurationTime());
            a2.putLong(AIAskManager.TRACE_EVENT_KEY_FIRST_WORD_DURATION, this.displayResultEvent.getFirstWordDuration());
            a2.putInt(AIAskManager.TRACE_EVENT_KEY_RESULT_CODE, this.displayResultEvent.getResultCode());
            a2.putString("errorMessage", this.displayResultEvent.getErrorMessage());
            AIAskManager.Companion.getInstance().traceEvent(a2);
            this.queryId = this.displayResultEvent.getQueryId();
            this.displayResultFinish = true;
            resetDisplayResult();
        }
    }

    public final void pushDisplayResultFailEvent(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "errorMsg");
        this.displayResultEvent.setResultCode(i);
        this.displayResultEvent.setDurationTime("");
        this.displayResultEvent.setFirstWordDuration(-1);
        this.displayResultEvent.setErrorMessage(str);
        pushDisplayResult();
    }

    public final void pushResultResponse() {
        if (this.displayResultFinish) {
            this.resultResponseEvent.setDurationTime(String.valueOf(this.pageEndTime - this.resultFullDisplayTime));
            Bundle bundle = new Bundle();
            bundle.putString(AIAskManager.TRACE_EVENT_CATEGORY, AIAskManager.TRACE_EVENT_CATEGORY_RESULT_RESPONSE);
            bundle.putString(AIAskManager.KEY_AI_SEARCH_QUERY_ID, this.resultResponseEvent.getQueryId());
            bundle.putString(AIAskManager.TRACE_EVENT_KEY_DURATION_TIME, this.resultResponseEvent.getDurationTime());
            bundle.putBoolean(AIAskManager.TRACE_EVENT_KEY_EXPAND, this.resultResponseEvent.getExpand());
            bundle.putBoolean(AIAskManager.TRACE_EVENT_KEY_SUMMARY_OPERATE, this.resultResponseEvent.getSummaryOperate());
            bundle.putString(AIAskManager.TRACE_EVENT_KEY_REFERENCE_OPERATE, this.resultResponseEvent.getReferenceOperate().toString());
            bundle.putString(AIAskManager.TRACE_EVENT_KEY_QUERY_LIST_OPERATE, this.resultResponseEvent.getQueryListOperate());
            AIAskManager.Companion.getInstance().traceEvent(bundle);
            this.displayResultFinish = false;
            resetResultResponse();
        }
    }

    public final void pushStateChangedExceptionEvent() {
        Bundle a2 = yn.a(AIAskManager.TRACE_EVENT_CATEGORY, AIAskManager.TRACE_EVENT_STATE_CHANGED_EXCEPTION);
        a2.putString(AIAskManager.KEY_AI_SEARCH_CURRENT_TIME_STAMP, this.stateChangedExceptionEvent.getCurrentTime());
        a2.putInt(AIAskManager.TRACE_EVENT_KEY_EXCEPTION_ERROR_CODE, this.stateChangedExceptionEvent.getErrorCode());
        AIAskManager.Companion.getInstance().traceEvent(a2);
    }

    public final void setDisplayResultEvent(DisplayResultEvent displayResultEvent) {
        Intrinsics.checkNotNullParameter(displayResultEvent, "<set-?>");
        this.displayResultEvent = displayResultEvent;
    }

    public final void setPageEndTime(long j) {
        this.pageEndTime = j;
    }

    public final void setQueryId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.queryId = str;
    }

    public final void setResultFullDisplayTime(long j) {
        this.resultFullDisplayTime = j;
    }

    public final void setResultResponseEvent(ResultResponseEvent resultResponseEvent) {
        Intrinsics.checkNotNullParameter(resultResponseEvent, "<set-?>");
        this.resultResponseEvent = resultResponseEvent;
    }

    public final void setStateChangedExceptionEvent(StateChangedExceptionEvent stateChangedExceptionEvent) {
        Intrinsics.checkNotNullParameter(stateChangedExceptionEvent, "<set-?>");
        this.stateChangedExceptionEvent = stateChangedExceptionEvent;
    }
}
