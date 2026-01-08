package com.oplus.dmp.sdk.aiask;

import androidx.annotation.IntRange;
import androidx.annotation.Keep;
import com.oplus.dmp.sdk.aiask.AIAskState;
import com.oplus.dmp.sdk.aiask.PrepareState;
import com.oplus.dmp.sdk.aiask.RuntimeState;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIAskState.kt */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u0013*\u0004\b\u0000\u0010\u0001*\u0014\b\u0001\u0010\u0002*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00002\u00020\u0003:\u0001\u0013B\u001b\b\u0004\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0012\u001a\u00020\u0006R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u00028\u0000X\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u0001\u0005\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/AIAskState;", "STATE", "SUB", "", "state", "progress", "", "(Ljava/lang/Object;Ljava/lang/Integer;)V", "getProgress", "()Ljava/lang/Integer;", "setProgress", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getState", "()Ljava/lang/Object;", "setState", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "stateCode", "Companion", "Lcom/oplus/dmp/sdk/aiask/ExceptionState;", "Lcom/oplus/dmp/sdk/aiask/NotSupportState;", "Lcom/oplus/dmp/sdk/aiask/PrepareState;", "Lcom/oplus/dmp/sdk/aiask/ReadyState;", "Lcom/oplus/dmp/sdk/aiask/RuntimeState;", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class AIAskState<STATE, SUB extends AIAskState<STATE, SUB>> {
    public static final Companion Companion = new Companion(null);
    private Integer progress;
    private STATE state;

    /* compiled from: AIAskState.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/AIAskState$Companion;", "", "()V", "fromInt", "Lcom/oplus/dmp/sdk/aiask/AIAskState;", "stateCode", "", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final AIAskState<?, ?> fromInt(int i) {
            AIAskState<?, ?> runtimeState;
            NotSupportState notSupportState = NotSupportState.INSTANCE;
            if (i == notSupportState.getState().intValue()) {
                return notSupportState;
            }
            PrepareState.Companion companion = PrepareState.Companion;
            if (companion.inPrepareState(i)) {
                PrepareState.PrepareStateEnum fromInt = companion.fromInt(i);
                Intrinsics.checkNotNull(fromInt);
                runtimeState = new PrepareState(fromInt);
            } else {
                RuntimeState.Companion companion2 = RuntimeState.Companion;
                if (companion2.inRuntimeState(i)) {
                    RuntimeState.RuntimeStateEnum fromInt2 = companion2.fromInt(i);
                    Intrinsics.checkNotNull(fromInt2);
                    runtimeState = new RuntimeState(fromInt2);
                } else {
                    ReadyState readyState = ReadyState.INSTANCE;
                    if (i == readyState.getState().intValue()) {
                        return readyState;
                    }
                    return new ExceptionState(i);
                }
            }
            return runtimeState;
        }

        private Companion() {
        }
    }

    public /* synthetic */ AIAskState(Object obj, Integer num, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, num);
    }

    @JvmStatic
    public static final AIAskState<?, ?> fromInt(int i) {
        return Companion.fromInt(i);
    }

    public final Integer getProgress() {
        return this.progress;
    }

    public final STATE getState() {
        return this.state;
    }

    public final void setProgress(Integer num) {
        this.progress = num;
    }

    public final void setState(STATE state) {
        this.state = state;
    }

    public final int stateCode() {
        STATE state = this.state;
        if (state instanceof Integer) {
            Intrinsics.checkNotNull(state, "null cannot be cast to non-null type kotlin.Int");
            return ((Integer) state).intValue();
        } else if (state instanceof PrepareState.PrepareStateEnum) {
            Intrinsics.checkNotNull(state, "null cannot be cast to non-null type com.oplus.dmp.sdk.aiask.PrepareState.PrepareStateEnum");
            return ((PrepareState.PrepareStateEnum) state).getCode();
        } else if (state instanceof RuntimeState.RuntimeStateEnum) {
            Intrinsics.checkNotNull(state, "null cannot be cast to non-null type com.oplus.dmp.sdk.aiask.RuntimeState.RuntimeStateEnum");
            return ((RuntimeState.RuntimeStateEnum) state).getCode();
        } else if (state != null) {
            return state.hashCode();
        } else {
            return 0;
        }
    }

    private AIAskState(STATE state, @IntRange(from = 0, to = 100) Integer num) {
        this.state = state;
        this.progress = num;
    }

    public /* synthetic */ AIAskState(Object obj, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i & 2) != 0 ? null : num, null);
    }
}
