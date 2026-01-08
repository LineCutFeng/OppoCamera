package com.oplus.gallery.videoeditorpage.video.business.music;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.collection.ArrayMap;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.by6;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.cr6;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.du6;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.fb1;
import com.oplus.aiunit.vision.fy6;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.ju6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.lp6;
import com.oplus.aiunit.vision.med;
import com.oplus.aiunit.vision.mpc;
import com.oplus.aiunit.vision.nc3;
import com.oplus.aiunit.vision.rg6;
import com.oplus.aiunit.vision.t3a;
import com.oplus.aiunit.vision.u3a;
import com.oplus.aiunit.vision.w8k;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.resource.room.entity.BaseMusicItem;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.music.EditorSongUIController;
import com.oplus.gallery.videoeditorpage.video.business.music.source.SongLibraryDialog;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorSongState.kt */
@SourceDebugExtension({"SMAP\nEditorSongState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSongState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/EditorSongState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,587:1\n1045#2:588\n1603#2,9:589\n1855#2:598\n1856#2:600\n1612#2:601\n1747#2,3:602\n1#3:599\n*S KotlinDebug\n*F\n+ 1 EditorSongState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/EditorSongState\n*L\n474#1:588\n546#1:589,9\n546#1:598\n546#1:600\n546#1:601\n546#1:602,3\n546#1:599\n*E\n"})
/* loaded from: classes11.dex */
public final class a extends com.oplus.gallery.videoeditorpage.video.business.base.c<EditorSongUIController> implements EditorSongUIController.a {
    public static final /* synthetic */ int D = 0;
    public SongLibraryDialog A;
    public long B;
    public med C;
    public final Lazy y = LazyKt.lazy(new C1038a(this));
    public final Lazy z = LazyKt.lazy(d.INSTANCE);

    /* compiled from: EditorSongState.kt */
    /* renamed from: com.oplus.gallery.videoeditorpage.video.business.music.a$a  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public static final class C1038a extends Lambda implements Function0<C1039a> {
        final /* synthetic */ a this$0;

