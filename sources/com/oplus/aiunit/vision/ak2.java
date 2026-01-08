package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.chip.COUIChipGroup;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.gallery.basebiz.permission.authrioty.PrivacyStatementContentFragment;
import com.oplus.gallery.searchpage.ui.GallerySearchLayout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorSongSubmenuLayoutBinding;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.video.business.music.EditorSongUIController;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ak2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1960a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ak2(Object obj, int i) {
        this.f1960a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CharSequence charSequence;
        COUITextView cOUITextView;
        d6a d6a;
        int i = this.f1960a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((COUIChipGroup) obj).lambda$createCollapsableChip$4(view);
                return;
            case 1:
                PrivacyStatementContentFragment privacyStatementContentFragment = (PrivacyStatementContentFragment) obj;
                int i2 = PrivacyStatementContentFragment.X;
                Intrinsics.checkNotNullParameter(privacyStatementContentFragment, "this$0");
                privacyStatementContentFragment.getClass();
                return;
            case 2:
                ArrayList arrayList = ((GallerySearchLayout) obj).g;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        GallerySearchLayout.a aVar = (GallerySearchLayout.a) it.next();
                        if (aVar != null) {
                            aVar.onClickCancel();
                        }
                    }
                    return;
                }
                return;
            default:
                EditorSongUIController editorSongUIController = (EditorSongUIController) obj;
                Intrinsics.checkNotNullParameter(editorSongUIController, "this$0");
                EditorSongUIController.a aVar2 = editorSongUIController.U;
                if (aVar2 != null) {
                    if (editorSongUIController.z0() == null) {
                        d6a = editorSongUIController.T.G0();
                    } else {
                        d6a = editorSongUIController.z0();
                    }
                    aVar2.r(d6a);
                }
                VideoeditorSongSubmenuLayoutBinding videoeditorSongSubmenuLayoutBinding = editorSongUIController.V;
                if (videoeditorSongSubmenuLayoutBinding == null || (cOUITextView = videoeditorSongSubmenuLayoutBinding.f) == null) {
                    charSequence = null;
                } else {
                    charSequence = cOUITextView.getText();
                }
                if (Intrinsics.areEqual(charSequence, editorSongUIController.c.getString(R$string.videoeditor_volume))) {
                    VideoEditorTrackerHelper.b("204", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
                    return;
                } else {
                    VideoEditorTrackerHelper.b("202", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
                    return;
                }
        }
    }
}
