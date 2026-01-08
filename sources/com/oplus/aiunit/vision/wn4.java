package com.oplus.aiunit.vision;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.activity.ComponentDialog;
import com.coui.appcompat.soundloadutil.COUIAsyncSoundUtil;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.AiIDPhotoSizeMenuDataAdapter;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.b;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.c;
import com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class wn4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11776a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wn4(Object obj, int i) {
        this.f11776a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rug rug;
        int i = this.f11776a;
        AiIDPhotoSizeMenuDataAdapter aiIDPhotoSizeMenuDataAdapter = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                ComponentDialog.b((ComponentDialog) obj);
                return;
            case 1:
                COUIAsyncSoundUtil.a((int[]) obj);
                return;
            case 2:
                FrameDetector.c((FrameDetector) obj);
                return;
            case 3:
                i8d i8d = (i8d) obj;
                Intrinsics.checkNotNullParameter(i8d, "this$0");
                kg8.e("MoveAlbumOperation", "onRun end, setResult", null);
                gxc.m(i8d, null, null, null, false, 15);
                return;
            case 4:
                Function0 function0 = (Function0) obj;
                Intrinsics.checkNotNullParameter(function0, "$postEndNotificationCallback");
                function0.invoke();
                return;
            case 5:
                EditorBottomActionBar editorBottomActionBar = (EditorBottomActionBar) obj;
                TextView textView = editorBottomActionBar.c;
                Layout layout = textView.getLayout();
                if (layout != null) {
                    int height = layout.getHeight();
                    int lineCount = layout.getLineCount();
                    layout.getLineBottom(lineCount - 1);
                    int measuredHeight = editorBottomActionBar.getMeasuredHeight();
                    if (lineCount > 1 && height > measuredHeight) {
                        textView.setSingleLine();
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                b bVar = (b) obj;
                Intrinsics.checkNotNullParameter(bVar, "this$0");
                c cVar = bVar.z;
                if (!(cVar == null || (rug = bVar.s) == null)) {
                    ArrayList<rug> arrayList = cVar.A;
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (Intrinsics.areEqual(arrayList.get(i2).f9636a, rug.f9636a)) {
                            arrayList.set(i2, rug);
                            cVar.E = i2;
                            cVar.F = i2;
                            EditorLinearListView editorLinearListView = cVar.o;
                            if (editorLinearListView != null) {
                                editorLinearListView.setKeepFocusItemPosition(i2);
                            }
                            AiIDPhotoSizeMenuDataAdapter aiIDPhotoSizeMenuDataAdapter2 = cVar.B;
                            if (aiIDPhotoSizeMenuDataAdapter2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            } else {
                                aiIDPhotoSizeMenuDataAdapter = aiIDPhotoSizeMenuDataAdapter2;
                            }
                            aiIDPhotoSizeMenuDataAdapter.z(i2);
                            cVar.o.scrollToPosition(i2);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                VideoBaseActivity videoBaseActivity = (VideoBaseActivity) obj;
                int i3 = VideoBaseActivity.P;
                videoBaseActivity.getClass();
                dk4.a(videoBaseActivity);
                return;
        }
    }
}