        /* compiled from: EditorSongState.kt */
        @SourceDebugExtension({"SMAP\nEditorSongState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSongState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/EditorSongState$callback$2$1\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,587:1\n46#2,3:588\n766#3:591\n857#3,2:592\n1855#3,2:594\n*S KotlinDebug\n*F\n+ 1 EditorSongState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/EditorSongState$callback$2$1\n*L\n91#1:588,3\n120#1:591\n120#1:592,2\n126#1:594,2\n*E\n"})
        /* renamed from: com.oplus.gallery.videoeditorpage.video.business.music.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C1039a implements SongLibraryDialog.a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ a f15748a;

            public C1039a(a aVar) {
                this.f15748a = aVar;
            }

            @Override // com.oplus.gallery.videoeditorpage.video.business.music.source.SongLibraryDialog.a
            public final void a(BaseMusicItem baseMusicItem) {
                u3a audioTrack;
                List<t3a> s;
                Intrinsics.checkNotNullParameter(baseMusicItem, MapController.ITEM_LAYER_TAG);
                kg8.b("EditorSongState", 3, "[onUpdateClip]: item=" + baseMusicItem);
                a aVar = this.f15748a;
                EditorSongUIController editorSongUIController = (EditorSongUIController) aVar.f3646a;
                if (editorSongUIController != null) {
                    int i = a.D;
                    ITimeline L0 = aVar.L0();
                    if (!(L0 == null || (audioTrack = L0.getAudioTrack(0)) == null || (s = audioTrack.s()) == null)) {
                        ArrayList<t3a> arrayList = new ArrayList();
                        for (Object obj : s) {
                            if (Intrinsics.areEqual(((t3a) obj).getFilePath(), baseMusicItem.getFilePath())) {
                                arrayList.add(obj);
                            }
                        }
                        if (!(!arrayList.isEmpty())) {
                            arrayList = null;
                        }
                        if (arrayList != null) {
                            for (t3a t3a : arrayList) {
                                Intrinsics.checkNotNull(t3a);
                                a.i1(t3a, baseMusicItem);
                            }
                            editorSongUIController.A0();
                            aVar.f1();
                        }
                    }
                }
            }

            @Override // com.oplus.gallery.videoeditorpage.video.business.music.source.SongLibraryDialog.a
            public final void b(String str) {
                w8k.a("[onDeleteClip]: filePath=", str, "EditorSongState", 3);
                a aVar = this.f15748a;
                EditorSongUIController editorSongUIController = (EditorSongUIController) aVar.f3646a;
                if (editorSongUIController != null) {
                    editorSongUIController.A0();
                    if (aVar.a0().isEmpty()) {
                        editorSongUIController.o0();
                    }
                    aVar.f1();
                }
            }

            /* JADX WARNING: Removed duplicated region for block: B:18:0x0044  */
            @Override // com.oplus.gallery.videoeditorpage.video.business.music.source.SongLibraryDialog.a
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void c(boolean r17, com.oplus.gallery.videoeditorpage.resource.room.entity.BaseMusicItem r18, int r19, java.lang.String r20) {
                /*
                // Method dump skipped, instructions count: 374
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.music.a.C1038a.C1039a.c(boolean, com.oplus.gallery.videoeditorpage.resource.room.entity.BaseMusicItem, int, java.lang.String):void");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C1038a(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final C1039a invoke() {
            return new C1039a(this.this$0);
        }
    }

    /* compiled from: EditorSongState.kt */
    /* loaded from: classes11.dex */
    public static final class b implements med.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ a f15749a;

        public b(a aVar) {
            this.f15749a = aVar;
        }

        @Override // com.oplus.aiunit.vision.med.a
        public final void a(t3a t3a, String str) {
            Intrinsics.checkNotNullParameter(t3a, "baseAudioClip");
            Intrinsics.checkNotNullParameter(str, "undoIndex");
            kg8.b("EditorSongState", 3, "onEffectChangeListener,copy index : ".concat(str));
            jge jge = this.f15749a.g;
            if (jge != null) {
                jge.d(OperationType.MUSIC_ADD, str);
            }
        }

        @Override // com.oplus.aiunit.vision.med.a
        public final void b(t3a t3a, String str) {
            Intrinsics.checkNotNullParameter(t3a, "baseAudioClip");
            Intrinsics.checkNotNullParameter(str, "undoIndex");
            kg8.b("EditorSongState", 3, "onEffectChangeListener,delete index : ".concat(str));
            jge jge = this.f15749a.g;
            if (jge != null) {
                jge.d(OperationType.MUSIC_CUT, str);
            }
        }

        @Override // com.oplus.aiunit.vision.med.a
        public final void c(t3a t3a, String str) {
            Intrinsics.checkNotNullParameter(t3a, "baseAudioClip");
            Intrinsics.checkNotNullParameter(str, "undoIndex");
            kg8.b("EditorSongState", 3, "onEffectChangeListener,delete index : ".concat(str));
            jge jge = this.f15749a.g;
            if (jge != null) {
                jge.d(OperationType.MUSIC_DELETE, str);
            }
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 EditorSongState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/EditorSongState\n*L\n1#1,328:1\n475#2:329\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((IBaseClip) t).getInPoint()), Long.valueOf(((IBaseClip) t2).getInPoint()));
        }
    }

