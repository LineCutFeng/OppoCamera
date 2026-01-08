package com.oplus.aiunit.vision;

import androidx.graphics.lowlatency.TextureProducer;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import com.oplus.gallery.photo_page.ui.DynamicVisibility;
import com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent;
import com.oplus.gallery.photoeditor.widget.layout.TransformCapsuleStateView;
import com.oplus.stdmpp.pixelatesdk.cmm.CmmHelper;
import com.oplus.stdmpp.pixelatesdk.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class ozl implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8289a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ozl(Object obj, int i) {
        this.f8289a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8289a) {
            case 0:
                TextureProducer.markTextureConsumed$lambda$5((TextureProducer) this.b);
                return;
            case 1:
                ynh ynh = (ynh) this.b;
                Intrinsics.checkNotNullParameter(ynh, "this$0");
                PresentationContentViewModel.f value = ynh.b.z.e.getValue();
                if (value != null) {
                    ynh.c(value);
                    return;
                }
                return;
            case 2:
                PhotoCropComponent photoCropComponent = (PhotoCropComponent) this.b;
                COUIEaseInterpolator cOUIEaseInterpolator = PhotoCropComponent.k;
                Intrinsics.checkNotNullParameter(photoCropComponent, "this$0");
                photoCropComponent.o(DynamicVisibility.HIDE, "auto_dismiss", elf.INSTANCE);
                return;
            case 3:
                TransformCapsuleStateView transformCapsuleStateView = (TransformCapsuleStateView) this.b;
                Intrinsics.checkNotNullParameter(transformCapsuleStateView, "this$0");
                transformCapsuleStateView.requestLayout();
                return;
            default:
                CmmHelper.b bVar = (CmmHelper.b) this.b;
                synchronized (CmmHelper.a(CmmHelper.this)) {
                    LogUtil.e("CmmHelper", "onNullBinding()");
                    CmmHelper.a(CmmHelper.this).notifyAll();
                }
                return;
        }
    }
}
