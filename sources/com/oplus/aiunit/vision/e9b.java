package com.oplus.aiunit.vision;

import com.oplus.sharealbum.bean.InviteMsg;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DynamicViewData.kt */
/* loaded from: classes10.dex */
public final class e9b extends n06 {
    public final InviteMsg b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e9b(InviteMsg inviteMsg) {
        super(inviteMsg);
        Intrinsics.checkNotNullParameter(inviteMsg, "data");
        this.b = inviteMsg;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof e9b) && Intrinsics.areEqual(this.b, ((e9b) obj).b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "InviteMsgViewData(data=" + this.b + ')';
    }
}
