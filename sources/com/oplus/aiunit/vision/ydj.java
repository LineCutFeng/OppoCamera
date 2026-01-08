package com.oplus.aiunit.vision;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photoeditor.editingvvm.component.ScanBackgroundInterceptor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class ydj extends Lambda implements Function1<Notification.Builder, Unit> {
    final /* synthetic */ int $progress;
    final /* synthetic */ String $title;
    final /* synthetic */ ScanBackgroundInterceptor this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ydj(ScanBackgroundInterceptor scanBackgroundInterceptor, String str, int i) {
        super(1);
        this.this$0 = scanBackgroundInterceptor;
        this.$title = str;
        this.$progress = i;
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
        ScanBackgroundInterceptor scanBackgroundInterceptor = this.this$0;
        String str = this.$title;
        int i = this.$progress;
        Intent intent = new Intent();
        v6j b = u6j.f10683a.b(new pkh("router://app/main_activity"));
        Class<?> a2 = b != null ? b.a() : null;
        if (a2 != null) {
            intent.setClass(scanBackgroundInterceptor.f14787a, a2);
            intent.setAction("com.oplus.gallery.photoeditor.background_scan_manual_pending_action");
            intent.setPackage(scanBackgroundInterceptor.f14787a.getPackageName());
        }
        String string = scanBackgroundInterceptor.f14787a.getString(R$string.common_cancel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int hashCode = builder.hashCode();
        Intent intent2 = new Intent("com.oplus.gallery.photoeditor.background_scan_manual_pending_action");
        Context context = scanBackgroundInterceptor.f14787a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, hashCode, intent2.setPackage(context.getPackageName()), 201326592);
        PendingIntent activity = PendingIntent.getActivity(context, builder.hashCode(), intent, 201326592);
        builder.addAction(new Notification.Action.Builder((Icon) null, string, broadcast).build());
        builder.setContentTitle(str);
        builder.setProgress(100, i, false);
        builder.setContentIntent(activity);
        builder.setAutoCancel(true);
    }
}
