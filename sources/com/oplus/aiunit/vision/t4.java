package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeIntroductionDialogBuilder;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class t4 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AIBestTakeSection f10206a;

    /* compiled from: AIBestTakeSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
        }
    }

    public t4(AIBestTakeSection aIBestTakeSection) {
        this.f10206a = aIBestTakeSection;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (!e8k.h(500)) {
            a aVar = a.INSTANCE;
            doj doj = AIBestTakeSection.l0;
            Context context = this.f10206a.h;
            if (context != null) {
                new AIBestTakeIntroductionDialogBuilder(context, aVar).show();
            }
        }
    }
}
