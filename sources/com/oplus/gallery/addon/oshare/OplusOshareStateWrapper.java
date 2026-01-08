package com.oplus.gallery.addon.oshare;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import com.oplus.oshare.OplusOshareState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OplusOshareStateWrapper.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\b\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/addon/oshare/OplusOshareStateWrapper;", "", "oshardState", "Lcom/oplus/oshare/OplusOshareState;", "(Lcom/oplus/oshare/OplusOshareState;)V", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OplusOshareStateWrapper {
    private final OplusOshareState oshardState;
    public static final Companion Companion = new Companion(null);
    private static final Object READY = OplusOshareState.READY;
    private static final Object TRANSIT_WAIT = OplusOshareState.TRANSIT_WAIT;
    private static final Object TRANSITING = OplusOshareState.TRANSITING;
    private static final Object TRANSIT_FAILED = OplusOshareState.TRANSIT_FAILED;
    private static final Object TRANSIT_REJECT = OplusOshareState.TRANSIT_REJECT;
    private static final Object TRANSIT_SUCCESS = OplusOshareState.TRANSIT_SUCCESS;
    private static final Object BUSUY = OplusOshareState.BUSUY;
    private static final Object CANCEL = OplusOshareState.CANCEL;
    private static final Object CANCEL_WAIT = OplusOshareState.CANCEL_WAIT;
    private static final Object TRANSIT_TIMEOUT = OplusOshareState.TRANSIT_TIMEOUT;

    /* compiled from: OplusOshareStateWrapper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0001XD¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0001XD¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\u0001XD¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u0001XD¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u00020\u0001XD¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0005R\u0014\u0010\u000e\u001a\u00020\u0001XD¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0005R\u0014\u0010\u0010\u001a\u00020\u0001XD¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0005R\u0014\u0010\u0012\u001a\u00020\u0001XD¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0005R\u0014\u0010\u0014\u001a\u00020\u0001XD¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0005R\u0014\u0010\u0016\u001a\u00020\u0001XD¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0005¨\u0006\u0018"}, d2 = {"Lcom/oplus/gallery/addon/oshare/OplusOshareStateWrapper$Companion;", "", "()V", "BUSUY", "getBUSUY", "()Ljava/lang/Object;", LanUtils.US.CANCEL, "getCANCEL", "CANCEL_WAIT", "getCANCEL_WAIT", "READY", "getREADY", "TRANSITING", "getTRANSITING", "TRANSIT_FAILED", "getTRANSIT_FAILED", "TRANSIT_REJECT", "getTRANSIT_REJECT", "TRANSIT_SUCCESS", "getTRANSIT_SUCCESS", "TRANSIT_TIMEOUT", "getTRANSIT_TIMEOUT", "TRANSIT_WAIT", "getTRANSIT_WAIT", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Object getBUSUY() {
            return OplusOshareStateWrapper.BUSUY;
        }

        public final Object getCANCEL() {
            return OplusOshareStateWrapper.CANCEL;
        }

        public final Object getCANCEL_WAIT() {
            return OplusOshareStateWrapper.CANCEL_WAIT;
        }

        public final Object getREADY() {
            return OplusOshareStateWrapper.READY;
        }

        public final Object getTRANSITING() {
            return OplusOshareStateWrapper.TRANSITING;
        }

        public final Object getTRANSIT_FAILED() {
            return OplusOshareStateWrapper.TRANSIT_FAILED;
        }

        public final Object getTRANSIT_REJECT() {
            return OplusOshareStateWrapper.TRANSIT_REJECT;
        }

        public final Object getTRANSIT_SUCCESS() {
            return OplusOshareStateWrapper.TRANSIT_SUCCESS;
        }

        public final Object getTRANSIT_TIMEOUT() {
            return OplusOshareStateWrapper.TRANSIT_TIMEOUT;
        }

        public final Object getTRANSIT_WAIT() {
            return OplusOshareStateWrapper.TRANSIT_WAIT;
        }

        private Companion() {
        }
    }

    public OplusOshareStateWrapper(OplusOshareState oplusOshareState) {
        Intrinsics.checkNotNullParameter(oplusOshareState, "oshardState");
        this.oshardState = oplusOshareState;
    }

    private final OplusOshareState component1() {
        return this.oshardState;
    }

    public static /* synthetic */ OplusOshareStateWrapper copy$default(OplusOshareStateWrapper oplusOshareStateWrapper, OplusOshareState oplusOshareState, int i, Object obj) {
        if ((i & 1) != 0) {
            oplusOshareState = oplusOshareStateWrapper.oshardState;
        }
        return oplusOshareStateWrapper.copy(oplusOshareState);
    }

    public final OplusOshareStateWrapper copy(OplusOshareState oplusOshareState) {
        Intrinsics.checkNotNullParameter(oplusOshareState, "oshardState");
        return new OplusOshareStateWrapper(oplusOshareState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof OplusOshareStateWrapper) && this.oshardState == ((OplusOshareStateWrapper) obj).oshardState) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.oshardState.hashCode();
    }

    public String toString() {
        return "OplusOshareStateWrapper(oshardState=" + this.oshardState + ')';
    }
}
