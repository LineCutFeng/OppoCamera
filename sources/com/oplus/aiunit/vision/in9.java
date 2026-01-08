package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StagingPipe.kt */
/* loaded from: classes8.dex */
public final class in9 extends Handler implements g6l {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public in9(Looper looper) {
        super(looper);
        Intrinsics.checkNotNullParameter(looper, "looper");
    }

    @Override // com.oplus.aiunit.vision.g6l
    public final boolean a(Function0 function0, boolean z) {
        Intrinsics.checkNotNullParameter(function0, TrackHelper.KEY_ACTION_NAME);
        if (!z || !Intrinsics.areEqual(Looper.myLooper(), getLooper())) {
            Message obtain = Message.obtain(this, new hn9(0, function0));
            obtain.setAsynchronous(Intrinsics.areEqual(getLooper(), Looper.getMainLooper()));
            return sendMessage(obtain);
        }
        function0.invoke();
        return true;
    }

    @Override // com.oplus.aiunit.vision.g6l
    public final void b() {
        removeCallbacksAndMessages(null);
    }
}
