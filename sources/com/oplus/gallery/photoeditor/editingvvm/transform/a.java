package com.oplus.gallery.photoeditor.editingvvm.transform;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSection.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ float $newDegree;
    final /* synthetic */ float $oldDegree;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(float f, float f2) {
        super(0);
        this.$oldDegree = f;
        this.$newDegree = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onRotateDegreeChanged: oldDegree:" + this.$oldDegree + ", newDegree:" + this.$newDegree;
    }
}
