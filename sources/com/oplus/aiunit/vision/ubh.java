package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.core.app.NotificationCompat;
import androidx.core.util.Pools;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.aiunit.vision.eng;
import com.oplus.aiunit.vision.hzg;
import com.oplus.aiunit.vision.r1m;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.widget.recyclerview.ThumbLineRecyclerView;
import com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBar;
import com.oplus.gallery.photo_page.widget.seekbar.c;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PlaybackContract.kt */
@SourceDebugExtension({"SMAP\nPlaybackContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaybackContract.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/playback/PlaybackContract\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,559:1\n1#2:560\n*E\n"})
/* loaded from: classes9.dex */
public final class ubh extends cu4<hzg.a> {
    public final RecyclerView c;
    public final a d;
    public Job f;
    public final r1m.d h;
    public PhotoItemViewData i;
    public boolean j;
    public boolean k;
    public final ybh e = new ybh(this);
    public final d g = new d(new xbh(this));

    /* compiled from: PlaybackContract.kt */
    /* loaded from: classes9.dex */
    public interface a {
        com.oplus.gallery.photo_page.widget.seekbar.c a();

        MutableStateFlow b();

        MutableLiveData c();

        qdh d();

        rdh e();
    }

    /* compiled from: PlaybackContract.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $currentSliceCount;
        final /* synthetic */ boolean $isFocusPosition;
        final /* synthetic */ int $position;
        final /* synthetic */ boolean $shouldUpdateSliceCount;
        final /* synthetic */ com.oplus.gallery.photo_page.widget.seekbar.c $sliceRetrieverFactory;
        final /* synthetic */ int $targetSliceCount;
        final /* synthetic */ PhotoCoordinateLayoutInfoManager.PresentationType $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoCoordinateLayoutInfoManager.PresentationType presentationType, int i, boolean z, int i2, int i3, boolean z2, com.oplus.gallery.photo_page.widget.seekbar.c cVar) {
            super(0);
            this.$type = presentationType;
            this.$position = i;
            this.$isFocusPosition = z;
            this.$currentSliceCount = i2;
            this.$targetSliceCount = i3;
            this.$shouldUpdateSliceCount = z2;
            this.$sliceRetrieverFactory = cVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[changePresentation] type=" + this.$type + ", position=" + this.$position + ", isFocusPosition=" + this.$isFocusPosition + ", currentSliceCount=" + this.$currentSliceCount + ", targetSliceCount=" + this.$targetSliceCount + ", shouldUpdateSliceCount=" + this.$shouldUpdateSliceCount + ", sliceRetrieverFactory=" + this.$sliceRetrieverFactory;
        }
    }

    /* compiled from: PlaybackContract.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.thumblinesection.playback.PlaybackContract$onContract$1", f = "PlaybackContract.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ubh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ubh ubh, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = ubh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow b = this.this$0.d.b();
                d dVar = this.this$0.g;
                this.label = 1;
                if (u38.b(b, dVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PlaybackContract.kt */
    /* loaded from: classes9.dex */
    public static final class d implements FlowCollector, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function2 f10742a;

        public d(xbh xbh) {
            Intrinsics.checkNotNullParameter(xbh, "function");
            this.f10742a = xbh;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return this.f10742a.invoke(obj, continuation);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof FlowCollector) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f10742a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10742a;
        }

        public final int hashCode() {
            return this.f10742a.hashCode();
        }
    }

    /* compiled from: PlaybackContract.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $shouldShowSeekbarThumb;
        final /* synthetic */ ThumbLineAdapter.ThumbLineVideoVH $this_updateSeekBarDecorations;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ThumbLineAdapter.ThumbLineVideoVH thumbLineVideoVH, boolean z) {
            super(0);
            this.$this_updateSeekBarDecorations = thumbLineVideoVH;
            this.$shouldShowSeekbarThumb = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateSeekBarDecorations] ignore, position=" + this.$this_updateSeekBarDecorations.getLayoutPosition() + ", shouldShowSeekbarThumb=" + this.$shouldShowSeekbarThumb;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ubh(ThumbLineRecyclerView thumbLineRecyclerView, PhotoThumbLineSection.e eVar) {
        super("contract_id_playback");
        Intrinsics.checkNotNullParameter("contract_id_playback", "id");
        Intrinsics.checkNotNullParameter(thumbLineRecyclerView, "thumbLineView");
        Intrinsics.checkNotNullParameter(eVar, "playbackCollaborator");
        this.c = thumbLineRecyclerView;
        this.d = eVar;
        Pools.SimplePool<r1m.d> simplePool = r1m.d.g;
        r1m.d a2 = r1m.d.a.a(null);
        PhotoCoordinateLayoutInfoManager.PresentationType presentationType = PhotoCoordinateLayoutInfoManager.PresentationType.Thumbnail;
        Intrinsics.checkNotNullParameter(presentationType, "<set-?>");
        a2.e = presentationType;
        this.h = a2;
    }

    public static void p(ThumbLineAdapter.ThumbLineVideoVH thumbLineVideoVH, boolean z) {
        boolean z2;
        gq0 gq0;
        boolean z3;
        int i;
        boolean z4;
        ThumbnailSeekBar thumbnailSeekBar = thumbLineVideoVH.f14512a;
        if (thumbnailSeekBar.h == z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            kg8.i("PlaybackContract", new e(thumbLineVideoVH, z), 2);
            return;
        }
        thumbnailSeekBar.setThumbVisible(z);
        boolean z5 = !z;
        Drawable foreground = thumbnailSeekBar.getForeground();
        if (foreground instanceof gq0) {
            gq0 = (gq0) foreground;
        } else {
            gq0 = null;
        }
        float f = 0.0f;
        if (gq0 == null) {
            kg8.P("PlaybackContract", null, wbh.INSTANCE, 2);
            if (z5) {
                f = 1.0f;
            }
            thumbnailSeekBar.setAlpha(f);
            return;
        }
        COUISpringAnimation cOUISpringAnimation = gq0.f4697a;
        if (cOUISpringAnimation != null) {
            z3 = cOUISpringAnimation.isRunning();
        } else {
            z3 = false;
        }
        if (!z3) {
            if (gq0.getAlpha() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4 == z5) {
                return;
            }
        }
        kg8.i("PlaybackContract", new vbh(thumbLineVideoVH, z5), 2);
        if (z5) {
            i = 255;
        } else {
            i = 0;
        }
        int alpha = gq0.getAlpha();
        COUISpringAnimation cOUISpringAnimation2 = gq0.f4697a;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.cancel();
        }
        gq0.f4697a = null;
        COUISpringAnimation cOUISpringAnimation3 = new COUISpringAnimation(new FloatValueHolder());
        COUISpringForce a2 = xj2.a(0.0f, 0.3f);
        a2.setFinalPosition((float) RangesKt.coerceIn(i, 0, 255));
        cOUISpringAnimation3.setSpring(a2);
        cOUISpringAnimation3.setMinimumVisibleChange(0.00390625f);
        cOUISpringAnimation3.setStartValue((float) alpha);
        cOUISpringAnimation3.addEndListener(new bc2(gq0, 1));
        cOUISpringAnimation3.addUpdateListener(new cc2(gq0, 1));
        gq0.f4697a = cOUISpringAnimation3;
        cOUISpringAnimation3.start();
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final List<String> b() {
        return CollectionsKt.listOf((Object[]) new String[]{"contract_id_thumb_line", "contract_id_photo_pager"});
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final void d() {
        this.d.c().observeForever(this.e);
        this.f = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain().getImmediate(), null, new c(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final void e(hzg.b bVar) {
        r1m.d m;
        ThumbLineAdapter.ThumbLineVideoVH k;
        Integer num;
        eng.a aVar;
        ThumbLineAdapter.ThumbLineVideoVH k2;
        Intrinsics.checkNotNullParameter(bVar, NotificationCompat.CATEGORY_EVENT);
        if (bVar instanceof hzg.b.e) {
            ThumbLineAdapter.ThumbLineVideoVH k3 = k(((hzg.b.e) bVar).f5294a);
            if (k3 != null) {
                p(k3, false);
            }
        } else if (bVar instanceof hzg.b.h) {
            hzg.b.h hVar = (hzg.b.h) bVar;
            if (Intrinsics.areEqual(hVar.f5297a, "contract_id_photo_pager") && hVar.b != 1) {
                r1m.d m2 = m();
                Integer num2 = null;
                if (m2 != null) {
                    num = Integer.valueOf(m2.f9245a);
                } else {
                    num = null;
                }
                lu4<CS> lu4 = this.b;
                if (lu4 != 0) {
                    aVar = (eng.a) lu4.a("contract_id_photo_pager");
                } else {
                    aVar = null;
                }
                if (aVar != null) {
                    num2 = Integer.valueOf(aVar.c);
                }
                if (num != null && (k2 = k(num.intValue())) != null) {
                    p(k2, Intrinsics.areEqual(num, num2));
                }
            }
        } else if ((bVar instanceof hzg.b.i) && (m = m()) != null && (k = k(m.f9245a)) != null) {
            PhotoCoordinateLayoutInfoManager.PresentationType presentationType = m.e;
            a aVar2 = this.d;
            int ceil = (int) Math.ceil((double) aVar2.e().d(presentationType));
            int c2 = (int) aVar2.e().c(presentationType);
            ThumbnailSeekBar thumbnailSeekBar = k.f14512a;
            if (ceil != thumbnailSeekBar.getSliceWidth() || c2 != thumbnailSeekBar.getSliceHeight()) {
                thumbnailSeekBar.setSliceWidth(ceil);
                thumbnailSeekBar.setSliceHeight(c2);
                thumbnailSeekBar.f(true);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final void f() {
        r1m.d m = m();
        if (m != null) {
            n(m);
        }
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final void g() {
        this.d.c().removeObserver(this.e);
        Job job = this.f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f = null;
    }

    public final void j(ThumbLineAdapter.ThumbLineVideoVH thumbLineVideoVH, PhotoItemViewData photoItemViewData, PhotoCoordinateLayoutInfoManager.PresentationType presentationType, boolean z) {
        boolean z2;
        com.oplus.gallery.photo_page.widget.seekbar.c cVar;
        boolean z3;
        PhotoCoordinateLayoutInfoManager.PresentationType presentationType2;
        int layoutPosition = thumbLineVideoVH.getLayoutPosition();
        ThumbnailSeekBar thumbnailSeekBar = thumbLineVideoVH.f14512a;
        int sliceMaxCount = thumbnailSeekBar.getSliceMaxCount();
        a aVar = this.d;
        boolean z4 = false;
        int b2 = aVar.e().b(photoItemViewData, presentationType, false);
        if (b2 != sliceMaxCount) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (sliceMaxCount > b2) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (z2) {
            thumbnailSeekBar.setSliceMaxCount(b2);
            thumbnailSeekBar.setSliceWidth((int) Math.ceil((double) aVar.e().d(presentationType)));
            thumbnailSeekBar.setSliceHeight((int) aVar.e().c(presentationType));
            thumbnailSeekBar.f(true);
        }
        if (z) {
            r1m.d m = m();
            if (m == null || (presentationType2 = m.e) == null || !presentationType2.isThumbnail()) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z3) {
                z4 = true;
            }
        }
        if (z4) {
            cVar = aVar.a();
        } else {
            cVar = null;
        }
        if (cVar == null) {
            cVar = c.a.f14678a;
        }
        thumbnailSeekBar.setSliceRetrieverFactory(cVar);
        p(thumbLineVideoVH, z4);
        kg8.z("PlaybackContract", null, new b(presentationType, layoutPosition, z, sliceMaxCount, b2, z2, cVar));
    }

    public final ThumbLineAdapter.ThumbLineVideoVH k(int i) {
        RecyclerView.ViewHolder findViewHolderForLayoutPosition = this.c.findViewHolderForLayoutPosition(i);
        if (findViewHolderForLayoutPosition instanceof ThumbLineAdapter.ThumbLineVideoVH) {
            return (ThumbLineAdapter.ThumbLineVideoVH) findViewHolderForLayoutPosition;
        }
        return null;
    }

    public final com.oplus.gallery.photo_page.widget.seekbar.a l() {
        return this.d.d();
    }

    public final r1m.d m() {
        lu4<CS> lu4 = this.b;
        if (lu4 != 0) {
            return (r1m.d) lu4.a("contract_id_thumb_line");
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:51:0x008b, code lost:
        if (r4 == false) goto L_0x0090;
     */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00cb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void n(com.oplus.aiunit.vision.r1m.d r18) {
        /*
        // Method dump skipped, instructions count: 433
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ubh.n(com.oplus.aiunit.vision.r1m$d):void");
    }

    public final void o(ThumbLineAdapter.ThumbLineVideoVH thumbLineVideoVH, double d2, boolean z, boolean z2) {
        int i;
        int i2;
        ThumbnailSeekBar thumbnailSeekBar = thumbLineVideoVH.f14512a;
        int width = thumbnailSeekBar.getWidth();
        int i3 = (int) ((((double) (width + 0)) * d2) + ((double) 0));
        com.oplus.gallery.photo_page.widget.seekbar.a l = l();
        Intrinsics.checkNotNullParameter(l, "<this>");
        ((qdh) l).f8935a = 0;
        Intrinsics.checkNotNullParameter(l, "<this>");
        qdh qdh = (qdh) l;
        qdh.b = width;
        qdh.setProgress(i3, z);
        Intrinsics.checkNotNullParameter(thumbnailSeekBar, "<this>");
        thumbnailSeekBar.setMin(0);
        Intrinsics.checkNotNullParameter(thumbnailSeekBar, "<this>");
        thumbnailSeekBar.setMax(width);
        thumbnailSeekBar.setProgress(i3, z);
        if (z2) {
            RecyclerView recyclerView = this.c;
            if (zln.g(recyclerView)) {
                i = (int) ((((double) thumbnailSeekBar.getWidth()) * d2) + ((double) (recyclerView.getWidth() / 2)));
                i2 = thumbnailSeekBar.getRight();
            } else {
                i = (int) (((double) (recyclerView.getWidth() / 2)) - (((double) thumbnailSeekBar.getWidth()) * d2));
                i2 = thumbnailSeekBar.getLeft();
            }
            recyclerView.scrollBy(i2 - i, 0);
        }
    }
}
