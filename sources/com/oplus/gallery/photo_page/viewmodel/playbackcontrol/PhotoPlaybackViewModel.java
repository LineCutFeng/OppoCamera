package com.oplus.gallery.photo_page.viewmodel.playbackcontrol;

import android.view.Choreographer;
import android.view.Window;
import androidx.annotation.MainThread;
import androidx.annotation.UiThread;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bsg;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.h2h;
import com.oplus.aiunit.vision.isg;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.jj5;
import com.oplus.aiunit.vision.jrg;
import com.oplus.aiunit.vision.jsg;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.krg;
import com.oplus.aiunit.vision.ksg;
import com.oplus.aiunit.vision.lsg;
import com.oplus.aiunit.vision.lxb;
import com.oplus.aiunit.vision.lyg;
import com.oplus.aiunit.vision.nia;
import com.oplus.aiunit.vision.nik;
import com.oplus.aiunit.vision.npg;
import com.oplus.aiunit.vision.nug;
import com.oplus.aiunit.vision.osg;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.ppa;
import com.oplus.aiunit.vision.prg;
import com.oplus.aiunit.vision.psg;
import com.oplus.aiunit.vision.qch;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qrg;
import com.oplus.aiunit.vision.qsg;
import com.oplus.aiunit.vision.rsg;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.urg;
import com.oplus.aiunit.vision.usg;
import com.oplus.aiunit.vision.v3a;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.vrg;
import com.oplus.aiunit.vision.vsg;
import com.oplus.aiunit.vision.vtg;
import com.oplus.aiunit.vision.w2h;
import com.oplus.aiunit.vision.wrg;
import com.oplus.aiunit.vision.xrg;
import com.oplus.aiunit.vision.yrg;
import com.oplus.aiunit.vision.zbn;
import com.oplus.aiunit.vision.ztg;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.common.playbackcontrol.PlaybackRequest;
import com.oplus.gallery.common.playbackcontrol.PlaybackState;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.foundation.util.lifecycle.SingleLiveEvent;
import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import java.math.RoundingMode;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PhotoPlaybackViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoPlaybackViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPlaybackViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/playbackcontrol/PhotoPlaybackViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1774:1\n1#2:1775\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoPlaybackViewModel extends lyg {
    public static final /* synthetic */ int F = 0;
    public final npg D;
    public final MutableStateFlow<Boolean> E;
    public final PhotoViewModel c;
    public final Function1<PhotoItemViewData, qlc> d;
    public final iwh e;
    public final CoroutineScope f;
    public final MutableLiveData<Boolean> i;
    public final MutableLiveData<Boolean> j;
    public final MutableLiveData<Boolean> l;
    public int p;
    public boolean q;
    public boolean r;
    public volatile String v;
    public volatile boolean w;
    public final Lazy g = LazyKt.lazy(new qrg(this));
    public final MutableLiveData<qch> h = new MutableLiveData<>(null);
    public final MutableLiveData<Boolean> k = new MutableLiveData<>();
    public final MutableLiveData<Integer> m = new MutableLiveData<>();
    public final MutableLiveData<PlaybackUiStyle> n = new MutableLiveData<>();
    public final SingleLiveEvent<Boolean> o = new SingleLiveEvent<>();
    public final MutableLiveData<com.oplus.gallery.photo_page.widget.seekbar.c> s = new MutableLiveData<>(null);
    public final vsg t = new vsg(this);
    public final jrg u = new jrg(this);
    public final AtomicReference<Runnable> x = new AtomicReference<>();
    public long y = -1;
    public final Choreographer z = Choreographer.getInstance();
    public final krg A = new krg(this, 0);
    public final Lazy B = LazyKt.lazy(new Function0<Flow<? extends jj5>>() { // from class: com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$diffedFocusOlineVideoFilterFlow$2
        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            return 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000f: RETURN  
                  (wrap: com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$diffedFocusOlineVideoFilterFlow$2$invoke$$inlined$filter$1 : 0x000c: CONSTRUCTOR  (r0v0 com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$diffedFocusOlineVideoFilterFlow$2$invoke$$inlined$filter$1 A[REMOVE]) = 
                  (wrap: kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> : 0x0008: IGET  (r1v4 kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.dataloading.j : 0x0004: INVOKE  (r1v3 com.oplus.gallery.photo_page.viewmodel.dataloading.j A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.PhotoViewModel : 0x0002: IGET  (r1v2 com.oplus.gallery.photo_page.viewmodel.PhotoViewModel A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel : 0x0000: IGET  (r1v1 com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel A[REMOVE]) = 
                  (r1v0 'this' com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$diffedFocusOlineVideoFilterFlow$2 A[IMMUTABLE_TYPE, THIS])
                 com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$diffedFocusOlineVideoFilterFlow$2.this$0 com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel)
                 com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel.c com.oplus.gallery.photo_page.viewmodel.PhotoViewModel)
                 type: VIRTUAL call: com.oplus.gallery.photo_page.viewmodel.PhotoViewModel.H():com.oplus.gallery.photo_page.viewmodel.dataloading.j)
                 com.oplus.gallery.photo_page.viewmodel.dataloading.j.f kotlinx.coroutines.flow.MutableStateFlow)
                 call: com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$diffedFocusOlineVideoFilterFlow$2$invoke$$inlined$filter$1.<init>(kotlinx.coroutines.flow.MutableStateFlow):void type: CONSTRUCTOR)
                 in method: com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$diffedFocusOlineVideoFilterFlow$2.invoke():kotlinx.coroutines.flow.Flow<? extends com.oplus.aiunit.vision.jj5>, file: classes8.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$diffedFocusOlineVideoFilterFlow$2$invoke$$inlined$filter$1, state: NOT_LOADED
                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:343)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                	... 15 more
                */
            /*
                this = this;
                com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel r1 = com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel.this
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r1 = r1.c
                com.oplus.gallery.photo_page.viewmodel.dataloading.j r1 = r1.H()
                kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> r1 = r1.f
                com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$diffedFocusOlineVideoFilterFlow$2$invoke$$inlined$filter$1 r0 = new com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$diffedFocusOlineVideoFilterFlow$2$invoke$$inlined$filter$1
                r0.<init>(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$diffedFocusOlineVideoFilterFlow$2.invoke():kotlinx.coroutines.flow.Flow");
        }
    });
    public final bsg C = new bsg(this);

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/playbackcontrol/PhotoPlaybackViewModel$PlaybackUiStyle;", "", "(Ljava/lang/String;I)V", "THUMB_LINE", "THUMBNAIL_SEEKBAR", "DEFAULT_SEEKBAR", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class PlaybackUiStyle extends Enum<PlaybackUiStyle> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PlaybackUiStyle[] $VALUES;
        public static final PlaybackUiStyle THUMB_LINE = new PlaybackUiStyle("THUMB_LINE", 0);
        public static final PlaybackUiStyle THUMBNAIL_SEEKBAR = new PlaybackUiStyle("THUMBNAIL_SEEKBAR", 1);
        public static final PlaybackUiStyle DEFAULT_SEEKBAR = new PlaybackUiStyle("DEFAULT_SEEKBAR", 2);

        private static final /* synthetic */ PlaybackUiStyle[] $values() {
            return new PlaybackUiStyle[]{THUMB_LINE, THUMBNAIL_SEEKBAR, DEFAULT_SEEKBAR};
        }

        static {
            PlaybackUiStyle[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PlaybackUiStyle(String str, int i) {
        }

        public static EnumEntries<PlaybackUiStyle> getEntries() {
            return $ENTRIES;
        }

        public static PlaybackUiStyle valueOf(String str) {
            return (PlaybackUiStyle) Enum.valueOf(PlaybackUiStyle.class, str);
        }

        public static PlaybackUiStyle[] values() {
            return (PlaybackUiStyle[]) $VALUES.clone();
        }
    }

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a implements AVController.c {

        /* renamed from: a  reason: collision with root package name */
        public final PhotoViewModel f14642a;
        public Function4<? super AVController, ? super Integer, ? super Integer, ? super String, Unit> b;

        /* compiled from: PhotoPlaybackViewModel.kt */
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public /* synthetic */ class C0897a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14643a;

            static {
                int[] iArr = new int[AVController.PlaybackState.values().length];
                try {
                    iArr[AVController.PlaybackState.COMPLETED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f14643a = iArr;
            }
        }

        /* compiled from: PhotoPlaybackViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function1<ExtraMap, Unit> {
            final /* synthetic */ String $details;
            final /* synthetic */ int $extra;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i, String str) {
                super(1);
                this.$extra = i;
                this.$details = str;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ExtraMap extraMap) {
                invoke(extraMap);
                return Unit.INSTANCE;
            }

            public final void invoke(ExtraMap extraMap) {
                Intrinsics.checkNotNullParameter(extraMap, "$this$trackPlayBackEvent");
                extraMap.putString("extra", AVPlayer.b.b(this.$extra));
                extraMap.putString("details", this.$details);
            }
        }

        public a(PhotoViewModel photoViewModel) {
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            this.f14642a = photoViewModel;
        }

        @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
        public final void a(AVController aVController, int i, int i2, String str) {
            Intrinsics.checkNotNullParameter(aVController, "avController");
            Intrinsics.checkNotNullParameter(str, "details");
            Function4<? super AVController, ? super Integer, ? super Integer, ? super String, Unit> function4 = this.b;
            if (function4 != null) {
                function4.invoke(aVController, Integer.valueOf(i), Integer.valueOf(i2), str);
            }
        }

        @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
        public final void b(AVController aVController, AVController.PlaybackState playbackState) {
            Intrinsics.checkNotNullParameter(aVController, "avController");
            Intrinsics.checkNotNullParameter(playbackState, "state");
            if (C0897a.f14643a[playbackState.ordinal()] == 1) {
                PhotoViewModel photoViewModel = this.f14642a;
                if (photoViewModel.U().n.getValue() != PlaybackUiStyle.THUMB_LINE) {
                    aVController.a(0, AVController.SeekType.NORMAL);
                }
                ppa.a(photoViewModel.a0(), aVController.hashCode(), null, "ACTION_FINISH", "normal_complete", null, null, 50);
            }
        }

        @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
        public final void c(AVController aVController, int i, int i2, String str) {
            Intrinsics.checkNotNullParameter(aVController, "avController");
            Intrinsics.checkNotNullParameter(str, "details");
            PhotoViewModel photoViewModel = this.f14642a;
            if (i == -16777214) {
                ppa.a(photoViewModel.a0(), aVController.hashCode(), null, "ACTION_RENDER", null, null, null, 58);
            } else if (i == 30001 || i == 30002) {
                photoViewModel.U().m.postValue(Integer.valueOf(i));
            }
            ppa.a(photoViewModel.a0(), aVController.hashCode(), null, "ACTION_INFO", AVPlayer.b.b(i), null, new b(i2, str), 18);
        }
    }

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $forceMuteWhenInit;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$forceMuteWhenInit = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[init audioVolumeManager] forceMuteWhenInit=" + this.$forceMuteWhenInit;
        }
    }

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[launchUpdatePlaybackInfoTask] task replaced, drop";
        }
    }

    /* compiled from: PhotoPlaybackViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$launchUpdatePlaybackInfoTask$2", f = "PhotoPlaybackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<Runnable> $task;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.ObjectRef<Runnable> objectRef, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$task = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.$task, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$task.element.run();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[launchUpdatePlaybackInfoTask] task exists, skip";
        }
    }

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyScreenStateChanged] hardwareAbility not found!";
        }
    }

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ vsg $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(vsg vsg) {
            super(0);
            this.$this_apply = vsg;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            vsg vsg = this.$this_apply;
            synchronized (vsg) {
                long currentTimeMillis = System.currentTimeMillis();
                for (com.oplus.gallery.photo_page.widget.seekbar.b bVar : CollectionsKt.toSet(vsg.b)) {
                    bVar.release();
                }
                if (!vsg.b.isEmpty()) {
                    kg8.K("PhotoPlaybackViewModel", "[releaseAll] sliceRetrieverSet is not empty, need clear it!", null);
                    vsg.b.clear();
                }
                kg8.e("PhotoPlaybackViewModel", "[releaseAll] costTime = " + (System.currentTimeMillis() - currentTimeMillis) + " ms", null);
            }
        }
    }

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Long $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Long l) {
            super(0);
            this.$position = l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[recordPosition] position=" + this.$position;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoPlaybackViewModel(PhotoViewModel photoViewModel, w2h w2h, iwh iwh, CoroutineScope coroutineScope) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(w2h, "mediaItemGetter");
        Intrinsics.checkNotNullParameter(iwh, "workerSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "queueWorkScope");
        this.c = photoViewModel;
        this.d = w2h;
        this.e = iwh;
        this.f = coroutineScope;
        Boolean bool = Boolean.FALSE;
        this.i = new MutableLiveData<>(bool);
        this.j = new MutableLiveData<>(bool);
        this.l = new MutableLiveData<>(bool);
        a aVar = new a(photoViewModel);
        aVar.b = new Function4<AVController, Integer, Integer, String, Unit>(this) { // from class: com.oplus.aiunit.vision.trg
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(AVController aVController, Integer num, Integer num2, String str) {
                invoke(aVController, num.intValue(), num2.intValue(), str);
                return Unit.INSTANCE;
            }

            /* JADX WARNING: Removed duplicated region for block: B:14:0x0061  */
            /* JADX WARNING: Removed duplicated region for block: B:15:0x0067  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void invoke(com.oplus.gallery.standard_lib.codec.player.AVController r3, int r4, int r5, java.lang.String r6) {
                /*
                    r2 = this;
                    java.lang.String r0 = "p0"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    java.lang.String r0 = "p3"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.Object r2 = r2.receiver
                    com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel r2 = (com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel) r2
                    r2.getClass()
                    com.oplus.aiunit.vision.org r6 = new com.oplus.aiunit.vision.org
                    r6.<init>(r4, r5)
                    java.lang.String r4 = "PhotoPlaybackViewModel"
                    r0 = 2
                    com.oplus.aiunit.vision.kg8.i(r4, r6, r0)
                    java.lang.String r6 = "<this>"
                    com.oplus.aiunit.vision.npg r1 = r2.D
                    switch(r5) {
                        case 21000: goto L_0x0088;
                        case 300000: goto L_0x0027;
                        case 301000: goto L_0x0027;
                        case 302000: goto L_0x0027;
                        case 313000: goto L_0x0088;
                        case 315000: goto L_0x0088;
                        default: goto L_0x0025;
                    }
                L_0x0025:
                    goto L_0x009c
                L_0x0027:
                    com.oplus.aiunit.vision.nia r5 = r1.e
                    int r5 = r5.g()
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r6)
                    int r3 = r3.hashCode()
                    if (r5 == r3) goto L_0x003c
                    com.oplus.aiunit.vision.dsg r2 = com.oplus.aiunit.vision.dsg.INSTANCE
                    com.oplus.aiunit.vision.kg8.i(r4, r2, r0)
                    goto L_0x009c
                L_0x003c:
                    com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r3 = r2.c
                    com.oplus.gallery.photo_page.viewmodel.dataloading.j r3 = r3.H()
                    com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r3 = com.oplus.aiunit.vision.e7j.f(r3)
                    r5 = 1
                    if (r3 == 0) goto L_0x005e
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r6)
                    com.oplus.gallery.foundation.util.collections.ExtraMap r3 = r3.k
                    java.lang.String r6 = "codecType"
                    java.lang.String r1 = ""
                    java.lang.String r3 = r3.getString(r6, r1)
                    boolean r3 = com.oplus.aiunit.vision.t0d.g(r3)
                    if (r3 != r5) goto L_0x005e
                    r3 = r5
                    goto L_0x005f
                L_0x005e:
                    r3 = 0
                L_0x005f:
                    if (r3 != 0) goto L_0x0067
                    com.oplus.aiunit.vision.esg r2 = com.oplus.aiunit.vision.esg.INSTANCE
                    com.oplus.aiunit.vision.kg8.i(r4, r2, r0)
                    goto L_0x009c
                L_0x0067:
                    int r3 = r2.p
                    int r3 = r3 + r5
                    r2.p = r3
                    r5 = 5
                    if (r3 <= r5) goto L_0x0078
                    com.oplus.aiunit.vision.fsg r3 = new com.oplus.aiunit.vision.fsg
                    r3.<init>(r2)
                    com.oplus.aiunit.vision.kg8.i(r4, r3, r0)
                    goto L_0x009c
                L_0x0078:
                    com.oplus.aiunit.vision.gsg r3 = new com.oplus.aiunit.vision.gsg
                    r3.<init>(r2)
                    com.oplus.aiunit.vision.kg8.i(r4, r3, r0)
                    com.oplus.gallery.foundation.util.lifecycle.SingleLiveEvent<java.lang.Boolean> r2 = r2.o
                    java.lang.Boolean r3 = java.lang.Boolean.TRUE
                    com.oplus.aiunit.vision.bd2.f(r2, r3)
                    goto L_0x009c
                L_0x0088:
                    com.oplus.aiunit.vision.nia r2 = r1.e
                    int r2 = r2.g()
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r6)
                    int r3 = r3.hashCode()
                    if (r2 != r3) goto L_0x009c
                    com.oplus.aiunit.vision.hsg r2 = com.oplus.aiunit.vision.hsg.INSTANCE
                    com.oplus.aiunit.vision.fw4.c(r2)
                L_0x009c:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.trg.invoke(com.oplus.gallery.standard_lib.codec.player.AVController, int, int, java.lang.String):void");
            }
        };
        this.D = new npg(new urg(this), aVar, new vrg(this), new wrg(this), new xrg(this), new yrg(this));
        this.E = StateFlowKt.MutableStateFlow(bool);
    }

    public static void j(PhotoPlaybackViewModel photoPlaybackViewModel, FragmentActivity fragmentActivity, Function0 function0, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        PhotoInputArgumentsViewModel.DataSource.DataSet dataSet;
        MediaSourceState mediaSourceState;
        boolean z4 = true;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        qch value = photoPlaybackViewModel.h.getValue();
        if (value == null || (mediaSourceState = value.m) == null || !mediaSourceState.isNotReady()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 || (z && photoPlaybackViewModel.c.O().n())) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            PhotoViewModel photoViewModel = photoPlaybackViewModel.c;
            PhotoItemViewData f2 = e7j.f(photoViewModel.H());
            if (f2 == null) {
                if (function0 != null) {
                    function0.invoke();
                }
                kg8.K("PhotoPlaybackViewModel", "downloadVideoFiles->photoItemViewData is null ", null);
                return;
            }
            qlc invoke = photoPlaybackViewModel.d.invoke(f2);
            if (invoke == null) {
                if (function0 != null) {
                    function0.invoke();
                }
                kg8.K("PhotoPlaybackViewModel", "downloadVideoFiles->mediaItem is null ", null);
                return;
            }
            PhotoInputArgumentsViewModel.DataSource value2 = photoViewModel.J().f.getValue();
            if (value2 != null) {
                dataSet = value2.l;
            } else {
                dataSet = null;
            }
            if (dataSet != PhotoInputArgumentsViewModel.DataSource.DataSet.SHARED_ALBUM) {
                z4 = false;
            }
            if (z4) {
                nug Y = photoViewModel.Y();
                Y.getClass();
                Intrinsics.checkNotNullParameter(invoke, "mediaItem");
                if (invoke instanceof nik) {
                    Set of = SetsKt.setOf(((nik) invoke).b);
                    Intrinsics.checkNotNullParameter(of, "selected");
                    vtg vtg = Y.h;
                    vtg.getClass();
                    Intrinsics.checkNotNullParameter(of, "selected");
                    vtg.h = false;
                    Job unused = BuildersKt__Builders_commonKt.launch$default(vtg.c, Dispatchers.getIO(), null, new ztg(of, false, vtg, null), 2, null);
                } else {
                    kg8.K("PhotoSharedMediaViewModel", "there is no startDownloadSharedOriginFiles because argument mediaItem should is SharedMediaItem ", null);
                }
                if (function0 != null) {
                    function0.invoke();
                }
            } else if (fragmentActivity == null) {
                if (function0 != null) {
                    function0.invoke();
                }
                kg8.K("PhotoPlaybackViewModel", "downloadCloudVideoFiles but activity is null", null);
            } else {
                photoViewModel.D().i(fragmentActivity, FileProcessScene.DOWNLOAD_ORIGIN_SCENE_PLAY_VIDEO, new prg(function0, photoPlaybackViewModel));
            }
        } else {
            if (function0 != null) {
                function0.invoke();
            }
            photoPlaybackViewModel.y();
        }
    }

    @UiThread
    public final void A(double d2) {
        npg npg = this.D;
        long duration = npg.e.getDuration();
        double b2 = RangesKt.b(d2);
        if (duration > 1800000 && !r()) {
            b2 = tgc.y(b2, 3, RoundingMode.FLOOR);
        }
        npg.e.a((long) (b2 * ((double) duration)), null);
    }

    public final boolean B() {
        Boolean bool;
        PhotoInputArgumentsViewModel.c value = this.c.J().n.getValue();
        if (value == null || (bool = value.f) == null) {
            return zbn.b();
        }
        return bool.booleanValue();
    }

    public final void C() {
        PlaybackUiStyle playbackUiStyle;
        if (r()) {
            playbackUiStyle = PlaybackUiStyle.THUMB_LINE;
        } else {
            playbackUiStyle = PlaybackUiStyle.DEFAULT_SEEKBAR;
        }
        MutableLiveData<PlaybackUiStyle> mutableLiveData = this.n;
        if (mutableLiveData.getValue() != playbackUiStyle) {
            mutableLiveData.postValue(playbackUiStyle);
        }
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void b() {
        C();
        boolean z = !r();
        npg npg = this.D;
        npg.b.j = z;
        npg.f7701a.j = z;
        this.s.postValue(this.t);
        this.k.postValue(Boolean.valueOf(B()));
        PhotoViewModel photoViewModel = this.c;
        photoViewModel.P().h().e.observeForever(new Object(new isg(this)) { // from class: com.oplus.aiunit.vision.wsg

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function1 f11840a;

            {
                Intrinsics.checkNotNullParameter(r2, "function");
                this.f11840a = r2;
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                    return false;
                }
                return Intrinsics.areEqual(this.f11840a, ((FunctionAdapter) obj).getFunctionDelegate());
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return this.f11840a;
            }

            public final int hashCode() {
                return this.f11840a.hashCode();
            }

            @Override // androidx.lifecycle.Observer
            public final /* synthetic */ void onChanged(Object obj) {
                this.f11840a.invoke(obj);
            }
        });
        photoViewModel.P().h().g.observeForever(new Object(new jsg(this)) { // from class: com.oplus.aiunit.vision.wsg

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function1 f11840a;

            {
                Intrinsics.checkNotNullParameter(r2, "function");
                this.f11840a = r2;
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                    return false;
                }
                return Intrinsics.areEqual(this.f11840a, ((FunctionAdapter) obj).getFunctionDelegate());
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return this.f11840a;
            }

            public final int hashCode() {
                return this.f11840a.hashCode();
            }

            @Override // androidx.lifecycle.Observer
            public final /* synthetic */ void onChanged(Object obj) {
                this.f11840a.invoke(obj);
            }
        });
        photoViewModel.J().f.observeForever(new Object(new ksg(this)) { // from class: com.oplus.aiunit.vision.wsg

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function1 f11840a;

            {
                Intrinsics.checkNotNullParameter(r2, "function");
                this.f11840a = r2;
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                    return false;
                }
                return Intrinsics.areEqual(this.f11840a, ((FunctionAdapter) obj).getFunctionDelegate());
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return this.f11840a;
            }

            public final int hashCode() {
                return this.f11840a.hashCode();
            }

            @Override // androidx.lifecycle.Observer
            public final /* synthetic */ void onChanged(Object obj) {
                this.f11840a.invoke(obj);
            }
        });
        photoViewModel.J().n.observeForever(new Object(new lsg(this)) { // from class: com.oplus.aiunit.vision.wsg

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function1 f11840a;

            {
                Intrinsics.checkNotNullParameter(r2, "function");
                this.f11840a = r2;
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                    return false;
                }
                return Intrinsics.areEqual(this.f11840a, ((FunctionAdapter) obj).getFunctionDelegate());
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return this.f11840a;
            }

            public final int hashCode() {
                return this.f11840a.hashCode();
            }

            @Override // androidx.lifecycle.Observer
            public final /* synthetic */ void onChanged(Object obj) {
                this.f11840a.invoke(obj);
            }
        });
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new osg(this, null), 2, null);
        photoViewModel.S().T.observeForever(new Object(new psg(this)) { // from class: com.oplus.aiunit.vision.wsg

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function1 f11840a;

            {
                Intrinsics.checkNotNullParameter(r2, "function");
                this.f11840a = r2;
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                    return false;
                }
                return Intrinsics.areEqual(this.f11840a, ((FunctionAdapter) obj).getFunctionDelegate());
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return this.f11840a;
            }

            public final int hashCode() {
                return this.f11840a.hashCode();
            }

            @Override // androidx.lifecycle.Observer
            public final /* synthetic */ void onChanged(Object obj) {
                this.f11840a.invoke(obj);
            }
        });
        this.h.observeForever(new Object(new qsg(this)) { // from class: com.oplus.aiunit.vision.wsg

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function1 f11840a;

            {
                Intrinsics.checkNotNullParameter(r2, "function");
                this.f11840a = r2;
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                    return false;
                }
                return Intrinsics.areEqual(this.f11840a, ((FunctionAdapter) obj).getFunctionDelegate());
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return this.f11840a;
            }

            public final int hashCode() {
                return this.f11840a.hashCode();
            }

            @Override // androidx.lifecycle.Observer
            public final /* synthetic */ void onChanged(Object obj) {
                this.f11840a.invoke(obj);
            }
        });
        photoViewModel.S().t.observeForever(new Object(new rsg(this)) { // from class: com.oplus.aiunit.vision.wsg

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function1 f11840a;

            {
                Intrinsics.checkNotNullParameter(r2, "function");
                this.f11840a = r2;
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                    return false;
                }
                return Intrinsics.areEqual(this.f11840a, ((FunctionAdapter) obj).getFunctionDelegate());
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return this.f11840a;
            }

            public final int hashCode() {
                return this.f11840a.hashCode();
            }

            @Override // androidx.lifecycle.Observer
            public final /* synthetic */ void onChanged(Object obj) {
                this.f11840a.invoke(obj);
            }
        });
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new usg(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void d() {
        super.d();
        h(null);
    }

    @MainThread
    public final void h(AVController aVController) {
        PlaybackControlType playbackControlType = PlaybackControlType.LOCAL_PLAYBACK;
        npg npg = this.D;
        npg.getClass();
        Intrinsics.checkNotNullParameter(playbackControlType, "playbackControlType");
        npg.a(playbackControlType).k(aVController);
        u();
        this.c.a0().d.c.d = null;
    }

    public final void i() {
        nia nia = this.D.e;
        if (nia.f()) {
            kg8.e("PhotoPlaybackViewModel", "[doScheduleRefreshPlaybackInfo] not schedule when player Seeking", null);
        } else if (nia.h()) {
            kg8.e("PhotoPlaybackViewModel", "[doScheduleRefreshPlaybackInfo] not schedule, not a valid player", null);
        } else {
            Choreographer choreographer = this.z;
            krg krg = this.A;
            choreographer.removeFrameCallback(krg);
            choreographer.postFrameCallback(krg);
        }
    }

    public final IAudioVolumeController m() {
        v3a volume;
        pba pba = (pba) this.g.getValue();
        if (pba == null || (volume = pba.getVolume()) == null) {
            return null;
        }
        IAudioVolumeController L3 = volume.L3("photo_page_audio_controller");
        if (L3 != null) {
            return L3;
        }
        boolean b2 = zbn.b();
        com.oplus.gallery.framework.abilities.hardware.audio.a b1 = volume.b1("photo_page_audio_controller", b2);
        kg8.i("PhotoPlaybackViewModel", new b(b2), 2);
        return b1;
    }

    public final MediaSourceState n() {
        qlc invoke;
        boolean z;
        MediaSourceState mediaSourceState;
        boolean z2;
        PhotoItemViewData f2 = e7j.f(this.c.H());
        if (!(f2 == null || (invoke = this.d.invoke(f2)) == null)) {
            Intrinsics.checkNotNullParameter(invoke, "<this>");
            if (invoke instanceof nik) {
                z = ((nik) invoke).h0();
            } else {
                if (invoke instanceof lxb) {
                    lxb lxb = (lxb) invoke;
                    if (lxb.w() == null) {
                        z2 = false;
                    } else {
                        z2 = new tt7(lxb.w()).e();
                    }
                    if (!z2 && !vlc.s(invoke)) {
                        z = false;
                    }
                }
                z = true;
            }
            if (z) {
                mediaSourceState = MediaSourceState.READY;
            } else {
                mediaSourceState = MediaSourceState.NOT_READY;
            }
            if (mediaSourceState != null) {
                return mediaSourceState;
            }
        }
        return MediaSourceState.UNKNOWN;
    }

    public final boolean o() {
        com.oplus.gallery.photo_page.viewmodel.pagemanagement.a value = this.c.S().T.getValue();
        if (value != null) {
            return value.a(a.o.b);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onCreate() {
        C();
        boolean z = !r();
        npg npg = this.D;
        npg.b.j = z;
        npg.f7701a.j = z;
        bq4.j("video_auto_play", this.u);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        h(null);
        bq4.k("video_auto_play", this.u);
        pba pba = (pba) this.g.getValue();
        if (pba != null) {
            pba.close();
        }
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onStart() {
        vsg vsg = this.t;
        synchronized (vsg) {
            vsg.f11400a = true;
        }
        IAudioVolumeController m = m();
        if (m != null) {
            m.h(this.C);
            m.k();
        }
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onStop() {
        vsg vsg = this.t;
        synchronized (vsg) {
            vsg.f11400a = false;
        }
        qi8.b("PhotoPlaybackViewModel.onPause.releaseAll", new g(vsg));
        IAudioVolumeController m = m();
        if (m != null) {
            m.e(this.C);
            m.i();
        }
    }

    public final boolean p() {
        AVController.LoadingState loadingState;
        qch value = this.h.getValue();
        if (value != null) {
            loadingState = value.p;
        } else {
            loadingState = null;
        }
        if (loadingState == AVController.LoadingState.LOADED) {
            return true;
        }
        return false;
    }

    public final boolean q() {
        qch value = this.h.getValue();
        if (value == null || !value.g) {
            return false;
        }
        return true;
    }

    public final boolean r() {
        PhotoInputArgumentsViewModel.c value = this.c.J().n.getValue();
        if (value == null || !value.v) {
            return false;
        }
        return true;
    }

    public final boolean t() {
        if (this.D.e.h()) {
            return false;
        }
        PhotoViewModel photoViewModel = this.c;
        Boolean value = photoViewModel.P().h().e.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool) || Intrinsics.areEqual(photoViewModel.P().h().f.getValue(), bool)) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.concurrent.atomic.AtomicReference<java.lang.Runnable> */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object, com.oplus.aiunit.vision.aqi] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u() {
        /*
            r11 = this;
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            com.oplus.aiunit.vision.aqi r1 = new com.oplus.aiunit.vision.aqi
            r2 = 2
            r1.<init>(r2, r11, r0)
            r0.element = r1
            java.util.concurrent.atomic.AtomicReference<java.lang.Runnable> r3 = r11.x
            r4 = 0
            boolean r1 = r3.compareAndSet(r4, r1)
            if (r1 == 0) goto L_0x003c
            boolean r1 = r11.o()
            if (r1 == 0) goto L_0x002d
            boolean r1 = r11.w
            if (r1 == 0) goto L_0x002d
            java.util.concurrent.atomic.AtomicReference<java.lang.Runnable> r1 = r11.x
            T r0 = r0.element
            r1.compareAndSet(r0, r4)
            androidx.lifecycle.MutableLiveData<com.oplus.aiunit.vision.qch> r11 = r11.h
            com.oplus.aiunit.vision.bd2.f(r11, r4)
            return
        L_0x002d:
            kotlinx.coroutines.CoroutineScope r5 = r11.f
            r6 = 0
            r7 = 0
            com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$d r8 = new com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$d
            r8.<init>(r0, r4)
            r9 = 3
            r10 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
            goto L_0x0043
        L_0x003c:
            java.lang.String r11 = "PhotoPlaybackViewModel"
            com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$e r0 = com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel.e.INSTANCE
            com.oplus.aiunit.vision.kg8.i(r11, r0, r2)
        L_0x0043:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel.u():void");
    }

    public final void v(Window window, boolean z) {
        Unit unit;
        com.oplus.gallery.framework.abilities.hardware.f v5;
        Intrinsics.checkNotNullParameter(window, "currentWindow");
        pba pba = (pba) this.g.getValue();
        if (pba == null || (v5 = pba.v5()) == null) {
            unit = null;
        } else {
            v5.q(window, z);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.P("PhotoPlaybackViewModel", null, f.INSTANCE, 2);
        }
    }

    @UiThread
    public final void w() {
        npg npg = this.D;
        npg.e.j(PlaybackState.PAUSED, PlaybackRequest.PAUSE);
        ppa.a(this.c.a0(), npg.e.g(), null, "ACTION_PAUSE", null, null, null, 58);
    }

    @UiThread
    public final void x(FragmentActivity fragmentActivity) {
        j(this, fragmentActivity, null, 4);
    }

    public final void y() {
        String str;
        npg npg = this.D;
        npg.e.j(PlaybackState.PLAYING, PlaybackRequest.PLAY);
        PhotoViewModel photoViewModel = this.c;
        ppa.a(photoViewModel.a0(), npg.e.g(), null, "ACTION_PLAY", null, null, null, 58);
        h2h a0 = photoViewModel.a0();
        int g2 = npg.e.g();
        if (npg.e.d()) {
            str = "ACTION_MUTE";
        } else {
            str = "ACTION_UNMUTE";
        }
        ppa.a(a0, g2, null, str, null, null, null, 58);
    }

    @MainThread
    public final void z(Long l) {
        kg8.i("PhotoPlaybackViewModel", new h(l), 2);
        PlaybackControlType playbackControlType = PlaybackControlType.LOCAL_PLAYBACK;
        npg npg = this.D;
        npg.getClass();
        Intrinsics.checkNotNullParameter(playbackControlType, "playbackControlType");
        npg.a(playbackControlType).n(l);
    }
}