    /* compiled from: EditorSongState.kt */
    @SourceDebugExtension({"SMAP\nEditorSongState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSongState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/EditorSongState$validatePhotoOliveMap$2\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n*L\n1#1,587:1\n22#2:588\n*S KotlinDebug\n*F\n+ 1 EditorSongState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/EditorSongState$validatePhotoOliveMap$2\n*L\n136#1:588\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<ArrayMap<String, Boolean>> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayMap<String, Boolean> invoke() {
            return new ArrayMap<>();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, EditorControlView editorControlView, WeakReference<igm> weakReference) {
        super("EditorSongState", context, editorControlView, weakReference);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        Intrinsics.checkNotNullParameter(weakReference, "weakTimelineViewModel");
    }

    public static void i1(t3a t3a, BaseMusicItem baseMusicItem) {
        if (TextUtils.equals("zh_cn", "zh_cn")) {
            t3a.f0(baseMusicItem.getZhName());
        } else if (TextUtils.equals("zh_cn", "zh_tw")) {
            t3a.f0(baseMusicItem.getChName());
        } else {
            t3a.f0(baseMusicItem.getEnName());
        }
    }

    @Override // com.oplus.aiunit.vision.du6
    public final int E0() {
        return 3;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c, com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController.a
    public final void G() {
        Long l;
        u3a u3a;
        ch6 ch6 = this.f;
        if (ch6 != null) {
            ch6.n0();
        }
        if (h1()) {
            kg8.l("EditorSongState", 3, "[onCopyClick] ifExceedMaxAudioClipCount return", null);
            return;
        }
        boolean z = false;
        u3a audioTrack = ch6.t().getAudioTrack(0);
        t3a z0 = ((EditorSongUIController) this.f3646a).z0();
        if (z0 != null) {
            l = Long.valueOf(z0.y0());
        } else {
            l = null;
        }
        ArrayList n0 = audioTrack.n0();
        Long valueOf = Long.valueOf(ch6.B());
        Intrinsics.checkNotNull(n0);
        by6 H0 = H0(valueOf, l, n0);
        if (H0 == null || !H0.a()) {
            kg8.l("EditorSongState", 3, "[onCopyClick], effectRange null or inValid", null);
            return;
        }
        med med = this.C;
        if (med != null) {
            long B = ch6.B();
            kg8.b("MusicTimelineEditor", 3, "[copyItem]");
            t3a z02 = med.f7151a.z0();
            if (z02 != null) {
                long E = z02.E();
                long s = z02.s();
                StringBuilder sb = new StringBuilder("[copyItem], effectRange: ");
                sb.append(H0);
                sb.append(" newTrimOut: ");
                sb.append(E);
                kg8.b("MusicTimelineEditor", 3, lp6.b(sb, ", newClipTrimIn: ", s));
                if (H0.a()) {
                    z = true;
                }
                if (z) {
                    B = H0.f2583a;
                    E = Math.min(Math.abs(E - s), H0.b - H0.f2583a) + s;
                }
                String c2 = med.c(z02);
                int trackIndex = z02.getTrackIndex();
                ITimeline d2 = med.d();
                if (d2 != null) {
                    u3a = d2.getAudioTrack(trackIndex);
                } else {
                    u3a = null;
                }
                if (u3a != null) {
                    fb1 fb1 = new fb1(s, E);
                    fb1.f4061a = z02.getFilePath();
                    fb1.c = z02.getMusicId();
                    fb1.b = z02.I0();
                    fb1.d = B;
                    fb1.g = z02.c();
                    mpc L1 = u3a.L1(fb1);
                    if (L1 == null) {
                        kg8.l("MusicTimelineEditor", 3, "[copyItem]: new clip is null", null);
                    } else {
                        L1.k(z02.m());
                        L1.a1(z02.V().a(), z02.V().b());
                        L1.b1(z02);
                        L1.j = z02.n();
                        L1.c1(z02);
                        L1.l(z02.t(), z02.l0());
                        L1.d1(z02);
                        L1.k = trackIndex;
                        L1.u(z02.R0());
                        L1.i(z02.g0());
                        double duration = (((double) L1.getDuration()) * 1.0d) / ((double) z02.getDuration());
                        L1.u(Math.round(((double) z02.R0()) * duration));
                        L1.i(Math.round(((double) z02.g0()) * duration));
                        L1.o = z02.a0();
                        kg8.b("MusicTimelineEditor", 3, "[copyItem],addAudioClip success");
                        ch6 ch62 = med.b;
                        if (ch62 != null) {
                            xmm.f12190a.getClass();
                            ch62.a0(0, ((long) Math.floor((((double) 1) / xmm.a()) + 0.5d)) + B);
                        }
                        med.a aVar = med.c;
                        if (aVar != null) {
                            aVar.a(z02, c2);
                        }
                    }
                }
            }
        }
        f1();
    }

    @Override // com.oplus.aiunit.vision.du6
    public final rg6 M0() {
        return rg6.a.a(EditorTrackScene.MUSIC);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c, com.oplus.aiunit.vision.ee6
    public final void P() {
        super.P();
        T t = this.f3646a;
        Intrinsics.checkNotNullExpressionValue(t, "mUIController");
        med med = new med((EditorSongUIController) t, this.f);
        this.C = med;
        med.c = new b(this);
        T t2 = this.f3646a;
        Intrinsics.checkNotNullExpressionValue(t2, "mUIController");
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(t2);
        Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, Dispatchers.getIO(), null, new cr6(this, lifecycleScope, null), 2, null);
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
        EditorSongUIController editorSongUIController = new EditorSongUIController(context, editorControlView, this, this, igm);
        editorSongUIController.U = this;
        editorSongUIController.x = this;
        return editorSongUIController;
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final void R() {
        super.R();
        SongLibraryDialog songLibraryDialog = this.A;
        if (songLibraryDialog != null) {
            songLibraryDialog.l = null;
        }
        this.A = null;
    }

    @Override // com.oplus.aiunit.vision.du6
    public final boolean R0() {
        EditorSongUIController editorSongUIController = (EditorSongUIController) this.f3646a;
        if (editorSongUIController != null) {
            return editorSongUIController.y;
        }
        ch6 ch6 = this.f;
        long C = ch6.C();
        long B = ch6.B();
        List<IBaseClip> a0 = a0();
        Intrinsics.checkNotNullParameter(a0, "videoFxs");
        return fy6.b(B, fy6.a(C, a0));
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorTrackScene V() {
        return EditorTrackScene.MUSIC;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final PageLevelEnum X() {
        return PageLevelEnum.PAGE_LEVEL_FIRST;
    }

    @Override // com.oplus.aiunit.vision.du6
    public final void X0(ITimeline iTimeline, SparseArray<ArrayList<nc3>> sparseArray) {
        Intrinsics.checkNotNullParameter(iTimeline, "timeline");
        Intrinsics.checkNotNullParameter(sparseArray, "clipModelArray");
        int audioTrackCount = iTimeline.getAudioTrackCount();
        if (audioTrackCount > 0) {
            for (int i = 0; i < audioTrackCount; i++) {
                u3a audioTrack = iTimeline.getAudioTrack(i);
                if (audioTrack != null) {
                    int i2 = i + 1;
                    sparseArray.put(i2, S0(audioTrack, i2));
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ee6, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        SongLibraryDialog songLibraryDialog;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        if (bVar.b() && (songLibraryDialog = this.A) != null) {
            songLibraryDialog.N1();
        }
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final List<IBaseClip> a0() {
        ArrayList n0;
        List<IBaseClip> sortedWith;
        u3a audioTrack = this.f.t().getAudioTrack(0);
        if (audioTrack == null || (n0 = audioTrack.n0()) == null || (sortedWith = CollectionsKt.sortedWith(n0, new c())) == null) {
            return CollectionsKt.emptyList();
        }
        return sortedWith;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c
    public final <T extends du6<EditorTrackBaseUIController<Object>>> T a1(int i) {
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c, com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController.a
    public final void b() {
        b1(0);
        ch6 ch6 = this.f;
        if (ch6 != null) {
            ch6.n0();
        }
        g1(true);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.EditorSongUIController.a
    public final void e(t3a t3a) {
        if (e8k.g()) {
            kg8.G(3, "EditorSongState", "[onBeat], isDoubleClick");
            return;
        }
        ch6 ch6 = this.f;
        if (ch6 != null) {
            ch6.n0();
        }
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
        editorControlView.getEditorStateManager().a(new com.oplus.gallery.videoeditorpage.video.business.music.beat.a(context, editorControlView, t3a));
    }

    public final void g1(boolean z) {
        kg8.G(3, "EditorSongState", "[onGotoMoreMusic], fromUser=" + z);
        ch6 ch6 = this.f;
        if (ch6 != null) {
            MeicamTimeline t = ch6.t();
            if (t == null) {
                kg8.l("EditorSongState", 3, "[gotoMoreMusic]: current timeline is null", null);
                return;
            }
            Intrinsics.checkNotNull(t);
            this.B = ch6.B();
            if (!fy6.b(this.B, fy6.a(ch6.C(), a0()))) {
                kg8.l("EditorSongState", 3, "[gotoMoreMusic]: isHasValidEmptyRange is false, return", null);
                return;
            }
            boolean z2 = false;
            IntRange until = RangesKt.until(0, t.getAudioTrackCount());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = until.iterator();
            while (it.hasNext()) {
                u3a audioTrack = t.getAudioTrack(((IntIterator) it).nextInt());
                if (audioTrack != null) {
                    arrayList.add(audioTrack);
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    List<t3a> s = ((u3a) it2.next()).s();
                    Intrinsics.checkNotNullExpressionValue(s, "getClipList(...)");
                    if (!s.isEmpty()) {
                        z2 = true;
                        break;
                    }
                }
            }
            if (!z2 || z) {
                SongLibraryDialog songLibraryDialog = new SongLibraryDialog();
                songLibraryDialog.e = ch6;
                ch6.B();
                songLibraryDialog.l = (C1038a.C1039a) this.y.getValue();
                this.A = songLibraryDialog;
                Context context = this.b;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                songLibraryDialog.show(((FragmentActivity) context).getSupportFragmentManager(), "EditorSongState");
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c, com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController.a
    public final void h() {
        t3a z0;
        u3a u3a;
        med med = this.C;
        if (!(med == null || (z0 = med.f7151a.z0()) == null)) {
            String c2 = med.c(z0);
            ITimeline d2 = med.d();
            if (d2 != null) {
                u3a = d2.getAudioTrack(z0.getTrackIndex());
            } else {
                u3a = null;
            }
            if (u3a == null) {
                kg8.l("MusicTimelineEditor", 3, "[deleteItem]: audio track is null", null);
            } else {
                kg8.b("MusicTimelineEditor", 3, "[deleteItem],itemUndoIndex=" + c2 + ",success=" + u3a.r3(z0.J0(), true));
                ITimeline d3 = med.d();
                if (d3 != null && u3a.u2() == 0 && d3.getTrackIndex(u3a) == d3.getAudioTrackCount() - 1) {
                    d3.removeAudioTrack(d3.getTrackIndex(u3a));
                }
                med.a aVar = med.c;
                if (aVar != null) {
                    aVar.c(z0, c2);
                }
            }
        }
        b1(3);
    }

    public final boolean h1() {
        MeicamTimeline t;
        u3a audioTrack;
        ju6 m0;
        ju6.a aVar;
        boolean z = false;
        ch6 ch6 = this.f;
        if (ch6 == null || (t = ch6.t()) == null || (audioTrack = t.getAudioTrack(0)) == null) {
            return false;
        }
        EditorSongUIController editorSongUIController = (EditorSongUIController) this.f3646a;
        if (!(editorSongUIController == null || (m0 = editorSongUIController.m0()) == null || (aVar = m0.j) == null)) {
            int u2 = audioTrack.u2();
            int i = aVar.g;
            if (u2 >= i) {
                z = true;
            }
            if (z) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                String string = context.getString(R$string.videoeditor_import_tip);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String format = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                kim.h(format);
            }
        }
        return z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00fc  */
    @Override // com.oplus.gallery.videoeditorpage.video.business.music.EditorSongUIController.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o() {
        /*
        // Method dump skipped, instructions count: 259
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.music.a.o():void");
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.EditorSongUIController.a
    public final void r(d6a d6a) {
        if (e8k.g()) {
            kg8.G(3, "EditorSongState", "[onChangeClipVolume], isDoubleClick");
        } else if (d6a != null) {
            ch6 ch6 = this.f;
            if (ch6 != null) {
                ch6.n0();
            }
            Context context = this.b;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            EditorControlView editorControlView = this.c;
            Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
            editorControlView.getEditorStateManager().a(new com.oplus.gallery.videoeditorpage.video.business.music.volume.a(context, editorControlView, d6a));
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.EditorSongUIController.a
    public final void x(t3a t3a) {
        if (e8k.g()) {
            kg8.G(3, "EditorSongState", "[doFadeState], isDoubleClick");
            return;
        }
        ch6 ch6 = this.f;
        if (ch6 != null) {
            ch6.n0();
        }
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
        editorControlView.getEditorStateManager().a(new com.oplus.gallery.videoeditorpage.video.business.music.fade.a(context, editorControlView, this.q, t3a));
    }
}
