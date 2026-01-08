package com.oplus.gallery.videoeditorpage.video.business.transform;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.ksh;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorTransformVM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/transform/EditorTransformVMFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorTransformVMFactory implements ViewModelProvider.Factory {

    /* renamed from: a  reason: collision with root package name */
    public final ch6 f15838a;
    public final ipa b;
    public final ksh c;
    public final jge d;

    public EditorTransformVMFactory(ch6 ch6, ipa ipa, ksh ksh, jge jge) {
        Intrinsics.checkNotNullParameter(ch6, "engine");
        Intrinsics.checkNotNullParameter(ipa, "videoClip");
        Intrinsics.checkNotNullParameter(ksh, "previewAnimController");
        Intrinsics.checkNotNullParameter(jge, "operationSaveHelper");
        this.f15838a = ch6;
        this.b = ipa;
        this.c = ksh;
        this.d = jge;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "modelClass");
        if (cls.isAssignableFrom(EditorTransformVM.class)) {
            return new EditorTransformVM(this.f15838a, this.b, this.c, this.d);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
