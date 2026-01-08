package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateIntroductionBuilder;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.ui.GroupPhotoGuideDialogBuilder;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.video.business.music.EditorSongUIController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class mwl implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7359a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mwl(Object obj, int i) {
        this.f7359a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i = this.f7359a;
        Object obj = this.b;
        switch (i) {
            case 0:
                TextOcrComponent textOcrComponent = (TextOcrComponent) obj;
                Intrinsics.checkNotNullParameter(textOcrComponent, "this$0");
                if (!e8k.g()) {
                    textOcrComponent.d.f.invoke();
                    return;
                }
                return;
            case 1:
                zg6 zg6 = (zg6) obj;
                zg6.getClass();
                if (!e8k.g()) {
                    new EliminateIntroductionBuilder(zg6.c).show();
                    return;
                }
                return;
            case 2:
                bj6 bj6 = (bj6) obj;
                Intrinsics.checkNotNullParameter(bj6, "this$0");
                if (!e8k.g()) {
                    ni6 K0 = bj6.K0();
                    if (K0 != null) {
                        z = K0.z;
                    } else {
                        z = false;
                    }
                    Context context = bj6.c;
                    Intrinsics.checkNotNullExpressionValue(context, "mContext");
                    new GroupPhotoGuideDialogBuilder(context, z).show();
                    return;
                }
                return;
            default:
                EditorSongUIController editorSongUIController = (EditorSongUIController) obj;
                Intrinsics.checkNotNullParameter(editorSongUIController, "this$0");
                EditorSongUIController.a aVar = editorSongUIController.U;
                if (aVar != null) {
                    aVar.x(editorSongUIController.z0());
                }
                VideoEditorTrackerHelper.b("205", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
                return;
        }
    }
}
