package com.oplus.aiunit.vision;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photoeditor.editingvvm.component.ModelBackgroundDownloadInterceptor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class r1d extends Lambda implements Function1<Notification.Builder, Unit> {
    final /* synthetic */ int $progress;
    final /* synthetic */ int $titleResId;
    final /* synthetic */ ModelBackgroundDownloadInterceptor this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r1d(ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor, int i, int i2) {
        super(1);
        this.this$0 = modelBackgroundDownloadInterceptor;
        this.$titleResId = i;
        this.$progress = i2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Notification.Builder builder) {
        invoke(builder);
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r7v1 int), ('%' char)] */
    public final void invoke(Notification.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor = this.this$0;
        int i = this.$titleResId;
        int i2 = this.$progress;
        String string = modelBackgroundDownloadInterceptor.f14785a.getString(R$string.common_cancel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int hashCode = builder.hashCode();
        Intent intent = new Intent("com.oplus.gallery.photoeditor.background_download_pending_action");
        Context context = modelBackgroundDownloadInterceptor.f14785a;
        builder.addAction(new Notification.Action.Builder((Icon) null, string, PendingIntent.getBroadcast(context, hashCode, intent, 201326592)).build());
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append('%');
        builder.setContentTitle(context.getString(i, modelBackgroundDownloadInterceptor.b, sb.toString()));
        builder.setProgress(100, i2, false);
    }
}
