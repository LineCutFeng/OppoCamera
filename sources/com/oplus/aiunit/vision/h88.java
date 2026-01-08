package com.oplus.aiunit.vision;

import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.framework.editingability.pipeline.frame.d;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class h88 extends Lambda implements Function1<Message, Unit> {
    final /* synthetic */ i88 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h88(i88 i88) {
        super(1);
        this.this$0 = i88;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Message message) {
        invoke(message);
        return Unit.INSTANCE;
    }

    public final void invoke(Message message) {
        d dVar;
        Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
        i88 i88 = this.this$0;
        int i = message.arg1;
        int i2 = message.arg2;
        Object obj = message.obj;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj).booleanValue();
        i88.getClass();
        if (bi8.t()) {
            kg8.c("TEXTURE_DEBUG", 3, new b98(i, i2));
        }
        if (booleanValue && (dVar = (d) ((ConcurrentHashMap) i88.j.getValue()).remove(Integer.valueOf(i))) != null) {
            dVar.l();
        }
    }
}
