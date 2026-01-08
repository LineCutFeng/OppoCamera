package com.oplus.aiunit.vision;

import androidx.window.area.WindowAreaControllerImpl;
import androidx.window.area.WindowAreaPresentationSessionCallback;
import com.oplus.aiunit.core.protocol.AIObserver;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.basebiz.helper.ailighting.AiLightingGuideDialogBuilder;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection;
import com.oplus.gallery.photoeditor.editingvvm.preview.EditingSurfaceView;
import com.oplus.gallery.photoeditor.widget.layout.TransformCapsuleStateView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class t3o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10205a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t3o(Object obj, int i) {
        this.f10205a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f10205a;
        Object obj = this.b;
        switch (i) {
            case 0:
                WindowAreaControllerImpl.presentContentOnWindowArea$lambda$2((WindowAreaPresentationSessionCallback) obj);
                return;
            case 1:
                AIProtocol.subscribe$lambda$7((AIObserver) obj);
                return;
            case 2:
                int i2 = AiLightingGuideDialogBuilder.g;
                ((EffectiveAnimationView) obj).playAnimation();
                return;
            case 3:
                oj ojVar = (oj) obj;
                int i3 = oj.i;
                Intrinsics.checkNotNullParameter(ojVar, "this$0");
                Function1<? super Integer, Unit> function1 = ojVar.f7124a;
                if (function1 != null) {
                    function1.invoke(2);
                    return;
                }
                return;
            case 4:
                EliminateSection eliminateSection = (EliminateSection) obj;
                doj doj = EliminateSection.g0;
                Intrinsics.checkNotNullParameter(eliminateSection, "this$0");
                eliminateSection.L0();
                return;
            case 5:
                Runnable runnable = (Runnable) obj;
                int i4 = EditingSurfaceView.f;
                Intrinsics.checkNotNullParameter(runnable, "$task");
                runnable.run();
                GlUtil.a();
                return;
            case 6:
                TransformCapsuleStateView.d((TransformCapsuleStateView) obj);
                return;
            default:
                zl4 zl4 = (zl4) obj;
                cqe cqe = yhe.f12559a;
                xl4.m(zl4.f5556a, zl4);
                return;
        }
    }
}
