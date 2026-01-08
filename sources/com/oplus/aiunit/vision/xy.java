package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionRule;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionRequestObserver.kt */
/* loaded from: classes10.dex */
public final class xy extends Lambda implements Function0<String> {
    final /* synthetic */ AiCompositionRule $recommendRule;
    final /* synthetic */ List<Integer> $rules;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xy(List<Integer> list, AiCompositionRule aiCompositionRule) {
        super(0);
        this.$rules = list;
        this.$recommendRule = aiCompositionRule;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("assembleResult. ruleList=");
        sb.append(this.$rules);
        sb.append(", recommend=");
        AiCompositionRule aiCompositionRule = this.$recommendRule;
        sb.append(aiCompositionRule != null ? Integer.valueOf(aiCompositionRule.getValue()) : null);
        return sb.toString();
    }
}
