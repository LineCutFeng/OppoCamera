package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIUnitInterceptors.kt */
/* loaded from: classes10.dex */
public final class yh extends fr4 {
    public final int b;
    public final String c;
    public final Function1<NotificationAction, Unit> d;

    /* compiled from: AIUnitInterceptors.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $state;
        final /* synthetic */ yh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yh yhVar, int i) {
            super(0);
            this.this$0 = yhVar;
            this.$state = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCheckCondition] function is offline, stateConfigId:" + this.this$0.c + " state is " + this.$state;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yh(String str, int i, Function1 function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(str, "stateConfigId");
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.b = i;
        this.c = str;
        this.d = function1;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        int f = bq4.f(this.c, 0);
        kg8.c("AIUnitOfflineInterceptor", 3, new a(this, f));
        if (f != 12) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new xf6(null, null, null, Integer.valueOf(this.b), Integer.valueOf(R$string.picture3d_editor_text_ai_repair_offline_desc), false, null, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_ok), null, null, aVar, 7887);
    }
}
