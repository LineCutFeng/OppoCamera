package com.oplus.gallery.photo_page.viewmodel.olive;

import android.os.Bundle;
import androidx.annotation.UiThread;
import androidx.lifecycle.MutableLiveData;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.bhg;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.d3g;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.ehc;
import com.oplus.aiunit.vision.h1e;
import com.oplus.aiunit.vision.h2h;
import com.oplus.aiunit.vision.j1e;
import com.oplus.aiunit.vision.jj5;
import com.oplus.aiunit.vision.jzg;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lhg;
import com.oplus.aiunit.vision.lyg;
import com.oplus.aiunit.vision.mhg;
import com.oplus.aiunit.vision.nhg;
import com.oplus.aiunit.vision.ohg;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.u38;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.vnm;
import com.oplus.aiunit.vision.w5i;
import com.oplus.aiunit.vision.yn;
import com.oplus.aiunit.vision.yod;
import com.oplus.gallery.business.renderer.olive.OLiveState;
import com.oplus.gallery.business.renderer.olive.OLiveStateRequest;
import com.oplus.gallery.business.renderer.olive.OLiveTransitionType;
import com.oplus.gallery.foundation.util.lifecycle.SingleLiveEvent;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.OLiveFileFormat;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.OLiveFileStatus;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.OLivePlayType;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoOliveViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoOliveViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoOliveViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/olive/PhotoOliveViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,1029:1\n1#2:1030\n45#3,4:1031\n45#3,4:1035\n45#3,4:1039\n45#3,4:1043\n*S KotlinDebug\n*F\n+ 1 PhotoOliveViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/olive/PhotoOliveViewModel\n*L\n327#1:1031,4\n331#1:1035,4\n350#1:1039,4\n351#1:1043,4\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoOliveViewModel extends lyg {
    public static final List<String> A = CollectionsKt.listOf((Object[]) new String[]{"TBL_RESAMPLE_EFFECT", "TBL_CUSTOM_EFFECT_TRANSFORM", "TBL_CUSTOM_CROP_EFFECT", "TBL_FOV_EFFECT", "TBL_FRAME_FILL_EFFECT", "TBL_CROP_EFFECT", "TBL_EDGE_EFFECT"});
    public static final List<String> B = CollectionsKt.listOf((Object[]) new String[]{"TBL_CUSTOM_EFFECT_TRANSFORM", "TBL_FRAME_FILL_EFFECT", "TBL_SCALE_EFFECT"});
    public final PhotoViewModel c;
    public final Function1<Integer, qlc> d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData<Boolean> g;
    public final MutableLiveData<Boolean> k;
    public boolean o;
    public boolean u;
    public Pair<Integer, Boolean> v;
    public com.oplus.gallery.business.renderer.olive.b w;
    public final MutableLiveData<OLiveState> h = new MutableLiveData<>();
    public final MutableLiveData<Unit> i = new MutableLiveData<>();
    public final MutableLiveData<Boolean> j = new MutableLiveData<>(Boolean.TRUE);
    public final MutableLiveData<Boolean> l = new MutableLiveData<>(null);
    public final MutableLiveData<Unit> m = new MutableLiveData<>(null);
    public final SingleLiveEvent<Boolean> n = new SingleLiveEvent<>();
    public final MutableLiveData<OliveScrollPlayableState> p = new MutableLiveData<>();
    public final bhg q = new bhg(this);
    public final lhg r = new lhg(this);
    public final Lazy s = LazyKt.lazy(ohg.INSTANCE);
    public final Lazy t = LazyKt.lazy(new mhg(this));
    public final Lazy x = LazyKt.lazy(new a(this));
    public final Lazy y = LazyKt.lazy(nhg.INSTANCE);
    public final jzg z = new jzg(this, 1);

    /* compiled from: PhotoOliveViewModel.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/olive/PhotoOliveViewModel$OLiveLongPressConditions;", "", "(Ljava/lang/String;I)V", "READY", "CASTING", "NOT_SUPPORT", "SUPER_TEXT_CONFLICT", "LNS_CONFLICT", "SLIMMING_FILE", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class OLiveLongPressConditions extends Enum<OLiveLongPressConditions> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ OLiveLongPressConditions[] $VALUES;
        public static final OLiveLongPressConditions READY = new OLiveLongPressConditions("READY", 0);
        public static final OLiveLongPressConditions CASTING = new OLiveLongPressConditions("CASTING", 1);
        public static final OLiveLongPressConditions NOT_SUPPORT = new OLiveLongPressConditions("NOT_SUPPORT", 2);
        public static final OLiveLongPressConditions SUPER_TEXT_CONFLICT = new OLiveLongPressConditions("SUPER_TEXT_CONFLICT", 3);
        public static final OLiveLongPressConditions LNS_CONFLICT = new OLiveLongPressConditions("LNS_CONFLICT", 4);
        public static final OLiveLongPressConditions SLIMMING_FILE = new OLiveLongPressConditions("SLIMMING_FILE", 5);

        private static final /* synthetic */ OLiveLongPressConditions[] $values() {
            return new OLiveLongPressConditions[]{READY, CASTING, NOT_SUPPORT, SUPER_TEXT_CONFLICT, LNS_CONFLICT, SLIMMING_FILE};
        }

        static {
            OLiveLongPressConditions[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private OLiveLongPressConditions(String str, int i) {
        }

        public static EnumEntries<OLiveLongPressConditions> getEntries() {
            return $ENTRIES;
        }

        public static OLiveLongPressConditions valueOf(String str) {
            return (OLiveLongPressConditions) Enum.valueOf(OLiveLongPressConditions.class, str);
        }

        public static OLiveLongPressConditions[] values() {
            return (OLiveLongPressConditions[]) $VALUES.clone();
        }
    }

    /* compiled from: PhotoOliveViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static boolean a(PhotoItemViewData photoItemViewData) {
            if (photoItemViewData == null || !photoItemViewData.k() || (photoItemViewData.f() & NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS) != NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: PhotoOliveViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoItemViewData $newItem;
        final /* synthetic */ PhotoItemViewData $oldItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoItemViewData photoItemViewData, PhotoItemViewData photoItemViewData2) {
            super(0);
            this.$oldItem = photoItemViewData;
            this.$newItem = photoItemViewData2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<isItemChanged> item id is not the same(old=");
            PhotoItemViewData photoItemViewData = this.$oldItem;
            String str = null;
            sb.append(photoItemViewData != null ? photoItemViewData.c : null);
            sb.append(" ,new=");
            PhotoItemViewData photoItemViewData2 = this.$newItem;
            if (photoItemViewData2 != null) {
                str = photoItemViewData2.c;
            }
            return vdo.a(sb, str, "), return true.");
        }
    }

    /* compiled from: PhotoOliveViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoItemViewData $newItem;
        final /* synthetic */ PhotoItemViewData $oldItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PhotoItemViewData photoItemViewData, PhotoItemViewData photoItemViewData2) {
            super(0);
            this.$oldItem = photoItemViewData;
            this.$newItem = photoItemViewData2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<isItemChanged> item id is not the same(old=");
            PhotoItemViewData photoItemViewData = this.$oldItem;
            Long l = null;
            sb.append(photoItemViewData != null ? Long.valueOf(photoItemViewData.f()) : null);
            sb.append(" ,new=");
            PhotoItemViewData photoItemViewData2 = this.$newItem;
            if (photoItemViewData2 != null) {
                l = Long.valueOf(photoItemViewData2.f());
            }
            sb.append(l);
            sb.append("), return true.");
            return sb.toString();
        }
    }

    /* compiled from: PhotoOliveViewModel.kt */
    @SourceDebugExtension({"SMAP\nPhotoOliveViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoOliveViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/olive/PhotoOliveViewModel$isItemChanged$isTagFlagContainsOlive$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1029:1\n1#2:1030\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<Long, Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(1);
        }

        public final Boolean invoke(Long l) {
            boolean z = false;
            if (l != null && (l.longValue() & NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS) == NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: PhotoOliveViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isFromPhotoPagerScroll;
        final /* synthetic */ boolean $isItemChanged;
        final /* synthetic */ boolean $it;
        final /* synthetic */ Integer $newPosition;
        final /* synthetic */ Integer $oldPosition;
        final /* synthetic */ PhotoOliveViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PhotoOliveViewModel photoOliveViewModel, boolean z, Integer num, Integer num2, boolean z2, boolean z3) {
            super(0);
            this.this$0 = photoOliveViewModel;
            this.$isItemChanged = z;
            this.$oldPosition = num;
            this.$newPosition = num2;
            this.$isFromPhotoPagerScroll = z2;
            this.$it = z3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isPhotoSlotChangedFormUserSlide] isOliveSlotPausedBefore = " + this.this$0.u + " isItemChanged=" + this.$isItemChanged + " oldPosition=" + this.$oldPosition + " newPosition=" + this.$newPosition + " isFocusSlotScrollFromPhotoPager=" + this.this$0.v + " isFromPhotoPagerScroll=" + this.$isFromPhotoPagerScroll + " result=" + this.$it;
        }
    }

    /* compiled from: PhotoOliveViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyLongPressHandling]";
        }
    }

    /* compiled from: PhotoOliveViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isManual;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z) {
            super(0);
            this.$isManual = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyWhenManualPlayFocusOLiveFromUser] isManual = " + this.$isManual;
        }
    }

    /* compiled from: PhotoOliveViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel$onBind$1", f = "PhotoOliveViewModel.kt", i = {}, l = {927}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PhotoOliveViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(PhotoOliveViewModel photoOliveViewModel, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = photoOliveViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow<jj5> mutableStateFlow = this.this$0.c.H().f;
                lhg lhg = this.this$0.r;
                this.label = 1;
                if (u38.b(mutableStateFlow, lhg, this) == coroutine_suspended) {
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
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoOliveViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[trackOlivePlayEvent] not support type:" + this.$mediaItem.H() + ", ignore trace event.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoOliveViewModel(PhotoViewModel photoViewModel, d3g d3g) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(d3g, "mediaItemGetter");
        this.c = photoViewModel;
        this.d = d3g;
        Boolean bool = Boolean.FALSE;
        this.e = new MutableLiveData<>(bool);
        this.f = new MutableLiveData<>(bool);
        this.g = new MutableLiveData<>(bool);
        this.k = new MutableLiveData<>(bool);
        this.v = new Pair<>(-1, bool);
    }

    public static boolean o(PhotoItemViewData photoItemViewData) {
        Integer num;
        Integer num2;
        boolean z;
        qlc.c cVar = photoItemViewData.m;
        Boolean bool = null;
        if (cVar != null) {
            num = ((qlc.b) cVar).c("4");
        } else {
            num = null;
        }
        if (num == null) {
            kg8.K("isHdrCover4kVideoLivePhoto.videoWidth", "getOrLog:  is null.", null);
            num = null;
        }
        if (num == null) {
            return false;
        }
        int intValue = num.intValue();
        if (cVar != null) {
            num2 = ((qlc.b) cVar).c(TrackHelper.VALUE_SOURCE_QQ_0);
        } else {
            num2 = null;
        }
        if (num2 == null) {
            kg8.K("isHdrCover4kVideoLivePhoto.videoHeight", "getOrLog:  is null.", null);
            num2 = null;
        }
        if (num2 == null) {
            return false;
        }
        int intValue2 = num2.intValue();
        if (!a.a(photoItemViewData)) {
            return false;
        }
        Bundle bundle = photoItemViewData.l;
        if (bundle != null) {
            bundle.getLong("key_tag_flags");
            if (ehc.i(photoItemViewData.f(), 2097152) || ehc.i(photoItemViewData.f(), 536870912)) {
                z = true;
            } else {
                z = false;
            }
            bool = Boolean.valueOf(z);
        }
        if (!Intrinsics.areEqual(bool, Boolean.TRUE) || Math.max(intValue, intValue2) < 3840) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: com.oplus.gallery.business.renderer.olive.b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00ed  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void w(com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel r10, kotlin.ranges.LongRange r11, boolean r12, java.util.List r13, com.oplus.gallery.standard_lib.codec.player.AVPlayer.VideoPlayType r14, int r15) {
        /*
        // Method dump skipped, instructions count: 297
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel.w(com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel, kotlin.ranges.LongRange, boolean, java.util.List, com.oplus.gallery.standard_lib.codec.player.AVPlayer$VideoPlayType, int):void");
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void b() {
        bd2.g(this.e, Boolean.FALSE);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new h(this, null), 2, null);
        PhotoViewModel photoViewModel = this.c;
        photoViewModel.P().h().e.observeForever(this.q);
        photoViewModel.S().T.observeForever(this.z);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void d() {
        PhotoViewModel photoViewModel = this.c;
        photoViewModel.P().h().e.removeObserver(this.q);
        photoViewModel.S().T.removeObserver(this.z);
        super.d();
    }

    public final boolean h() {
        if (!((Boolean) this.y.getValue()).booleanValue()) {
            kg8.e("PhotoOliveViewModel", "[checkIsSupportOlive] feature = false, unable to support olive. return false", null);
            return false;
        }
        qlc i2 = i();
        if (i2 == null) {
            kg8.K("PhotoOliveViewModel", "<checkIsSupportOlive> currentMediaItem is null, unable to support olive.", null);
            return false;
        } else if (Intrinsics.areEqual(this.c.P().h().e.getValue(), Boolean.TRUE)) {
            kg8.K("PhotoOliveViewModel", "<checkIsSupportOlive> casting, not support olive.", null);
            return false;
        } else if (vlc.r(i2)) {
            return true;
        } else {
            kg8.K("PhotoOliveViewModel", "<checkIsSupportOlive> mediaItem is not a olive photo, skip olive operate.", null);
            return false;
        }
    }

    public final qlc i() {
        return this.d.invoke(Integer.valueOf(j()));
    }

    public final int j() {
        return e7j.g(this.c.H());
    }

    public final boolean m() {
        com.oplus.gallery.business.renderer.olive.b bVar = this.w;
        if (bVar != null) {
            return bVar.b().c();
        }
        return true;
    }

    public final Boolean n() {
        com.oplus.gallery.business.renderer.olive.b bVar;
        if (!Intrinsics.areEqual(this.e.getValue(), Boolean.TRUE) || (bVar = this.w) == null) {
            return null;
        }
        return Boolean.valueOf(bVar.b().d);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        pba pba = (pba) this.t.getValue();
        if (pba != null) {
            pba.close();
        }
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onPause() {
        if (Intrinsics.areEqual(this.e.getValue(), Boolean.TRUE)) {
            this.u = true;
        }
    }

    public final boolean p() {
        boolean z;
        boolean z2;
        com.oplus.gallery.business.renderer.olive.b bVar = this.w;
        if (bVar != null) {
            z = Intrinsics.areEqual(bVar.e(), Boolean.FALSE);
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        qlc i2 = i();
        if (i2 == null || !vlc.n(i2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    public final boolean q(jj5 jj5) {
        PhotoItemViewData photoItemViewData;
        PhotoItemViewData photoItemViewData2;
        String str;
        String str2;
        Long l;
        Long l2 = null;
        if (jj5 != null) {
            photoItemViewData = jj5.b;
        } else {
            photoItemViewData = null;
        }
        if (jj5 != null) {
            photoItemViewData2 = jj5.f5920a;
        } else {
            photoItemViewData2 = null;
        }
        if (photoItemViewData != null) {
            str = photoItemViewData.c;
        } else {
            str = null;
        }
        if (photoItemViewData2 != null) {
            str2 = photoItemViewData2.c;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(str, str2)) {
            if (bi8.I() == 1) {
                kg8.i("PhotoOliveViewModel", new b(photoItemViewData2, photoItemViewData), 2);
            }
            return true;
        }
        d dVar = d.INSTANCE;
        if (photoItemViewData2 != null) {
            l = Long.valueOf(photoItemViewData2.f());
        } else {
            l = null;
        }
        boolean booleanValue = dVar.invoke((d) l).booleanValue();
        if (photoItemViewData != null) {
            l2 = Long.valueOf(photoItemViewData.f());
        }
        if (booleanValue == dVar.invoke((d) l2).booleanValue()) {
            return false;
        }
        if (bi8.I() == 1) {
            kg8.i("PhotoOliveViewModel", new c(photoItemViewData2, photoItemViewData), 2);
        }
        return true;
    }

    public final boolean r() {
        Integer num;
        boolean z;
        PhotoItemViewData photoItemViewData;
        PhotoItemViewData photoItemViewData2;
        jj5 value = this.c.H().f.getValue();
        Integer num2 = null;
        if (value == null || (photoItemViewData2 = value.f5920a) == null) {
            num = null;
        } else {
            num = Integer.valueOf(photoItemViewData2.b);
        }
        if (!(value == null || (photoItemViewData = value.b) == null)) {
            num2 = Integer.valueOf(photoItemViewData.b);
        }
        boolean q = q(value);
        int intValue = this.v.getFirst().intValue();
        boolean z2 = true;
        if (num2 != null && num2.intValue() == intValue && this.v.getSecond().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (num == null || num.intValue() == -1 || Intrinsics.areEqual(num2, num) || !q || this.u || !z) {
            z2 = false;
        }
        kg8.i("PhotoOliveViewModel", new e(this, q, num, num2, z, z2), 2);
        return z2;
    }

    public final void t(boolean z) {
        kg8.i("PhotoOliveViewModel", f.INSTANCE, 2);
        bd2.f(this.f, Boolean.valueOf(z));
    }

    public final void u() {
        boolean z;
        float f2;
        yod yod;
        if (p()) {
            qlc i2 = i();
            boolean z2 = false;
            if (i2 != null) {
                z = i2.X();
            } else {
                z = false;
            }
            PhotoViewModel photoViewModel = this.c;
            if (z) {
                PhotoPageManagementViewModel S = photoViewModel.S();
                String string = photoViewModel.getContext().getString(R$string.photopage_high_resolution_tips_wont_play);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                S.N(string);
                return;
            }
            com.oplus.gallery.business.renderer.olive.b bVar = this.w;
            if (bVar == null || (yod = bVar.b().f13545a.q) == null) {
                f2 = 0.0f;
            } else {
                f2 = yod.getFps();
            }
            if (f2 == 0.0f) {
                z2 = true;
            }
            if (z2) {
                PhotoPageManagementViewModel S2 = photoViewModel.S();
                String string2 = photoViewModel.getContext().getString(R$string.photopage_olive_photo_error_hint_broken);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                S2.N(string2);
                return;
            }
            bd2.f(this.m, Unit.INSTANCE);
        }
    }

    public final void v(boolean z) {
        boolean z2;
        int i2;
        com.oplus.gallery.business.renderer.olive.b bVar;
        kg8.i("PhotoOliveViewModel", new g(z), 2);
        bd2.f(this.g, Boolean.valueOf(z));
        boolean z3 = false;
        if (z && (bVar = this.w) != null) {
            z2 = Intrinsics.areEqual(bVar.e(), Boolean.FALSE);
        } else {
            z2 = false;
        }
        if (z2) {
            qlc i3 = i();
            if (i3 != null && vlc.n(i3)) {
                z3 = true;
            }
            if (z3) {
                i2 = R$string.photopage_high_resolution_tips_decreased_fluency_and_color;
            } else {
                i2 = R$string.photopage_olive_play_tips_decreased_fluency;
            }
            PhotoViewModel photoViewModel = this.c;
            PhotoPageManagementViewModel S = photoViewModel.S();
            String string = photoViewModel.getContext().getString(i2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            S.N(string);
        }
    }

    @UiThread
    public final void x() {
        Integer num;
        StringBuilder sb = new StringBuilder("[stopPlayOLive] focusSlotIndex = ");
        sb.append(j());
        sb.append(", id = ");
        qlc i2 = i();
        if (i2 != null) {
            num = Integer.valueOf(i2.z());
        } else {
            num = null;
        }
        yn.c(sb, num, "PhotoOliveViewModel", null);
        com.oplus.gallery.business.renderer.olive.b bVar = this.w;
        if (bVar != null) {
            OLiveStateRequest oLiveStateRequest = OLiveStateRequest.VIDEO_TO_COVER;
            Lazy<Long> lazy = com.oplus.gallery.business.renderer.olive.b.k;
            bVar.i(oLiveStateRequest, OLiveTransitionType.DEFAULT_ANIMATION, false);
            bVar.a().f13543a.pause();
        }
    }

    public final void y(OLivePlayType oLivePlayType, boolean z) {
        OLiveFileFormat oLiveFileFormat;
        OLiveFileStatus oLiveFileStatus;
        Intrinsics.checkNotNullParameter(oLivePlayType, "playType");
        qlc i2 = i();
        if (i2 == null) {
            kg8.K("PhotoOliveViewModel", "[trackOlivePlayEvent] currentMediaItem is null, unable to track event.", null);
            return;
        }
        if (t0d.k(i2.H())) {
            oLiveFileFormat = OLiveFileFormat.JPEG;
        } else if (t0d.i(i2.H())) {
            oLiveFileFormat = OLiveFileFormat.HEIF;
        } else {
            kg8.P("PhotoOliveViewModel", null, new i(i2), 2);
            return;
        }
        if (vlc.t(i2)) {
            oLiveFileStatus = OLiveFileStatus.LOCAL_FILE;
        } else {
            oLiveFileStatus = OLiveFileStatus.SLIM_FILE;
        }
        h2h a0 = this.c.a0();
        long x = i2.x();
        a0.getClass();
        Intrinsics.checkNotNullParameter(oLiveFileFormat, "fileFormat");
        Intrinsics.checkNotNullParameter(oLiveFileStatus, "fileStatus");
        Intrinsics.checkNotNullParameter(oLivePlayType, "playType");
        w5i w5i = a0.d;
        w5i.getClass();
        Intrinsics.checkNotNullParameter(oLiveFileFormat, "fileFormat");
        Intrinsics.checkNotNullParameter(oLiveFileStatus, "fileStatus");
        Intrinsics.checkNotNullParameter(oLivePlayType, "playType");
        j1e j1e = w5i.e;
        j1e.getClass();
        Intrinsics.checkNotNullParameter(oLiveFileFormat, "fileFormat");
        Intrinsics.checkNotNullParameter(oLiveFileStatus, "fileStatus");
        Intrinsics.checkNotNullParameter(oLivePlayType, "playType");
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new h1e(x, oLiveFileFormat, oLiveFileStatus, oLivePlayType, j1e, z, null), 3, null);
    }
}
