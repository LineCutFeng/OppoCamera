package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateSheet.kt */
/* loaded from: classes10.dex */
public final class g37 extends Lambda implements Function2<Bitmap, qre, Unit> {
    final /* synthetic */ Function2<Boolean, EliminateState, Unit> $block;
    final /* synthetic */ y27 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g37(Function2<? super Boolean, ? super EliminateState, Unit> function2, y27 y27) {
        super(2);
        this.$block = function2;
        this.this$0 = y27;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, qre qre) {
        invoke(bitmap, qre);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, qre qre) {
        if (qre != null) {
            Function2<Boolean, EliminateState, Unit> function2 = this.$block;
            y27 y27 = this.this$0;
            EliminateState h = w07.h(Integer.valueOf(qre.e), Integer.valueOf(qre.f));
            if (h != null) {
                function2.invoke(Boolean.FALSE, h);
                return;
            } else if (qre.b) {
                kg8.e("EliminateSheet", "[checkEliminateLegality] image is sensitive, don't eliminate", null);
                function2.invoke(Boolean.FALSE, EliminateState.ERROR_CONTENT_NOT_SUPPORT);
                y27.a0(y27, y27.x);
                return;
            }
        }
        this.$block.invoke(Boolean.TRUE, null);
    }
}
