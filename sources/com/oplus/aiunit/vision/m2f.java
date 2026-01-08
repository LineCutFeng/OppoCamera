package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetGroupScanner.kt */
/* loaded from: classes9.dex */
public final class m2f extends Lambda implements Function0<String> {
    final /* synthetic */ g2f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m2f(g2f g2f) {
        super(0);
        this.this$0 = g2f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("scan,  deleteList:");
        u4c.b(this.this$0.c, sb, ", updateList:");
        u4c.b(this.this$0.b, sb, ", newList:");
        return z53.b(this.this$0.f4397a, sb);
    }
}
