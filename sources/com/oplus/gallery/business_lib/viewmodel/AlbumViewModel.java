package com.oplus.gallery.business_lib.viewmodel;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.core.math.MathUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.an0;
import com.oplus.aiunit.vision.av2;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.cia;
import com.oplus.aiunit.vision.cn0;
import com.oplus.aiunit.vision.d3f;
import com.oplus.aiunit.vision.dh0;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.dn0;
import com.oplus.aiunit.vision.ee0;
import com.oplus.aiunit.vision.ew4;
import com.oplus.aiunit.vision.ew7;
import com.oplus.aiunit.vision.fbe;
import com.oplus.aiunit.vision.fk0;
import com.oplus.aiunit.vision.foa;
import com.oplus.aiunit.vision.fu1;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.gtj;
import com.oplus.aiunit.vision.h5l;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.obb;
import com.oplus.aiunit.vision.pxa;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.rxi;
import com.oplus.aiunit.vision.shc;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.sxi;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.txi;
import com.oplus.aiunit.vision.ug2;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.vh0;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.ym0;
import com.oplus.aiunit.vision.yv8;
import com.oplus.aiunit.vision.zm0;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.framework.abilities.album.FullSyncFrom;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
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
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AlbumViewModel.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0001\nB\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/business_lib/viewmodel/AlbumViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/ListViewModel;", "Lcom/oplus/aiunit/vision/qlc;", "Lcom/oplus/aiunit/vision/vbb;", "Lcom/oplus/aiunit/vision/ee0;", "Lcom/oplus/aiunit/vision/cia;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "ThumbReuseType", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAlbumViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumViewModel.kt\ncom/oplus/gallery/business_lib/viewmodel/AlbumViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1007:1\n1#2:1008\n29#3:1009\n29#3:1011\n29#3:1019\n81#4:1010\n81#4:1012\n81#4:1020\n13309#5,2:1013\n1549#6:1015\n1620#6,3:1016\n*S KotlinDebug\n*F\n+ 1 AlbumViewModel.kt\ncom/oplus/gallery/business_lib/viewmodel/AlbumViewModel\n*L\n293#1:1009\n335#1:1011\n880#1:1019\n293#1:1010\n335#1:1012\n880#1:1020\n781#1:1013,2\n861#1:1015\n861#1:1016,3\n*E\n"})
/* loaded from: classes8.dex */
public class AlbumViewModel extends ListViewModel<qlc, vbb> implements ee0, cia {
    public static final /* synthetic */ int t = 0;
    public final MutableLiveData<Integer> f;
    public final MutableLiveData g;
    public final MutableLiveData<AlbumViewData> k;
    public final MutableLiveData l;
    public final sue m;
    public com.oplus.gallery.framework.abilities.data.model.a<qlc> n;
    public boolean s;

    /* renamed from: a  reason: collision with root package name */
    public final MutableLiveData<Pair<Boolean, Integer>> f13727a = new MutableLiveData<>();
    public ThumbReuseType b = ThumbReuseType.REUSE_BY_ID;
    public final String c = "AlbumDetail";
    public final Lazy d = LazyKt.lazy(q.INSTANCE);
    public final Lazy e = LazyKt.lazy(b0.INSTANCE);
    public final Lazy h = LazyKt.lazy(new v(this));
    public final ReentrantLock i = new ReentrantLock(true);
    public fu1<qlc, vbb> j = new fu1<>(new vbb[180], new obb[1000], -1, -1, 64, 128, 77, new vei(-1, -1), new vei(-1, -1), new vei(-1, -1), -1);
    public final HashSet<fue> o = new HashSet<>();
    public final MutableLiveData<Boolean> p = new MutableLiveData<>();
    public final Lazy q = LazyKt.lazy(new p(this));
    public final Lazy r = LazyKt.lazy(b.INSTANCE);

    /* compiled from: AlbumViewModel.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/business_lib/viewmodel/AlbumViewModel$ThumbReuseType;", "", "(Ljava/lang/String;I)V", "REUSE_BY_POSITION", "REUSE_BY_ID", "NOT_REUSE", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class ThumbReuseType extends Enum<ThumbReuseType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ThumbReuseType[] $VALUES;
        public static final ThumbReuseType REUSE_BY_POSITION = new ThumbReuseType("REUSE_BY_POSITION", 0);
        public static final ThumbReuseType REUSE_BY_ID = new ThumbReuseType("REUSE_BY_ID", 1);
        public static final ThumbReuseType NOT_REUSE = new ThumbReuseType("NOT_REUSE", 2);

        private static final /* synthetic */ ThumbReuseType[] $values() {
            return new ThumbReuseType[]{REUSE_BY_POSITION, REUSE_BY_ID, NOT_REUSE};
        }

