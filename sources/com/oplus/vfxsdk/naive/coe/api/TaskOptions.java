package com.oplus.vfxsdk.naive.coe.api;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.xr4;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ITask.kt */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0002\u0010\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u000bHÆ\u0003J\t\u0010\u0016\u001a\u00020\rHÆ\u0003J\t\u0010\u0017\u001a\u00020\rHÆ\u0003JY\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\f\u001a\u00020\r8\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000b8\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\r8\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/oplus/vfxsdk/naive/coe/api/TaskOptions;", "", "taskName", "", "taskPriority", "", "taskDelay", "", "taskPeriod", "taskRepeat", "taskExecutionType", "Lcom/oplus/vfxsdk/naive/coe/api/ExecutionType;", "taskBindWithGLContext", "", "taskMainContext", "(Ljava/lang/String;IJJILcom/oplus/vfxsdk/naive/coe/api/ExecutionType;ZZ)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "naiveEngine.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class TaskOptions {
    @JvmField
    public final boolean taskBindWithGLContext;
    @JvmField
    public final long taskDelay;
    @JvmField
    public final ExecutionType taskExecutionType;
    @JvmField
    public final boolean taskMainContext;
    @JvmField
    public final String taskName;
    @JvmField
    public final long taskPeriod;
    @JvmField
    public final int taskPriority;
    @JvmField
    public final int taskRepeat;

    public TaskOptions() {
        this(null, 0, 0, 0, 0, null, false, false, 255, null);
    }

    public final String component1() {
        return this.taskName;
    }

    public final int component2() {
        return this.taskPriority;
    }

    public final long component3() {
        return this.taskDelay;
    }

    public final long component4() {
        return this.taskPeriod;
    }

    public final int component5() {
        return this.taskRepeat;
    }

    public final ExecutionType component6() {
        return this.taskExecutionType;
    }

    public final boolean component7() {
        return this.taskBindWithGLContext;
    }

    public final boolean component8() {
        return this.taskMainContext;
    }

    public final TaskOptions copy(String str, int i, long j, long j2, int i2, ExecutionType executionType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "taskName");
        Intrinsics.checkNotNullParameter(executionType, "taskExecutionType");
        return new TaskOptions(str, i, j, j2, i2, executionType, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TaskOptions)) {
            return false;
        }
        TaskOptions taskOptions = (TaskOptions) obj;
        if (Intrinsics.areEqual(this.taskName, taskOptions.taskName) && this.taskPriority == taskOptions.taskPriority && this.taskDelay == taskOptions.taskDelay && this.taskPeriod == taskOptions.taskPeriod && this.taskRepeat == taskOptions.taskRepeat && this.taskExecutionType == taskOptions.taskExecutionType && this.taskBindWithGLContext == taskOptions.taskBindWithGLContext && this.taskMainContext == taskOptions.taskMainContext) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.taskExecutionType.hashCode() + l65.a(this.taskRepeat, u8b.a(this.taskPeriod, u8b.a(this.taskDelay, l65.a(this.taskPriority, this.taskName.hashCode() * 31, 31), 31), 31), 31)) * 31;
        boolean z = this.taskBindWithGLContext;
        int i = 1;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = (hashCode + i2) * 31;
        boolean z2 = this.taskMainContext;
        if (!z2) {
            i = z2 ? 1 : 0;
        }
        return i5 + i;
    }

    public String toString() {
        String str = this.taskName;
        int i = this.taskPriority;
        long j = this.taskDelay;
        long j2 = this.taskPeriod;
        int i2 = this.taskRepeat;
        ExecutionType executionType = this.taskExecutionType;
        boolean z = this.taskBindWithGLContext;
        boolean z2 = this.taskMainContext;
        StringBuilder b = xr4.b("TaskOptions(taskName=", str, ", taskPriority=", i, ", taskDelay=");
        b.append(j);
        ogc.b(b, ", taskPeriod=", j2, ", taskRepeat=");
        b.append(i2);
        b.append(", taskExecutionType=");
        b.append(executionType);
        b.append(", taskBindWithGLContext=");
        b.append(z);
        b.append(", taskMainContext=");
        b.append(z2);
        b.append(")");
        return b.toString();
    }

    public TaskOptions(String str, int i, long j, long j2, int i2, ExecutionType executionType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "taskName");
        Intrinsics.checkNotNullParameter(executionType, "taskExecutionType");
        this.taskName = str;
        this.taskPriority = i;
        this.taskDelay = j;
        this.taskPeriod = j2;
        this.taskRepeat = i2;
        this.taskExecutionType = executionType;
        this.taskBindWithGLContext = z;
        this.taskMainContext = z2;
    }

    public /* synthetic */ TaskOptions(String str, int i, long j, long j2, int i2, ExecutionType executionType, boolean z, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : j, (i3 & 8) == 0 ? j2 : 0, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? ExecutionType.Deferred : executionType, (i3 & 64) != 0 ? false : z, (i3 & 128) == 0 ? z2 : false);
    }
}
