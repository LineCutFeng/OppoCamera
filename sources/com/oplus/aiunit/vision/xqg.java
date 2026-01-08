package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.gallery.photo_page.ui.DynamicVisibility;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoPlaybackSection.kt */
@SourceDebugExtension({"SMAP\nPhotoPlaybackSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPlaybackSection.kt\ncom/oplus/gallery/photo_page/ui/section/playback/PhotoPlaybackSection$subscribeLiveDataFromViewModel$20\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1308:1\n260#2:1309\n*S KotlinDebug\n*F\n+ 1 PhotoPlaybackSection.kt\ncom/oplus/gallery/photo_page/ui/section/playback/PhotoPlaybackSection$subscribeLiveDataFromViewModel$20\n*L\n486#1:1309\n*E\n"})
/* loaded from: classes9.dex */
public final class xqg<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPlaybackSection f12230a;

    public xqg(PhotoPlaybackSection photoPlaybackSection) {
        this.f12230a = photoPlaybackSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        boolean z;
        boolean z2;
        PhotoItemViewData photoItemViewData;
        jj5 jj5 = (jj5) obj;
        boolean z3 = false;
        if (jj5 == null || (photoItemViewData = jj5.b) == null || !(!photoItemViewData.n())) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            PhotoPlaybackSection photoPlaybackSection = this.f12230a;
            ViewGroup viewGroup = photoPlaybackSection.h;
            if (viewGroup != null) {
                if (viewGroup.getVisibility() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    z3 = true;
                }
            }
            if (z3) {
                photoPlaybackSection.h0(DynamicVisibility.HIDE_IMMEDIATELY);
                PhotoPlaybackSection.a0(photoPlaybackSection).T().q("playback", true);
            }
        }
        return Unit.INSTANCE;
    }
}
