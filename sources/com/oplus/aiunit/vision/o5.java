package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class o5 implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AIBestTakeSection f7891a;

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* compiled from: AIBestTakeSection.kt */
        /* renamed from: com.oplus.aiunit.vision.o5$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0364a extends Lambda implements Function0<String> {
            public static final C0364a INSTANCE = new C0364a();

            public C0364a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[StartBackgroundScan] start action";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AIBestTakeSection aIBestTakeSection) {
            super(0);
            this.this$0 = aIBestTakeSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            AIBestTakeSection aIBestTakeSection = this.this$0;
            doj doj = AIBestTakeSection.l0;
            han.e(aIBestTakeSection.j, "AIBestTakeVM/BackgroundScanTarget", new Object[0]);
            kg8.c("AIBestTakeSection", 3, C0364a.INSTANCE);
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Boolean, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final void invoke(boolean z) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<NotificationAction, Unit> {
        final /* synthetic */ AIBestTakeSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AIBestTakeSection aIBestTakeSection) {
            super(1);
            this.this$0 = aIBestTakeSection;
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
            AIBestTakeSection aIBestTakeSection = this.this$0;
            doj doj = AIBestTakeSection.l0;
            han.e(aIBestTakeSection.j, "NotificationVM/NotificationAction", notificationAction);
        }
    }

    public o5(AIBestTakeSection aIBestTakeSection) {
        this.f7891a = aIBestTakeSection;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0047 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0048  */
    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(android.app.Activity r7) {
        /*
            r6 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.oplus.aiunit.vision.doj r0 = com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection.l0
            com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection r6 = r6.f7891a
            r6.getClass()
            boolean r0 = com.oplus.aiunit.vision.qz1.b()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x0027
            com.oplus.aiunit.vision.m6 r0 = com.oplus.aiunit.vision.n6.f7447a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            com.oplus.aiunit.vision.n6.a(r0)
            int r0 = com.oplus.gallery.photoeditor.R$string.photoeditorpage_best_take_background_scanning_not_support_low_battery
            r6.I0(r0)
            goto L_0x0042
        L_0x0027:
            com.oplus.gallery.foundation.util.systemcore.TemperatureThreshold r0 = com.oplus.gallery.foundation.util.systemcore.TemperatureThreshold.TEMPERATURE_ALLOW_CONTINUE_ON_TOP_LEVEL
            boolean r0 = com.oplus.aiunit.vision.uul.b(r0)
            if (r0 != 0) goto L_0x0044
            com.oplus.aiunit.vision.m6 r0 = com.oplus.aiunit.vision.n6.f7447a
            r0 = 4
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            com.oplus.aiunit.vision.n6.a(r0)
            int r0 = com.oplus.gallery.photoeditor.R$string.photoeditorpage_best_take_background_scanning_not_support_high_temp
            r6.I0(r0)
        L_0x0042:
            r0 = r1
            goto L_0x0045
        L_0x0044:
            r0 = r2
        L_0x0045:
            if (r0 != 0) goto L_0x0048
            return
        L_0x0048:
            com.oplus.aiunit.vision.o5$a r0 = new com.oplus.aiunit.vision.o5$a
            r0.<init>(r6)
            com.oplus.aiunit.vision.o5$b r3 = com.oplus.aiunit.vision.o5.b.INSTANCE
            com.oplus.aiunit.vision.o5$c r4 = new com.oplus.aiunit.vision.o5$c
            r4.<init>(r6)
            java.lang.String r6 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r6)
            java.lang.String r6 = "function"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r6)
            java.lang.String r6 = "postNotificationAction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r6)
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            r3 = 2
            com.oplus.aiunit.vision.hca[] r3 = new com.oplus.aiunit.vision.hca[r3]
            com.oplus.aiunit.vision.hej r5 = new com.oplus.aiunit.vision.hej
            r5.<init>(r0, r7, r4)
            r3[r1] = r5
            com.oplus.gallery.photoeditor.editingvvm.component.ScanBackgroundInterceptor r0 = new com.oplus.gallery.photoeditor.editingvvm.component.ScanBackgroundInterceptor
            android.content.Context r7 = r7.getApplicationContext()
            java.lang.String r1 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r1)
            r0.<init>(r7)
            r3[r2] = r0
            java.util.List r7 = kotlin.collections.CollectionsKt.listOf(r3)
            com.oplus.aiunit.vision.zfi r0 = new com.oplus.aiunit.vision.zfi
            com.oplus.aiunit.vision.m4 r1 = com.oplus.aiunit.vision.m4.INSTANCE
            com.oplus.aiunit.vision.n4 r2 = com.oplus.aiunit.vision.n4.INSTANCE
            r0.<init>(r7, r1, r2)
            r0.e(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o5.d(android.app.Activity):void");
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void a() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void b() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void c() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void onDismiss() {
    }
}
