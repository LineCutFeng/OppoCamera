package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class dkg extends Lambda implements Function0<String> {
    final /* synthetic */ a $actualPageOperationState;
    final /* synthetic */ String $operatorToken;
    final /* synthetic */ a $pageOperationState;
    final /* synthetic */ boolean $shouldDrainOperators;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dkg(String str, boolean z, a aVar, a aVar2) {
        super(0);
        this.$operatorToken = str;
        this.$shouldDrainOperators = z;
        this.$pageOperationState = aVar;
        this.$actualPageOperationState = aVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestPageOperation] token=" + this.$operatorToken + ", shouldDrainOperators=" + this.$shouldDrainOperators + ", pageOperationState=" + this.$pageOperationState + ", actualPageOperationState=" + this.$actualPageOperationState;
    }
}
