package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: ISupportCheckStrategy.kt */
/* loaded from: classes8.dex */
public interface pna {
    void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12);

    void destroy();
}
