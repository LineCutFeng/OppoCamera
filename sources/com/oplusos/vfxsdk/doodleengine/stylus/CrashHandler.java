package com.oplusos.vfxsdk.doodleengine.stylus;

import com.oplus.touchnode.OplusTouchNodeManager;
import java.lang.Thread;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CrashHandler.kt */
/* loaded from: classes4.dex */
public final class CrashHandler implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f16253a = Thread.getDefaultUncaughtExceptionHandler();
    public final TaskType b;

    /* compiled from: CrashHandler.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/stylus/CrashHandler$TaskType;", "", "(Ljava/lang/String;I)V", "VIBRATION", "NONE", "paint_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public enum TaskType {
        VIBRATION,
        NONE
    }

    /* compiled from: CrashHandler.kt */
    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f16254a;

        static {
            int[] iArr = new int[TaskType.values().length];
            try {
                iArr[TaskType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TaskType.VIBRATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f16254a = iArr;
        }
    }

    public CrashHandler(TaskType taskType) {
        Intrinsics.checkNotNullParameter(taskType, "type");
        this.b = TaskType.NONE;
        this.b = taskType;
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public static void a() {
        OplusTouchNodeManager.getInstance().writeNodeFile(38, "2");
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Intrinsics.checkNotNullParameter(thread, "t");
        Intrinsics.checkNotNullParameter(th, "e");
        int i = a.f16254a[this.b.ordinal()];
        if (i == 1) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f16253a;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } else if (i == 2) {
            a();
        }
    }
}
