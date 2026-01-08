package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.RelativeLayout;
import com.oplus.gallery.business_lib.supertext.a;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorBaseSuperTextState.kt */
/* loaded from: classes10.dex */
public abstract class he6 extends ym6 {
    public final kmn u = new kmn();
    public final a v;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public he6(String str, q8h q8h, RelativeLayout relativeLayout, PhotoEditorView photoEditorView) {
        super(str, q8h, relativeLayout, photoEditorView);
        Intrinsics.checkNotNullParameter(str, "editorType");
        Intrinsics.checkNotNullParameter(q8h, "pictureContext");
        Intrinsics.checkNotNullParameter(photoEditorView, "photoEditorView");
        Context context = this.e;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        this.v = new a(context);
    }

    public final void W(tt7 tt7, String str) {
        ie6 ie6;
        if (tt7 == null) {
            pe6 pe6 = this.h;
            if (pe6 instanceof ie6) {
                ie6 = (ie6) pe6;
            } else {
                ie6 = null;
            }
            if (ie6 != null) {
                kim.g(R$string.picture3d_super_text_convert_doc_fail);
                return;
            }
            return;
        }
        new z5o();
        Context context = this.e;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        GalleryFileProvider.a aVar = GalleryFileProvider.Companion;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        aVar.getClass();
        z5o.a(context, GalleryFileProvider.a.b(context, tt7), str);
    }
}
