package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.R$anim;
import com.oplus.gallery.collagepage.ui.guide.CollagePopoutGuideActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutGuideActivity.kt */
/* loaded from: classes8.dex */
public final class pd4 extends Lambda implements Function0<Unit> {
    final /* synthetic */ CollagePopoutGuideActivity this$0;

    /* compiled from: CollagePopoutGuideActivity.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onGuideFinished]: finish self";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pd4(CollagePopoutGuideActivity collagePopoutGuideActivity) {
        super(0);
        this.this$0 = collagePopoutGuideActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.c("CollageGuideActivity", 3, a.INSTANCE);
        this.this$0.setResult(-1);
        this.this$0.finish();
        this.this$0.overridePendingTransition(0, R$anim.collage_guide_activity_close_anim);
    }
}
