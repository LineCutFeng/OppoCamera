package com.oplus.aiunit.vision;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: TimelineNetworkFloatingView.kt */
@SourceDebugExtension({"SMAP\nTimelineNetworkFloatingView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineNetworkFloatingView.kt\ncom/oplus/gallery/timelinepage/childview/TimelineNetworkFloatingView\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,124:1\n29#2:125\n81#3:126\n*S KotlinDebug\n*F\n+ 1 TimelineNetworkFloatingView.kt\ncom/oplus/gallery/timelinepage/childview/TimelineNetworkFloatingView\n*L\n71#1:125\n71#1:126\n*E\n"})
/* loaded from: classes10.dex */
public final class ncm {

    /* renamed from: a  reason: collision with root package name */
    public final Fragment f7544a;
    public final kid b;
    public final jid c;
    public final oa1<FloatingTipsView> d;

    /* compiled from: TimelineNetworkFloatingView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "refreshNetworkFloatingView: is called";
        }
    }

    /* compiled from: TimelineNetworkFloatingView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<FloatingTipsView, Unit> {
        final /* synthetic */ ncm this$0;

        /* compiled from: TimelineNetworkFloatingView.kt */
        @DebugMetadata(c = "com.oplus.gallery.timelinepage.childview.TimelineNetworkFloatingView$refreshNetworkFloatingView$2$1", f = "TimelineNetworkFloatingView.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nTimelineNetworkFloatingView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineNetworkFloatingView.kt\ncom/oplus/gallery/timelinepage/childview/TimelineNetworkFloatingView$refreshNetworkFloatingView$2$1\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,124:1\n142#2,8:125\n*S KotlinDebug\n*F\n+ 1 TimelineNetworkFloatingView.kt\ncom/oplus/gallery/timelinepage/childview/TimelineNetworkFloatingView$refreshNetworkFloatingView$2$1\n*L\n98#1:125,8\n*E\n"})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ FloatingTipsView $it;
            int label;
            final /* synthetic */ ncm this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ncm ncm, FloatingTipsView floatingTipsView, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = ncm;
                this.$it = floatingTipsView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$it, continuation);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r4v1, types: [android.view.ViewGroup$MarginLayoutParams] */
            /* JADX WARN: Type inference failed for: r4v4 */
            /* JADX WARNING: Removed duplicated region for block: B:43:0x0093  */
            /* JADX WARNING: Removed duplicated region for block: B:46:0x00a0 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:67:0x010b  */
            /* JADX WARNING: Removed duplicated region for block: B:69:0x0110  */
            /* JADX WARNING: Unknown variable types count: 1 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                // Method dump skipped, instructions count: 312
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ncm.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ncm ncm) {
            super(1);
            this.this$0 = ncm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FloatingTipsView floatingTipsView) {
            invoke(floatingTipsView);
            return Unit.INSTANCE;
        }

        public final void invoke(FloatingTipsView floatingTipsView) {
            if (floatingTipsView != null) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0.f7544a), null, null, new a(this.this$0, floatingTipsView, null), 3, null);
            }
        }
    }

    public ncm(TimelineTabFragment timelineTabFragment, kid kid, TimelineTabFragment.z.a aVar) {
        Intrinsics.checkNotNullParameter(timelineTabFragment, "fragment");
        Intrinsics.checkNotNullParameter(kid, "config");
        Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
        this.f7544a = timelineTabFragment;
        this.b = kid;
        this.c = aVar;
        this.d = new oa1<>(LifecycleOwnerKt.getLifecycleScope(timelineTabFragment), "TimelineNetworkFloatingViewProxy.netAsync", false, new mcm(this), 4);
    }

    public final void a() {
        kg8.c("TimelineNetworkFloatingViewProxy", 5, a.INSTANCE);
        this.d.b(new b(this));
    }
}
