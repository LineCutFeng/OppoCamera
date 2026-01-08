package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.ho2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CShotIndicatorAdapter.kt */
@SourceDebugExtension({"SMAP\nCShotIndicatorAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotIndicatorAdapter.kt\ncom/oplus/gallery/cshot_page/ui/section/cshotindicatorsection/CShotIndicatorAdapter$onBindViewHolder$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,217:1\n1#2:218\n*E\n"})
/* loaded from: classes8.dex */
public final class ko2 extends Lambda implements Function1<Drawable, Unit> {
    final /* synthetic */ ho2.a $holder;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ko2(ho2.a aVar) {
        super(1);
        this.$holder = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
        invoke(drawable);
        return Unit.INSTANCE;
    }

    public final void invoke(Drawable drawable) {
        if (drawable != null) {
            this.$holder.f.setImageDrawable(drawable);
        }
    }
}
