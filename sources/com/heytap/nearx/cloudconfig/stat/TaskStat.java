package com.heytap.nearx.cloudconfig.stat;

import android.content.Context;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.heytap.nearx.cloudconfig.api.ExceptionHandler;
import com.heytap.nearx.cloudconfig.api.IConfigStateListener;
import com.heytap.nearx.cloudconfig.device.DeviceInfo;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.u8b;
import com.oplus.backup.sdk.common.utils.Constants;
import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TaskStat.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b1\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u0000 T2\u00020\u0001:\u0001TB§\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019¢\u0006\u0002\u0010\u001bJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\u0015\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0011HÆ\u0003J\t\u00109\u001a\u00020\u0013HÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015HÆ\u0003J\t\u0010;\u001a\u00020\u0017HÆ\u0003J\u0017\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\t\u0010@\u001a\u00020\tHÆ\u0003J\t\u0010A\u001a\u00020\tHÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\rHÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J¿\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019HÆ\u0001J\u0013\u0010F\u001a\u00020\u00032\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020\tHÖ\u0001J\u0006\u0010I\u001a\u00020\u0003J\u000e\u0010J\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020LJ\u001a\u0010M\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020\t2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u0001J\u001c\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00112\u0006\u0010Q\u001a\u00020RJ\t\u0010S\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001f\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001a\u0010\u000f\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\"\"\u0004\b1\u00102R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\"¨\u0006U"}, d2 = {"Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "", "report", "", "productId", "", "packageName", "configId", "configType", "", "version", "netType", "timeStamp", "", "clientVersion", "taskStep", "condition", "", "exceptionHandler", "Lcom/heytap/nearx/cloudconfig/api/ExceptionHandler;", "errorMessage", "", "stateListener", "Lcom/heytap/nearx/cloudconfig/api/IConfigStateListener;", "logAction", "Lkotlin/Function1;", "", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;JLjava/lang/String;ILjava/util/Map;Lcom/heytap/nearx/cloudconfig/api/ExceptionHandler;Ljava/util/List;Lcom/heytap/nearx/cloudconfig/api/IConfigStateListener;Lkotlin/jvm/functions/Function1;)V", "getClientVersion", "()Ljava/lang/String;", "getCondition", "()Ljava/util/Map;", "getConfigId", "getConfigType", "()I", "getErrorMessage", "()Ljava/util/List;", "getExceptionHandler", "()Lcom/heytap/nearx/cloudconfig/api/ExceptionHandler;", "getLogAction", "()Lkotlin/jvm/functions/Function1;", "getNetType", "getPackageName", "getProductId", "getReport", "()Z", "getStateListener", "()Lcom/heytap/nearx/cloudconfig/api/IConfigStateListener;", "getTaskStep", "setTaskStep", "(I)V", "getTimeStamp", "()J", "getVersion", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "isSuccess", "onException", "e", "", "setStep", "step", MapBundleKey.MapObjKey.OBJ_SL_OBJ, "toMap", "context", "Landroid/content/Context;", "toString", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class TaskStat {
    public static final Companion Companion = new Companion(null);
    private static final Lazy sampleRandom$delegate = LazyKt.lazy(TaskStat$Companion$sampleRandom$2.INSTANCE);
    private final String clientVersion;
    private final Map<String, String> condition;
    private final String configId;
    private final int configType;
    private final List<String> errorMessage;
    private final ExceptionHandler exceptionHandler;
    private final Function1<String, Unit> logAction;
    private final String netType;
    private final String packageName;
    private final String productId;
    private final boolean report;
    private final IConfigStateListener stateListener;
    private int taskStep;
    private final long timeStamp;
    private final int version;

    /* compiled from: TaskStat.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jp\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aR\u001b\u0010\u0003\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001c"}, d2 = {"Lcom/heytap/nearx/cloudconfig/stat/TaskStat$Companion;", "", "()V", "sampleRandom", "Ljava/security/SecureRandom;", "getSampleRandom", "()Ljava/security/SecureRandom;", "sampleRandom$delegate", "Lkotlin/Lazy;", "newStat", "Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "sampleRatio", "", "productId", "", "configId", "configType", "version", "packageName", "condition", "", "exceptionHandler", "Lcom/heytap/nearx/cloudconfig/api/ExceptionHandler;", "stateListener", "Lcom/heytap/nearx/cloudconfig/api/IConfigStateListener;", "logAction", "Lkotlin/Function1;", "", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        private final SecureRandom getSampleRandom() {
            return (SecureRandom) TaskStat.sampleRandom$delegate.getValue();
        }

        public final TaskStat newStat(int i, String str, String str2, int i2, int i3, String str3, Map<String, String> map, ExceptionHandler exceptionHandler, IConfigStateListener iConfigStateListener, Function1<? super String, Unit> function1) {
            Intrinsics.checkParameterIsNotNull(str, "productId");
            Intrinsics.checkParameterIsNotNull(str2, "configId");
            Intrinsics.checkParameterIsNotNull(str3, "packageName");
            Intrinsics.checkParameterIsNotNull(map, "condition");
            Intrinsics.checkParameterIsNotNull(exceptionHandler, "exceptionHandler");
            Intrinsics.checkParameterIsNotNull(iConfigStateListener, "stateListener");
            boolean z = true;
            if (getSampleRandom().nextInt(100) + 1 > i) {
                z = false;
            }
            return new TaskStat(z, str, str3, str2, i2, i3, "", System.currentTimeMillis(), "2.4.2.5", 0, map, exceptionHandler, new CopyOnWriteArrayList(), iConfigStateListener, function1);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r27v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public TaskStat(boolean z, String str, String str2, String str3, int i, int i2, String str4, long j, String str5, int i3, Map<String, String> map, ExceptionHandler exceptionHandler, List<String> list, IConfigStateListener iConfigStateListener, Function1<? super String, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(str, "productId");
        Intrinsics.checkParameterIsNotNull(str2, "packageName");
        Intrinsics.checkParameterIsNotNull(str3, "configId");
        Intrinsics.checkParameterIsNotNull(str4, "netType");
        Intrinsics.checkParameterIsNotNull(str5, "clientVersion");
        Intrinsics.checkParameterIsNotNull(map, "condition");
        Intrinsics.checkParameterIsNotNull(exceptionHandler, "exceptionHandler");
        Intrinsics.checkParameterIsNotNull(list, "errorMessage");
        Intrinsics.checkParameterIsNotNull(iConfigStateListener, "stateListener");
        this.report = z;
        this.productId = str;
        this.packageName = str2;
        this.configId = str3;
        this.configType = i;
        this.version = i2;
        this.netType = str4;
        this.timeStamp = j;
        this.clientVersion = str5;
        this.taskStep = i3;
        this.condition = map;
        this.exceptionHandler = exceptionHandler;
        this.errorMessage = list;
        this.stateListener = iConfigStateListener;
        this.logAction = function1;
    }

    public static /* synthetic */ TaskStat copy$default(TaskStat taskStat, boolean z, String str, String str2, String str3, int i, int i2, String str4, long j, String str5, int i3, Map map, ExceptionHandler exceptionHandler, List list, IConfigStateListener iConfigStateListener, Function1 function1, int i4, Object obj) {
        boolean z2;
        String str6;
        String str7;
        String str8;
        int i5;
        int i6;
        String str9;
        long j2;
        String str10;
        int i7;
        Map map2;
        ExceptionHandler exceptionHandler2;
        List list2;
        IConfigStateListener iConfigStateListener2;
        Function1 function12;
        if ((i4 & 1) != 0) {
            z2 = taskStat.report;
        } else {
            z2 = z;
        }
        if ((i4 & 2) != 0) {
            str6 = taskStat.productId;
        } else {
            str6 = str;
        }
        if ((i4 & 4) != 0) {
            str7 = taskStat.packageName;
        } else {
            str7 = str2;
        }
        if ((i4 & 8) != 0) {
            str8 = taskStat.configId;
        } else {
            str8 = str3;
        }
        if ((i4 & 16) != 0) {
            i5 = taskStat.configType;
        } else {
            i5 = i;
        }
        if ((i4 & 32) != 0) {
            i6 = taskStat.version;
        } else {
            i6 = i2;
        }
        if ((i4 & 64) != 0) {
            str9 = taskStat.netType;
        } else {
            str9 = str4;
        }
        if ((i4 & 128) != 0) {
            j2 = taskStat.timeStamp;
        } else {
            j2 = j;
        }
        if ((i4 & 256) != 0) {
            str10 = taskStat.clientVersion;
        } else {
            str10 = str5;
        }
        if ((i4 & 512) != 0) {
            i7 = taskStat.taskStep;
        } else {
            i7 = i3;
        }
        if ((i4 & 1024) != 0) {
            map2 = taskStat.condition;
        } else {
            map2 = map;
        }
        if ((i4 & 2048) != 0) {
            exceptionHandler2 = taskStat.exceptionHandler;
        } else {
            exceptionHandler2 = exceptionHandler;
        }
        if ((i4 & 4096) != 0) {
            list2 = taskStat.errorMessage;
        } else {
            list2 = list;
        }
        if ((i4 & 8192) != 0) {
            iConfigStateListener2 = taskStat.stateListener;
        } else {
            iConfigStateListener2 = iConfigStateListener;
        }
        if ((i4 & 16384) != 0) {
            function12 = taskStat.logAction;
        } else {
            function12 = function1;
        }
        return taskStat.copy(z2, str6, str7, str8, i5, i6, str9, j2, str10, i7, map2, exceptionHandler2, list2, iConfigStateListener2, function12);
    }

    public static /* synthetic */ void setStep$default(TaskStat taskStat, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            obj = null;
        }
        taskStat.setStep(i, obj);
    }

    public final boolean component1() {
        return this.report;
    }

    public final int component10() {
        return this.taskStep;
    }

    public final Map<String, String> component11() {
        return this.condition;
    }

    public final ExceptionHandler component12() {
        return this.exceptionHandler;
    }

    public final List<String> component13() {
        return this.errorMessage;
    }

    public final IConfigStateListener component14() {
        return this.stateListener;
    }

    public final Function1<String, Unit> component15() {
        return this.logAction;
    }

    public final String component2() {
        return this.productId;
    }

    public final String component3() {
        return this.packageName;
    }

    public final String component4() {
        return this.configId;
    }

    public final int component5() {
        return this.configType;
    }

    public final int component6() {
        return this.version;
    }

    public final String component7() {
        return this.netType;
    }

    public final long component8() {
        return this.timeStamp;
    }

    public final String component9() {
        return this.clientVersion;
    }

    public final TaskStat copy(boolean z, String str, String str2, String str3, int i, int i2, String str4, long j, String str5, int i3, Map<String, String> map, ExceptionHandler exceptionHandler, List<String> list, IConfigStateListener iConfigStateListener, Function1<? super String, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(str, "productId");
        Intrinsics.checkParameterIsNotNull(str2, "packageName");
        Intrinsics.checkParameterIsNotNull(str3, "configId");
        Intrinsics.checkParameterIsNotNull(str4, "netType");
        Intrinsics.checkParameterIsNotNull(str5, "clientVersion");
        Intrinsics.checkParameterIsNotNull(map, "condition");
        Intrinsics.checkParameterIsNotNull(exceptionHandler, "exceptionHandler");
        Intrinsics.checkParameterIsNotNull(list, "errorMessage");
        Intrinsics.checkParameterIsNotNull(iConfigStateListener, "stateListener");
        return new TaskStat(z, str, str2, str3, i, i2, str4, j, str5, i3, map, exceptionHandler, list, iConfigStateListener, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TaskStat)) {
            return false;
        }
        TaskStat taskStat = (TaskStat) obj;
        if (this.report != taskStat.report || !Intrinsics.areEqual(this.productId, taskStat.productId) || !Intrinsics.areEqual(this.packageName, taskStat.packageName) || !Intrinsics.areEqual(this.configId, taskStat.configId) || this.configType != taskStat.configType || this.version != taskStat.version || !Intrinsics.areEqual(this.netType, taskStat.netType) || this.timeStamp != taskStat.timeStamp || !Intrinsics.areEqual(this.clientVersion, taskStat.clientVersion) || this.taskStep != taskStat.taskStep || !Intrinsics.areEqual(this.condition, taskStat.condition) || !Intrinsics.areEqual(this.exceptionHandler, taskStat.exceptionHandler) || !Intrinsics.areEqual(this.errorMessage, taskStat.errorMessage) || !Intrinsics.areEqual(this.stateListener, taskStat.stateListener) || !Intrinsics.areEqual(this.logAction, taskStat.logAction)) {
            return false;
        }
        return true;
    }

    public final String getClientVersion() {
        return this.clientVersion;
    }

    public final Map<String, String> getCondition() {
        return this.condition;
    }

    public final String getConfigId() {
        return this.configId;
    }

    public final int getConfigType() {
        return this.configType;
    }

    public final List<String> getErrorMessage() {
        return this.errorMessage;
    }

    public final ExceptionHandler getExceptionHandler() {
        return this.exceptionHandler;
    }

    public final Function1<String, Unit> getLogAction() {
        return this.logAction;
    }

    public final String getNetType() {
        return this.netType;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final boolean getReport() {
        return this.report;
    }

    public final IConfigStateListener getStateListener() {
        return this.stateListener;
    }

    public final int getTaskStep() {
        return this.taskStep;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z = this.report;
        if (z) {
            z = true;
        }
        int i10 = z ? 1 : 0;
        int i11 = z ? 1 : 0;
        int i12 = z ? 1 : 0;
        int i13 = i10 * 31;
        String str = this.productId;
        int i14 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i15 = (i13 + i) * 31;
        String str2 = this.packageName;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i16 = (i15 + i2) * 31;
        String str3 = this.configId;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int a2 = l65.a(this.version, l65.a(this.configType, (i16 + i3) * 31, 31), 31);
        String str4 = this.netType;
        if (str4 != null) {
            i4 = str4.hashCode();
        } else {
            i4 = 0;
        }
        int a3 = u8b.a(this.timeStamp, (a2 + i4) * 31, 31);
        String str5 = this.clientVersion;
        if (str5 != null) {
            i5 = str5.hashCode();
        } else {
            i5 = 0;
        }
        int a4 = l65.a(this.taskStep, (a3 + i5) * 31, 31);
        Map<String, String> map = this.condition;
        if (map != null) {
            i6 = map.hashCode();
        } else {
            i6 = 0;
        }
        int i17 = (a4 + i6) * 31;
        ExceptionHandler exceptionHandler = this.exceptionHandler;
        if (exceptionHandler != null) {
            i7 = exceptionHandler.hashCode();
        } else {
            i7 = 0;
        }
        int i18 = (i17 + i7) * 31;
        List<String> list = this.errorMessage;
        if (list != null) {
            i8 = list.hashCode();
        } else {
            i8 = 0;
        }
        int i19 = (i18 + i8) * 31;
        IConfigStateListener iConfigStateListener = this.stateListener;
        if (iConfigStateListener != null) {
            i9 = iConfigStateListener.hashCode();
        } else {
            i9 = 0;
        }
        int i20 = (i19 + i9) * 31;
        Function1<String, Unit> function1 = this.logAction;
        if (function1 != null) {
            i14 = function1.hashCode();
        }
        return i20 + i14;
    }

    public final boolean isSuccess() {
        if (this.taskStep >= 4) {
            return true;
        }
        return false;
    }

    public final void onException(Throwable th) {
        Intrinsics.checkParameterIsNotNull(th, "e");
        String message = th.getMessage();
        if (message == null) {
            message = th.toString();
        }
        this.errorMessage.add(message);
        Function1<String, Unit> function1 = this.logAction;
        if (function1 != null) {
            function1.invoke(String.valueOf(th));
        }
    }

    public final void setStep(int i, Object obj) {
        String str;
        this.taskStep = i;
        if (i < 4) {
            this.stateListener.onConfigLoading(this.configType, this.configId, i);
            return;
        }
        IConfigStateListener iConfigStateListener = this.stateListener;
        int i2 = this.configType;
        String str2 = this.configId;
        int i3 = this.version;
        if (obj == null || (str = obj.toString()) == null) {
            str = "";
        }
        iConfigStateListener.onConfigUpdated(i2, str2, i3, str);
    }

    public final void setTaskStep(int i) {
        this.taskStep = i;
    }

    public final Map<String, String> toMap(Context context) {
        String str;
        boolean z;
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (!this.report) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put("package_name", this.packageName);
        concurrentHashMap.put("productId", this.productId);
        concurrentHashMap.put("configId", this.configId);
        concurrentHashMap.put("configType", String.valueOf(this.configType));
        concurrentHashMap.put("configVersion", String.valueOf(this.version));
        if (this.taskStep <= 0) {
            str = DeviceInfo.Companion.getNetworkType(context);
        } else {
            str = this.netType;
        }
        concurrentHashMap.put("net_type", str);
        concurrentHashMap.put("time_stamp", String.valueOf(this.timeStamp));
        concurrentHashMap.put("client_version", this.clientVersion);
        concurrentHashMap.put("cost_time", String.valueOf(System.currentTimeMillis() - this.timeStamp));
        concurrentHashMap.put("step", String.valueOf(this.taskStep));
        if (this.taskStep >= 4) {
            z = true;
        } else {
            z = false;
        }
        concurrentHashMap.put("is_success", String.valueOf(z));
        concurrentHashMap.put("error_message", CollectionsKt___CollectionsKt.joinToString$default(this.errorMessage, Constants.DataMigration.SPLIT_TAG, null, null, 0, null, null, 62, null));
        concurrentHashMap.putAll(this.condition);
        return concurrentHashMap;
    }

    public String toString() {
        return "TaskStat(report=" + this.report + ", productId=" + this.productId + ", packageName=" + this.packageName + ", configId=" + this.configId + ", configType=" + this.configType + ", version=" + this.version + ", netType=" + this.netType + ", timeStamp=" + this.timeStamp + ", clientVersion=" + this.clientVersion + ", taskStep=" + this.taskStep + ", condition=" + this.condition + ", exceptionHandler=" + this.exceptionHandler + ", errorMessage=" + this.errorMessage + ", stateListener=" + this.stateListener + ", logAction=" + this.logAction + ")";
    }

    public /* synthetic */ TaskStat(boolean z, String str, String str2, String str3, int i, int i2, String str4, long j, String str5, int i3, Map map, ExceptionHandler exceptionHandler, List list, IConfigStateListener iConfigStateListener, Function1 function1, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? false : z, str, str2, str3, (i4 & 16) != 0 ? 1 : i, (i4 & 32) != 0 ? 0 : i2, (i4 & 64) != 0 ? "" : str4, j, str5, i3, map, exceptionHandler, list, iConfigStateListener, (i4 & 16384) != 0 ? null : function1);
    }
}
