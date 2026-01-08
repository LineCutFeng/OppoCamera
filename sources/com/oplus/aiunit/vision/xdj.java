package com.oplus.aiunit.vision;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.oplus.gallery.basebiz.uikit.activity.DelegateLaunchingActivity;
import com.oplus.gallery.photoeditor.editingvvm.component.ScanBackgroundInterceptor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class xdj extends Lambda implements Function0<Unit> {
    final /* synthetic */ Integer $descriptionResId;
    final /* synthetic */ int $resId;
    final /* synthetic */ ScanBackgroundInterceptor this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xdj(int i, ScanBackgroundInterceptor scanBackgroundInterceptor, Integer num) {
        super(0);
        this.$resId = i;
        this.this$0 = scanBackgroundInterceptor;
        this.$descriptionResId = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        String str;
        kg8.b("ScanBackgroundInterceptor", 3, "[postEndStateNotification]  resId:" + this.$resId + " invoke postNotification");
        cmd.c(this.this$0.f14787a, "scan");
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this.this$0.f14787a, "scan");
        if (this.this$0.f14787a.getResources().getConfiguration().getLayoutDirection() == 1) {
            str = "‏" + this.this$0.f14787a.getString(this.$resId) + (char) 8207;
        } else {
            str = this.this$0.f14787a.getString(this.$resId);
            Intrinsics.checkNotNull(str);
        }
        Intent intent = new Intent(this.this$0.f14787a, DelegateLaunchingActivity.class);
        intent.addFlags(268435456);
        PendingIntent activity = PendingIntent.getActivity(this.this$0.f14787a, 0, intent, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        ScanBackgroundInterceptor scanBackgroundInterceptor = this.this$0;
        Integer num = this.$descriptionResId;
        builder.setSmallIcon(scanBackgroundInterceptor.f14787a.getApplicationInfo().icon);
        builder.setContentTitle(str);
        builder.setAutoCancel(true);
        builder.setContentIntent(activity);
        if (num != null) {
            NotificationCompat.BigTextStyle bigText = new NotificationCompat.BigTextStyle().bigText(scanBackgroundInterceptor.f14787a.getString(num.intValue()));
            Intrinsics.checkNotNullExpressionValue(bigText, "bigText(...)");
            builder.setStyle(bigText);
        }
        Object systemService = this.this$0.f14787a.getSystemService("notification");
        NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        if (notificationManager == null) {
            return null;
        }
        notificationManager.notify("scan_notification_tag", 1001, builder.build());
        return Unit.INSTANCE;
    }
}
