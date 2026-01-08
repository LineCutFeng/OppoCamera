package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.preview.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditingSubVM.kt */
/* loaded from: classes10.dex */
public final class t96 extends Lambda implements Function1<f.a, Boolean> {
    final /* synthetic */ Function0<Unit> $block;
    final /* synthetic */ int $effectRequestCode;

    /* compiled from: EditingSubVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $effectRequestCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$effectRequestCode = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[waitEffectRenderEnd] handle effect renderEnd event,code:" + this.$effectRequestCode;
        }
    }

    /* compiled from: EditingSubVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $effectRequestCode;
        final /* synthetic */ f.a $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, f.a aVar) {
            super(0);
            this.$effectRequestCode = i;
            this.$it = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[waitEffectRenderEnd] ignore this response, requestCode:" + this.$effectRequestCode + ", responseCode:" + this.$it.f15002a;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t96(int i, Function0<Unit> function0) {
        super(1);
        this.$effectRequestCode = i;
        this.$block = function0;
    }

    public final Boolean invoke(f.a aVar) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(aVar, "it");
        Integer num = aVar.f15002a;
        if (num == null || num.intValue() < (i = this.$effectRequestCode)) {
            kg8.c("EditingSubVM", 5, new b(this.$effectRequestCode, aVar));
            z = false;
        } else {
            kg8.c("EditingSubVM", 5, new a(i));
            this.$block.invoke();
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
