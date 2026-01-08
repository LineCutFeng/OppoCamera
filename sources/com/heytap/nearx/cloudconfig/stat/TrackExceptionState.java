package com.heytap.nearx.cloudconfig.stat;

import android.content.Context;
import com.oplus.aiunit.vision.IExceptionProcess;
import com.oplus.aiunit.vision.rmm;
import com.oplus.aiunit.vision.xnm;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: TrackExceptionState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/heytap/nearx/cloudconfig/stat/TrackExceptionState;", "", "context", "Landroid/content/Context;", "version", "", "(Landroid/content/Context;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "getVersion", "()Ljava/lang/String;", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class TrackExceptionState {
    public static final Companion Companion = new Companion(null);
    private static volatile TrackExceptionState instance;
    private final Context context;
    private final String version;

    /* compiled from: TrackExceptionState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/heytap/nearx/cloudconfig/stat/TrackExceptionState$Companion;", "", "()V", "instance", "Lcom/heytap/nearx/cloudconfig/stat/TrackExceptionState;", "getInstance", "()Lcom/heytap/nearx/cloudconfig/stat/TrackExceptionState;", "setInstance", "(Lcom/heytap/nearx/cloudconfig/stat/TrackExceptionState;)V", "registerExceptionCollector", "", "context", "Landroid/content/Context;", "version", "", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public final TrackExceptionState getInstance() {
            return TrackExceptionState.instance;
        }

        public final void registerExceptionCollector(Context context, String str) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(str, "version");
            if (getInstance() == null) {
                synchronized (Reflection.getOrCreateKotlinClass(TrackExceptionState.class)) {
                    Companion companion = TrackExceptionState.Companion;
                    if (companion.getInstance() == null) {
                        companion.setInstance(new TrackExceptionState(context, str, null));
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        }

        public final void setInstance(TrackExceptionState trackExceptionState) {
            TrackExceptionState.instance = trackExceptionState;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private TrackExceptionState(Context context, String str) {
        this.context = context;
        this.version = str;
        new rmm((long) Const.APP_ID, context).a(new IExceptionProcess(this) { // from class: com.heytap.nearx.cloudconfig.stat.TrackExceptionState.1
            final /* synthetic */ TrackExceptionState this$0;

            /* JADX WARN: Incorrect args count in method signature: ()V */
            {
                this.this$0 = r1;
            }

            @Override // com.oplus.aiunit.vision.IExceptionProcess
            public boolean filter(Thread thread, Throwable th) {
                if (th != null) {
                    StackTraceElement[] stackTrace = th.getStackTrace();
                    Intrinsics.checkExpressionValueIsNotNull(stackTrace, "it.stackTrace");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        Intrinsics.checkExpressionValueIsNotNull(stackTraceElement, "stack");
                        String className = stackTraceElement.getClassName();
                        Intrinsics.checkExpressionValueIsNotNull(className, "stack.className");
                        if (StringsKt__StringsKt.contains$default(className, Const.PACKAGE_NAME, false, 2, (Object) null)) {
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // com.oplus.aiunit.vision.IExceptionProcess
            public xnm getKvProperties() {
                return null;
            }

            @Override // com.oplus.aiunit.vision.IExceptionProcess
            public String getModuleVersion() {
                return this.this$0.getVersion();
            }
        });
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getVersion() {
        return this.version;
    }

    public /* synthetic */ TrackExceptionState(Context context, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str);
    }
}