        static {
            ThumbReuseType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ThumbReuseType(String str, int i) {
        }

        public static EnumEntries<ThumbReuseType> getEntries() {
            return $ENTRIES;
        }

        public static ThumbReuseType valueOf(String str) {
            return (ThumbReuseType) Enum.valueOf(ThumbReuseType.class, str);
        }

        public static ThumbReuseType[] values() {
            return (ThumbReuseType[]) $VALUES.clone();
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13728a;

        static {
            int[] iArr = new int[ThumbReuseType.values().length];
            try {
                iArr[ThumbReuseType.REUSE_BY_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ThumbReuseType.REUSE_BY_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ThumbReuseType.NOT_REUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13728a = iArr;
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a0 extends Lambda implements Function0<String> {
        final /* synthetic */ Bundle $modelBundle;
        final /* synthetic */ uln $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(uln uln, Bundle bundle) {
            super(0);
            this.$viewData = uln;
            this.$modelBundle = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setViewData, viewData: " + this.$viewData + " modelBundle:" + this.$modelBundle;
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<MutableLiveData<Boolean>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final MutableLiveData<Boolean> invoke() {
            return new MutableLiveData<>();
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b0 extends Lambda implements Function0<a> {
        public static final b0 INSTANCE = new b0();

        /* compiled from: AlbumViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends xsl {

            /* renamed from: a  reason: collision with root package name */
            public final String f13729a = "NormalAlbumDetailLoad";
            public final String b = "DetailLoad";
            public final boolean c = true;

            @Override // com.oplus.aiunit.vision.xsl
            public final <T> int c(T t) {
                return 0;
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final <T> String e(T t) {
                String str;
                boolean z;
                if (t instanceof String) {
                    str = (String) t;
                } else {
                    str = null;
                }
                String str2 = this.f13729a;
                if (str == null) {
                    return str2;
                }
                if (str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return str2;
                }
                int clamp = MathUtils.clamp(StringsKt__StringsKt.lastIndexOf$default(str, "/", 0, false, 6, (Object) null) + 1, 0, str.length() - 1);
                StringBuilder sb = new StringBuilder();
                String substring = str.substring(clamp);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                sb.append(substring);
                sb.append(this.b);
                return sb.toString();
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final boolean f() {
                return this.c;
            }
        }

        public b0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildViewDataIfNeed invalid index: " + this.$index;
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c0 extends Lambda implements Function0<String> {
        public static final c0 INSTANCE = new c0();

        public c0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "unselectItem, item can not select or item is not selected";
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;
        final /* synthetic */ AlbumViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, AlbumViewModel albumViewModel) {
            super(0);
            this.$index = i;
            this.this$0 = albumViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildViewDataIfNeed index isn't in active range, index: " + this.$index + ", active" + this.this$0.getReloadInfo().j;
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildViewDataIfNeed mediaItem is null, index: " + this.$index;
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;
        final /* synthetic */ vbb $oldViewData;
        final /* synthetic */ vbb $viewData;
        final /* synthetic */ int $viewDataIndex;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i, int i2, vbb vbb, vbb vbb2) {
            super(0);
            this.$index = i;
            this.$viewDataIndex = i2;
            this.$viewData = vbb;
            this.$oldViewData = vbb2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildViewDataIfNeed index: " + this.$index + ", viewDataIndex: " + this.$viewDataIndex + ", new: " + this.$viewData + ", old: " + this.$oldViewData;
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $firstTotalCount;
        final /* synthetic */ String $fromLogTag;
        final /* synthetic */ AlbumViewData $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(AlbumViewData albumViewData, int i, String str) {
            super(0);
            this.$it = albumViewData;
            this.$firstTotalCount = i;
            this.$fromLogTag = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkAlbumSetSync: count:" + this.$it.getTotalCount() + "->" + this.$firstTotalCount + "} " + this.$it.getTitle() + ' ' + this.$fromLogTag;
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h extends vh0 {
        public final String t;
        public final AlbumViewModel u;
        public final String v;
        public final /* synthetic */ AlbumViewModel w;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(AlbumViewModel albumViewModel, com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar, String str, fu1<qlc, vbb> fu1, boolean z, int i) {
            super(aVar, fu1, z, albumViewModel, i);
            this.w = albumViewModel;
            this.t = albumViewModel.getTaskConfigStrategy().e(aVar.getModelType());
            this.u = albumViewModel;
            this.v = str;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String a() {
            return this.v;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final yca e() {
            return this.u;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String getName() {
            return this.t;
        }

        @Override // com.oplus.aiunit.vision.vh0
        public final vbb x(int i, qlc qlc) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            return this.w.D(i, qlc);
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ int $selectionDataId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i) {
            super(0);
            this.$selectionDataId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onEnterSelectionMode, create sessionId " + this.$selectionDataId;
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ AlbumViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(AlbumViewModel albumViewModel) {
            super(0);
            this.this$0 = albumViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            AlbumViewModel albumViewModel = this.this$0;
            int i = AlbumViewModel.t;
            albumViewModel.isSelectionMode().postValue(Boolean.TRUE);
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<Unit> {
        final /* synthetic */ AlbumViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(AlbumViewModel albumViewModel) {
            super(0);
            this.this$0 = albumViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            AlbumViewModel albumViewModel = this.this$0;
            int i = AlbumViewModel.t;
            albumViewModel.isSelectionMode().postValue(Boolean.FALSE);
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "freeViewDataIfNeed invalid index: " + this.$index;
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ int $viewDataIndex;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(int i) {
            super(0);
            this.$viewDataIndex = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "freeViewDataIfNeed invalid viewDataIndex: " + this.$viewDataIndex;
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getPathFromActiveViewData, position:" + this.$position;
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ AlbumViewModel $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(AlbumViewModel albumViewModel, int i) {
            super(0);
            this.$this_run = albumViewModel;
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getPathFromActiveViewData activeVD.size:");
            sb.append(this.$this_run.getReloadInfo().b.length);
            sb.append(",pos:");
            sb.append(this.$position);
            sb.append(",activeSize:");
            return kj1.a(sb, this.$this_run.getReloadInfo().n, ' ');
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<MutableLiveData<Boolean>> {
        final /* synthetic */ AlbumViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(AlbumViewModel albumViewModel) {
            super(0);
            this.this$0 = albumViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final MutableLiveData<Boolean> invoke() {
            AlbumViewModel albumViewModel = this.this$0;
            int i = AlbumViewModel.t;
            return (MutableLiveData) albumViewModel.r.getValue();
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<Set<? extends String>> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            return SetsKt.setOf((Object[]) new String[]{"Photo", "AlbumSetTab", "SelectionAlbumSet"});
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<String> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSlidingSelectEnd";
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ fue $path;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(fue fue) {
            super(0);
            this.$path = fue;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSlidingSelectRangeChanged, selectionChangedRecord is contains:" + this.$path;
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isTargetSelected;
        final /* synthetic */ boolean $success;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(boolean z, boolean z2) {
            super(0);
            this.$isTargetSelected = z;
            this.$success = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onSlidingSelectRangeChanged, ");
            StringBuilder sb2 = this.$isTargetSelected ? new StringBuilder("selectItem ") : new StringBuilder("unselectItem ");
            sb2.append(this.$success);
            sb.append(sb2.toString());
            return sb.toString();
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $needToggle;
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(int i, boolean z) {
            super(0);
            this.$position = i;
            this.$needToggle = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSlidingSelectStart, position:" + this.$position + " needToggle:" + this.$needToggle;
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class v extends Lambda implements Function0<d3f> {
        final /* synthetic */ AlbumViewModel this$0;

        /* compiled from: AlbumViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<List<? extends dh0>> {
            final /* synthetic */ AlbumViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AlbumViewModel albumViewModel) {
                super(0);
                this.this$0 = albumViewModel;
            }

            /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.dh0>' to match base method */
            @Override // kotlin.jvm.functions.Function0
            public final List<? extends dh0> invoke() {
                com.oplus.gallery.framework.abilities.data.model.a<qlc> model = this.this$0.getModel();
                return CollectionsKt.listOf(model instanceof dh0 ? (dh0) model : null);
            }
        }

        /* compiled from: AlbumViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ AlbumViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(AlbumViewModel albumViewModel) {
                super(0);
                this.this$0 = albumViewModel;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                AlbumViewModel albumViewModel = this.this$0;
                int i = AlbumViewModel.t;
                com.oplus.gallery.framework.abilities.data.model.a<qlc> model = albumViewModel.getModel();
                if (model != null) {
                    model.forceDirty();
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(albumViewModel), Dispatchers.getIO(), null, new bn0(albumViewModel, null), 2, null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(AlbumViewModel albumViewModel) {
            super(0);
            this.this$0 = albumViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final d3f invoke() {
            return new d3f(new a(this.this$0), new b(this.this$0));
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class w extends Lambda implements Function0<String> {
        final /* synthetic */ int $layoutPosition;
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(int i, qlc qlc) {
            super(0);
            this.$layoutPosition = i;
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "prepareThumbnail, index: " + this.$layoutPosition + ", mediaItem: " + this.$mediaItem;
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class x extends Lambda implements Function1<ax1, Unit> {
        final /* synthetic */ AlbumViewModel $this_run;
        final /* synthetic */ vbb $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(AlbumViewModel albumViewModel, vbb vbb) {
            super(1);
            this.$this_run = albumViewModel;
            this.$viewData = vbb;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ax1 ax1) {
            invoke(ax1);
            return Unit.INSTANCE;
        }

        public final void invoke(ax1 ax1) {
            Intrinsics.checkNotNullParameter(ax1, "it");
            AlbumViewModel albumViewModel = this.$this_run;
            int i = AlbumViewModel.t;
            albumViewModel.getThumbTaskManager().a(this.$viewData.getPosition(), ax1);
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class y extends Lambda implements Function0<Unit> {
        final /* synthetic */ AlbumViewModel this$0;

        /* compiled from: AlbumViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.AlbumViewModel$refreshSelectedShow$1$1", f = "AlbumViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AlbumViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AlbumViewModel albumViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = albumViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    AlbumViewModel albumViewModel = this.this$0;
                    int i = AlbumViewModel.t;
                    hbe<fue> onSelectionListener = albumViewModel.getOnSelectionListener();
                    if (onSelectionListener != null) {
                        fbe.a.a(onSelectionListener, null, null, 3);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(AlbumViewModel albumViewModel) {
            super(0);
            this.this$0 = albumViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, tfj.i(Dispatchers.INSTANCE), null, new a(this.this$0, null), 2, null);
        }
    }

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class z extends Lambda implements Function0<String> {
        public static final z INSTANCE = new z();

        public z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "selectItem, item is already selected";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.f = mutableLiveData;
        this.g = mutableLiveData;
        MutableLiveData<AlbumViewData> mutableLiveData2 = new MutableLiveData<>();
        this.k = mutableLiveData2;
        this.l = mutableLiveData2;
        sue sue = new sue();
        sue.m(gtj.b("/Local/AllPicture"));
        this.m = sue;
    }

    public static void C(AlbumViewData albumViewData, int i2, String str) {
        boolean z2;
        Intrinsics.checkNotNullParameter(str, "fromLogTag");
        if (albumViewData != null) {
            if (i2 <= -1 || albumViewData.getTotalCount() <= 0 || albumViewData.getTotalCount() == i2) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                albumViewData = null;
            }
            if (albumViewData != null) {
                kg8.c("AlbumViewModel", 3, new g(albumViewData, i2, str));
                fk0 fk0 = fk0.f4173a;
                FullSyncFrom fullSyncFrom = FullSyncFrom.FROM_ALBUM;
                fk0.getClass();
                fk0.l(fullSyncFrom);
            }
        }
    }

    private final Bitmap F(fue fue) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        qlc qlc;
        sxi b2;
        pxa a2;
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(dka.class);
        } else {
            autoCloseable = null;
        }
        dka dka = (dka) autoCloseable;
        if (dka == null) {
            return null;
        }
        MediaObject g2 = j45.g(fue);
        if (g2 instanceof qlc) {
            qlc = (qlc) g2;
        } else {
            qlc = null;
        }
        if (qlc == null || (b2 = txi.b(qlc)) == null || (a2 = dka.a.a(dka, b2, new rxi(StyleData.getInt$default(getStyle(StyleType.TYPE_RECT_THUMB_STYLE), StyleData.KEY_THUMB_SIZE_TYPE, 0, 2, null), 0, 0, null, null, null, 62), null, 12)) == null) {
            return null;
        }
        return (Bitmap) a2.f8733a;
    }

    private static Bitmap U(Bitmap bitmap, qlc qlc) {
        Bitmap bitmap2;
        if (qlc == null) {
            bitmap2 = null;
        } else if (vlc.g(qlc) % 360 != 0) {
            bitmap2 = w52.C(bitmap, qlc.K(), false);
        } else {
            bitmap2 = bitmap;
        }
        if (bitmap2 == null) {
            return bitmap;
        }
        return bitmap2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0142  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.aiunit.vision.vbb D(int r22, com.oplus.aiunit.vision.qlc r23) {
        /*
        // Method dump skipped, instructions count: 403
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.viewmodel.AlbumViewModel.D(int, com.oplus.aiunit.vision.qlc):com.oplus.aiunit.vision.vbb");
    }

    public final int E() {
        dh0 dh0;
        wmc mediaSet;
        com.oplus.gallery.framework.abilities.data.model.a<qlc> model = getModel();
        if (model instanceof dh0) {
            dh0 = (dh0) model;
        } else {
            dh0 = null;
        }
        if (dh0 == null || (mediaSet = dh0.getMediaSet()) == null) {
            return 0;
        }
        return mediaSet.K();
    }

    public final fue H() {
        List<qlc> list;
        qlc qlc;
        fue fue;
        com.oplus.gallery.framework.abilities.data.model.a<qlc> model = getModel();
        if (model == null || (list = model.getCoverItems()) == null) {
            list = CollectionsKt.emptyList();
        }
        if (!(!list.isEmpty())) {
            list = null;
        }
        if (list == null || (qlc = list.get(0)) == null) {
            return null;
        }
        if (qlc.G() == 3) {
            fue = t1l.N1.c(qlc.z());
        } else {
            fue = t1l.M1.c(qlc.z());
        }
        return fue;
    }

    public final int I(String str) {
        fue fue;
        qlc qlc;
        Intrinsics.checkNotNullParameter(str, "path");
        obb<qlc>[] obbArr = getReloadInfo().c;
        int i2 = -1;
        for (obb<qlc> obb : obbArr) {
            if (obb == null || (qlc = obb.b) == null) {
                fue = null;
            } else {
                fue = qlc.b;
            }
            if (Intrinsics.areEqual(str, String.valueOf(fue))) {
                if (obb != null) {
                    i2 = obb.f7968a;
                } else {
                    i2 = -1;
                }
            }
        }
        return i2;
    }

    public final String J() {
        dh0 dh0;
        com.oplus.gallery.framework.abilities.data.model.a<qlc> model = getModel();
        fue fue = null;
        if (model instanceof dh0) {
            dh0 = (dh0) model;
        } else {
            dh0 = null;
        }
        if (dh0 != null) {
            fue = dh0.e();
        }
        return String.valueOf(fue);
    }

    public final fue K(int i2) {
        String id;
        if (i2 < 0) {
            kg8.c(getTag(), 3, new n(i2));
            return null;
        }
        vbb vbb = getReloadInfo().b[i2 % getReloadInfo().n];
        if (vbb != null && (id = vbb.getId()) != null) {
            return fue.b(id);
        }
        kg8.c(getTag(), 3, new o(this, i2));
        return null;
    }

    public final boolean L() {
        yv8 yv8;
        com.oplus.gallery.framework.abilities.data.model.a<qlc> model = getModel();
        shc shc = null;
        if (model instanceof yv8) {
            yv8 = (yv8) model;
        } else {
            yv8 = null;
        }
        if (yv8 != null) {
            wmc mediaSet = yv8.getMediaSet();
            if (mediaSet instanceof shc) {
                shc = (shc) mediaSet;
            }
            if (shc != null) {
                return shc.s0();
            }
        }
        return false;
    }

    public final boolean M() {
        return !((d3f) this.h.getValue()).i().isEmpty();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00ad, code lost:
        if (r2 < 2) goto L_0x00af;
     */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList N(int r15) {
        /*
        // Method dump skipped, instructions count: 360
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.viewmodel.AlbumViewModel.N(int):java.util.ArrayList");
    }

    /* renamed from: O */
    public void onLoadingFinished(vbb[] vbbArr, Integer num) {
        int i2;
        Bundle bundle;
        boolean z2;
        super.onLoadingFinished(vbbArr, num);
        com.oplus.gallery.framework.abilities.data.model.a<qlc> model = getModel();
        if (model != null) {
            Bundle specifiedCount = model.getSpecifiedCount();
            MutableLiveData<AlbumViewData> mutableLiveData = this.k;
            AlbumViewData value = mutableLiveData.getValue();
            if (value != null) {
                bundle = value.getSpecifiedCount();
            } else {
                bundle = null;
            }
            Intrinsics.checkNotNullParameter(specifiedCount, "<this>");
            if (specifiedCount == bundle || (bundle != null && Intrinsics.areEqual(specifiedCount.keySet(), bundle.keySet()) && specifiedCount.keySet().stream().allMatch(new h5l(new ug2(specifiedCount, bundle), 2)))) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                mutableLiveData.postValue(new AlbumViewData("", 0, "", true, 0, 0, null, null, null, null, model.getSpecifiedCount(), null, 0, 7104, null));
            }
        }
        MutableLiveData<Integer> mutableLiveData2 = this.f;
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = -1;
        }
        mutableLiveData2.postValue(Integer.valueOf(i2));
    }

    /* renamed from: P */
    public void prepareThumbnail(vbb vbb, int i2, Drawable drawable) {
        qlc qlc;
        com.oplus.gallery.basebiz.task.a aVar;
        Intrinsics.checkNotNullParameter(vbb, "viewData");
        if (vbb.d == null) {
            obb<qlc> obb = getReloadInfo().c[i2 % getReloadInfo().m];
            com.oplus.gallery.basebiz.task.a aVar2 = null;
            if (obb != null) {
                qlc = obb.b;
            } else {
                qlc = null;
            }
            if (bi8.g()) {
                kg8.c(getTag(), 3, new w(i2, qlc));
            }
            StyleData style = getStyle(StyleType.TYPE_RECT_THUMB_STYLE);
            Intrinsics.checkNotNullParameter(vbb, "viewData");
            Intrinsics.checkNotNullParameter(style, "thumbStyle");
            if (qlc != null) {
                aVar = getThumbnailDispatcher().l(qlc, style);
            } else {
                aVar = null;
            }
            if (aVar != null) {
                aVar.g = drawable;
                x xVar = new x(this, vbb);
                Intrinsics.checkNotNullParameter(xVar, "<set-?>");
                aVar.i = xVar;
                aVar2 = aVar;
            }
            vbb.d = aVar2;
            Unit unit = Unit.INSTANCE;
        }
        com.oplus.gallery.basebiz.task.a aVar3 = vbb.d;
        if (aVar3 != null) {
            getThumbTaskManager().a(vbb.getPosition(), aVar3);
        }
    }

    public final void S() {
        ew4.e(this, tfj.b(Dispatchers.INSTANCE), new dn0(this, new y(this)));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
        if (r2.refreshCover(true) == true) goto L_0x001f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void T() {
        /*
            r2 = this;
            kotlin.Lazy r0 = r2.r
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            com.oplus.gallery.framework.abilities.data.model.a r2 = r2.getModel()
            boolean r1 = r2 instanceof com.oplus.aiunit.vision.yv8
            if (r1 == 0) goto L_0x0013
            com.oplus.aiunit.vision.yv8 r2 = (com.oplus.aiunit.vision.yv8) r2
            goto L_0x0014
        L_0x0013:
            r2 = 0
        L_0x0014:
            if (r2 == 0) goto L_0x001e
            r1 = 1
            boolean r2 = r2.refreshCover(r1)
            if (r2 != r1) goto L_0x001e
            goto L_0x001f
        L_0x001e:
            r1 = 0
        L_0x001f:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            r0.postValue(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.viewmodel.AlbumViewModel.T():void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$h */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final boolean buildViewDataIfNeed(int i2) {
        vei vei;
        String str;
        String str2;
        com.oplus.gallery.basebiz.task.a aVar;
        com.oplus.gallery.basebiz.task.a aVar2;
        boolean z2 = false;
        if (i2 <= -1) {
            if (bi8.g()) {
                kg8.c(getTag(), 3, new c(i2));
            }
            return false;
        }
        if (isResumed() || !getReleaseInvisibleViewDataWhenPause()) {
            vei = getReloadInfo().j;
        } else {
            vei = getReloadInfo().i;
        }
        if (!vei.b(i2)) {
            if (bi8.g()) {
                kg8.c(getTag(), 3, new d(i2, this));
            }
            freeViewDataIfNeed(i2);
            return false;
        }
        qlc cacheData = getCacheData(i2);
        if (cacheData == null) {
            if (bi8.g()) {
                kg8.c(getTag(), 3, new e(i2));
            }
            freeViewDataIfNeed(i2);
            return false;
        }
        vbb D = D(i2, cacheData);
        int i3 = i2 % getReloadInfo().n;
        vbb vbb = getReloadInfo().b[i3];
        String id = D.getId();
        Drawable drawable = null;
        if (vbb != null) {
            str = vbb.getId();
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(id, str)) {
            if (D.f11177a == vbb.f11177a) {
                return false;
            }
        }
        if (!D.needUpdateUI(vbb)) {
            if (vbb != null) {
                vbb.b(D);
            }
            return false;
        }
        if (bi8.g()) {
            kg8.c(getTag(), 3, new f(i2, i3, D, vbb));
        }
        if (vbb != null) {
            vbb.getPosition();
            foa.a.a(getThumbTaskManager(), i2, null, 2);
        }
        int i4 = a.f13728a[this.b.ordinal()];
        if (i4 == 1) {
            if (vbb != null) {
                str2 = vbb.getId();
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, D.getId())) {
                com.oplus.gallery.basebiz.task.a aVar3 = vbb.d;
                if (aVar3 != null) {
                    drawable = aVar3.d();
                }
            } else if (!(vbb == null || (aVar = vbb.d) == null)) {
                drawable = aVar.g;
            }
        } else if (i4 == 2) {
            if (vbb != null && vbb.getPosition() == D.getPosition()) {
                z2 = true;
            }
            if (z2) {
                com.oplus.gallery.basebiz.task.a aVar4 = vbb.d;
                if (aVar4 != null) {
                    drawable = aVar4.d();
                }
            } else if (!(vbb == null || (aVar2 = vbb.d) == null)) {
                drawable = aVar2.g;
            }
        } else if (i4 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        ReentrantLock reentrantLock = this.i;
        reentrantLock.lock();
        try {
            prepareThumbnail(D, i2, drawable);
            Unit unit = Unit.INSTANCE;
            getReloadInfo().b[i3] = D;
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public BaseReloadTask<qlc, vbb> createReloadTask(com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar, fu1<qlc, vbb> fu1, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(fu1, "reloadInfo");
        h hVar = new h(this, aVar, str, fu1, z2, getSpanCount());
        hVar.b = getTaskConfigStrategy().d(this, null);
        return hVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, com.oplus.gallery.standard_lib.graphics.StyleData] */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final ax1 createThumbnailTask(qlc qlc, vbb vbb, StyleData styleData) {
        qlc qlc2 = qlc;
        Intrinsics.checkNotNullParameter(vbb, "viewData");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        if (qlc2 != null) {
            return getThumbnailDispatcher().l(qlc2, styleData);
        }
        return null;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public final int enterSelectionMode() {
        int enterSelectionMode = super.enterSelectionMode();
        kg8.c(getTag(), 3, new i(enterSelectionMode));
        isSelectionMode().postValue(Boolean.TRUE);
        return enterSelectionMode;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public final void exitSelectionMode() {
        super.exitSelectionMode();
        ew4.e(this, tfj.b(Dispatchers.INSTANCE), new dn0(this, new k(this)));
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void freeViewDataIfNeed(int i2) {
        if (i2 > -1) {
            int i3 = i2 % getReloadInfo().n;
            vbb vbb = getReloadInfo().b[i3];
            if (vbb == null) {
                if (bi8.g()) {
                    kg8.c(getTag(), 3, new ym0(i2));
                }
                i3 = -1;
            } else {
                if (bi8.g()) {
                    kg8.c(getTag(), 3, new zm0(i2, vbb, i3, this));
                }
                com.oplus.gallery.basebiz.task.a aVar = vbb.d;
                if (aVar != null) {
                    aVar.a();
                    foa.a.a(getThumbTaskManager(), vbb.getPosition(), null, 2);
                }
                fw4.f(this, getReloadTask(Dispatchers.INSTANCE), new an0(vbb));
            }
            if (i3 > -1) {
                getReloadInfo().b[i3] = null;
            } else if (bi8.g()) {
                kg8.c(getTag(), 3, new m(i3));
            }
        } else if (bi8.g()) {
            kg8.c(getTag(), 3, new l(i2));
        }
    }

    @Override // com.oplus.aiunit.vision.yca
    public String getId() {
        return this.c;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final SelectLimitType getItemSelectLimitType(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        return getSelectionModel().o(fue);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.yca
    public final Set<String> getLinkages() {
        return (Set) this.d.getValue();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final com.oplus.gallery.framework.abilities.data.model.a<qlc> getModel() {
        return this.n;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public fu1<qlc, vbb> getReloadInfo() {
        return this.j;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public int getSelectedItemCount() {
        return sla.a.b(getSelectionModel(), getReloadInfo().l, false, 2);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public sla<fue> getSelectionModel() {
        return this.m;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public String getTag() {
        return "AlbumViewModel";
    }

    @Override // com.oplus.aiunit.vision.yca
    public final xsl getTaskConfigStrategy() {
        return (xsl) this.e.getValue();
    }

    @Override // com.oplus.aiunit.vision.cia
    public final void h(LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "filterSelects");
        ((d3f) this.h.getValue()).h(linkedHashMap);
    }

    @Override // com.oplus.aiunit.vision.cia
    public final Map<DataFilterType$DataFilterProperty, Set<Integer>> i() {
        return ((d3f) this.h.getValue()).i();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public final boolean isItemSelected(int i2) {
        fue K = K(i2);
        if (K == null) {
            return false;
        }
        return getSelectionModel().i(K);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final boolean isLimitFirstLoadRangeEnabled() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onDestroy() {
        GalleryApplication galleryApplication;
        Object obj;
        super.onDestroy();
        Context applicationContext = getContext().getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(g5a.class);
        } else {
            obj = th;
        }
        g5a g5a = (g5a) obj;
        if (g5a != null) {
            try {
                g5a.g W0 = g5a.W0();
                if (W0 != null) {
                    W0.d(getUniqueInstanceId());
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(g5a, th2);
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.hbe
    public void onSelectItemChange(int i2, boolean z2) {
        ExtraMap extraMap;
        vbb vbb = getReloadInfo().b[i2 % getReloadInfo().n];
        if (!(vbb == null || (extraMap = vbb.e) == null)) {
            extraMap.putBoolean("isSelected", z2);
        }
        hbe<fue> onSelectionListener = getOnSelectionListener();
        if (onSelectionListener != null) {
            onSelectionListener.onSelectItemChange(i2, z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public void onSetDataModel() {
        GalleryApplication galleryApplication;
        Object obj;
        super.onSetDataModel();
        com.oplus.gallery.framework.abilities.data.model.a<qlc> model = getModel();
        if (model != null) {
            Context applicationContext = getContext().getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(g5a.class);
            } else {
                obj = th;
            }
            g5a g5a = (g5a) obj;
            if (g5a != null) {
                try {
                    g5a.g W0 = g5a.W0();
                    if (W0 != null) {
                        W0.d(getUniqueInstanceId());
                        W0.b(getUniqueInstanceId(), new av2(new WeakReference(model), null, null, null, false, 30));
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(g5a, th2);
                    }
                }
            }
        }
        if (this.s) {
            ((d3f) this.h.getValue()).a();
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void onSlidingSelectEnd() {
        this.o.clear();
        kg8.c(getTag(), 3, r.INSTANCE);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0061, code lost:
        if (r4 == false) goto L_0x0063;
     */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onSlidingSelectRangeChanged(int r8, int r9, int r10, boolean r11) {
        /*
            r7 = this;
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            int r1 = java.lang.Integer.min(r8, r9)
            int r9 = java.lang.Integer.max(r8, r9)
            r0.<init>(r1, r9)
            kotlin.ranges.IntRange r9 = new kotlin.ranges.IntRange
            int r1 = java.lang.Integer.min(r8, r10)
            int r8 = java.lang.Integer.max(r8, r10)
            r9.<init>(r1, r8)
            kotlin.ranges.IntRange r8 = new kotlin.ranges.IntRange
            int r10 = r0.getFirst()
            int r1 = r9.getFirst()
            int r10 = java.lang.Integer.min(r10, r1)
            int r1 = r0.getLast()
            int r2 = r9.getLast()
            int r1 = java.lang.Integer.max(r1, r2)
            r8.<init>(r10, r1)
            int r10 = r8.getFirst()
            int r8 = r8.getLast()
            if (r10 > r8) goto L_0x00a7
        L_0x0041:
            int r1 = r0.getFirst()
            int r2 = r0.getLast()
            r3 = 1
            r4 = 0
            if (r10 > r2) goto L_0x0051
            if (r1 > r10) goto L_0x0051
            r1 = r3
            goto L_0x0052
        L_0x0051:
            r1 = r4
        L_0x0052:
            if (r1 == 0) goto L_0x0063
            int r1 = r9.getFirst()
            int r2 = r9.getLast()
            if (r10 > r2) goto L_0x0061
            if (r1 > r10) goto L_0x0061
            r4 = r3
        L_0x0061:
            if (r4 != 0) goto L_0x00a2
        L_0x0063:
            com.oplus.aiunit.vision.fue r1 = r7.K(r10)
            if (r1 != 0) goto L_0x006a
            goto L_0x00a2
        L_0x006a:
            java.util.HashSet<com.oplus.aiunit.vision.fue> r2 = r7.o
            boolean r4 = r2.contains(r1)
            r5 = 3
            if (r4 == 0) goto L_0x0086
            java.lang.String r3 = r7.getTag()
            com.oplus.gallery.business_lib.viewmodel.AlbumViewModel$s r4 = new com.oplus.gallery.business_lib.viewmodel.AlbumViewModel$s
            r4.<init>(r1)
            com.oplus.aiunit.vision.kg8.c(r3, r5, r4)
            r2.remove(r1)
            r7.toggleItemSelection(r10)
            goto L_0x00a2
        L_0x0086:
            if (r11 == 0) goto L_0x008d
            boolean r3 = r7.selectItem(r10, r3)
            goto L_0x0091
        L_0x008d:
            boolean r3 = r7.unselectItem(r10, r3)
        L_0x0091:
            java.lang.String r4 = r7.getTag()
            com.oplus.gallery.business_lib.viewmodel.AlbumViewModel$t r6 = new com.oplus.gallery.business_lib.viewmodel.AlbumViewModel$t
            r6.<init>(r11, r3)
            com.oplus.aiunit.vision.kg8.c(r4, r5, r6)
            if (r3 == 0) goto L_0x00a2
            r2.add(r1)
        L_0x00a2:
            if (r10 == r8) goto L_0x00a7
            int r10 = r10 + 1
            goto L_0x0041
        L_0x00a7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.viewmodel.AlbumViewModel.onSlidingSelectRangeChanged(int, int, int, boolean):void");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final boolean onSlidingSelectStart(int i2, boolean z2) {
        kg8.c(getTag(), 3, new u(i2, z2));
        if (z2) {
            return toggleItemSelection(i2);
        }
        return isItemSelected(i2);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onStart() {
        super.onStart();
        y45.f12397a.getClass();
        if (!y45.c) {
            j45.n();
            y45.c = true;
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStop() {
        super.onStop();
        y45.f12397a.getClass();
        if (y45.c) {
            j45.k();
            y45.c = false;
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public final boolean selectItem(int i2, boolean z2) {
        fue K = K(i2);
        if (K == null || !checkItemSelectable(K)) {
            return false;
        }
        if (getSelectionModel().i(K)) {
            kg8.c(getTag(), 3, z.INSTANCE);
            return false;
        }
        getSelectionModel().n(i2, K, z2);
        return true;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final boolean selectItems(Set<Integer> set, boolean z2) {
        Intrinsics.checkNotNullParameter(set, "positions");
        return false;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void setModel(com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar) {
        this.n = aVar;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public void setReloadInfo(fu1<qlc, vbb> fu1) {
        Intrinsics.checkNotNullParameter(fu1, "<set-?>");
        this.j = fu1;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public void setViewData(uln uln, Bundle bundle) {
        boolean z2;
        Intrinsics.checkNotNullParameter(uln, "viewData");
        Intrinsics.checkNotNullParameter(bundle, "modelBundle");
        kg8.c(getTag(), 3, new a0(uln, bundle));
        if (uln.getId().length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            bundle.putString("path_str", uln.getId());
        }
        bundle.putBoolean("is_positive_order", bundle.getBoolean("is_positive_order", isPositiveOrderFromSetting()));
        setDataModel(y45.c(bundle, uln.getModelType()));
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public final boolean toggleItemSelection(int i2) {
        fue K;
        vbb vbb;
        if (i2 < 0 || (K = K(i2)) == null || (vbb = getReloadInfo().b[i2 % getReloadInfo().n]) == null) {
            return false;
        }
        if (ew7.d(vbb) && getSelectionModel().i(K)) {
            getSelectionModel().r(i2, K, true);
            return false;
        } else if (!checkItemSelectable(K)) {
            return true;
        } else {
            getSelectionModel().n(i2, K, true);
            return true;
        }
    }

    @Override // com.oplus.aiunit.vision.ee0
    public final void u(String str) {
        Intrinsics.checkNotNullParameter(str, "coverItemPath");
        Intrinsics.checkNotNullParameter(str, "coverItemPath");
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new cn0(str, this, null), 2, null);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public final boolean unselectItem(int i2, boolean z2) {
        fue K = K(i2);
        if (K == null) {
            return false;
        }
        if (!ew7.d(getReloadInfo().b[i2 % getReloadInfo().n]) || !getSelectionModel().i(K)) {
            kg8.c("AlbumViewModel", 3, c0.INSTANCE);
            return false;
        }
        getSelectionModel().r(i2, K, z2);
        return true;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public final boolean unselectItems(Set<Integer> set, boolean z2) {
        Intrinsics.checkNotNullParameter(set, "position");
        return false;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void onSelectionChange(fue fue, NotifyState notifyState) {
        Object obj;
        Intrinsics.checkNotNullParameter(notifyState, "state");
        if (fue == null) {
            S();
            return;
        }
        if (!isResumed()) {
            Object[] objArr = getReloadInfo().b;
            int length = objArr.length;
            int i2 = 0;
            while (true) {
                obj = null;
                if (i2 >= length) {
                    break;
                }
                Object obj2 = objArr[i2];
                vbb vbb = (vbb) obj2;
                if (vbb != null) {
                    obj = vbb.getId();
                }
                if (Intrinsics.areEqual(obj, fue.toString())) {
                    obj = obj2;
                    break;
                }
                i2++;
            }
            vbb vbb2 = (vbb) obj;
            if (vbb2 != null) {
                vbb2.e.putBoolean("isSelected", getSelectionModel().i(fue));
            }
        }
        hbe<fue> onSelectionListener = getOnSelectionListener();
        if (onSelectionListener != null) {
            onSelectionListener.onSelectionChange(fue, notifyState);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void enterSelectionMode(int i2) {
        super.enterSelectionMode(i2);
        ew4.e(this, tfj.b(Dispatchers.INSTANCE), new dn0(this, new j(this)));
    }
}
