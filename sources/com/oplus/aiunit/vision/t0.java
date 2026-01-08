package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing.AIBestTakeCOEView;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 AIBestTakeCoreViewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/processing/AIBestTakeCoreViewManager\n*L\n1#1,432:1\n72#2:433\n73#2:461\n454#3,27:434\n*E\n"})
/* loaded from: classes10.dex */
public final class t0 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v0 f10158a;

    public t0(v0 v0Var) {
        this.f10158a = v0Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        AIBestTakeCOEView aIBestTakeCOEView;
        view.removeOnLayoutChangeListener(this);
        v0 v0Var = this.f10158a;
        String str = v0Var.g;
        switch (str.hashCode()) {
            case 100571:
                if (str.equals("end") && (aIBestTakeCOEView = v0Var.b) != null) {
                    aIBestTakeCOEView.setVisibility(8);
                    return;
                }
                return;
            case 1327881133:
                if (str.equals("start-focus")) {
                    AIBestTakeCOEView aIBestTakeCOEView2 = v0Var.b;
                    if (aIBestTakeCOEView2 != null) {
                        aIBestTakeCOEView2.setVisibility(0);
                    }
                    v0Var.h(true);
                    return;
                }
                return;
            case 1516177105:
                if (str.equals("start-loading")) {
                    AIBestTakeCOEView aIBestTakeCOEView3 = v0Var.b;
                    if (aIBestTakeCOEView3 != null) {
                        aIBestTakeCOEView3.setVisibility(0);
                    }
                    v0.b(v0Var, true);
                    return;
                }
                return;
            case 1544803905:
                if (str.equals("default")) {
                    AIBestTakeCOEView aIBestTakeCOEView4 = v0Var.b;
                    if (aIBestTakeCOEView4 != null) {
                        aIBestTakeCOEView4.setVisibility(0);
                    }
                    v0.a(v0Var, new u0(v0Var));
                    return;
                }
                return;
            default:
                return;
        }
    }
}
