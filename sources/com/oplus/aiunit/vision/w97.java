package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$id;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EnhancerEnhanceBusiness.kt */
/* loaded from: classes10.dex */
public final class w97 extends b97 {

    /* compiled from: EnhancerEnhanceBusiness.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onFailedDialogNextAction.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w97(ala ala, c03 c03) {
        super(ala, c03);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        Intrinsics.checkNotNullParameter(c03, "capsuleViewCtl");
    }

    public final void d() {
        kg8.i("EnhancerEnhanceBusiness", a.INSTANCE, 2);
        kg8.i("EnhancerEnhanceBusiness", s97.INSTANCE, 2);
        han.e(this.d, "OperatingVM/Action", new qde(R$id.editor_id_text_action_cancel));
    }
}
