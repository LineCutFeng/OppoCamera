package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.oplus.aiunit.vision.zg6;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateSheet.kt */
/* loaded from: classes10.dex */
public final class o37 extends Lambda implements Function0<Unit> {
    final /* synthetic */ List<Integer> $layerIds;
    final /* synthetic */ zte $layers;
    final /* synthetic */ PasserbyState $state;
    final /* synthetic */ due $tips;
    final /* synthetic */ y27 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o37(y27 y27, PasserbyState passerbyState, zte zte, List<Integer> list, due due) {
        super(0);
        this.this$0 = y27;
        this.$state = passerbyState;
        this.$layers = zte;
        this.$layerIds = list;
        this.$tips = due;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.oplus.aiunit.vision.m9a, android.view.View] */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        o4b o4b = this.this$0.H;
        if (o4b != null) {
            cue cue = new cue(this.$state, this.$layers, this.$layerIds, this.$tips, true);
            zg6 zg6 = (zg6) o4b.f7885a;
            zg6.getClass();
            kg8.e("EditorEliminateUIController", "onPasserbyDetectStateChanged status:" + cue, null);
            if (zg6.g0 == null) {
                zg6.g0 = new gub<>(500, new ah6(zg6));
            }
            switch (zg6.c.f12986a[cue.f2997a.ordinal()]) {
                case 1:
                    zg6.F.setTouchable(false);
                    zg6.F.k();
                    zg6.g0.d(cue);
                    zg6.h0 = System.currentTimeMillis();
                    return;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    zg6.g0.b(cue);
                    return;
                case 10:
                    if (cue.c != null) {
                        zg6.G.getDetectEffect().a(cue.c, false);
                    }
                    zg6.L0();
                    return;
                case 11:
                    if (cue.c != null) {
                        zg6.G.getDetectEffect().d(cue.c);
                    }
                    zg6.L0();
                    return;
                case 12:
                    due due = cue.d;
                    if (due != null) {
                        PointF pointF = due.f3422a;
                        zg6.W = new PointF(pointF.x, pointF.y);
                        return;
                    }
                    return;
                case 13:
                    zg6.C0(false);
                    return;
                default:
                    kg8.K("EditorEliminateUIController", "onPasserbyDetectStateChanged error status:" + cue, null);
                    return;
            }
        }
    }
}
