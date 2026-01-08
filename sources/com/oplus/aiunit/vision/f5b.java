package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.settingpage.R$string;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: IntelliFuncSwitchHelper.kt */
/* loaded from: classes10.dex */
public final class f5b extends Lambda implements Function0<zfi> {
    final /* synthetic */ q5b this$0;

    /* compiled from: IntelliFuncSwitchHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Bundle, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: IntelliFuncSwitchHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ q5b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(q5b q5b) {
            super(1);
            this.this$0 = q5b;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "it");
            this.this$0.b(false);
        }
    }

    /* compiled from: IntelliFuncSwitchHelper.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<NotificationAction, Unit> {
        final /* synthetic */ q5b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(q5b q5b) {
            super(1);
            this.this$0 = q5b;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(NotificationAction notificationAction) {
            invoke(notificationAction);
            return Unit.INSTANCE;
        }

        public final void invoke(NotificationAction notificationAction) {
            Intrinsics.checkNotNullParameter(notificationAction, "it");
            ((dk8) this.this$0.b.getValue()).e(notificationAction);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f5b(q5b q5b) {
        super(0);
        this.this$0 = q5b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final zfi invoke() {
        q5b q5b = this.this$0;
        c cVar = new c(q5b);
        q5b.getClass();
        Activity activity = q5b.f8814a;
        Application application = activity.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new zfi(CollectionsKt.listOf((Object[]) new tp4[]{new g5b(q5b, cVar), new nid(cVar), new lhd(Integer.valueOf(R$string.setting_intelligent_recognition_no_network_tips_content), cVar, null, 4), new di(application, true), new uh(applicationContext, q5b.a(), (kh) q5b.f.getValue(), cVar, l5b.INSTANCE, new m5b(q5b))}), a.INSTANCE, new b(this.this$0));
    }
}
