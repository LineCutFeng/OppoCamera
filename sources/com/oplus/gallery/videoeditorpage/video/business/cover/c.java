package com.oplus.gallery.videoeditorpage.video.business.cover;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.du6;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.va6;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.cover.EditorCoverHelper;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: EditorCoverState.kt */
/* loaded from: classes11.dex */
public final class c extends du6<EditorCoverUIController> implements EditorTrackBaseUIController.a {
    public static final /* synthetic */ int x = 0;
    public long w;

    /* compiled from: EditorCoverState.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function4<Boolean, Bitmap, Long, String, Unit> {
        final /* synthetic */ c this$0;

        /* compiled from: EditorCoverState.kt */
        /* renamed from: com.oplus.gallery.videoeditorpage.video.business.cover.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C1036a extends Lambda implements Function0<Unit> {
            final /* synthetic */ c this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C1036a(c cVar) {
                super(0);
                this.this$0 = cVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.r0(OperationType.COVER);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar) {
            super(4);
            this.this$0 = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Bitmap bitmap, Long l, String str) {
            invoke(bool.booleanValue(), bitmap, l, str);
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, Bitmap bitmap, Long l, String str) {
            igm igm;
            String str2;
            if (bitmap == null || !z) {
                kg8.l("EditorCoverState", 3, "[coverBitmapJob] coverBitmap is null", null);
                return;
            }
            c cVar = this.this$0;
            int i = c.x;
            Context context = cVar.b;
            EditorActivity editorActivity = context instanceof EditorActivity ? (EditorActivity) context : null;
            if (editorActivity == null) {
                StringBuilder sb = new StringBuilder("[coverBitmapJob] context is not EditorActivity. context = ");
                Context context2 = cVar.b;
                if (context2 != null) {
                    Intrinsics.checkNotNull(context2);
                    str2 = context2.getClass().getName();
                } else {
                    str2 = null;
                }
                sb.append(str2);
                kg8.l("EditorCoverState", 3, sb.toString(), null);
                return;
            }
            cVar.f.t().setCoverBitmap(EditorCoverHelper.CoverMode.VIDEO_COVER, Long.valueOf(this.this$0.w), str);
            WeakReference<igm> weakReference = this.this$0.q;
            if (!(weakReference == null || (igm = weakReference.get()) == null)) {
                igm.G(bitmap);
            }
            fw4.b(y41.f12395a, new C1036a(this.this$0));
            long j = this.this$0.w;
            BuildersKt.launch(y41.f12395a, Dispatchers.getMain(), CoroutineStart.DEFAULT, new va6(editorActivity));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, EditorControlView editorControlView, WeakReference<igm> weakReference) {
        super("EditorCoverState", context, editorControlView, weakReference);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        Intrinsics.checkNotNullParameter(weakReference, "weakTimelineViewModel");
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void O() {
        EditorCoverHelper editorCoverHelper = EditorCoverHelper.f15729a;
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        ch6 ch6 = this.f;
        Intrinsics.checkNotNullExpressionValue(ch6, "mEditorEngine");
        EditorCoverHelper.CoverMode coverMode = EditorCoverHelper.CoverMode.VIDEO_COVER;
        long j = this.w;
        a aVar = new a(this);
        editorCoverHelper.getClass();
        EditorCoverHelper.c(context, ch6, coverMode, j, null, true, aVar);
        super.O();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void P() {
        super.P();
        v0();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorBaseUIController Q() {
        igm igm;
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
        WeakReference<igm> weakReference = this.q;
        if (weakReference != null) {
            igm = weakReference.get();
        } else {
            igm = null;
        }
        EditorCoverUIController editorCoverUIController = new EditorCoverUIController(context, editorControlView, this, igm);
        editorCoverUIController.x = this;
        return editorCoverUIController;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorTrackScene V() {
        return EditorTrackScene.COVER;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final PageLevelEnum X() {
        return PageLevelEnum.PAGE_LEVEL_SECOND;
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final void j0(long j) {
        super.j0(j);
        ch6 ch6 = this.f;
        if (j >= ch6.t().getDuration()) {
            j = ch6.t().getDuration() - 1;
        }
        this.w = j;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController.a
    public final void q(long j) {
        ch6 ch6 = this.f;
        if (j >= ch6.t().getDuration()) {
            j = ch6.t().getDuration() - 1;
        }
        this.w = j;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return false;
    }
}
