package com.oplus.aiunit.vision;

import androidx.appcompat.app.AlertDialog;
import com.oplus.gallery.videoeditorpage.video.business.music.beat.EditorMusicTrackBeatUIController;
import com.oplus.gallery.videoeditorpage.video.business.music.beat.a;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class lm6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t3a f6833a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ a d;

    public /* synthetic */ lm6(t3a t3a, int i, ArrayList arrayList, a aVar) {
        this.f6833a = t3a;
        this.b = i;
        this.c = arrayList;
        this.d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList<Long> arrayList = this.c;
        Intrinsics.checkNotNullParameter(arrayList, "$distinctArray");
        a aVar = this.d;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        t3a t3a = this.f6833a;
        int i = this.b;
        t3a.l(i, arrayList);
        int i2 = a.E;
        EditorMusicTrackBeatUIController editorMusicTrackBeatUIController = (EditorMusicTrackBeatUIController) aVar.f3646a;
        if (editorMusicTrackBeatUIController != null) {
            editorMusicTrackBeatUIController.o0(i, arrayList);
        }
        AlertDialog alertDialog = aVar.z;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }
}
