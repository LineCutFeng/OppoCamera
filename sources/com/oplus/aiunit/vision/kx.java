package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.preview.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionHelper.kt */
/* loaded from: classes10.dex */
public final class kx extends Lambda implements Function1<f.a, Boolean> {
    final /* synthetic */ Function0<Unit> $block;
    final /* synthetic */ int $code;

    /* compiled from: AiCompositionHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ f.a $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(f.a aVar) {
            super(0);
            this.$it = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "runOnNextTextureRenderEnd. code:" + this.$it.f15002a;
        }
    }

    /* compiled from: AiCompositionHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ f.a $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(f.a aVar) {
            super(0);
            this.$it = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "runOnNextTextureRenderEnd. code:" + this.$it.f15002a;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kx(int i, Function0<Unit> function0) {
        super(1);
        this.$code = i;
        this.$block = function0;
    }

    public final Boolean invoke(f.a aVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(aVar, "it");
        Integer num = aVar.f15002a;
        if (num == null || num.intValue() < this.$code) {
            kg8.c("AiCompositionHelper", 5, new b(aVar));
            z = false;
        } else {
            kg8.c("AiCompositionHelper", 5, new a(aVar));
            this.$block.invoke();
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
