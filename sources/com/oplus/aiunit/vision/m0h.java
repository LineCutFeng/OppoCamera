package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photo_page.widget.recyclerview.ThumbLineRecyclerView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoThumbLineSection.kt */
@SourceDebugExtension({"SMAP\nPhotoThumbLineSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoThumbLineSection.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoThumbLineSection$subscribeLiveDataFromViewModel$9\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1270:1\n260#2:1271\n*S KotlinDebug\n*F\n+ 1 PhotoThumbLineSection.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoThumbLineSection$subscribeLiveDataFromViewModel$9\n*L\n751#1:1271\n*E\n"})
/* loaded from: classes9.dex */
public final class m0h<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoThumbLineSection f6995a;

    public m0h(PhotoThumbLineSection photoThumbLineSection) {
        this.f6995a = photoThumbLineSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        boolean z;
        jj5 jj5 = (jj5) obj;
        PhotoThumbLineSection photoThumbLineSection = this.f6995a;
        ThumbLineRecyclerView thumbLineRecyclerView = photoThumbLineSection.g;
        if (thumbLineRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
            thumbLineRecyclerView = null;
        }
        if (thumbLineRecyclerView.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            PhotoThumbLineSection.k0(photoThumbLineSection, "diffed_present_idle", false, false, 6);
        }
        return Unit.INSTANCE;
    }
}
