package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.g5a;
import com.oplus.gallery.business_lib.supertext.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextAbility.kt */
/* loaded from: classes8.dex */
public final class fhl extends Lambda implements Function0<Boolean> {
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fhl(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        qhl qhl = this.this$0.d;
        l8n l8n = null;
        if (qhl == null) {
            return null;
        }
        g5a.c a2 = qhl.a();
        if (a2 != null) {
            l8n = a2.getUsage();
        }
        return Boolean.valueOf(l8n == null || Double.compare(0.95d, ((double) l8n.f6663a) / ((double) l8n.b)) <= 0);
    }
}
