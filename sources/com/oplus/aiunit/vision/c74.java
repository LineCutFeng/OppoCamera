package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a;
import com.oplus.vfxsdk.naive.parse.COEView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 CoeViewAnimationManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/processing/CoeViewAnimationManager\n*L\n1#1,432:1\n72#2:433\n73#2:460\n563#3,26:434\n*E\n"})
/* loaded from: classes10.dex */
public final class c74 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f2664a;

    public c74(a aVar) {
        this.f2664a = aVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        a aVar = this.f2664a;
        String str = aVar.k;
        switch (str.hashCode()) {
            case 100571:
                if (!str.equals("end")) {
                    return;
                }
                break;
            case 336650556:
                if (str.equals("loading")) {
                    COEView cOEView = aVar.f14721a;
                    if (cOEView != null) {
                        cOEView.setVisibility(0);
                    }
                    a.b(aVar);
                    a.c(aVar);
                    return;
                }
                return;
            case 1038166622:
                if (!str.equals("crop-01")) {
                    return;
                }
                break;
            case 1038166623:
                if (!str.equals("crop-02")) {
                    return;
                }
                break;
            case 1544803905:
                if (str.equals("default")) {
                    COEView cOEView2 = aVar.f14721a;
                    if (cOEView2 != null) {
                        cOEView2.setVisibility(0);
                    }
                    a.b(aVar);
                    COEView cOEView3 = aVar.f14721a;
                    if (cOEView3 != null) {
                        cOEView3.start();
                    }
                    a.c(aVar);
                    return;
                }
                return;
            default:
                return;
        }
        Function0<Unit> function0 = aVar.n;
        if (function0 != null) {
            function0.invoke();
        }
        aVar.n = null;
        aVar.h();
    }
}
