package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.Toast;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditorIntroActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity$handleTimelineCreation$isTimelineValid$1", f = "EditorIntroActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class vk6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ ITimeline $timeline;
    int label;
    final /* synthetic */ EditorIntroActivity this$0;

    /* compiled from: EditorIntroActivity.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[handleTimelineCreation] create timeline failed!";
        }
    }

    /* compiled from: EditorIntroActivity.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ ITimeline $timeline;
        final /* synthetic */ EditorIntroActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ITimeline iTimeline, EditorIntroActivity editorIntroActivity) {
            super(0);
            this.$timeline = iTimeline;
            this.this$0 = editorIntroActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            e6b b = e6b.b();
            ITimeline iTimeline = this.$timeline;
            if (iTimeline != null) {
                b.f3562a.put("data_timeline", iTimeline);
            } else {
                b.getClass();
            }
            EditorIntroActivity editorIntroActivity = this.this$0;
            int i = EditorIntroActivity.P;
            editorIntroActivity.getClass();
            n7h.f7473a.getClass();
            boolean z2 = false;
            if (n7h.b().isEmpty()) {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                Toast.makeText(context, R$string.videoeditor_notif_not_supported, 0).show();
                VideoEditorTrackerHelper.a("2", "3");
                editorIntroActivity.n0();
                z = false;
            } else {
                editorIntroActivity.l0().c = n7h.c;
                z = true;
            }
            if (z) {
                ch6 ch6 = this.this$0.A;
                if (ch6 != null && ch6.p0(this.$timeline)) {
                    z2 = true;
                }
            }
            return Boolean.valueOf(z2);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vk6(ITimeline iTimeline, EditorIntroActivity editorIntroActivity, Continuation<? super vk6> continuation) {
        super(2, continuation);
        this.$timeline = iTimeline;
        this.this$0 = editorIntroActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new vk6(this.$timeline, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ITimeline iTimeline = this.$timeline;
            if (iTimeline != null) {
                return kg8.a("EditorIntroActivity", "handleTimelineCreation", "initTimeline", new b(iTimeline, this.this$0));
            }
            kg8.s("EditorIntroActivity", 3, null, a.INSTANCE, 4);
            EditorIntroActivity editorIntroActivity = this.this$0;
            int i = EditorIntroActivity.P;
            editorIntroActivity.n0();
            return Boxing.boxBoolean(false);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((vk6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
