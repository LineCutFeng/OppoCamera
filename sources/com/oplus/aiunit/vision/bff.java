package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.concisephotopage.ui.section.playback.PhotoConcisePlaybackSection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoConcisePlaybackSection.kt */
@SourceDebugExtension({"SMAP\nPhotoConcisePlaybackSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoConcisePlaybackSection.kt\ncom/oplus/gallery/concisephotopage/ui/section/playback/PhotoConcisePlaybackSection$subscribeLiveDataFromViewModel$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,466:1\n1#2:467\n*E\n"})
/* loaded from: classes8.dex */
public final class bff<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoConcisePlaybackSection f2342a;

    public bff(PhotoConcisePlaybackSection photoConcisePlaybackSection) {
        this.f2342a = photoConcisePlaybackSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        boolean z;
        jj5 jj5 = (jj5) obj;
        qi8.d("PhotoConcisePlaybackSection.focusSlotViewDataDiff");
        COUIEaseInterpolator cOUIEaseInterpolator = PhotoConcisePlaybackSection.n;
        PhotoConcisePlaybackSection photoConcisePlaybackSection = this.f2342a;
        jj5 value = photoConcisePlaybackSection.D().H().f.getValue();
        if (value != null) {
            photoConcisePlaybackSection.g0(false);
            if (photoConcisePlaybackSection.b0().n()) {
                photoConcisePlaybackSection.h0(false);
            }
            if (!Intrinsics.areEqual(photoConcisePlaybackSection.D().S().A.getValue(), Boolean.TRUE)) {
                if (kj5.b(value)) {
                    z = false;
                } else if (kj5.c(value)) {
                    z = true;
                }
                photoConcisePlaybackSection.i0(z, false);
            }
        }
        qi8.g();
        return Unit.INSTANCE;
    }
}
