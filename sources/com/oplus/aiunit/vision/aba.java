package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.WorkerThread;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: IGPExpressionOptEngine.kt */
/* loaded from: classes9.dex */
public interface aba {
    Object a(Bitmap bitmap, Map map, ykh ykh, ua9 ua9, og8 og8, Continuation continuation);

    @WorkerThread
    void b(Context context);

    Object c(Bitmap bitmap, String str, String str2, int i);

    Unit d();

    Object e(ykh ykh);

    Unit release();
}
