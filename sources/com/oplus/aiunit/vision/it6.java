package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorSuperTextState.kt */
/* loaded from: classes10.dex */
public final class it6 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ jt6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public it6(jt6 jt6) {
        super(1);
        this.this$0 = jt6;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        PhotoEditorView photoEditorView = this.this$0.c;
        photoEditorView.G = !z;
        photoEditorView.D = !z;
    }
}
