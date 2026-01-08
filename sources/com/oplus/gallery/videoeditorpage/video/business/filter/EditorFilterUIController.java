package com.oplus.gallery.videoeditorpage.video.business.filter;

import android.content.Context;
import com.oplus.aiunit.vision.ci6;
import com.oplus.aiunit.vision.igm;
import com.oplus.gallery.videoeditorpage.video.business.adjust.EditorAdjustSubUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorFilterUIController.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/filter/EditorFilterUIController;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorEffectTrackUIController;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorFilterUIController extends EditorEffectTrackUIController {
    public final ci6 T;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorFilterUIController(Context context, EditorControlView editorControlView, ci6 ci6, EditorEffectTrackUIController.a aVar, igm igm, boolean z) {
        super(context, editorControlView, ci6, aVar, igm, z);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "rootView");
        Intrinsics.checkNotNullParameter(ci6, "state");
        Intrinsics.checkNotNullParameter(aVar, "onEffectActionListener");
        this.T = ci6;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final boolean Y() {
        if (this.T.e0()) {
            return true;
        }
        return this instanceof EditorAdjustSubUIController;
    }
}
