package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.g18;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterVM.kt */
@SourceDebugExtension({"SMAP\nFilterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/filter/FilterVM$removeFilterAndLoadThumbs$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1379:1\n1#2:1380\n*E\n"})
/* loaded from: classes10.dex */
public final class q18 extends Lambda implements Function0<Unit> {
    final /* synthetic */ g18.b $clearFilterType;
    final /* synthetic */ c08 $originRecord;
    final /* synthetic */ g18 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q18(g18.b bVar, g18 g18, c08 c08) {
        super(0);
        this.$clearFilterType = bVar;
        this.this$0 = g18;
        this.$originRecord = c08;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        yde yde;
        if (this.$clearFilterType == g18.b.ApplyOrigin) {
            g18 g18 = this.this$0;
            c08 c08 = this.$originRecord;
            Lazy<Boolean> lazy = g18.S;
            g18.getClass();
            Intrinsics.checkNotNullParameter(c08, "record");
            xpa xpa = g18.c;
            if (xpa != null) {
                han.e(xpa, "Pipeline/EffectOnlyUndo", c08, Boolean.FALSE, Boolean.TRUE);
                return;
            }
            return;
        }
        List<? extends yde> list = this.this$0.B;
        if (list != null && (yde = (yde) CollectionsKt.firstOrNull((List<? extends Object>) list)) != null) {
            g18 g182 = this.this$0;
            c08 a2 = s18.a(yde);
            a2.p = false;
            s96.g(g182, a2, null, false, null, 10);
        }
    }
}
