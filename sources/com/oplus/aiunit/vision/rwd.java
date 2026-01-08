package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.proxdr.plugins.checker.OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveCoverProXDRComponentCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class rwd extends Lambda implements Function0<List<? extends hca<Bundle, Unit>>> {
    final /* synthetic */ qwd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rwd(qwd qwd) {
        super(0);
        this.this$0 = qwd;
    }

    /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.hca<android.os.Bundle, kotlin.Unit>>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final List<? extends hca<Bundle, Unit>> invoke() {
        qwd qwd = this.this$0;
        Context context = qwd.f9197a;
        Function1<NotificationAction, Unit> function1 = qwd.b;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        return CollectionsKt.listOf((Object[]) new hca[]{new swd(), new dxd(), new cxd(context, function1), new gxd(context, function1), new exd(context, function1), new hxd(context, function1), new fxd(function1), new axd(function1), new dmd(context, function1), new OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor()});
    }
}
