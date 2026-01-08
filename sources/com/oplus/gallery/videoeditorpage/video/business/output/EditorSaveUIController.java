package com.oplus.gallery.videoeditorpage.video.business.output;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Size;
import android.view.View;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleRegistry;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.dfi;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.ewi;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.mkn;
import com.oplus.aiunit.vision.n7h;
import com.oplus.aiunit.vision.o7h;
import com.oplus.aiunit.vision.pi7;
import com.oplus.aiunit.vision.pq6;
import com.oplus.aiunit.vision.qf8;
import com.oplus.aiunit.vision.qk7;
import com.oplus.aiunit.vision.qq6;
import com.oplus.aiunit.vision.rf8;
import com.oplus.aiunit.vision.rq6;
import com.oplus.aiunit.vision.s84;
import com.oplus.aiunit.vision.skh;
import com.oplus.aiunit.vision.sq6;
import com.oplus.aiunit.vision.tgn;
import com.oplus.aiunit.vision.tq6;
import com.oplus.aiunit.vision.uq6;
import com.oplus.aiunit.vision.vq6;
import com.oplus.aiunit.vision.wcj;
import com.oplus.aiunit.vision.wq6;
import com.oplus.aiunit.vision.yq6;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.cover.EditorCoverHelper;
import com.oplus.gallery.videoeditorpage.video.business.output.task.SaveType;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import com.oplus.gallery.videoeditorpage.widget.SquareProgressBar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorSaveUIController.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/output/EditorSaveUIController;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorBaseUIController;", "", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorSaveUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSaveUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/EditorSaveUIController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,228:1\n1#2:229\n*E\n"})
/* loaded from: classes11.dex */
public final class EditorSaveUIController extends EditorBaseUIController<Unit> {
    public final pq6 s;
    public Integer x;
    public final Lazy t = LazyKt.lazy(new sq6(this));
    public final Lazy u = LazyKt.lazy(new yq6(this));
    public final Lazy v = LazyKt.lazy(new uq6(this));
    public final Lazy w = LazyKt.lazy(new tq6(this));
    public final wq6 y = new wq6(this);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorSaveUIController(Context context, EditorControlView editorControlView, pq6 pq6) {
        super(context, editorControlView, pq6);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "rootView");
        Intrinsics.checkNotNullParameter(pq6, "state");
        this.s = pq6;
    }

    public static final View j0(EditorSaveUIController editorSaveUIController, int i) {
        View findViewById = editorSaveUIController.j.findViewById(i);
        if (findViewById != null) {
            return findViewById;
        }
        throw new IllegalStateException(bic.a("No child found for id ", i).toString());
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.videoeditor_save_landscape;
        }
        return R$layout.videoeditor_save_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        pq6 pq6;
        long j;
        super.O();
        Bitmap bitmap = this.s.n;
        Lazy lazy = this.u;
        Bitmap bitmap2 = null;
        mkn mkn = null;
        if (bitmap != null) {
            ((SquareProgressBar) lazy.getValue()).setImageBitmap(bitmap);
            LifecycleRegistry lifecycleRegistry = this.b;
            Intrinsics.checkNotNullExpressionValue(lifecycleRegistry, "<get-lifecycle>(...)");
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycleRegistry), Dispatchers.getIO(), null, new vq6(bitmap, this, null), 2, null);
        }
        ee6 ee6 = this.e;
        Long coverTimestamp = ee6.f.t().getCoverTimestamp();
        Intrinsics.checkNotNullExpressionValue(coverTimestamp, "getCoverTimestamp(...)");
        coverTimestamp.longValue();
        boolean z = true;
        ((SquareProgressBar) lazy.getValue()).setShowProgressValueText(true);
        this.x = Integer.valueOf(this.l.getLayoutScrollX());
        ((SuitableSizeTextView) this.v.getValue()).setOnClickListener(new s84(this, 3));
        if (ee6 instanceof pq6) {
            pq6 = (pq6) ee6;
        } else {
            pq6 = null;
        }
        if (pq6 != null) {
            ch6 ch6 = pq6.f;
            if (ch6 == null) {
                kg8.s("EditorSaveState", 3, null, qq6.INSTANCE, 4);
                return;
            }
            MeicamTimeline t = ch6.t();
            if (t == null) {
                kg8.s("EditorSaveState", 3, null, rq6.INSTANCE, 4);
                return;
            }
            Context context = pq6.b;
            skh.a(context);
            int c = tgn.e.a().c();
            Size z2 = ch6.z();
            dfi ratioOption = t.getRatioOption();
            String nodeResolution = t.getNodeResolution();
            Intrinsics.checkNotNullExpressionValue(nodeResolution, "getNodeResolution(...)");
            Size d = ewi.d(z2, ratioOption, nodeResolution);
            n7h.f7473a.getClass();
            ArrayList b = n7h.b();
            if (b.size() != 1) {
                z = false;
            }
            if (!z) {
                b = null;
            }
            if (b != null) {
                j = ((o7h) CollectionsKt.first((List<? extends Object>) b)).n;
            } else {
                j = System.currentTimeMillis();
            }
            wcj wcj = new wcj(0, t.getDuration(), t.getNodeFps(), c, d, j, null, 1984);
            if (pq6.l == null) {
                pq6.l = Executors.newSingleThreadExecutor();
            }
            if (ch6.k == SaveType.OLIVE) {
                wcj.k = 1L;
                if (Build.VERSION.SDK_INT >= 34) {
                    Intrinsics.checkNotNullExpressionValue(context, "mContext");
                    mkn = new mkn(context, ch6);
                }
                pi7 pi7 = new pi7(ch6, mkn, wcj, pq6.n, ((EditorSaveUIController) pq6.f3646a).y);
                Long coverTimestamp2 = ch6.t().getCoverTimestamp();
                Intrinsics.checkNotNullExpressionValue(coverTimestamp2, "getCoverTimestamp(...)");
                pi7.k = coverTimestamp2.longValue();
                ExecutorService executorService = pq6.l;
                if (executorService != null) {
                    pq6.z0(executorService, new rf8(2, pq6, pi7));
                    return;
                }
                return;
            }
            if (ch6.t().getCoverMode() != EditorCoverHelper.CoverMode.DEFAULT_COVER) {
                bitmap2 = pq6.n;
            }
            qk7 qk7 = new qk7(ch6, wcj, bitmap2, ((EditorSaveUIController) pq6.f3646a).y);
            ExecutorService executorService2 = pq6.l;
            if (executorService2 != null) {
                pq6.z0(executorService2, new qf8(2, pq6, qk7));
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int Q() {
        return R$id.save_layout;
    }
}
