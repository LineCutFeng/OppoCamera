package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.vision.fr4;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIEliminateInterceptors.kt */
@SourceDebugExtension({"SMAP\nAIEliminateInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIEliminateInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/eliminate/ai/AIEliminateQueuingExperienceInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"})
/* loaded from: classes10.dex */
public final class hb extends fr4 {
    public final Context b;
    public final Lazy c = LazyKt.lazy(gb.INSTANCE);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hb(Application application, Function1 function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = application;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(bundle, "param");
        if (k() == 8 || k() == 9 || k() == 10) {
            z = true;
        } else {
            z = false;
        }
        nl.f("[onCheckCondition] needQueue:", z, "AIEliminateQueuingExperienceInterceptor", null);
        return !z;
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        if (k() == 9) {
            i = R$string.picture3d_editor_text_eliminate_queuing_tips_title_already;
        } else {
            i = R$string.picture3d_editor_text_eliminate_queuing_tips_title;
        }
        Integer valueOf = Integer.valueOf(i);
        if (k() == 9) {
            i2 = R$string.picture3d_editor_text_eliminate_queuing_tips_desc_already;
        } else {
            i2 = R$string.picture3d_editor_text_eliminate_queuing_tips_desc;
        }
        Integer valueOf2 = Integer.valueOf(i2);
        Integer valueOf3 = Integer.valueOf(R$string.picture3d_editor_text_eliminate_queuing_tips_btn_use_current_version);
        Integer valueOf4 = Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_cancel);
        if (k() == 9) {
            i3 = R$string.picture3d_editor_text_eliminate_queuing_tips_btn_look_progress;
        } else {
            i3 = R$string.picture3d_editor_text_eliminate_queuing_tips_btn_queue_to_experience;
        }
        return new xf6(null, null, null, valueOf, valueOf2, false, valueOf3, valueOf4, Integer.valueOf(i3), null, aVar, 7247);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void g(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        Bundle param = aVar.getParam();
        param.putBoolean("use_common_eliminate", true);
        aVar.b(param);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void h() {
        AISettings.startLLMGuidePage(this.b);
    }

    public final int k() {
        return ((Number) this.c.getValue()).intValue();
    }
}
