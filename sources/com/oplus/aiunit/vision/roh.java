package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import com.oplus.gallery.common.playbackcontrol.PlaybackState;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSetFragment;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class roh implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9560a;
    public final /* synthetic */ Object b;

    public /* synthetic */ roh(Object obj, int i) {
        this.f9560a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        jth jth;
        int i = this.f9560a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PresentationContentViewModel.q.invoke$lambda$3((PresentationContentViewModel) obj2, (PlaybackState) obj);
                return;
            case 1:
                SharedAlbumSetFragment sharedAlbumSetFragment = (SharedAlbumSetFragment) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                int i2 = SharedAlbumSetFragment.d0;
                Intrinsics.checkNotNullParameter(sharedAlbumSetFragment, "this$0");
                if (booleanValue) {
                    kg8.c("SharedAlbumSetFragment", 3, SharedAlbumSetFragment.h.INSTANCE);
                    sharedAlbumSetFragment.U2();
                    return;
                }
                return;
            default:
                EditorPreviewView editorPreviewView = (EditorPreviewView) obj2;
                boolean z = EditorPreviewView.A;
                editorPreviewView.getClass();
                if (((Boolean) obj).booleanValue()) {
                    jth = editorPreviewView.z.h;
                } else {
                    jth = null;
                }
                editorPreviewView.setOnTouchListener(jth);
                return;
        }
    }
}
