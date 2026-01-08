package com.oplus.gallery.videoeditorpage.video.business.cover;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: EditorCoverHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.cover.EditorCoverHelper$frameSize$1", f = "EditorCoverHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nEditorCoverHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorCoverHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/cover/EditorCoverHelper$frameSize$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,609:1\n17#2,6:610\n*S KotlinDebug\n*F\n+ 1 EditorCoverHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/cover/EditorCoverHelper$frameSize$1\n*L\n222#1:610,6\n*E\n"})
/* loaded from: classes11.dex */
public final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ch6 $editorEngine;
    final /* synthetic */ Function2<Boolean, Bitmap, Unit> $invoke;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: EditorCoverHelper.kt */
    /* renamed from: com.oplus.gallery.videoeditorpage.video.business.cover.a$a  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public static final class C1035a extends Lambda implements Function0<String> {
        final /* synthetic */ long $cost;
        final /* synthetic */ ITimeline $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C1035a(ITimeline iTimeline, long j) {
            super(0);
            this.$it = iTimeline;
            this.$cost = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[frameSize] " + this.$it.getCoverMode().name() + " time cost = " + this.$cost;
        }
    }

    /* compiled from: EditorCoverHelper.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $cost;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
            super(0);
            this.$cost = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[frameSize] currentTimeline is null. time cost = " + this.$cost;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(ch6 ch6, Function2<? super Boolean, ? super Bitmap, Unit> function2, Continuation<? super a> continuation) {
        super(2, continuation);
        this.$editorEngine = ch6;
        this.$invoke = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        a aVar = new a(this.$editorEngine, this.$invoke, continuation);
        aVar.L$0 = obj;
        return aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ch6 ch6 = this.$editorEngine;
            Function2<Boolean, Bitmap, Unit> function2 = this.$invoke;
            long currentTimeMillis = System.currentTimeMillis();
            EditorCoverHelper editorCoverHelper = EditorCoverHelper.f15729a;
            Bitmap bitmap = EditorCoverHelper.c;
            editorCoverHelper.getClass();
            Bitmap b2 = EditorCoverHelper.b(bitmap, ch6, false);
            if (!CoroutineScopeKt.isActive(coroutineScope) || !Intrinsics.areEqual(coroutineScope, EditorCoverHelper.b)) {
                function2.invoke(Boxing.boxBoolean(false), null);
            } else {
                function2.invoke(Boxing.boxBoolean(true), b2);
            }
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            MeicamTimeline t = this.$editorEngine.t();
            if (t != null) {
                kg8.c("EditorCoverHelper", 3, new C1035a(t, currentTimeMillis2));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.s("EditorCoverHelper", 3, null, new b(currentTimeMillis2), 4);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
