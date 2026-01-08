package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StagingPipe.kt */
/* loaded from: classes8.dex */
public final class x0m extends Handler implements g6l {
    public static final /* synthetic */ int b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final HandlerThread f11928a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x0m(HandlerThread handlerThread) {
        super(handlerThread.getLooper(), null);
        Intrinsics.checkNotNullParameter(handlerThread, "handlerThread");
        handlerThread.start();
        this.f11928a = handlerThread;
    }

    @Override // com.oplus.aiunit.vision.g6l
    public final boolean a(Function0 function0, boolean z) {
        Intrinsics.checkNotNullParameter(function0, TrackHelper.KEY_ACTION_NAME);
        if (!z || !Intrinsics.areEqual(Thread.currentThread(), this.f11928a)) {
            return post(new tri(function0, 2));
        }
        function0.invoke();
        return true;
    }

    @Override // com.oplus.aiunit.vision.g6l
    public final void b() {
        this.f11928a.quitSafely();
    }
}
