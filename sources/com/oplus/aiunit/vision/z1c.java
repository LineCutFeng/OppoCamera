package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: LruBitmapPool.java */
/* loaded from: classes10.dex */
public final class z1c extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d2c f12805a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z1c(d2c d2c, Looper looper) {
        super(looper);
        this.f12805a = d2c;
    }

    @Override // android.os.Handler
    public final void handleMessage(@NonNull Message message) {
        d2c d2c = this.f12805a;
        if (d2c.g > d2c.d) {
            kg8.I("LruBitmapPool", d2c.g("idleCheck, clear currentSize:" + d2c.g + " to maxIdleSize:" + d2c.d));
            BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.x1c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    CoroutineScope coroutineScope = (CoroutineScope) obj;
                    Continuation continuation = (Continuation) obj2;
                    d2c d2c2 = z1c.this.f12805a;
                    d2c2.i(d2c2.d);
                    return null;
                }
            });
        }
    }
}
