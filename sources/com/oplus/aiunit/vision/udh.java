package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import com.oplus.gallery.framework.abilities.cast.action.PlayerOperation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PlayerOperationAction.kt */
/* loaded from: classes9.dex */
public final class udh implements r5a {

    /* renamed from: a  reason: collision with root package name */
    public final PlayerOperation f10767a;
    public final int b;
    public final int c;
    public final int d;

    /* compiled from: PlayerOperationAction.kt */
    @VisibleForTesting(otherwise = 3)
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public PlayerOperation f10768a;
        public int b = -1;
        public int c = -1;
        public int d;

        public final udh a() {
            PlayerOperation playerOperation = this.f10768a;
            if (playerOperation == null) {
                Intrinsics.throwUninitializedPropertyAccessException("operation");
                playerOperation = null;
            }
            if (playerOperation == PlayerOperation.SEEK_FROM && this.c < 0) {
                d3c.a(new StringBuilder("build seekFromPosition<0 :"), this.c, "PlayerOperationAction", null);
            }
            PlayerOperation playerOperation2 = this.f10768a;
            if (playerOperation2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("operation");
                playerOperation2 = null;
            }
            if (playerOperation2 == PlayerOperation.SEEK_TO && this.b < 0) {
                d3c.a(new StringBuilder("build seekToPosition<0 :"), this.b, "PlayerOperationAction", null);
            }
            return new udh(this);
        }

        public final void b(PlayerOperation playerOperation) {
            Intrinsics.checkNotNullParameter(playerOperation, "<set-?>");
            this.f10768a = playerOperation;
        }
    }

    public udh(a aVar) {
        aVar.getClass();
        PlayerOperation playerOperation = aVar.f10768a;
        if (playerOperation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("operation");
            playerOperation = null;
        }
        this.f10767a = playerOperation;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayerOperationAction(");
        sb.append(super.toString());
        sb.append(", requestId=0, operation=");
        sb.append(this.f10767a);
        sb.append(", startPosition=");
        sb.append(this.d);
        sb.append(", seekToPosition=");
        sb.append(this.b);
        sb.append(", seekFromPosition=");
        return kj1.a(sb, this.c, ')');
    }
}
