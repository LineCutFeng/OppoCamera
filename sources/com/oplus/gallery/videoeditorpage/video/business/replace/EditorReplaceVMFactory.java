package com.oplus.gallery.videoeditorpage.video.business.replace;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.o7h;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.video.business.replace.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorReplaceVM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/replace/EditorReplaceVMFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorReplaceVMFactory implements ViewModelProvider.Factory {

    /* renamed from: a  reason: collision with root package name */
    public final ch6 f15778a;
    public final ITimeline b;
    public final o7h c;
    public final long d;
    public final a.AbstractC1041a e;

    public EditorReplaceVMFactory(ch6 ch6, ITimeline iTimeline, o7h o7h, long j, a.AbstractC1041a aVar) {
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        Intrinsics.checkNotNullParameter(iTimeline, "newTimeline");
        Intrinsics.checkNotNullParameter(o7h, "itemInfo");
        Intrinsics.checkNotNullParameter(aVar, "onSelectionListener");
        this.f15778a = ch6;
        this.b = iTimeline;
        this.c = o7h;
        this.d = j;
        this.e = aVar;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "modelClass");
        if (cls.isAssignableFrom(EditorReplaceVM.class)) {
            return new EditorReplaceVM(this.f15778a, this.b, this.c, this.d, this.e);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
