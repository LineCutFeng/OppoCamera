package com.oplus.gallery.photo_page.viewmodel.liftandshift;

import android.util.Size;
import com.oplus.aiunit.vision.opb;
import com.oplus.aiunit.vision.prb;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSOperator.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ List<prb> $lnSRenderResults;
    final /* synthetic */ Function4<Size, Size, Long, opb, Unit> $needShowResultCallback;
    final /* synthetic */ LnSOperator.LnSActuatorType $type;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function4<? super android.util.Size, ? super android.util.Size, ? super java.lang.Long, ? super com.oplus.aiunit.vision.opb, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(LnSOperator.LnSActuatorType lnSActuatorType, Function4<? super Size, ? super Size, ? super Long, ? super opb, Unit> function4, List<prb> list) {
        super(0);
        this.$type = lnSActuatorType;
        this.$needShowResultCallback = function4;
        this.$lnSRenderResults = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doLns] type=" + this.$type + " needShowCallback=" + this.$needShowResultCallback + " lnSRenderResults=" + this.$lnSRenderResults;
    }
}
