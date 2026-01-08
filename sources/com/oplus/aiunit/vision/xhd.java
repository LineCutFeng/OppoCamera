package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkInterceptor.kt */
@SourceDebugExtension({"SMAP\nWatermarkInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkInterceptor.kt\ncom/oplus/gallery/basebiz/helper/function/restrict/NetworkConfirmInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,297:1\n1#2:298\n*E\n"})
/* loaded from: classes8.dex */
public final class xhd extends fr4 {
    public final boolean b;
    public vhd c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xhd(Function1<? super NotificationAction, Unit> function1, boolean z) {
        super(function1);
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = z;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        NetworkMonitor.e();
        return NetworkMonitor.d;
    }

    @Override // com.oplus.aiunit.vision.fr4, com.oplus.aiunit.vision.tp4
    public final void c(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        if (!this.b) {
            a aVar2 = new a(this, aVar);
            Intrinsics.checkNotNullParameter(aVar2, "confirmCallback");
            this.f4249a.invoke(new khd(R$string.photoeditorpage_text_common_no_network_hint, null, R$string.photoeditorpage_text_common_set_bt, R$string.photoeditorpage_text_common_cancel_bt, aVar2, null, 98));
        }
    }

    @Override // com.oplus.aiunit.vision.tp4, com.oplus.aiunit.vision.hca
    public final void destroy() {
        vhd vhd = this.c;
        if (vhd != null) {
            NetworkMonitor.f(vhd);
        }
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new khd(R$string.photoeditorpage_text_common_no_network_hint, null, R$string.photoeditorpage_text_common_set_bt, R$string.photoeditorpage_text_common_cancel_bt, aVar, null, 98);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void f(Activity activity) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ArrayList<NetworkMonitor.b> arrayList = NetworkMonitor.f15575a;
        Intrinsics.checkNotNullParameter(activity, "context");
        Intent intent = new Intent();
        try {
            Result.Companion companion = Result.Companion;
            intent.setAction("android.settings.WIFI_SETTINGS");
            activity.startActivity(intent);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.s("NetworkMonitor", 3, null, new pid(r0), 4);
            try {
                intent.setAction("android.settings.WIRELESS_SETTINGS");
                activity.startActivity(intent);
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r5 = Result.m102exceptionOrNullimpl(obj2);
            if (r5 != null) {
                kg8.s("NetworkMonitor", 3, null, new qid(r5), 4);
            }
        }
    }

    /* compiled from: WatermarkInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class a implements NotificationAction.e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ xhd f12121a;
        public final /* synthetic */ hca.a<Bundle, Unit> b;

        public a(xhd xhd, hca.a<Bundle, Unit> aVar) {
            this.f12121a = xhd;
            this.b = aVar;
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void a() {
            xhd xhd = this.f12121a;
            xhd.getClass();
            xhd.j(this.b);
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void c() {
            this.f12121a.getClass();
            hca.a<Bundle, Unit> aVar = this.b;
            Intrinsics.checkNotNullParameter(aVar, "chain");
            aVar.b(aVar.getParam());
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void d(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            xhd xhd = this.f12121a;
            xhd.f(activity);
            vhd vhd = new vhd(xhd, this.b);
            NetworkMonitor.a(vhd);
            xhd.c = vhd;
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void b() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void onDismiss() {
        }
    }
}
