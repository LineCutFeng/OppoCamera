package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$ColorEntry;
import com.oplus.gallery.pictureeditorpage.app.text.a;
import java.util.HashMap;

/* compiled from: EditorDoodleTextUIController.java */
/* loaded from: classes10.dex */
public final class fg6 implements BaseRecyclerAdapter.a<pya> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f4119a;

    public fg6(a aVar) {
        this.f4119a = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final /* bridge */ /* synthetic */ void H(View view, int i, pya pya) {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final /* bridge */ /* synthetic */ void J(View view, int i, pya pya) {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, pya pya) {
        a aVar = this.f4119a;
        HashMap hashMap = aVar.F;
        if (hashMap != null) {
            ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry = (ColorSizeEntry$ColorEntry) hashMap.get(Integer.valueOf(view.getId()));
            aVar.B = colorSizeEntry$ColorEntry;
            ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry2 = aVar.D;
            ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry3 = ColorSizeEntry$ColorEntry.TRANSPARENT;
            if (colorSizeEntry$ColorEntry2 != colorSizeEntry$ColorEntry3) {
                aVar.D = colorSizeEntry$ColorEntry;
                aVar.A.v((ColorSizeEntry$ColorEntry) aVar.G.get(colorSizeEntry$ColorEntry), aVar.D);
            } else {
                aVar.D = colorSizeEntry$ColorEntry3;
                aVar.A.setColorEntry(colorSizeEntry$ColorEntry);
            }
            aVar.S = i;
        }
    }
}
