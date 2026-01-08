package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public class NodeContext {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "NodeContext";
    private final CancellableContinuation<Boolean> continuation;
    private final AtomicBoolean hasResumed = new AtomicBoolean(false);
    private final Job job;
    private final CoroutineScope scope;

    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    public NodeContext(CoroutineScope coroutineScope, Job job, CancellableContinuation<? super Boolean> cancellableContinuation) {
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        Intrinsics.checkNotNullParameter(job, "job");
        Intrinsics.checkNotNullParameter(cancellableContinuation, "continuation");
        this.scope = coroutineScope;
        this.job = job;
        this.continuation = cancellableContinuation;
    }

    public static /* synthetic */ void cancel$default(NodeContext nodeContext, String str, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                th = null;
            }
            nodeContext.cancel(str, th);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
    }

    public static /* synthetic */ void forceCancel$default(NodeContext nodeContext, String str, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                th = null;
            }
            nodeContext.forceCancel(str, th);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forceCancel");
    }

    public final void cancel(String str, Throwable th) {
        Intrinsics.checkNotNullParameter(str, "message");
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        cancel(cancellationException);
    }

    public final void forceCancel(String str, Throwable th) {
        Intrinsics.checkNotNullParameter(str, "message");
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        forceCancel(cancellationException);
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final boolean isActive() {
        return this.job.isActive();
    }

    public final void resume(boolean z) {
        if (this.hasResumed.compareAndSet(false, true)) {
            this.continuation.resumeWith(Result.m99constructorimpl(Boolean.valueOf(z)));
        }
    }

    public static /* synthetic */ void cancel$default(NodeContext nodeContext, CancellationException cancellationException, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                cancellationException = null;
            }
            nodeContext.cancel(cancellationException);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
    }

    public final void cancel(CancellationException cancellationException) {
        this.job.cancel(cancellationException);
    }

    public final void forceCancel(CancellationException cancellationException) {
        Intrinsics.checkNotNullParameter(cancellationException, "cause");
        throw cancellationException;
    }
}
