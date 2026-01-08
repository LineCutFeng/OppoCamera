package com.coui.appcompat.animation;

import com.oplus.wrapper.os.Debug;
import com.oplus.wrapper.os.SystemProperties;
import com.oplus.wrapper.os.Trace;

/* loaded from: classes5.dex */
public class COUIAnimatorMonitor {
    private static final int CALLERS_DEPTH = 10;
    private boolean mDebug;

    public COUIAnimatorMonitor(Object obj) {
        this.mDebug = false;
        try {
            this.mDebug = SystemProperties.getBoolean("persist.sys.assert.panic", false);
        } catch (Error | Exception unused) {
        }
    }

    public void hookAnimationStart() {
        if (this.mDebug) {
            try {
                long j = Trace.TRACE_TAG_VIEW;
                Trace.traceBegin(j, "AnimatorStart " + Debug.getCallers(10));
                Trace.traceEnd(Trace.TRACE_TAG_VIEW);
            } catch (Error | Exception unused) {
            }
        }
    }

    public void hookSpringAnimationEnd(int i) {
        if (this.mDebug) {
            try {
                Trace.asyncTraceEnd(Trace.TRACE_TAG_VIEW, "spring_animator", i);
            } catch (Error | Exception unused) {
            }
            hookAnimationEnd();
        }
    }

    public void hookSpringAnimationStart(int i) {
        if (this.mDebug) {
            try {
                Trace.asyncTraceBegin(Trace.TRACE_TAG_VIEW, "spring_animator", i);
            } catch (Error | Exception unused) {
            }
            hookAnimationStart();
        }
    }

    public void hookAnimationEnd() {
    }

    public void hookAnimator() {
    }

    public void hookAfterUpdateProperty(long j) {
    }
}
