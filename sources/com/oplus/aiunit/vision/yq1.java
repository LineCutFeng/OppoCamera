package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.view.Window;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.GifPhotoAddEditorUIController;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter.PhotoMenuThumbAdapter;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class yq1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12667a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yq1(int i, int i2, Object obj) {
        this.f12667a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12667a;
        ImageView imageView = null;
        PhotoMenuThumbAdapter photoMenuThumbAdapter = null;
        ImageView imageView2 = null;
        ImageView imageView3 = null;
        int i2 = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) obj;
                KProperty<Object>[] kPropertyArr = BaseListFragment.B0;
                Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
                recyclerView.smoothScrollToPosition(i2);
                return;
            case 1:
                GifPhotoAddEditorUIController gifPhotoAddEditorUIController = (GifPhotoAddEditorUIController) obj;
                Intrinsics.checkNotNullParameter(gifPhotoAddEditorUIController, "this$0");
                PhotoMenuThumbAdapter photoMenuThumbAdapter2 = gifPhotoAddEditorUIController.F;
                if (photoMenuThumbAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoMenuThumbAdapter");
                } else {
                    photoMenuThumbAdapter = photoMenuThumbAdapter2;
                }
                photoMenuThumbAdapter.A(i2);
                return;
            default:
                EditorRingtoneUIController editorRingtoneUIController = (EditorRingtoneUIController) obj;
                Intrinsics.checkNotNullParameter(editorRingtoneUIController, "this$0");
                kg8.c("EditorRingtoneUIController", 3, new yp6(i2));
                Context context = editorRingtoneUIController.s;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                Window window = ((Activity) context).getWindow();
                Context context2 = editorRingtoneUIController.s;
                if (i2 == 1) {
                    ImageView imageView4 = editorRingtoneUIController.y;
                    if (imageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("playButton");
                        imageView4 = null;
                    }
                    imageView4.setSelected(true);
                    ImageView imageView5 = editorRingtoneUIController.y;
                    if (imageView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("playButton");
                    } else {
                        imageView = imageView5;
                    }
                    imageView.setContentDescription(context2.getString(R$string.videoeditor_editor_pause_description));
                    window.addFlags(128);
                    return;
                } else if (i2 != 3) {
                    ImageView imageView6 = editorRingtoneUIController.y;
                    if (imageView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("playButton");
                        imageView6 = null;
                    }
                    imageView6.setSelected(false);
                    ImageView imageView7 = editorRingtoneUIController.y;
                    if (imageView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("playButton");
                    } else {
                        imageView2 = imageView7;
                    }
                    imageView2.setContentDescription(context2.getString(R$string.videoeditor_editor_play_description));
                    window.clearFlags(128);
                    return;
                } else {
                    ImageView imageView8 = editorRingtoneUIController.y;
                    if (imageView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("playButton");
                        imageView8 = null;
                    }
                    imageView8.setSelected(false);
                    ImageView imageView9 = editorRingtoneUIController.y;
                    if (imageView9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("playButton");
                    } else {
                        imageView3 = imageView9;
                    }
                    imageView3.setContentDescription(context2.getString(R$string.videoeditor_editor_play_description));
                    window.clearFlags(128);
                    kg8.b("EditorRingtoneUIController", 3, "onPlayFinish()");
                    editorRingtoneUIController.s0(editorRingtoneUIController.r0());
                    editorRingtoneUIController.t0(editorRingtoneUIController.r0() - editorRingtoneUIController.q0());
                    return;
                }
        }
    }
}
