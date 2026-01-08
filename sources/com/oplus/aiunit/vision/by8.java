package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.heytap.mcssdk.constant.MessageConstant$CommandId;

/* compiled from: GestureAnimator.java */
/* loaded from: classes9.dex */
public final class by8 extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ cy8 f2584a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public by8(cy8 cy8, Looper looper) {
        super(looper);
        this.f2584a = cy8;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        cy8 cy8 = this.f2584a;
        switch (i) {
            case MessageConstant$CommandId.COMMAND_BASE:
                cy8.U();
                return;
            case 12289:
                cy8.getClass();
                kg8.e("GestureAnimator", "[hideGridLine]", null);
                by8 by8 = cy8.D;
                by8.removeMessages(12289);
                by8.removeMessages(MessageConstant$CommandId.COMMAND_BASE);
                cy8.x.d = 0.0f;
                cy8.E();
                return;
            case MessageConstant$CommandId.COMMAND_UNREGISTER:
                cy8.getClass();
                kg8.e("GestureAnimator", "[showClipRect] withAnimation true", null);
                dzk dzk = cy8.y;
                dzk.d = 255.0f;
                dzk.e = false;
                cy8.E();
                return;
            case MessageConstant$CommandId.COMMAND_STATISTIC:
                cy8.y(true);
                return;
            default:
                return;
        }
    }
}
