package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.replace.a;
import com.oplus.gallery.videoeditorpage.video.business.trim.OperatorType;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorTrimState.java */
/* loaded from: classes11.dex */
public final class jw6 implements a.AbstractC1041a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ipa f6071a;
    public final /* synthetic */ com.oplus.gallery.videoeditorpage.video.business.trim.a b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public jw6(com.oplus.gallery.videoeditorpage.video.business.trim.a aVar, ipa ipa) {
        this.b = aVar;
        this.f6071a = ipa;
    }

    public final void a(@NonNull o7h o7h, @Nullable jp6 jp6) {
        ipa ipa;
        com.oplus.gallery.videoeditorpage.video.business.trim.a aVar = this.b;
        EditorControlView editorControlView = aVar.c;
        int J0 = this.f6071a.J0();
        a aVar2 = a.f15779a;
        Intrinsics.checkNotNullParameter(o7h, "itemInfo");
        Intrinsics.checkNotNullParameter(editorControlView, "controlView");
        List<i9a> list = aVar.w;
        Intrinsics.checkNotNullParameter(list, "effectClipResponderList");
        MeicamTimeline t = editorControlView.getEditorEngine().t();
        if (t == null) {
            kg8.l("EditorReplaceHelper", 3, "[gotoGallerySelection] timeline is null", null);
            return;
        }
        spa videoTrack = t.getVideoTrack(0);
        if (videoTrack == null) {
            kg8.l("EditorReplaceHelper", 3, "[gotoGallerySelection] videoTrack is null", null);
        } else if (J0 < 0 || J0 > videoTrack.u2() - 1) {
            kg8.l("EditorReplaceHelper", 3, "[gotoGallerySelection] clipIndex out of size: selectedClipIndex = " + J0, null);
        } else {
            d6a O3 = videoTrack.O3(J0);
            if (O3 instanceof ipa) {
                ipa = (ipa) O3;
            } else {
                ipa = null;
            }
            if (ipa == null) {
                kg8.l("EditorReplaceHelper", 3, "[gotoGallerySelection] videoTrack is null", null);
                return;
            }
            ipa.F0(o7h.b, o7h.f9582a, o7h.d, jp6.f5987a, jp6.b, o7h.g, o7h.h, o7h.c);
            ipa.m0(0);
            ipa.B(o7h.l);
            ipa.v0(jp6.d);
            ipa.R(null);
            ipa.N0();
            ipa.A();
            ipa.p0(o7h.p);
            editorControlView.getEditorEngine().W(t, false);
            editorControlView.b(editorControlView.getEditorEngine().B(), true);
            for (i9a i9a : list) {
                i9a.a(t, OperatorType.REPLACE);
            }
            jge operationSaveHelper = editorControlView.getOperationSaveHelper();
            Intrinsics.checkNotNullExpressionValue(operationSaveHelper, "getOperationSaveHelper(...)");
            operationSaveHelper.d(OperationType.CLIP_REPLACE, null);
            editorControlView.getEditorEngine().V(0);
            editorControlView.getEditorEngine().f0();
        }
    }
}
