package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class oe4 extends Lambda implements Function0<String> {
    final /* synthetic */ CollagePrebuildArtifact.a $contentState;
    final /* synthetic */ CollagePrebuildArtifact.a $coverState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oe4(CollagePrebuildArtifact.a aVar, CollagePrebuildArtifact.a aVar2) {
        super(0);
        this.$coverState = aVar;
        this.$contentState = aVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "extractLivePhoto: coverState = " + this.$coverState + " , contentState = " + this.$contentState;
    }
}
