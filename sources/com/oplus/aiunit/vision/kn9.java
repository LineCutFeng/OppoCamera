package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class kn9 implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ mn9 f6390a;

    public /* synthetic */ kn9(mn9 mn9) {
        this.f6390a = mn9;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        mn9 mn9 = this.f6390a;
        Intrinsics.checkNotNullParameter(mn9, "this$0");
        Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
        Function1<Message, Unit> function1 = mn9.c.get(Integer.valueOf(message.what));
        if (function1 == null) {
            return true;
        }
        function1.invoke(message);
        return true;
    }
}
