package com.heytap.nearx.cloudconfig.bean;

import com.heytap.nearx.cloudconfig.datasource.DirConfig;
import com.heytap.nearx.cloudconfig.observable.OnErrorSubscriber;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.vdo;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConfigTrace.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0010\u0003\n\u0002\b\u0006\b\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005¢\u0006\u0002\u0010\u000fJ\b\u0010)\u001a\u00020&H\u0002J\u000e\u0010*\u001a\u00020&2\u0006\u0010\f\u001a\u00020\u0007J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\nHÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003Jc\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001J\u0013\u00105\u001a\u00020\n2\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0010\u00107\u001a\u00020\u00052\b\b\u0002\u00108\u001a\u00020\nJ\t\u00109\u001a\u00020\u0007HÖ\u0001J\u000e\u0010:\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007J\u0006\u0010;\u001a\u00020\nJ\u001f\u0010<\u001a\u00020&2\u0006\u0010=\u001a\u00020\u00072\b\u0010>\u001a\u0004\u0018\u00010?H\u0000¢\u0006\u0002\b@J\u001a\u0010A\u001a\u00020&2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020&0%J\t\u0010C\u001a\u00020\u0005HÖ\u0001J\u001a\u0010D\u001a\u00020\n2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020&0%R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u000e\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0011\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001a\u0010\r\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u000b\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u001f\"\u0004\b\"\u0010!R \u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020&0%0$X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010\u0018¨\u0006E"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/ConfigTrace;", "", "dirConfig", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "configId", "", "configType", "", "configVersion", "isHardcode", "", "isPreload", "state", "currStep", "configPath", "(Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;Ljava/lang/String;IIZZIILjava/lang/String;)V", "getConfigId", "()Ljava/lang/String;", "getConfigPath", "setConfigPath", "(Ljava/lang/String;)V", "getConfigType", "()I", "setConfigType", "(I)V", "getConfigVersion", "setConfigVersion", "getCurrStep", "setCurrStep", "getDirConfig", "()Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "()Z", "setHardcode", "(Z)V", "setPreload", "listeners", "", "Lkotlin/Function1;", "", "getState", "setState", "callStateChanged", "changeState", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "errorInfo", "isFailed", "hashCode", "isException", "needPreload", "onError", "step", "e", "", "onError$com_heytap_nearx_cloudconfig", "registerObserver", TrackHelper.KEY_ACTION_NAME, "toString", "unregisterObserver", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class ConfigTrace {
    private final String configId;
    private String configPath;
    private int configType;
    private int configVersion;
    private int currStep;
    private final DirConfig dirConfig;
    private boolean isHardcode;
    private boolean isPreload;
    private final List<Function1<Integer, Unit>> listeners;
    private int state;

    public ConfigTrace(DirConfig dirConfig, String str, int i, int i2, boolean z, boolean z2, int i3, int i4, String str2) {
        Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
        Intrinsics.checkParameterIsNotNull(str, "configId");
        Intrinsics.checkParameterIsNotNull(str2, "configPath");
        this.dirConfig = dirConfig;
        this.configId = str;
        this.configType = i;
        this.configVersion = i2;
        this.isHardcode = z;
        this.isPreload = z2;
        this.state = i3;
        this.currStep = i4;
        this.configPath = str2;
        this.listeners = new CopyOnWriteArrayList();
    }

    private final void callStateChanged() {
        synchronized (this.listeners) {
            for (Function1 function1 : CollectionsKt.toList(this.listeners)) {
                function1.invoke(Integer.valueOf(this.state));
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static /* synthetic */ String errorInfo$default(ConfigTrace configTrace, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return configTrace.errorInfo(z);
    }

    public final void changeState(int i) {
        if (!(i == -8 || i == 1)) {
            if (i == 10 || i == 40) {
                this.state = (this.state % i) + i;
                return;
            } else if (i != 101) {
                if (i != 200) {
                    this.state += i;
                    return;
                }
                this.state += i;
                callStateChanged();
                return;
            }
        }
        this.state = i;
        callStateChanged();
    }

    public final DirConfig component1() {
        return this.dirConfig;
    }

    public final String component2() {
        return this.configId;
    }

    public final int component3() {
        return this.configType;
    }

    public final int component4() {
        return this.configVersion;
    }

    public final boolean component5() {
        return this.isHardcode;
    }

    public final boolean component6() {
        return this.isPreload;
    }

    public final int component7() {
        return this.state;
    }

    public final int component8() {
        return this.currStep;
    }

    public final String component9() {
        return this.configPath;
    }

    public final ConfigTrace copy(DirConfig dirConfig, String str, int i, int i2, boolean z, boolean z2, int i3, int i4, String str2) {
        Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
        Intrinsics.checkParameterIsNotNull(str, "configId");
        Intrinsics.checkParameterIsNotNull(str2, "configPath");
        return new ConfigTrace(dirConfig, str, i, i2, z, z2, i3, i4, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigTrace)) {
            return false;
        }
        ConfigTrace configTrace = (ConfigTrace) obj;
        if (Intrinsics.areEqual(this.dirConfig, configTrace.dirConfig) && Intrinsics.areEqual(this.configId, configTrace.configId) && this.configType == configTrace.configType && this.configVersion == configTrace.configVersion && this.isHardcode == configTrace.isHardcode && this.isPreload == configTrace.isPreload && this.state == configTrace.state && this.currStep == configTrace.currStep && Intrinsics.areEqual(this.configPath, configTrace.configPath)) {
            return true;
        }
        return false;
    }

    public final String errorInfo(boolean z) {
        if (!z && ConfigTraceKt.isSuccess(this.state)) {
            return "配置加载成功，开始数据查询";
        }
        int i = this.currStep;
        if (i == -101) {
            return "配置项检查更新失败";
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            switch (i) {
                                case -8:
                                    return "配置项被删除停用";
                                case -7:
                                    return "插件Zip文件解压失败";
                                case -6:
                                    return "插件文件MD5校验失败";
                                case -5:
                                    return "最新配置项已存在";
                                case -4:
                                    return "网络不可用或者检查太频繁";
                                case -3:
                                    return "配置项紧急停用";
                                case -2:
                                    return "错误的配置项code或者产品id";
                                default:
                                    return "发生未知错误";
                            }
                        } else if (ConfigTraceKt.isFailed(this.state)) {
                            return "未匹配到正确的配置项";
                        } else {
                            return String.valueOf(this.currStep);
                        }
                    } else if (ConfigTraceKt.isFailed(this.state)) {
                        return "配置项数据预读取错误";
                    } else {
                        return String.valueOf(this.currStep);
                    }
                } else if (ConfigTraceKt.isFailed(this.state)) {
                    return "配置项解压错误";
                } else {
                    return String.valueOf(this.currStep);
                }
            } else if (ConfigTraceKt.isFailed(this.state)) {
                return "配置项文件校验异常";
            } else {
                return String.valueOf(this.currStep);
            }
        } else if (ConfigTraceKt.isFailed(this.state)) {
            return "配置项文件下载出错";
        } else {
            return String.valueOf(this.currStep);
        }
    }

    public final String getConfigId() {
        return this.configId;
    }

    public final String getConfigPath() {
        return this.configPath;
    }

    public final int getConfigType() {
        return this.configType;
    }

    public final int getConfigVersion() {
        return this.configVersion;
    }

    public final int getCurrStep() {
        return this.currStep;
    }

    public final DirConfig getDirConfig() {
        return this.dirConfig;
    }

    public final int getState() {
        return this.state;
    }

    public int hashCode() {
        int i;
        int i2;
        DirConfig dirConfig = this.dirConfig;
        int i3 = 0;
        if (dirConfig != null) {
            i = dirConfig.hashCode();
        } else {
            i = 0;
        }
        int i4 = i * 31;
        String str = this.configId;
        if (str != null) {
            i2 = str.hashCode();
        } else {
            i2 = 0;
        }
        int a2 = l65.a(this.configVersion, l65.a(this.configType, (i4 + i2) * 31, 31), 31);
        boolean z = this.isHardcode;
        int i5 = 1;
        if (z) {
            z = true;
        }
        int i6 = z ? 1 : 0;
        int i7 = z ? 1 : 0;
        int i8 = z ? 1 : 0;
        int i9 = (a2 + i6) * 31;
        boolean z2 = this.isPreload;
        if (!z2) {
            i5 = z2 ? 1 : 0;
        }
        int a3 = l65.a(this.currStep, l65.a(this.state, (i9 + i5) * 31, 31), 31);
        String str2 = this.configPath;
        if (str2 != null) {
            i3 = str2.hashCode();
        }
        return a3 + i3;
    }

    public final boolean isException(int i) {
        int i2;
        if (i < 200 || ((i2 = this.currStep) != -8 && i2 != -3 && i2 != -1 && i2 != -11 && i2 != -12)) {
            return false;
        }
        return true;
    }

    public final boolean isHardcode() {
        return this.isHardcode;
    }

    public final boolean isPreload() {
        return this.isPreload;
    }

    public final boolean needPreload() {
        if ((ConfigTraceKt.isExist(this.state) || this.state >= 10) && (ConfigTraceKt.isExist(this.state) || this.state <= 200)) {
            return false;
        }
        return true;
    }

    public final void onError$com_heytap_nearx_cloudconfig(int i, Throwable th) {
        Throwable th2;
        for (Function1 function1 : CollectionsKt.toList(this.listeners)) {
            if (function1 instanceof OnErrorSubscriber) {
                OnErrorSubscriber onErrorSubscriber = (OnErrorSubscriber) function1;
                if (th != null) {
                    th2 = th;
                } else {
                    StringBuilder a2 = be8.a("config load Error: ", i, " -> ");
                    a2.append(errorInfo(true));
                    th2 = new IllegalStateException(a2.toString());
                }
                onErrorSubscriber.onError(th2);
            }
        }
    }

    public final void registerObserver(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(function1, TrackHelper.KEY_ACTION_NAME);
        synchronized (this.listeners) {
            if (!this.listeners.contains(function1)) {
                this.listeners.add(function1);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void setConfigPath(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.configPath = str;
    }

    public final void setConfigType(int i) {
        this.configType = i;
    }

    public final void setConfigVersion(int i) {
        this.configVersion = i;
    }

    public final void setCurrStep(int i) {
        this.currStep = i;
    }

    public final void setHardcode(boolean z) {
        this.isHardcode = z;
    }

    public final void setPreload(boolean z) {
        this.isPreload = z;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ConfigTrace(dirConfig=");
        sb.append(this.dirConfig);
        sb.append(", configId=");
        sb.append(this.configId);
        sb.append(", configType=");
        sb.append(this.configType);
        sb.append(", configVersion=");
        sb.append(this.configVersion);
        sb.append(", isHardcode=");
        sb.append(this.isHardcode);
        sb.append(", isPreload=");
        sb.append(this.isPreload);
        sb.append(", state=");
        sb.append(this.state);
        sb.append(", currStep=");
        sb.append(this.currStep);
        sb.append(", configPath=");
        return vdo.a(sb, this.configPath, ")");
    }

    public final boolean unregisterObserver(Function1<? super Integer, Unit> function1) {
        boolean remove;
        Intrinsics.checkParameterIsNotNull(function1, TrackHelper.KEY_ACTION_NAME);
        synchronized (this.listeners) {
            remove = this.listeners.remove(function1);
        }
        return remove;
    }

    public /* synthetic */ ConfigTrace(DirConfig dirConfig, String str, int i, int i2, boolean z, boolean z2, int i3, int i4, String str2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(dirConfig, str, (i5 & 4) != 0 ? 0 : i, (i5 & 8) != 0 ? 0 : i2, (i5 & 16) != 0 ? false : z, (i5 & 32) != 0 ? false : z2, (i5 & 64) != 0 ? 0 : i3, (i5 & 128) != 0 ? 0 : i4, (i5 & 256) != 0 ? "" : str2);
    }
}
