package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CShotPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class zq2 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Drawable $drawable;
    final /* synthetic */ Ref.BooleanRef $isReleased;
    final /* synthetic */ d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zq2(Ref.BooleanRef booleanRef, Drawable drawable, d dVar) {
        super(1);
        this.$isReleased = booleanRef;
        this.$drawable = drawable;
        this.this$0 = dVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        if (z) {
            this.$isReleased.element = true;
            Drawable drawable = this.$drawable;
            if (drawable instanceof e9m) {
                c7m c7m = ((e9m) drawable).w;
                t0h t0h = c7m instanceof t0h ? (t0h) c7m : null;
                if (t0h != null) {
                    ((d9m) this.this$0.f13914a.V().f.getValue()).e(t0h);
                }
            }
        }
    }
}
