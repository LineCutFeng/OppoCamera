package com.oplus.gallery.photoeditor.editingvvm.component;

import android.app.Notification;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import com.oplus.aiunit.vision.cmd;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mq;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.q1d;
import com.oplus.aiunit.vision.sja;
import com.oplus.aiunit.vision.zfi;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ModelInterceptors.kt */
@SourceDebugExtension({"SMAP\nModelInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModelInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/ModelBackgroundDownloadInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1080:1\n1#2:1081\n*E\n"})
/* loaded from: classes10.dex */
public final class ModelBackgroundDownloadInterceptor implements hca<Bundle, Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14785a;
    public final String b;
    public final sja c;
    public final a d;
    public boolean e;
    public boolean f;
    public boolean g;
    public q1d h;
    public int i;
    public final ModelBackgroundDownloadInterceptor$pendingActionReceiver$1 j = new ModelBackgroundDownloadInterceptor$pendingActionReceiver$1(this);

    /* compiled from: ModelInterceptors.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Notification.Builder, Unit> {
        final /* synthetic */ int $resId;
        final /* synthetic */ ModelBackgroundDownloadInterceptor this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor, int i) {
            super(1);
            this.this$0 = modelBackgroundDownloadInterceptor;
            this.$resId = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Notification.Builder builder) {
            invoke(builder);
            return Unit.INSTANCE;
        }

        public final void invoke(Notification.Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "it");
            ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor = this.this$0;
            builder.setContentTitle(modelBackgroundDownloadInterceptor.f14785a.getString(this.$resId, modelBackgroundDownloadInterceptor.b));
        }
    }

    public ModelBackgroundDownloadInterceptor(Context context, String str, sja sja, a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sja, "remoteModelLoader");
        Intrinsics.checkNotNullParameter(aVar, "downloadObserver");
        this.f14785a = context;
        this.b = str;
        this.c = sja;
        this.d = aVar;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final Unit a(zfi zfi) {
        Intrinsics.checkNotNullParameter(zfi, "chain");
        kg8.b("ModelBackgroundDownloadInterceptor", 3, "[registerBroadcastReceiver]");
        nf2 nf2 = nf2.f7573a;
        Context applicationContext = this.f14785a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        IntentFilter intentFilter = new IntentFilter("com.oplus.gallery.photoeditor.background_download_pending_action");
        nf2.getClass();
        nf2.f(applicationContext, this.j, intentFilter, "com.oppo.gallery3d.self.component.safe.permission");
        b bVar = new b(this, zfi);
        a aVar = this.d;
        aVar.f14789a = bVar;
        aVar.e(new c(this, zfi));
        q1d q1d = new q1d(this, zfi);
        NetworkMonitor.a(q1d);
        this.h = q1d;
        return Unit.INSTANCE;
    }

    public final void b() {
        kg8.e("ModelBackgroundDownloadInterceptor", "[cancelDownload]", null);
        a aVar = this.d;
        aVar.f14789a = null;
        aVar.b = null;
        this.e = true;
        q1d q1d = this.h;
        if (q1d != null) {
            NetworkMonitor.f(q1d);
        }
        this.h = null;
        this.c.h();
        e();
    }

    public final void c(hca.a<Bundle, Unit> aVar, Integer num) {
        if (num != null) {
            d(num.intValue());
        }
        e();
        aVar.b(aVar.getParam());
    }

    public final void d(int i) {
        mq.b("[postEndStateNotification]  resId:", i, "ModelBackgroundDownloadInterceptor", 3);
        Context context = this.f14785a;
        String str = this.b;
        cmd.a(context, 125, str);
        cmd.b(context, "download", 125, str, new a(this, i));
    }

    @Override // com.oplus.aiunit.vision.hca
    public final void destroy() {
        q1d q1d = this.h;
        if (q1d != null) {
            NetworkMonitor.f(q1d);
        }
        this.h = null;
    }

    public final void e() {
        kg8.b("ModelBackgroundDownloadInterceptor", 3, "[unregisterBroadcastReceiver]");
        nf2 nf2 = nf2.f7573a;
        Context applicationContext = this.f14785a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        nf2.getClass();
        nf2.i(applicationContext, this.j);
    }
}
