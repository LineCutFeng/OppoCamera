package com.oplus.gallery.photoeditor.editingvvm.eliminate.view;

import android.content.Context;
import android.util.AttributeSet;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils;
import com.oplus.vfxsdk.magicediteffect.VFXTextureView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIEffectView.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/view/AIEffectView;", "Lcom/oplus/vfxsdk/magicediteffect/VFXTextureView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class AIEffectView extends VFXTextureView {
    public boolean d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIEffectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.vfxsdk.magicediteffect.VFXTextureView
    public final void A() {
        super.A();
        I();
    }

    @Override // com.oplus.vfxsdk.magicediteffect.VFXTextureView
    public final void G() {
        super.G();
        I();
    }

    public final void I() {
        if (!this.d && J()) {
            kg8.b("AIEffectView", 3, "configAnimationMode, current anim level is low");
            this.d = true;
            b();
        }
    }

    public boolean J() {
        if (PerformanceLevelUtils.a() == PerformanceLevelUtils.PerformanceLevel.LOWER) {
            return true;
        }
        return false;
    }
}
