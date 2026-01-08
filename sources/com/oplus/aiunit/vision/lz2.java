package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionCapsuleView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CapsuleStageViewManager.kt */
/* loaded from: classes10.dex */
public final class lz2 {

    /* renamed from: a  reason: collision with root package name */
    public final ala<EditingFragment, EditingVM> f6977a;
    public final kz2 b;
    public final Function0<Unit> c;
    public AiCompositionCapsuleView d;

    public lz2(ala ala, fz fzVar, l5i l5i) {
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        Intrinsics.checkNotNullParameter(fzVar, "addOrRemoveExecutor");
        Intrinsics.checkNotNullParameter(l5i, "onCancel");
        this.f6977a = ala;
        this.b = fzVar;
        this.c = l5i;
    }
}
