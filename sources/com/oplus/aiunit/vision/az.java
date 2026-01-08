package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionRequestObserver.kt */
/* loaded from: classes10.dex */
public final class az extends Lambda implements Function0<String> {
    final /* synthetic */ d4a $effectUsage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public az(d4a d4a) {
        super(0);
        this.$effectUsage = d4a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("notifyUsageChanged, pass cause duplicate effect, ");
        AvEffect c = this.$effectUsage.c();
        sb.append(c != null ? c.b() : null);
        return sb.toString();
    }
}
