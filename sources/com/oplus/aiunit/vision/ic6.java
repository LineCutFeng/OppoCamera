package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.AiIDPhotoSizeMenuDataAdapter;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.c;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizePanelFragment;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorAiIDPhotoSizeUIController.kt */
/* loaded from: classes10.dex */
public final class ic6 implements DiySizePanelFragment.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f5442a;

    public ic6(c cVar) {
        this.f5442a = cVar;
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizePanelFragment.a
    public final void b(rug rug) {
        Intrinsics.checkNotNullParameter(rug, TrackHelper.KEY_ENTRY);
        c cVar = this.f5442a;
        if (!cVar.A.isEmpty()) {
            ArrayList<rug> arrayList = cVar.A;
            cVar.G = arrayList.get(arrayList.size() - 1);
            arrayList.set(arrayList.size() - 1, rug);
            AiIDPhotoSizeMenuDataAdapter aiIDPhotoSizeMenuDataAdapter = cVar.B;
            if (aiIDPhotoSizeMenuDataAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                aiIDPhotoSizeMenuDataAdapter = null;
            }
            aiIDPhotoSizeMenuDataAdapter.z(arrayList.size() - 1);
            int size = arrayList.size() - 1;
            cVar.E = cVar.F;
            cVar.F = size;
            EditorLinearListView editorLinearListView = cVar.o;
            if (editorLinearListView != null) {
                editorLinearListView.setKeepFocusItemPosition(size);
            }
            c.a aVar = cVar.D;
            if (aVar != null) {
                aVar.a(rug);
            }
        }
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizePanelFragment.a
    public final void a() {
    }
}
