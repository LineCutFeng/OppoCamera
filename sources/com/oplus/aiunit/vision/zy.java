package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionRequestObserver.kt */
/* loaded from: classes10.dex */
public final class zy extends Lambda implements Function0<String> {
    final /* synthetic */ d4a $effectUsage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zy(d4a d4a) {
        super(0);
        this.$effectUsage = d4a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        AvEffect c;
        StringBuilder sb = new StringBuilder("notifyUsageChanged, pass cause [");
        d4a d4a = this.$effectUsage;
        return vdo.a(sb, (d4a == null || (c = d4a.c()) == null) ? null : c.b(), "] is not AiCompositionEffect");
    }
}
