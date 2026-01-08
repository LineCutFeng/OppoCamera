package com.oplus.gallery.questionnaire;

import androidx.annotation.IdRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.fci;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.xbi;
import com.oplus.gallery.business_lib.api.IQuestionnaireDM;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuestionnaireDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/questionnaire/QuestionnaireDM;", "Lcom/oplus/gallery/business_lib/api/IQuestionnaireDM;", "<init>", "()V", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class QuestionnaireDM implements IQuestionnaireDM {
    @Override // com.oplus.gallery.business_lib.api.IQuestionnaireDM
    public final boolean a(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        return ((Boolean) qi8.b("canShowQuestionnaireCard", new fci(fragmentActivity))).booleanValue();
    }

    @Override // com.oplus.gallery.business_lib.api.IQuestionnaireDM
    public final void b(FragmentActivity fragmentActivity, Fragment fragment, @IdRes int i, IQuestionnaireDM.a aVar) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(aVar, "idsBean");
        xbi.injectQuestionnaire(fragmentActivity, fragment, i, aVar, true);
    }
}
