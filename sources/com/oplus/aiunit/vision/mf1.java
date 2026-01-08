package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.transform.autocorrection.track.AutoCorrectionGalleryError;
import com.oplus.gallery.photoeditor.track.EditExceptionType;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AutoCorrectionSupportCheckStrategy.kt */
@SourceDebugExtension({"SMAP\nAutoCorrectionSupportCheckStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoCorrectionSupportCheckStrategy.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/autocorrection/AutoCorrectionSupportCheckStrategy$getInterceptors$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1#2:194\n*E\n"})
/* loaded from: classes10.dex */
public final class mf1 extends Lambda implements Function1<NotificationAction, Unit> {
    final /* synthetic */ Function1<NotificationAction, Unit> $postNotificationAction;
    final /* synthetic */ lf1 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.ui.notification.NotificationAction, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mf1(Function1<? super NotificationAction, Unit> function1, lf1 lf1) {
        super(1);
        this.$postNotificationAction = function1;
        this.this$0 = lf1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NotificationAction notificationAction) {
        invoke(notificationAction);
        return Unit.INSTANCE;
    }

    public final void invoke(NotificationAction notificationAction) {
        Intrinsics.checkNotNullParameter(notificationAction, TrackHelper.KEY_ACTION_NAME);
        this.$postNotificationAction.invoke(notificationAction);
        qlc qlc = this.this$0.f6737a;
        if (qlc != null) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            int ordinal = EditExceptionType.PHOTO_EXCEPTION.ordinal();
            AutoCorrectionGalleryError autoCorrectionGalleryError = AutoCorrectionGalleryError.ERROR_ALGORITHM_OFFLINE;
            sh6.a(ordinal, autoCorrectionGalleryError.getCode(), autoCorrectionGalleryError.getMsg(), R$id.strategy_ai_composition, qlc);
        }
    }
}
