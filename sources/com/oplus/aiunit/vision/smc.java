package com.oplus.aiunit.vision;

import androidx.media3.session.MediaSession;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class smc implements AsyncFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9992a;
    public final /* synthetic */ long b;

    public /* synthetic */ smc(int i, long j) {
        this.f9992a = i;
        this.b = j;
    }

    @Override // com.google.common.util.concurrent.AsyncFunction
    public final ListenableFuture apply(Object obj) {
        return MediaSession.Callback.lambda$onSetMediaItems$0(this.f9992a, this.b, (List) obj);
    }
}
