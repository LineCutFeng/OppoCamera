package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.w5d;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oua.albumclassifier.BuildConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MosaicSensitiveDetector.kt */
/* loaded from: classes10.dex */
public final /* synthetic */ class z5d extends FunctionReferenceImpl implements Function1<NotificationAction, Unit> {
    public z5d(Object obj) {
        super(1, obj, w5d.c.class, BuildConfig.BUILD_TYPE, "publish(Lcom/oplus/gallery/foundation/ui/notification/NotificationAction;)V", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NotificationAction notificationAction) {
        invoke(notificationAction);
        return Unit.INSTANCE;
    }

    public final void invoke(NotificationAction notificationAction) {
        Intrinsics.checkNotNullParameter(notificationAction, "p0");
        ((w5d.c) this.receiver).a(notificationAction);
    }
}
