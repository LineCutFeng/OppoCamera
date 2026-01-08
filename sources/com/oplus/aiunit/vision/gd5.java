package com.oplus.aiunit.vision;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.recyclebinpage.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DeleteProtectProcessor.kt */
/* loaded from: classes10.dex */
public final class gd5 extends Lambda implements Function1<Notification.Builder, Unit> {
    final /* synthetic */ String $contentTitle;
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gd5(Context context, String str) {
        super(1);
        this.$context = context;
        this.$contentTitle = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Notification.Builder builder) {
        invoke(builder);
        return Unit.INSTANCE;
    }

    public final void invoke(Notification.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        String string = this.$context.getString(R$string.recyclebin_delete_notice_content);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String packageName = this.$context.getPackageName();
        RemoteViews remoteViews = new RemoteViews(packageName, R$layout.base_custom_notification_content_layout);
        int i = R$id.notification_title;
        remoteViews.setTextViewText(i, this.$contentTitle);
        int i2 = R$id.notification_text;
        remoteViews.setTextViewText(i2, string);
        RemoteViews remoteViews2 = new RemoteViews(remoteViews);
        remoteViews2.setBoolean(i, "setSingleLine", false);
        remoteViews2.setInt(i2, "setMaxLines", 8);
        builder.setContentTitle(this.$contentTitle).setContentText(string).setTicker(this.$contentTitle).setWhen(System.currentTimeMillis()).setAutoCancel(true).setShowWhen(true).setStyle(new Notification.DecoratedCustomViewStyle()).setCustomContentView(remoteViews).setCustomBigContentView(remoteViews2);
        Intent intent = new Intent(((String[]) y11.a.H.getValue())[0]);
        intent.setPackage(packageName);
        builder.setContentIntent(PendingIntent.getActivity(this.$context, 1001, intent, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL));
    }
}
