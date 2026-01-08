package com.oplus.aiunit.vision;

import android.content.Context;
import android.provider.Settings;
import com.oplus.gallery.photoeditor.editingvvm.pmsticker.PmStickerMissionChecker;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: PmStickerVM.kt */
/* loaded from: classes10.dex */
public final class teh extends Lambda implements Function0<Unit> {
    final /* synthetic */ qeh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public teh(qeh qeh) {
        super(0);
        this.this$0 = qeh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        qeh qeh = this.this$0;
        if (qeh.j) {
            PmStickerMissionChecker.a aVar = PmStickerMissionChecker.f14969a;
            PmStickerMissionChecker.Mission mission = PmStickerMissionChecker.Mission.GAME;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            boolean z = false;
            boolean z2 = Settings.Global.getInt(context.getContentResolver(), mission.getSettingName(), 0) != 0;
            PmStickerMissionChecker.Mission mission2 = PmStickerMissionChecker.Mission.CHARGE;
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            boolean z3 = Settings.Global.getInt(context2.getContentResolver(), mission2.getSettingName(), 0) != 0;
            if (!(qeh.h == z2 && qeh.i == z3)) {
                z = true;
            }
            if (z) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(qeh, null, null, new ueh(qeh, null), 3, null);
            }
        }
    }
}
