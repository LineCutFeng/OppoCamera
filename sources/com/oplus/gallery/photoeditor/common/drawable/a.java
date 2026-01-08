package com.oplus.gallery.photoeditor.common.drawable;

import android.content.Context;
import android.graphics.Matrix;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$ColorEntry;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DoodleTextDrawable.kt */
/* loaded from: classes10.dex */
public final class a extends d {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry, ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry2, EditableDrawable.DrawableType drawableType, Matrix matrix) {
        super(context, colorSizeEntry$ColorEntry, colorSizeEntry$ColorEntry2, drawableType, matrix, "");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(colorSizeEntry$ColorEntry, "color");
        Intrinsics.checkNotNullParameter(colorSizeEntry$ColorEntry2, TtmlNode.ATTR_TTS_BACKGROUND_COLOR);
        Intrinsics.checkNotNullParameter(drawableType, "type");
        Intrinsics.checkNotNullParameter(matrix, "imageMatrix");
        Intrinsics.checkNotNullParameter("", "defaultText");
    }
}
