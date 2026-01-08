package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.ScrollMode;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.output.EditorSaveUIController;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackHorizontalScrollView;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorSaveState.kt */
@SourceDebugExtension({"SMAP\nEditorSaveState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSaveState.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/EditorSaveState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"})
/* loaded from: classes11.dex */
public final class pq6 extends ee6<EditorSaveUIController> {
    public ExecutorService l;
    public yg7 m;
    public Bitmap n;

    /* compiled from: EditorSaveState.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ pq6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(pq6 pq6) {
            super(0);
            this.this$0 = pq6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancelExportTask] TimelineCurrentPosition is " + this.this$0.f.B();
        }
    }

    /* compiled from: EditorSaveState.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("[safeSubmit] got failure reason is "));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pq6(Context context, EditorControlView editorControlView) {
        super("EditorSaveState", context, editorControlView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
    }

    public static void z0(ExecutorService executorService, Runnable runnable) {
        Object obj;
        if (!executorService.isShutdown()) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(executorService.submit(runnable));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                kg8.s("EditorSaveState", 3, null, new b(r3), 4);
            }
        }
    }

    /* Return type fixed from 'com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController' to match base method */
    @Override // com.oplus.aiunit.vision.ee6
    public final EditorSaveUIController Q() {
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "getEditorControlView(...)");
        return new EditorSaveUIController(context, editorControlView, this);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void R() {
        super.R();
        ExecutorService executorService = this.l;
        if (executorService != null) {
            executorService.shutdownNow();
        }
        this.l = null;
        w52.r(this.n);
        this.n = null;
        skh.d(this.b);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final PageLevelEnum X() {
        return PageLevelEnum.PAGE_LEVEL_SECOND;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean e0() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean g0() {
        y0();
        super.g0();
        return true;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return false;
    }

    public final void y0() {
        qk7 qk7;
        yg7 yg7 = this.m;
        ThreadPoolExecutor threadPoolExecutor = null;
        if (yg7 instanceof qk7) {
            qk7 = (qk7) yg7;
        } else {
            qk7 = null;
        }
        if (qk7 != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new rk7(qk7, null), 2, null);
        }
        EditorSaveUIController editorSaveUIController = (EditorSaveUIController) this.f3646a;
        Integer num = editorSaveUIController.x;
        if (num != null) {
            int intValue = num.intValue();
            TrackHorizontalScrollView trackHorizontalScrollView = editorSaveUIController.l.c;
            trackHorizontalScrollView.getClass();
            trackHorizontalScrollView.i = ScrollMode.INVOCATION;
            trackHorizontalScrollView.scrollTo(trackHorizontalScrollView.c(intValue), 0);
            trackHorizontalScrollView.d();
        }
        kg8.c("EditorSaveUIController", 3, new zq6(editorSaveUIController));
        yg7 yg72 = this.m;
        if (yg72 != null) {
            yg72.e(true);
            long currentTimeMillis = System.currentTimeMillis();
            yg72.f12548a.o();
            kg8.c("ExportBaseTask", 3, new zg7(currentTimeMillis));
        }
        this.m = null;
        kg8.c("EditorSaveState", 3, new a(this));
        ExecutorService executorService = this.l;
        if (executorService instanceof ThreadPoolExecutor) {
            threadPoolExecutor = (ThreadPoolExecutor) executorService;
        }
        if (threadPoolExecutor != null) {
            threadPoolExecutor.getQueue().clear();
        }
    }
}
