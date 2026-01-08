package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.ColorStateList;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.video.business.music.beat.EditorMusicTrackBeatUIController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorMusicTrackBeatUIController.kt */
/* loaded from: classes11.dex */
public final class qm6 extends Lambda implements Function0<MaterialShapeDrawable> {
    final /* synthetic */ Context $context;
    final /* synthetic */ EditorMusicTrackBeatUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qm6(EditorMusicTrackBeatUIController editorMusicTrackBeatUIController, Context context) {
        super(0);
        this.this$0 = editorMusicTrackBeatUIController;
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final MaterialShapeDrawable invoke() {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        EditorMusicTrackBeatUIController editorMusicTrackBeatUIController = this.this$0;
        Context context = this.$context;
        Context context2 = editorMusicTrackBeatUIController.c;
        if (context2 != null) {
            Intrinsics.checkNotNull(context2);
            materialShapeDrawable.setShapeAppearanceModel(ShapeAppearanceModel.builder().setAllCornerSizes((float) context2.getResources().getDimensionPixelSize(R$dimen.videoeditor_musicbeat_corner)).build());
            materialShapeDrawable.setFillColor(ColorStateList.valueOf(e0m.b(context)));
        }
        return materialShapeDrawable;
    }
}
