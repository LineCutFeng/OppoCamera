package com.oplus.aiunit.vision;

import android.view.View;
import androidx.core.widget.ContentLoadingProgressBar;
import com.google.android.material.datepicker.DateSelector;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateIntroductionPagerAdapter;
import com.oplus.gallery.pictureeditorpage.app.enhance.common.EnhanceMenuDataAdapter;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class us4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10955a;
    public final /* synthetic */ Object b;

    public /* synthetic */ us4(Object obj, int i) {
        this.f10955a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f10955a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ContentLoadingProgressBar.d((ContentLoadingProgressBar) obj);
                return;
            case 1:
                DateSelector.n((View) obj);
                return;
            case 2:
                int i2 = EliminateIntroductionPagerAdapter.ViewHolder.b;
                ((EffectiveAnimationView) obj).playAnimation();
                return;
            case 3:
                jh6 jh6 = (jh6) obj;
                EnhanceMenuDataAdapter enhanceMenuDataAdapter = jh6.D;
                enhanceMenuDataAdapter.d = jh6.C;
                enhanceMenuDataAdapter.notifyDataSetChanged();
                return;
            default:
                Toolkit toolkit = (Toolkit) obj;
                Intrinsics.checkNotNullParameter(toolkit, "this$0");
                Toolkit.access$getToolkitListener$p(toolkit);
                if (Toolkit.access$getPaintView$p(toolkit) != null) {
                    View access$getUndo$p = Toolkit.access$getUndo$p(toolkit);
                    if (access$getUndo$p != null) {
                        PaintView access$getPaintView$p = Toolkit.access$getPaintView$p(toolkit);
                        Intrinsics.checkNotNull(access$getPaintView$p);
                        access$getUndo$p.setEnabled(access$getPaintView$p.getUndoStatus());
                    }
                    View access$getRedo$p = Toolkit.access$getRedo$p(toolkit);
                    if (access$getRedo$p != null) {
                        PaintView access$getPaintView$p2 = Toolkit.access$getPaintView$p(toolkit);
                        Intrinsics.checkNotNull(access$getPaintView$p2);
                        access$getRedo$p.setEnabled(access$getPaintView$p2.getRedoStatus());
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
