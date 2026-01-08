package com.oplus.gallery.videoeditorpage.video.business.canvas;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.jge;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorCanvasVM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/canvas/EditorCanvasVMFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorCanvasVMFactory implements ViewModelProvider.Factory {

    /* renamed from: a  reason: collision with root package name */
    public final ch6 f15714a;
    public final jge b;

    public EditorCanvasVMFactory(ch6 ch6, jge jge) {
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        Intrinsics.checkNotNullParameter(jge, "operationSaveHelper");
        this.f15714a = ch6;
        this.b = jge;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "modelClass");
        if (cls.isAssignableFrom(EditorCanvasVM.class)) {
            return new EditorCanvasVM(this.f15714a, this.b);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
