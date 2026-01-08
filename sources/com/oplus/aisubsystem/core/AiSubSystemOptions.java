package com.oplus.aisubsystem.core;

import android.content.Context;
import android.os.Handler;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\b\u0018\u0000 $2\u00020\u0001:\u0002#$B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006%"}, d2 = {"Lcom/oplus/aisubsystem/core/AiSubSystemOptions;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "setContext", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "setCoroutineScope", "(Lkotlinx/coroutines/CoroutineScope;)V", "executor", "Ljava/util/concurrent/Executor;", "getExecutor", "()Ljava/util/concurrent/Executor;", "setExecutor", "(Ljava/util/concurrent/Executor;)V", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "setHandler", "(Landroid/os/Handler;)V", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Builder", "Companion", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AiSubSystemOptions {
    public static final Companion Companion = new Companion(null);
    private Context context;
    private CoroutineScope coroutineScope;
    private Executor executor;
    private Handler handler;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/oplus/aisubsystem/core/AiSubSystemOptions$Builder;", "", "()V", "context", "Landroid/content/Context;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "executor", "Ljava/util/concurrent/Executor;", "handler", "Landroid/os/Handler;", "build", "Lcom/oplus/aisubsystem/core/AiSubSystemOptions;", "setContext", "setCoroutineScope", "setExecutor", "setHandler", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Builder {
        private Context context;
        private CoroutineScope coroutineScope;
        private Executor executor;
        private Handler handler;

        public final AiSubSystemOptions build() {
            if (this.context != null) {
                Context context = this.context;
                Intrinsics.checkNotNull(context);
                AiSubSystemOptions aiSubSystemOptions = new AiSubSystemOptions(context);
                aiSubSystemOptions.setHandler(this.handler);
                aiSubSystemOptions.setExecutor(this.executor);
                aiSubSystemOptions.setCoroutineScope(this.coroutineScope);
                return aiSubSystemOptions;
            }
            throw new NullPointerException("build AiSubSystemOptions failed, context is null");
        }

        public final Builder setContext(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            return this;
        }

        public final Builder setCoroutineScope(CoroutineScope coroutineScope) {
            Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
            this.coroutineScope = coroutineScope;
            return this;
        }

        public final Builder setExecutor(Executor executor) {
            Intrinsics.checkNotNullParameter(executor, "executor");
            this.executor = executor;
            return this;
        }

        public final Builder setHandler(Handler handler) {
            Intrinsics.checkNotNullParameter(handler, "handler");
            this.handler = handler;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J%\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\bø\u0001\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\f"}, d2 = {"Lcom/oplus/aisubsystem/core/AiSubSystemOptions$Companion;", "", "()V", "build", "Lcom/oplus/aisubsystem/core/AiSubSystemOptions;", "context", "Landroid/content/Context;", "block", "Lkotlin/Function1;", "Lcom/oplus/aisubsystem/core/AiSubSystemOptions$Builder;", "", "Lkotlin/ExtensionFunctionType;", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAiSubSystemOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiSubSystemOptions.kt\ncom/oplus/aisubsystem/core/AiSubSystemOptions$Companion\n*L\n1#1,75:1\n68#1:76\n*S KotlinDebug\n*F\n+ 1 AiSubSystemOptions.kt\ncom/oplus/aisubsystem/core/AiSubSystemOptions$Companion\n*L\n71#1:76\n*E\n"})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final AiSubSystemOptions build(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Builder builder = new Builder();
            builder.setContext(context);
            return builder.build();
        }

        @JvmStatic
        public final AiSubSystemOptions build(Function1<? super Builder, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "block");
            Builder builder = new Builder();
            function1.invoke(builder);
            return builder.build();
        }
    }

    public AiSubSystemOptions(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @JvmStatic
    public static final AiSubSystemOptions build(Context context) {
        return Companion.build(context);
    }

    public static /* synthetic */ AiSubSystemOptions copy$default(AiSubSystemOptions aiSubSystemOptions, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            context = aiSubSystemOptions.context;
        }
        return aiSubSystemOptions.copy(context);
    }

    public final Context component1() {
        return this.context;
    }

    public final AiSubSystemOptions copy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AiSubSystemOptions(context);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof AiSubSystemOptions) && Intrinsics.areEqual(this.context, ((AiSubSystemOptions) obj).context)) {
            return true;
        }
        return false;
    }

    public final Context getContext() {
        return this.context;
    }

    public final CoroutineScope getCoroutineScope() {
        return this.coroutineScope;
    }

    public final Executor getExecutor() {
        return this.executor;
    }

    public final Handler getHandler() {
        return this.handler;
    }

    public int hashCode() {
        return this.context.hashCode();
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final void setCoroutineScope(CoroutineScope coroutineScope) {
        this.coroutineScope = coroutineScope;
    }

    public final void setExecutor(Executor executor) {
        this.executor = executor;
    }

    public final void setHandler(Handler handler) {
        this.handler = handler;
    }

    public String toString() {
        return "AiSubSystemOptions(context=" + this.context + ')';
    }

    @JvmStatic
    public static final AiSubSystemOptions build(Function1<? super Builder, Unit> function1) {
        return Companion.build(function1);
    }
}
