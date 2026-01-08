package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairState;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIRepairVM.kt */
/* loaded from: classes10.dex */
public final class ag extends Lambda implements Function0<Unit> {
    final /* synthetic */ mf $result;
    final /* synthetic */ vf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ag(vf vfVar, mf mfVar) {
        super(0);
        this.this$0 = vfVar;
        this.$result = mfVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        AIRepairState aIRepairState;
        Map<String, ? extends Object> map;
        vf vfVar = this.this$0;
        mf mfVar = this.$result;
        uf ufVar = vfVar.w;
        if (ufVar != null) {
            ufVar.d = System.currentTimeMillis() - ufVar.c;
        }
        if (mfVar == null) {
            qlc qlc = vfVar.l;
            if (qlc != null) {
                sf.b(qlc, vfVar.w, null);
            }
            vf.y(vfVar, AIRepairState.ERROR_UNKNOWN);
        } else {
            int i = mfVar.b;
            int i2 = mfVar.f7155a;
            if (i2 == 0 && i == 0) {
                Bitmap bitmap = mfVar.d;
                if (bitmap == null || (map = MapsKt.mapOf(TuplesKt.to("key_de_reflection_mask", bitmap))) == null) {
                    map = MapsKt.emptyMap();
                }
                vfVar.x(AIRepairState.RESULT_OK, map);
            } else {
                if (i2 == ErrorCode.kErrorTimeOut.value()) {
                    aIRepairState = AIRepairState.ERROR_TIMEOUT;
                } else if (i2 == ErrorCode.KErrorNetworkUnavailable.value() || i2 == ErrorCode.kErrorNoInternet.value()) {
                    aIRepairState = AIRepairState.ERROR_NETWORK;
                } else if (i == 429) {
                    aIRepairState = AIRepairState.ERROR_SERVICE_BUSY;
                } else if (i == 3000429) {
                    aIRepairState = AIRepairState.REACH_DAY_LIMIT;
                } else if (i == 3000603) {
                    aIRepairState = AIRepairState.ERROR_CONTENT_NOT_SUPPORT;
                } else {
                    aIRepairState = AIRepairState.ERROR_UNKNOWN;
                }
                vf.y(vfVar, aIRepairState);
                qlc qlc2 = vfVar.l;
                if (qlc2 != null) {
                    sf.b(qlc2, vfVar.w, mfVar);
                }
            }
        }
        uf ufVar2 = this.this$0.w;
        if (ufVar2 != null) {
            ufVar2.g++;
        }
    }
}
