package com.oplus.gallery.videoeditorpage.video.business.canvas;

import android.util.Size;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.dfi;
import com.oplus.aiunit.vision.efi;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.sj1;
import com.oplus.aiunit.vision.spa;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorCanvasVM.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/canvas/EditorCanvasVM;", "Landroidx/lifecycle/ViewModel;", "Lcom/oplus/aiunit/vision/ch6$a;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorCanvasVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorCanvasVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/canvas/EditorCanvasVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"})
/* loaded from: classes11.dex */
public final class EditorCanvasVM extends ViewModel implements ch6.a {

    /* renamed from: a  reason: collision with root package name */
    public final ch6 f15713a;
    public final jge b;
    public final Lazy c = LazyKt.lazy(new c(this));
    public final Lazy d = LazyKt.lazy(new b(this));
    public final Lazy e = LazyKt.lazy(new a(this));
    public final float f;

    /* compiled from: EditorCanvasVM.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<MutableLiveData<sj1>> {
        final /* synthetic */ EditorCanvasVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorCanvasVM editorCanvasVM) {
            super(0);
            this.this$0 = editorCanvasVM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final MutableLiveData<sj1> invoke() {
            spa videoTrack = this.this$0.f15713a.t().getVideoTrack(0);
            sj1 sj1 = null;
            d6a O3 = videoTrack != null ? videoTrack.O3(0) : null;
            ipa ipa = O3 instanceof ipa ? (ipa) O3 : null;
            if (ipa != null) {
                sj1 = ipa.getBackground();
            }
            return new MutableLiveData<>(sj1);
        }
    }

    /* compiled from: EditorCanvasVM.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<MutableLiveData<dfi>> {
        final /* synthetic */ EditorCanvasVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(EditorCanvasVM editorCanvasVM) {
            super(0);
            this.this$0 = editorCanvasVM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final MutableLiveData<dfi> invoke() {
            dfi ratioOption = this.this$0.f15713a.t().getRatioOption();
            if (ratioOption == null) {
                ratioOption = (dfi) CollectionsKt.first((List<? extends Object>) ((List) this.this$0.c.getValue()));
            }
            return new MutableLiveData<>(ratioOption);
        }
    }

    /* compiled from: EditorCanvasVM.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<List<? extends dfi>> {
        final /* synthetic */ EditorCanvasVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EditorCanvasVM editorCanvasVM) {
            super(0);
            this.this$0 = editorCanvasVM;
        }

        /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.dfi>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends dfi> invoke() {
            return efi.a(this.this$0.f, false);
        }
    }

    public EditorCanvasVM(ch6 ch6, jge jge) {
        float f;
        Intrinsics.checkNotNullParameter(ch6, "engine");
        Intrinsics.checkNotNullParameter(jge, "operationSaveHelper");
        this.f15713a = ch6;
        this.b = jge;
        Size z = ch6.z();
        if (z.getHeight() == 0 || z.getWidth() == 0) {
            f = 1.0f;
        } else {
            f = ((float) z.getWidth()) / ((float) z.getHeight());
        }
        this.f = f;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.f15713a.e.remove(this);
    }

    @Override // com.oplus.aiunit.vision.ch6.a
    public final void w(ITimeline iTimeline, boolean z) {
        d6a d6a;
        ipa ipa;
        if (iTimeline != null) {
            dfi ratioOption = iTimeline.getRatioOption();
            if (ratioOption == null) {
                ratioOption = (dfi) CollectionsKt.first((List<? extends Object>) ((List) this.c.getValue()));
            }
            if (!Intrinsics.areEqual(z().getValue(), ratioOption)) {
                z().setValue(ratioOption);
            }
            spa videoTrack = iTimeline.getVideoTrack(0);
            sj1 sj1 = null;
            if (videoTrack != null) {
                d6a = videoTrack.O3(0);
            } else {
                d6a = null;
            }
            if (d6a instanceof ipa) {
                ipa = (ipa) d6a;
            } else {
                ipa = null;
            }
            if (ipa != null) {
                sj1 = ipa.getBackground();
            }
            if (!Intrinsics.areEqual(y().getValue(), sj1)) {
                y().setValue(sj1);
            }
        }
    }

    public final MutableLiveData<sj1> y() {
        return (MutableLiveData) this.e.getValue();
    }

    public final MutableLiveData<dfi> z() {
        return (MutableLiveData) this.d.getValue();
    }
}
