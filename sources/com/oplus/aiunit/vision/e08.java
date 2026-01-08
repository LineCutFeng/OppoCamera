package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.filter.FilterSection;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import com.oplus.gallery.videoeditorpage.video.business.transition.EditorTransitionUIController;
import com.oplus.gallery.videoeditorpage.video.business.transition.TransitionMenuDataAdapter;
import com.oplus.gallery.videoeditorpage.video.business.transition.a;
import com.oplus.gallery.videoeditorpage.video.business.transition.b;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class e08 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3494a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e08(int i, int i2, Object obj, Object obj2) {
        this.f3494a = i2;
        this.d = obj;
        this.b = obj2;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3494a;
        int i2 = this.c;
        Object obj = this.b;
        Object obj2 = this.d;
        switch (i) {
            case 0:
                FilterSection filterSection = (FilterSection) obj2;
                View view = (View) obj;
                doj doj = FilterSection.x;
                Intrinsics.checkNotNullParameter(filterSection, "this$0");
                Intrinsics.checkNotNullParameter(view, "$view");
                filterSection.a0(i2, view);
                return;
            case 1:
                ((xe6) obj2).a0(i2, (View) obj);
                return;
            default:
                a aVar = (a) obj2;
                aVar.getClass();
                int i3 = b.a.f15844a[((ErrorCode) obj).ordinal()];
                if (i3 == 1) {
                    kim.c(R$string.videoeditor_editor_no_network);
                } else if (i3 != 2) {
                    kim.g(R$string.videoeditor_download_fail);
                } else {
                    kim.c(R$string.videoeditor_download_network_disconnect);
                }
                TransitionMenuDataAdapter transitionMenuDataAdapter = ((EditorTransitionUIController) aVar.d.f3646a).E;
                if (transitionMenuDataAdapter != null) {
                    transitionMenuDataAdapter.notifyItemChanged(i2);
                    return;
                }
                return;
        }
    }
}
