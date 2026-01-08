package com.oplus.aisubsystem.core.client;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.aisubsystem.sdk.common.utils.SDKLog;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0011\b\u0016\u0018\u0000 !2\u00020\u0001:\u0002!\"B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u0016R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b¨\u0006#"}, d2 = {"Lcom/oplus/aisubsystem/core/client/AiSettings;", "", "()V", "appForeground", "", "getAppForeground", "()Ljava/lang/Boolean;", "setAppForeground", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "runningId", "", "getRunningId", "()Ljava/lang/Integer;", "setRunningId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "runningMaximumMemory", "", "getRunningMaximumMemory", "()Ljava/lang/Long;", "setRunningMaximumMemory", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "runningType", "getRunningType", "setRunningType", "survivalLifecycle", "getSurvivalLifecycle", "setSurvivalLifecycle", "userClick", "getUserClick", "setUserClick", "Companion", "SettingBuilder", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public class AiSettings {
    public static final Companion Companion = new Companion(null);
    public static final long DEFAULT_MAXIMUM_MEMORY = 4096;
    public static final int DEFAULT_RUNNING_ID = -1;
    public static final long DEFAULT_SURVIVAL_LIFECYCLE = 60000;
    public static final int RUNNING_TYPE_CLOUD = 2;
    public static final int RUNNING_TYPE_LOCAL = 1;
    private static final String TAG = "AiSettings";
    private Boolean appForeground;
    private Integer runningId;
    private Long runningMaximumMemory;
    private Integer runningType;
    private Long survivalLifecycle;
    private Boolean userClick;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\f\u001a\u00020\rH\u0007J%\u0010\f\u001a\u00020\r2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012H\bø\u0001\u0000R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bXT¢\u0006\u0002\n\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0013"}, d2 = {"Lcom/oplus/aisubsystem/core/client/AiSettings$Companion;", "", "()V", "DEFAULT_MAXIMUM_MEMORY", "", "DEFAULT_RUNNING_ID", "", "DEFAULT_SURVIVAL_LIFECYCLE", "RUNNING_TYPE_CLOUD", "RUNNING_TYPE_LOCAL", "TAG", "", "build", "Lcom/oplus/aisubsystem/core/client/AiSettings;", "block", "Lkotlin/Function1;", "Lcom/oplus/aisubsystem/core/client/AiSettings$SettingBuilder;", "", "Lkotlin/ExtensionFunctionType;", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final AiSettings build() {
            return new SettingBuilder().buildSettings(AiSettings.class);
        }

        @JvmStatic
        public final AiSettings build(Function1<? super SettingBuilder, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "block");
            SettingBuilder settingBuilder = new SettingBuilder();
            function1.invoke(settingBuilder);
            return settingBuilder.buildSettings(AiSettings.class);
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J#\u0010!\u001a\u0002H\"\"\b\b\u0000\u0010\"*\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H\"0%¢\u0006\u0002\u0010&J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u000bJ\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0012J\u000e\u0010 \u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0004R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u0016R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b¨\u0006'"}, d2 = {"Lcom/oplus/aisubsystem/core/client/AiSettings$SettingBuilder;", "", "()V", "appForeground", "", "getAppForeground", "()Ljava/lang/Boolean;", "setAppForeground", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "runningId", "", "getRunningId", "()Ljava/lang/Integer;", "setRunningId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "runningMaximumMemory", "", "getRunningMaximumMemory", "()Ljava/lang/Long;", "setRunningMaximumMemory", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "runningType", "getRunningType", "setRunningType", "survivalLifecycle", "getSurvivalLifecycle", "setSurvivalLifecycle", "userClick", "getUserClick", "setUserClick", "buildSettings", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aisubsystem/core/client/AiSettings;", "clazz", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/oplus/aisubsystem/core/client/AiSettings;", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static class SettingBuilder {
        private Boolean appForeground;
        private Integer runningId;
        private Long runningMaximumMemory;
        private Integer runningType;
        private Long survivalLifecycle;
        private Boolean userClick;

        public final <T extends AiSettings> T buildSettings(Class<T> cls) {
            Object obj;
            Intrinsics.checkNotNullParameter(cls, "clazz");
            try {
                Result.Companion companion = Result.Companion;
                Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                T newInstance = declaredConstructor.newInstance(new Object[0]);
                T t = newInstance;
                t.setRunningType(this.runningType);
                t.setRunningId(this.runningId);
                t.setSurvivalLifecycle(this.survivalLifecycle);
                t.setRunningMaximumMemory(this.runningMaximumMemory);
                t.setUserClick(this.userClick);
                t.setAppForeground(this.appForeground);
                obj = Result.m99constructorimpl(newInstance);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                SDKLog.e(AiSettings.TAG, "Error creating instance of ".concat(cls.getName()), r0);
            }
            ResultKt.throwOnFailure(obj);
            Intrinsics.checkNotNullExpressionValue(obj, "getOrThrow(...)");
            return (T) ((AiSettings) obj);
        }

        public final Boolean getAppForeground() {
            return this.appForeground;
        }

        public final Integer getRunningId() {
            return this.runningId;
        }

        public final Long getRunningMaximumMemory() {
            return this.runningMaximumMemory;
        }

        public final Integer getRunningType() {
            return this.runningType;
        }

        public final Long getSurvivalLifecycle() {
            return this.survivalLifecycle;
        }

        public final Boolean getUserClick() {
            return this.userClick;
        }

        public final SettingBuilder setAppForeground(boolean z) {
            this.appForeground = Boolean.valueOf(z);
            return this;
        }

        public final SettingBuilder setRunningId(int i) {
            this.runningId = Integer.valueOf(i);
            return this;
        }

        public final SettingBuilder setRunningMaximumMemory(long j) {
            this.runningMaximumMemory = Long.valueOf(j);
            return this;
        }

        public final SettingBuilder setRunningType(int i) {
            this.runningType = Integer.valueOf(i);
            return this;
        }

        public final SettingBuilder setSurvivalLifecycle(long j) {
            this.survivalLifecycle = Long.valueOf(j);
            return this;
        }

        public final SettingBuilder setUserClick(boolean z) {
            this.userClick = Boolean.valueOf(z);
            return this;
        }

        public final void setAppForeground(Boolean bool) {
            this.appForeground = bool;
        }

        public final void setRunningId(Integer num) {
            this.runningId = num;
        }

        public final void setRunningMaximumMemory(Long l) {
            this.runningMaximumMemory = l;
        }

        public final void setRunningType(Integer num) {
            this.runningType = num;
        }

        public final void setSurvivalLifecycle(Long l) {
            this.survivalLifecycle = l;
        }

        public final void setUserClick(Boolean bool) {
            this.userClick = bool;
        }
    }

    @JvmStatic
    public static final AiSettings build() {
        return Companion.build();
    }

    public final Boolean getAppForeground() {
        return this.appForeground;
    }

    public final Integer getRunningId() {
        return this.runningId;
    }

    public final Long getRunningMaximumMemory() {
        return this.runningMaximumMemory;
    }

    public final Integer getRunningType() {
        return this.runningType;
    }

    public final Long getSurvivalLifecycle() {
        return this.survivalLifecycle;
    }

    public final Boolean getUserClick() {
        return this.userClick;
    }

    public final void setAppForeground(Boolean bool) {
        this.appForeground = bool;
    }

    public final void setRunningId(Integer num) {
        this.runningId = num;
    }

    public final void setRunningMaximumMemory(Long l) {
        this.runningMaximumMemory = l;
    }

    public final void setRunningType(Integer num) {
        this.runningType = num;
    }

    public final void setSurvivalLifecycle(Long l) {
        this.survivalLifecycle = l;
    }

    public final void setUserClick(Boolean bool) {
        this.userClick = bool;
    }

    @JvmStatic
    public static final AiSettings build(Function1<? super SettingBuilder, Unit> function1) {
        return Companion.build(function1);
    }
}
