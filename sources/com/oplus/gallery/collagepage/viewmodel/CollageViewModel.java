package com.oplus.gallery.collagepage.viewmodel;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.DataSpace;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.ae4;
import com.oplus.aiunit.vision.aqe;
import com.oplus.aiunit.vision.b71;
import com.oplus.aiunit.vision.b7a;
import com.oplus.aiunit.vision.bi4;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.c71;
import com.oplus.aiunit.vision.cd4;
import com.oplus.aiunit.vision.ci4;
import com.oplus.aiunit.vision.cx3;
import com.oplus.aiunit.vision.d0l;
import com.oplus.aiunit.vision.d81;
import com.oplus.aiunit.vision.djh;
import com.oplus.aiunit.vision.du5;
import com.oplus.aiunit.vision.ea4;
import com.oplus.aiunit.vision.ec4;
import com.oplus.aiunit.vision.ehm;
import com.oplus.aiunit.vision.eih;
import com.oplus.aiunit.vision.fd4;
import com.oplus.aiunit.vision.fg4;
import com.oplus.aiunit.vision.fin;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fwb;
import com.oplus.aiunit.vision.fx3;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.g81;
import com.oplus.aiunit.vision.gf4;
import com.oplus.aiunit.vision.gg4;
import com.oplus.aiunit.vision.gih;
import com.oplus.aiunit.vision.h3b;
import com.oplus.aiunit.vision.h81;
import com.oplus.aiunit.vision.i84;
import com.oplus.aiunit.vision.i94;
import com.oplus.aiunit.vision.j81;
import com.oplus.aiunit.vision.j94;
import com.oplus.aiunit.vision.ji4;
import com.oplus.aiunit.vision.k84;
import com.oplus.aiunit.vision.k94;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ki4;
import com.oplus.aiunit.vision.ku4;
import com.oplus.aiunit.vision.l24;
import com.oplus.aiunit.vision.l71;
import com.oplus.aiunit.vision.lh4;
import com.oplus.aiunit.vision.li4;
import com.oplus.aiunit.vision.m54;
import com.oplus.aiunit.vision.mh4;
import com.oplus.aiunit.vision.mx3;
import com.oplus.aiunit.vision.n24;
import com.oplus.aiunit.vision.n84;
import com.oplus.aiunit.vision.nd4;
import com.oplus.aiunit.vision.nf4;
import com.oplus.aiunit.vision.nh4;
import com.oplus.aiunit.vision.ni4;
import com.oplus.aiunit.vision.o84;
import com.oplus.aiunit.vision.oh4;
import com.oplus.aiunit.vision.oi4;
import com.oplus.aiunit.vision.pb4;
import com.oplus.aiunit.vision.qc4;
import com.oplus.aiunit.vision.qh4;
import com.oplus.aiunit.vision.qi7;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qyc;
import com.oplus.aiunit.vision.r71;
import com.oplus.aiunit.vision.ry3;
import com.oplus.aiunit.vision.s74;
import com.oplus.aiunit.vision.sn1;
import com.oplus.aiunit.vision.szk;
import com.oplus.aiunit.vision.th4;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.toa;
import com.oplus.aiunit.vision.tue;
import com.oplus.aiunit.vision.ty3;
import com.oplus.aiunit.vision.u74;
import com.oplus.aiunit.vision.uoa;
import com.oplus.aiunit.vision.up9;
import com.oplus.aiunit.vision.uu2;
import com.oplus.aiunit.vision.v81;
import com.oplus.aiunit.vision.vg4;
import com.oplus.aiunit.vision.vhh;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.vp9;
import com.oplus.aiunit.vision.vv2;
import com.oplus.aiunit.vision.w07;
import com.oplus.aiunit.vision.wj4;
import com.oplus.aiunit.vision.xf4;
import com.oplus.aiunit.vision.xi7;
import com.oplus.aiunit.vision.z84;
import com.oplus.aiunit.vision.zf4;
import com.oplus.aiunit.vision.zi7;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.basebiz.olive.util.OliveSaveSpec;
import com.oplus.gallery.cobox.components.PlaybackState;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.gallery.cobox.systemdependencies.config.u1;
import com.oplus.gallery.collagepage.cache.TemporaryFileCategory;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel;
import com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel;
import com.oplus.gallery.collagepage.viewmodel.solution.CollageSolutionRatiosViewModel;
import com.oplus.gallery.foundation.codec.extend.HdrTransformDataStruct;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.codec.drawable.LHdrMetadataPack;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CollageViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/collagepage/viewmodel/CollageViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "d", "e", "f", "g", "ExecutingState", "FragmentState", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCollageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel$CoboxSystemLifeEventDispatcher\n+ 5 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,1369:1\n29#2:1370\n81#3:1371\n1259#4:1372\n1260#4,2:1376\n72#5,2:1373\n1#6:1375\n1864#7,3:1378\n1855#7:1381\n288#7,2:1382\n1856#7:1384\n1774#7,4:1385\n29#8:1389\n*S KotlinDebug\n*F\n+ 1 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel\n*L\n220#1:1370\n220#1:1371\n736#1:1372\n736#1:1376,2\n736#1:1373,2\n736#1:1375\n890#1:1378,3\n930#1:1381\n931#1:1382,2\n930#1:1384\n1051#1:1385,4\n1108#1:1389\n*E\n"})
/* loaded from: classes8.dex */
public final class CollageViewModel extends AndroidViewModel {
    public boolean A;
    public final b7a B;
    public final fg4 C;
    public final cx3 D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public boolean H;
    public d0l O;
    public final f P;
    public final s74 k;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f13864a = LazyKt.lazy(new g0(this));
    public final Lazy b = LazyKt.lazy(new i0(this));
    public final Lazy c = LazyKt.lazy(h0.INSTANCE);
    public final Lazy d = LazyKt.lazy(new u(this));
    public final Lazy e = LazyKt.lazy(new q(this));
    public final Lazy f = LazyKt.lazy(new p(this));
    public final Lazy g = LazyKt.lazy(new e0(this));
    public final Lazy h = LazyKt.lazy(new r(this));
    public final Lazy i = LazyKt.lazy(new w(this));
    public final Lazy j = LazyKt.lazy(new v(this));
    public final Lazy l = LazyKt.lazy(new c0(this));
    public final Lazy m = LazyKt.lazy(new l(this));
    public final Lazy n = LazyKt.lazy(new m(this));
    public final Lazy o = LazyKt.lazy(new b0(this));
    public final Lazy p = LazyKt.lazy(new f0(this));
    public final Lazy q = LazyKt.lazy(new d0(this));
    public final Lazy r = LazyKt.lazy(new o(this));
    public final Lazy s = LazyKt.lazy(new k(this));
    public final Lazy t = LazyKt.lazy(new j(this));
    public final Channel<ExecutingState> u = ChannelKt.Channel$default(-1, null, null, 6, null);
    public final MutableStateFlow<FragmentState> v = StateFlowKt.MutableStateFlow(FragmentState.COLLAGE_EDIT);
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    /* compiled from: CollageViewModel.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/collagepage/viewmodel/CollageViewModel$ExecutingState;", "", "(Ljava/lang/String;I)V", "ALIVE", "QUITED", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class ExecutingState extends Enum<ExecutingState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ExecutingState[] $VALUES;
        public static final ExecutingState ALIVE = new ExecutingState("ALIVE", 0);
        public static final ExecutingState QUITED = new ExecutingState("QUITED", 1);

        private static final /* synthetic */ ExecutingState[] $values() {
            return new ExecutingState[]{ALIVE, QUITED};
        }

        static {
            ExecutingState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ExecutingState(String str, int i) {
        }

        public static EnumEntries<ExecutingState> getEntries() {
            return $ENTRIES;
        }

        public static ExecutingState valueOf(String str) {
            return (ExecutingState) Enum.valueOf(ExecutingState.class, str);
        }

        public static ExecutingState[] values() {
            return (ExecutingState[]) $VALUES.clone();
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/collagepage/viewmodel/CollageViewModel$FragmentState;", "", "showStatusBar", "", "previewVisible", "collageMenuVisible", "detailsMenuVisible", "(Ljava/lang/String;IZZZZ)V", "getCollageMenuVisible", "()Z", "getDetailsMenuVisible", "getPreviewVisible", "getShowStatusBar", "COLLAGE_EDIT", "DETAILS_MENU", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class FragmentState extends Enum<FragmentState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FragmentState[] $VALUES;
        public static final FragmentState COLLAGE_EDIT = new FragmentState("COLLAGE_EDIT", 0, false, true, true, false);
        public static final FragmentState DETAILS_MENU = new FragmentState("DETAILS_MENU", 1, false, true, false, true);
        private final boolean collageMenuVisible;
        private final boolean detailsMenuVisible;
        private final boolean previewVisible;
        private final boolean showStatusBar;

        private static final /* synthetic */ FragmentState[] $values() {
            return new FragmentState[]{COLLAGE_EDIT, DETAILS_MENU};
        }

        static {
            FragmentState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private FragmentState(String str, int i, boolean z, boolean z2, boolean z3, boolean z4) {
            this.showStatusBar = z;
            this.previewVisible = z2;
            this.collageMenuVisible = z3;
            this.detailsMenuVisible = z4;
        }

        public static EnumEntries<FragmentState> getEntries() {
            return $ENTRIES;
        }

        public static FragmentState valueOf(String str) {
            return (FragmentState) Enum.valueOf(FragmentState.class, str);
        }

        public static FragmentState[] values() {
            return (FragmentState[]) $VALUES.clone();
        }

        public final boolean getCollageMenuVisible() {
            return this.collageMenuVisible;
        }

        public final boolean getDetailsMenuVisible() {
            return this.detailsMenuVisible;
        }

        public final boolean getPreviewVisible() {
            return this.previewVisible;
        }

        public final boolean getShowStatusBar() {
            return this.showStatusBar;
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<u1, Unit> {
        final /* synthetic */ Application $app;
        final /* synthetic */ CollageViewModel this$0;

        /* compiled from: CollageViewModel.kt */
        @SourceDebugExtension({"SMAP\nCollageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel$1$1\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,1369:1\n29#2:1370\n*S KotlinDebug\n*F\n+ 1 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel$1$1\n*L\n248#1:1370\n*E\n"})
        /* renamed from: com.oplus.gallery.collagepage.viewmodel.CollageViewModel$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0740a extends Lambda implements Function1<u1.g, Unit> {
            public static final C0740a INSTANCE = new C0740a();

            public C0740a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(u1.g gVar) {
                invoke(gVar);
                return Unit.INSTANCE;
            }

            public final void invoke(u1.g gVar) {
                Intrinsics.checkNotNullParameter(gVar, "$this$solutions");
                gVar.b().add(Uri.parse("asset:///collage/resources.xml"));
            }
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function1<u1.b, Unit> {
            final /* synthetic */ Application $app;
            final /* synthetic */ CollageViewModel this$0;

            /* compiled from: CollageViewModel.kt */
            /* renamed from: com.oplus.gallery.collagepage.viewmodel.CollageViewModel$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0741a extends Lambda implements Function1<d0l, Unit> {
                final /* synthetic */ CollageViewModel this$0;

                /* compiled from: CollageViewModel.kt */
                /* renamed from: com.oplus.gallery.collagepage.viewmodel.CollageViewModel$a$b$a$a  reason: collision with other inner class name */
                /* loaded from: classes8.dex */
                public static final class C0742a extends Lambda implements Function0<String> {
                    final /* synthetic */ d0l $solutions;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0742a(d0l d0l) {
                        super(0);
                        this.$solutions = d0l;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[onSolutionsLoaded] solutions has loaded, found " + this.$solutions.getCount() + " solutions";
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0741a(CollageViewModel collageViewModel) {
                    super(1);
                    this.this$0 = collageViewModel;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(d0l d0l) {
                    invoke(d0l);
                    return Unit.INSTANCE;
                }

                public final void invoke(d0l d0l) {
                    Intrinsics.checkNotNullParameter(d0l, "solutions");
                    kg8.i("CollageViewModel", new C0742a(d0l), 2);
                    CollageViewModel collageViewModel = this.this$0;
                    collageViewModel.O = d0l;
                    if (collageViewModel.N().d(d0l, this.this$0.w.size())) {
                        lh4 N = this.this$0.N();
                        N.e(N.b(N.f6764a.M().b.getValue()));
                    }
                }
            }

            /* compiled from: CollageViewModel.kt */
            /* renamed from: com.oplus.gallery.collagepage.viewmodel.CollageViewModel$a$b$b  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public /* synthetic */ class C0743b extends FunctionReferenceImpl implements Function2<Integer, Configs.b, Unit> {
                public C0743b(Object obj) {
                    super(2, obj, CollageViewModel.class, "onPopoutStateChanged", "onPopoutStateChanged(ILcom/oplus/gallery/cobox/systemdependencies/config/Configs$PopoutState;)V", 0);
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, Configs.b bVar) {
                    invoke(num.intValue(), bVar);
                    return Unit.INSTANCE;
                }

                public final void invoke(int i, Configs.b bVar) {
                    Intrinsics.checkNotNullParameter(bVar, "p1");
                    CollageViewModel collageViewModel = (CollageViewModel) this.receiver;
                    collageViewModel.getClass();
                    kg8.c("CollageViewModel", 3, new ji4(i, bVar));
                    c.e<Configs.b> eVar = collageViewModel.D.c.k.j;
                    int count = eVar.getCount();
                    for (int i2 = 0; i2 < count; i2++) {
                        Configs.b bVar2 = eVar.get(i2);
                        Configs.b.f13784a.getClass();
                        if (Intrinsics.areEqual(bVar2, Configs.b.a.b)) {
                            collageViewModel.K().i(i2, false);
                        }
                    }
                    ea4 ea4 = (ea4) collageViewModel.e.getValue();
                    ea4.getClass();
                    Intrinsics.checkNotNullParameter("onPopoutStateChanged", "cause");
                    ea4.a("notifyUpdateFloatMenu-onPopoutStateChanged");
                }
            }

            /* compiled from: CollageViewModel.kt */
            /* loaded from: classes8.dex */
            public static final class c extends Lambda implements Function2<Integer, tii, Unit> {
                final /* synthetic */ CollageViewModel this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public c(CollageViewModel collageViewModel) {
                    super(2);
                    this.this$0 = collageViewModel;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, tii tii) {
                    invoke(num.intValue(), tii);
                    return Unit.INSTANCE;
                }

                public final void invoke(int i, tii tii) {
                    Intrinsics.checkNotNullParameter(tii, "<anonymous parameter 1>");
                    cd4 cd4 = (cd4) this.this$0.o.getValue();
                    MutableStateFlow<cd4.a> mutableStateFlow = cd4.c;
                    if (mutableStateFlow.getValue().b && i == mutableStateFlow.getValue().f2733a) {
                        cd4.a value = mutableStateFlow.getValue();
                        d invoke = cd4.b.invoke(Integer.valueOf(i));
                        int i2 = value.f2733a;
                        Intrinsics.checkNotNullParameter(invoke, "focusBounds");
                        mutableStateFlow.setValue(new cd4.a(i2, value.b, value.c, invoke));
                        kg8.c("CollagePopoutAnimationViewModel", 3, new fd4(cd4));
                    }
                }
            }

            /* compiled from: CollageViewModel.kt */
            /* loaded from: classes8.dex */
            public static final class d extends Lambda implements Function1<ry3, Unit> {
                final /* synthetic */ CollageViewModel this$0;

                /* compiled from: CollageViewModel.kt */
                /* renamed from: com.oplus.gallery.collagepage.viewmodel.CollageViewModel$a$b$d$a  reason: collision with other inner class name */
                /* loaded from: classes8.dex */
                public static final class C0744a extends Lambda implements Function0<String> {
                    final /* synthetic */ ry3 $error;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0744a(ry3 ry3) {
                        super(0);
                        this.$error = ry3;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[onError] " + this.$error.a() + ", uri: " + ((n24) this.$error).f7412a;
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public d(CollageViewModel collageViewModel) {
                    super(1);
                    this.this$0 = collageViewModel;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ry3 ry3) {
                    invoke(ry3);
                    return Unit.INSTANCE;
                }

                public final void invoke(ry3 ry3) {
                    Intrinsics.checkNotNullParameter(ry3, "error");
                    if (ry3 instanceof n24) {
                        CollageViewModel collageViewModel = this.this$0;
                        if (collageViewModel.H) {
                            CollageViewModel.B(collageViewModel);
                            this.this$0.E().c(n84.a(ry3));
                            this.this$0.J().b(n84.a(ry3));
                        } else {
                            collageViewModel.E().b(n84.a(ry3));
                            this.this$0.J().a(n84.a(ry3));
                        }
                        kg8.i("CollageViewModel", new C0744a(ry3), 2);
                    } else if (ry3 instanceof ty3) {
                        this.this$0.E().b(n84.a(ry3));
                        ((z84) this.this$0.f.getValue()).d((ty3) ry3);
                    }
                }
            }

            /* compiled from: CollageViewModel.kt */
            /* loaded from: classes8.dex */
            public static final class e extends Lambda implements Function1<szk, Unit> {
                public static final e INSTANCE = new e();

                /* compiled from: CollageViewModel.kt */
                /* renamed from: com.oplus.gallery.collagepage.viewmodel.CollageViewModel$a$b$e$a  reason: collision with other inner class name */
                /* loaded from: classes8.dex */
                public static final class C0745a extends Lambda implements Function0<String> {
                    final /* synthetic */ szk $solution;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0745a(szk szk) {
                        super(0);
                        this.$solution = szk;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[onSolutionLoaded] solution('" + this.$solution.getId() + "') has loaded, type: " + this.$solution.getType() + ", capacity: " + this.$solution.d();
                    }
                }

                public e() {
                    super(1);
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(szk szk) {
                    invoke(szk);
                    return Unit.INSTANCE;
                }

                public final void invoke(szk szk) {
                    Intrinsics.checkNotNullParameter(szk, "solution");
                    kg8.c("CollageViewModel", 3, new C0745a(szk));
                }
            }

            /* compiled from: CollageViewModel.kt */
            /* loaded from: classes8.dex */
            public static final class f extends Lambda implements Function1<szk, Unit> {
                final /* synthetic */ CollageViewModel this$0;

                /* compiled from: CollageViewModel.kt */
                /* renamed from: com.oplus.gallery.collagepage.viewmodel.CollageViewModel$a$b$f$a  reason: collision with other inner class name */
                /* loaded from: classes8.dex */
                public static final class C0746a extends Lambda implements Function0<String> {
                    final /* synthetic */ szk $solution;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0746a(szk szk) {
                        super(0);
                        this.$solution = szk;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[onSolutionExposed] solution('" + this.$solution.getId() + "') has exposed";
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public f(CollageViewModel collageViewModel) {
                    super(1);
                    this.this$0 = collageViewModel;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(szk szk) {
                    invoke(szk);
                    return Unit.INSTANCE;
                }

                public final void invoke(szk szk) {
                    Intrinsics.checkNotNullParameter(szk, "solution");
                    kg8.c("CollageViewModel", 3, new C0746a(szk));
                    MutableStateFlow<qc4.a> mutableStateFlow = this.this$0.J().b;
                    if (!Intrinsics.areEqual(mutableStateFlow.getValue(), qc4.a.C0410a.f8911a)) {
                        mutableStateFlow.setValue(qc4.a.b.f8912a);
                    }
                    CollageViewModel collageViewModel = this.this$0;
                    if (!collageViewModel.H) {
                        collageViewModel.H().b();
                    }
                }
            }

            /* compiled from: CollageViewModel.kt */
            /* loaded from: classes8.dex */
            public static final class g extends Lambda implements Function1<Float, Unit> {
                public static final g INSTANCE = new g();

                /* compiled from: CollageViewModel.kt */
                /* renamed from: com.oplus.gallery.collagepage.viewmodel.CollageViewModel$a$b$g$a  reason: collision with other inner class name */
                /* loaded from: classes8.dex */
                public static final class C0747a extends Lambda implements Function0<String> {
                    final /* synthetic */ float $progress;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0747a(float f) {
                        super(0);
                        this.$progress = f;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[onExportProgressChanged] export progress: " + this.$progress;
                    }
                }

                public g() {
                    super(1);
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                    invoke(f.floatValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(float f) {
                    kg8.c("CollageViewModel", 3, new C0747a(f));
                }
            }

            /* compiled from: CollageViewModel.kt */
            @SourceDebugExtension({"SMAP\nCollageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel$1$2$5\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1369:1\n1#2:1370\n*E\n"})
            /* loaded from: classes8.dex */
            public static final class h extends Lambda implements Function1<Integer, Unit> {
                final /* synthetic */ CollageViewModel this$0;

                /* compiled from: CollageViewModel.kt */
                /* renamed from: com.oplus.gallery.collagepage.viewmodel.CollageViewModel$a$b$h$a  reason: collision with other inner class name */
                /* loaded from: classes8.dex */
                public static final class C0748a extends Lambda implements Function0<String> {
                    final /* synthetic */ tii $area;
                    final /* synthetic */ int $layoutSlot;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0748a(int i, tii tii) {
                        super(0);
                        this.$layoutSlot = i;
                        this.$area = tii;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[onAssetSelectedEvent] layoutSlot: " + this.$layoutSlot + ", " + this.$area;
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public h(CollageViewModel collageViewModel) {
                    super(1);
                    this.this$0 = collageViewModel;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i) {
                    tii tii = this.this$0.D.c.k.i.get(i);
                    if (tii == null) {
                        LinkedList linkedList = tii.d;
                        tii = tii.b.a();
                    }
                    kg8.c("CollageViewModel", 3, new C0748a(i, tii));
                    ea4 ea4 = (ea4) this.this$0.e.getValue();
                    float[] fArr = tii.f8797a;
                    RectF rectF = new RectF(fArr[0], fArr[1], fArr[2], fArr[3]);
                    float[] fArr2 = this.this$0.D.c.h.c().f8797a;
                    RectF rectF2 = new RectF(fArr2[0], fArr2[1], fArr2[2], fArr2[3]);
                    ea4.getClass();
                    Intrinsics.checkNotNullParameter(rectF, "assetArea");
                    Intrinsics.checkNotNullParameter(rectF2, "previewArea");
                    ea4.i = ea4.c.a(ea4.i, rectF2, rectF, i, false, null, 24);
                    ea4.a("notifyAssetAreaSelected");
                    this.this$0.T(PlaybackState.Pause);
                    CollageViewModel collageViewModel = this.this$0;
                    collageViewModel.getClass();
                    collageViewModel.D.d(new bi4(0));
                    collageViewModel.O();
                }
            }

            /* compiled from: CollageViewModel.kt */
            /* loaded from: classes8.dex */
            public static final class i extends Lambda implements Function1<Integer, Unit> {
                final /* synthetic */ CollageViewModel this$0;

                /* compiled from: CollageViewModel.kt */
                /* renamed from: com.oplus.gallery.collagepage.viewmodel.CollageViewModel$a$b$i$a  reason: collision with other inner class name */
                /* loaded from: classes8.dex */
                public static final class C0749a extends Lambda implements Function0<String> {
                    final /* synthetic */ int $layoutSlot;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0749a(int i) {
                        super(0);
                        this.$layoutSlot = i;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[onAssetUnselected] layoutSlot=" + this.$layoutSlot;
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public i(CollageViewModel collageViewModel) {
                    super(1);
                    this.this$0 = collageViewModel;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i) {
                    kg8.c("CollageViewModel", 3, new C0749a(i));
                    ea4 ea4 = (ea4) this.this$0.e.getValue();
                    ea4.c cVar = ea4.i;
                    if (i == cVar.c) {
                        RectF rectF = ea4.l;
                        ea4.i = ea4.c.a(cVar, rectF, rectF, -1, false, null, 24);
                        ea4.a("notifyAssetAreaUnselected");
                    }
                }
            }

            /* compiled from: CollageViewModel.kt */
            /* loaded from: classes8.dex */
            public static final class j extends Lambda implements Function2<String, tii, Unit> {
                final /* synthetic */ Application $app;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public j(Application application) {
                    super(2);
                    this.$app = application;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, tii tii) {
                    invoke(str, tii);
                    return Unit.INSTANCE;
                }

                public final void invoke(String str, tii tii) {
                    Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                    Intrinsics.checkNotNullParameter(tii, "<anonymous parameter 1>");
                    VibratorUtils.e(this.$app, VibratorUtils.EffectType.VIBRATE_TYPE_WEAK, false);
                }
            }

            /* compiled from: CollageViewModel.kt */
            /* loaded from: classes8.dex */
            public static final class k extends Lambda implements Function2<String, tii, Unit> {
                public static final k INSTANCE = new k();

                public k() {
                    super(2);
                }

                public final void invoke(String str, tii tii) {
                    Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                    Intrinsics.checkNotNullParameter(tii, "<anonymous parameter 1>");
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, tii tii) {
                    invoke(str, tii);
                    return Unit.INSTANCE;
                }
            }

            /* compiled from: CollageViewModel.kt */
            /* loaded from: classes8.dex */
            public /* synthetic */ class l extends FunctionReferenceImpl implements Function1<m54, Unit> {
                public l(Object obj) {
                    super(1, obj, f.class, "onEvent", "onEvent(Lcom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent;)V", 0);
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(m54 m54) {
                    invoke(m54);
                    return Unit.INSTANCE;
                }

                public final void invoke(m54 m54) {
                    Intrinsics.checkNotNullParameter(m54, "p0");
                    f fVar = (f) this.receiver;
                    fVar.getClass();
                    Intrinsics.checkNotNullParameter(m54, NotificationCompat.CATEGORY_EVENT);
                    List<f.a> list = fVar.b.get(Reflection.getOrCreateKotlinClass(m54.getClass()));
                    if (list != null) {
                        CollectionsKt.removeAll((List) list, (Function1) new a(fVar, m54));
                    }
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(CollageViewModel collageViewModel, Application application) {
                super(1);
                this.this$0 = collageViewModel;
                this.$app = application;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(u1.b bVar) {
                invoke(bVar);
                return Unit.INSTANCE;
            }

            public final void invoke(u1.b bVar) {
                Intrinsics.checkNotNullParameter(bVar, "$this$events");
                bVar.c(new C0741a(this.this$0));
                bVar.t(e.INSTANCE);
                bVar.q(new f(this.this$0));
                bVar.y(g.INSTANCE);
                bVar.w(new h(this.this$0));
                bVar.k(new i(this.this$0));
                bVar.e(new j(this.$app));
                bVar.z(k.INSTANCE);
                bVar.m(new l(this.this$0.P));
                bVar.h(new C0743b(this.this$0));
                bVar.x(new c(this.this$0));
                bVar.n(new d(this.this$0));
            }
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function1<u1.d, Unit> {
            public static final c INSTANCE = new c();

            public c() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(u1.d dVar) {
                invoke(dVar);
                return Unit.INSTANCE;
            }

            public final void invoke(u1.d dVar) {
                Intrinsics.checkNotNullParameter(dVar, "$this$layout");
                Lazy<wj4> lazy = wj4.d;
                dVar.c(wj4.d.getValue());
            }
        }

        /* compiled from: CollageViewModel.kt */
        @SourceDebugExtension({"SMAP\nCollageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel$1$4\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1369:1\n1#2:1370\n*E\n"})
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function1<u1.c, Unit> {
            final /* synthetic */ CollageViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(CollageViewModel collageViewModel) {
                super(1);
                this.this$0 = collageViewModel;
            }

            /* access modifiers changed from: private */
            public static final Gainmap invoke$lambda$0(Bitmap bitmap, Bitmap bitmap2, byte[] bArr) {
                Intrinsics.checkNotNullParameter(bitmap, "sourceBitmap");
                Intrinsics.checkNotNullParameter(bitmap2, "grayImage");
                Intrinsics.checkNotNullParameter(bArr, TtmlNode.TAG_METADATA);
                if (Build.VERSION.SDK_INT >= 34) {
                    return vp9.a(new up9(bitmap2, new LHdrMetadataPack(bArr)), bitmap);
                }
                return null;
            }

            /* access modifiers changed from: private */
            public static final byte[] invoke$lambda$1(Context context, String str, qyc qyc) {
                Integer num;
                boolean z;
                Intrinsics.checkNotNullParameter(context, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 1>");
                Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
                Object a2 = qyc.a("livephoto-micro-video-dataspace");
                if (a2 instanceof Integer) {
                    num = (Integer) a2;
                } else {
                    num = null;
                }
                if (num == null || DataSpace.getTransfer(num.intValue()) != 33554432) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    return null;
                }
                Lazy<int[]> lazy = HdrTransformDataStruct.r;
                return HdrTransformDataStruct.c.b().toBytes();
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(u1.c cVar) {
                invoke(cVar);
                return Unit.INSTANCE;
            }

            public final void invoke(u1.c cVar) {
                Intrinsics.checkNotNullParameter(cVar, "$this$effects");
                cVar.a(((Boolean) this.this$0.E.getValue()).booleanValue());
                cVar.c(((Boolean) this.this$0.F.getValue()).booleanValue());
                cVar.d(new mh4());
                cVar.b(new nh4());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollageViewModel collageViewModel, Application application) {
            super(1);
            this.this$0 = collageViewModel;
            this.$app = application;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(u1 u1Var) {
            invoke(u1Var);
            return Unit.INSTANCE;
        }

        public final void invoke(u1 u1Var) {
            Intrinsics.checkNotNullParameter(u1Var, "$this$config");
            u1Var.c(C0740a.INSTANCE);
            u1Var.a(new b(this.this$0, this.$app));
            u1Var.e(c.INSTANCE);
            u1Var.f(new d(this.this$0));
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $assetSlot;
        final /* synthetic */ boolean $isEnablePopout;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(int i, boolean z) {
            super(0);
            this.$assetSlot = i;
            this.$isEnablePopout = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onAssetLoadFinished] assetSlot = " + this.$assetSlot + ", isEnablePopout = " + this.$isEnablePopout;
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b implements vv2 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CollageViewModel f13865a;

        public b(CollageViewModel collageViewModel) {
            this.f13865a = collageViewModel;
        }

        @Override // com.oplus.aiunit.vision.vv2
        public final File a(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "prefix");
            Intrinsics.checkNotNullParameter(str2, "extension");
            s74 s74 = this.f13865a.k;
            s74.getClass();
            Intrinsics.checkNotNullParameter(str, "prefix");
            Intrinsics.checkNotNullParameter(str2, "extension");
            uu2 a2 = s74.a().a();
            if (a2 != null) {
                return a2.b(str, str2);
            }
            return null;
        }

        @Override // com.oplus.aiunit.vision.vv2
        public final void b(File file) {
            Intrinsics.checkNotNullParameter(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            s74 s74 = this.f13865a.k;
            s74.getClass();
            Intrinsics.checkNotNullParameter(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            uu2 a2 = s74.a().a();
            if (a2 != null) {
                a2.a(file);
            }
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b0 extends Lambda implements Function0<cd4> {
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final cd4 invoke() {
            return new cd4(this.this$0, new a(this.this$0));
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Integer, d> {
            public a(Object obj) {
                super(1, obj, CollageViewModel.class, "getAssetBoundsByLayoutSlot", "getAssetBoundsByLayoutSlot(I)Lcom/oplus/gallery/collagepage/viewmodel/CollageViewModel$AssetBounds;", 0);
            }

            public final d invoke(int i) {
                cx3 cx3 = ((CollageViewModel) this.receiver).D;
                tii tii = cx3.c.k.i.get(i);
                if (tii == null) {
                    LinkedList linkedList = tii.d;
                    tii = tii.b.a();
                }
                float[] fArr = tii.f8797a;
                return new d(new RectF(fArr[0], fArr[1], fArr[2], fArr[3]), cx3.c.i.b());
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ d invoke(Integer num) {
                return invoke(num.intValue());
            }
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends sn1 {
        @Override // com.oplus.aiunit.vision.sn1
        public final int e(int i, int i2, float f) {
            return (int) OliveSaveSpec.a((double) i, (double) i2, f, OliveSaveSpec.MeicamBitrateLevel.HIGH);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c0 extends Lambda implements Function0<ae4> {
        final /* synthetic */ CollageViewModel this$0;

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function3<TemporaryFileCategory, String, String, File> {
            public a(Object obj) {
                super(3, obj, CollageViewModel.class, "createTemporaryFile", "createTemporaryFile(Lcom/oplus/gallery/collagepage/cache/TemporaryFileCategory;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", 0);
            }

            public final File invoke(TemporaryFileCategory temporaryFileCategory, String str, String str2) {
                Intrinsics.checkNotNullParameter(temporaryFileCategory, "p0");
                Intrinsics.checkNotNullParameter(str, "p1");
                Intrinsics.checkNotNullParameter(str2, "p2");
                return CollageViewModel.y((CollageViewModel) this.receiver, temporaryFileCategory, str, str2);
            }
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function2<TemporaryFileCategory, File, Unit> {
            public b(Object obj) {
                super(2, obj, CollageViewModel.class, "releaseTemporaryFile", "releaseTemporaryFile(Lcom/oplus/gallery/collagepage/cache/TemporaryFileCategory;Ljava/io/File;)V", 0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(TemporaryFileCategory temporaryFileCategory, File file) {
                invoke(temporaryFileCategory, file);
                return Unit.INSTANCE;
            }

            public final void invoke(TemporaryFileCategory temporaryFileCategory, File file) {
                Intrinsics.checkNotNullParameter(temporaryFileCategory, "p0");
                Intrinsics.checkNotNullParameter(file, "p1");
                CollageViewModel.C((CollageViewModel) this.receiver, temporaryFileCategory, file);
            }
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<Integer, b71> {
            public c(Object obj) {
                super(1, obj, l71.class, "queryUserAssetByLayoutSlot", "queryUserAssetByLayoutSlot(I)Lcom/oplus/gallery/cobox/assets/Asset;", 0);
            }

            public final b71 invoke(int i) {
                return ((l71) this.receiver).S0(i);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ b71 invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<Integer, u74> {
            public e(Object obj) {
                super(1, obj, List.class, "get", "get(I)Ljava/lang/Object;", 0);
            }

            public final u74 invoke(int i) {
                return (u74) ((List) this.receiver).get(i);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ u74 invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<Runnable, Unit> {
            public f(Object obj) {
                super(1, obj, CollageViewModel.class, "doOnNextFrameFinished", "doOnNextFrameFinished(Ljava/lang/Runnable;)V", 0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Runnable runnable) {
                invoke(runnable);
                return Unit.INSTANCE;
            }

            public final void invoke(Runnable runnable) {
                List<f.a> putIfAbsent;
                Intrinsics.checkNotNullParameter(runnable, "p0");
                f fVar = ((CollageViewModel) this.receiver).P;
                ConcurrentHashMap<KClass<? extends m54>, List<f.a>> concurrentHashMap = fVar.b;
                KClass<? extends m54> orCreateKotlinClass = Reflection.getOrCreateKotlinClass(m54.d.class);
                List<f.a> list = concurrentHashMap.get(orCreateKotlinClass);
                if (list == null && (putIfAbsent = concurrentHashMap.putIfAbsent(orCreateKotlinClass, (list = new ArrayList<>()))) != null) {
                    list = putIfAbsent;
                }
                list.add(new f.a(fVar.f13868a.invoke(), runnable));
            }
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class h extends FunctionReferenceImpl implements Function1<Integer, Boolean> {
            public h(Object obj) {
                super(1, obj, CollageViewModel.class, "isMotionPhoto", "isMotionPhoto(I)Z", 0);
            }

            public final Boolean invoke(int i) {
                return Boolean.valueOf(CollageViewModel.A((CollageViewModel) this.receiver, i));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class i extends Lambda implements Function0<ku4> {
            final /* synthetic */ CollageViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public i(CollageViewModel collageViewModel) {
                super(0);
                this.this$0 = collageViewModel;
            }

            @Override // kotlin.jvm.functions.Function0
            public final ku4 invoke() {
                return this.this$0.D.k;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c0(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ae4 invoke() {
            a aVar = new a(this.this$0);
            b bVar = new b(this.this$0);
            c cVar = new c(this.this$0.D.f);
            d dVar = new d(this.this$0);
            e eVar = new e(this.this$0.w);
            f fVar = new f(this.this$0);
            g gVar = new g(this.this$0);
            h hVar = new h(this.this$0);
            CollageViewModel collageViewModel = this.this$0;
            return new ae4(collageViewModel, aVar, bVar, cVar, gVar, dVar, eVar, fVar, new i(collageViewModel), hVar);
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Integer, u74> {
            public d(Object obj) {
                super(1, obj, CollageViewModel.class, "getCollageDataSourceByLayoutSlot", "getCollageDataSourceByLayoutSlot(I)Lcom/oplus/gallery/collagepage/viewmodel/CollageDataSource;", 0);
            }

            public final u74 invoke(int i) {
                CollageViewModel collageViewModel = (CollageViewModel) this.receiver;
                return (u74) CollectionsKt.getOrNull(collageViewModel.w, collageViewModel.D.f.h0(i));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ u74 invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class g extends FunctionReferenceImpl implements Function1<Integer, e> {
            public g(Object obj) {
                super(1, obj, CollageViewModel.class, "getAssetStateByLayoutSlot", "getAssetStateByLayoutSlot(I)Lcom/oplus/gallery/collagepage/viewmodel/CollageViewModel$AssetState;", 0);
            }

            public final e invoke(int i) {
                com.oplus.gallery.cobox.systemdependencies.config.c cVar = ((CollageViewModel) this.receiver).D.c;
                Configs.b bVar = cVar.k.j.get(i);
                if (bVar == null) {
                    Configs.b.f13784a.getClass();
                    bVar = Configs.b.a.b;
                }
                tii tii = cVar.k.i.get(i);
                if (tii == null) {
                    LinkedList linkedList = tii.d;
                    tii = tii.b.a();
                }
                c.o oVar = cVar.h;
                oVar.getClass();
                return new e(bVar, tii, (tii) oVar.d.getValue(oVar, c.o.h[2]));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ e invoke(Integer num) {
                return invoke(num.intValue());
            }
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final RectF f13866a;
        public final float b;

        public d(RectF rectF, float f) {
            Intrinsics.checkNotNullParameter(rectF, "bounds");
            this.f13866a = rectF;
            this.b = f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (Intrinsics.areEqual(this.f13866a, dVar.f13866a) && Float.compare(this.b, dVar.b) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.b) + (this.f13866a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AssetBounds(bounds=");
            sb.append(this.f13866a);
            sb.append(", cornerRadius=");
            return tue.b(sb, this.b, ')');
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d0 extends Lambda implements Function0<v81> {
        final /* synthetic */ CollageViewModel this$0;

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function3<TemporaryFileCategory, String, String, File> {
            public a(Object obj) {
                super(3, obj, CollageViewModel.class, "createTemporaryFile", "createTemporaryFile(Lcom/oplus/gallery/collagepage/cache/TemporaryFileCategory;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", 0);
            }

            public final File invoke(TemporaryFileCategory temporaryFileCategory, String str, String str2) {
                Intrinsics.checkNotNullParameter(temporaryFileCategory, "p0");
                Intrinsics.checkNotNullParameter(str, "p1");
                Intrinsics.checkNotNullParameter(str2, "p2");
                return CollageViewModel.y((CollageViewModel) this.receiver, temporaryFileCategory, str, str2);
            }
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function2<TemporaryFileCategory, File, Unit> {
            public b(Object obj) {
                super(2, obj, CollageViewModel.class, "releaseTemporaryFile", "releaseTemporaryFile(Lcom/oplus/gallery/collagepage/cache/TemporaryFileCategory;Ljava/io/File;)V", 0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(TemporaryFileCategory temporaryFileCategory, File file) {
                invoke(temporaryFileCategory, file);
                return Unit.INSTANCE;
            }

            public final void invoke(TemporaryFileCategory temporaryFileCategory, File file) {
                Intrinsics.checkNotNullParameter(temporaryFileCategory, "p0");
                Intrinsics.checkNotNullParameter(file, "p1");
                CollageViewModel.C((CollageViewModel) this.receiver, temporaryFileCategory, file);
            }
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<Integer, u74> {
            public c(Object obj) {
                super(1, obj, List.class, "get", "get(I)Ljava/lang/Object;", 0);
            }

            public final u74 invoke(int i) {
                return (u74) ((List) this.receiver).get(i);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ u74 invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final v81 invoke() {
            du5 du5 = (du5) this.this$0.G.getValue();
            a aVar = new a(this.this$0);
            b bVar = new b(this.this$0);
            return new v81(this.this$0, du5, new c(this.this$0.w), aVar, bVar);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final Configs.b f13867a;
        public final tii b;
        public final tii c;

        public e(Configs.b bVar, tii tii, tii tii2) {
            Intrinsics.checkNotNullParameter(bVar, "popoutState");
            Intrinsics.checkNotNullParameter(tii, "assetLayout");
            Intrinsics.checkNotNullParameter(tii2, "previewContentBounds");
            this.f13867a = bVar;
            this.b = tii;
            this.c = tii2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (Intrinsics.areEqual(this.f13867a, eVar.f13867a) && Intrinsics.areEqual(this.b, eVar.b) && Intrinsics.areEqual(this.c, eVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return this.c.hashCode() + ((hashCode + (this.f13867a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "AssetState(popoutState=" + this.f13867a + ", assetLayout=" + this.b + ", previewContentBounds=" + this.c + ')';
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e0 extends Lambda implements Function0<xf4> {
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final xf4 invoke() {
            return new xf4(this.this$0);
        }
    }

    /* compiled from: CollageViewModel.kt */
    @SourceDebugExtension({"SMAP\nCollageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel$CoboxSystemLifeEventDispatcher\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1369:1\n72#2,2:1370\n1#3:1372\n*S KotlinDebug\n*F\n+ 1 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel$CoboxSystemLifeEventDispatcher\n*L\n1259#1:1370,2\n1259#1:1372\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        public final Function0<ehm> f13868a;
        public final ConcurrentHashMap<KClass<? extends m54>, List<a>> b = new ConcurrentHashMap<>();

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            public final ehm f13869a;
            public final Runnable b;

            public a(ehm ehm, Runnable runnable) {
                Intrinsics.checkNotNullParameter(ehm, "eventTime");
                Intrinsics.checkNotNullParameter(runnable, TrackHelper.KEY_ACTION_NAME);
                this.f13869a = ehm;
                this.b = runnable;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                if (Intrinsics.areEqual(this.f13869a, aVar.f13869a) && Intrinsics.areEqual(this.b, aVar.b)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.b.hashCode() + (this.f13869a.hashCode() * 31);
            }

            public final String toString() {
                return "EventRunner(eventTime=" + this.f13869a + ", action=" + this.b + ')';
            }
        }

        public f(i iVar) {
            Intrinsics.checkNotNullParameter(iVar, "invalidatedGetTimestamp");
            this.f13868a = iVar;
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f0 extends Lambda implements Function0<zf4> {
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f0(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final zf4 invoke() {
            return new zf4(this.this$0);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g0 extends Lambda implements Function0<CollageSolutionRatiosViewModel> {
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g0(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final CollageSolutionRatiosViewModel invoke() {
            return new CollageSolutionRatiosViewModel(this.this$0);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class h {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13871a;

        static {
            int[] iArr = new int[TemporaryFileCategory.values().length];
            try {
                iArr[TemporaryFileCategory.Transcode.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TemporaryFileCategory.Popout.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TemporaryFileCategory.Extract.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TemporaryFileCategory.Export.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f13871a = iArr;
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h0 extends Lambda implements Function0<vg4> {
        public static final h0 INSTANCE = new h0();

        public h0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final vg4 invoke() {
            return new vg4();
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class i extends FunctionReferenceImpl implements Function0<ehm> {
        public i(Object obj) {
            super(0, obj, cx3.class, "invalidate", "invalidate()Lcom/oplus/gallery/cobox/misc/Timestamp;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ehm invoke() {
            return ((cx3) this.receiver).e();
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i0 extends Lambda implements Function0<lh4> {
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i0(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final lh4 invoke() {
            return new lh4(this.this$0);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<o84> {
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final o84 invoke() {
            return new o84(this.this$0);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<nd4> {
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final nd4 invoke() {
            return new nd4(this.this$0);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<CollageDetailsMenuBoundsViewModel> {
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final CollageDetailsMenuBoundsViewModel invoke() {
            return new CollageDetailsMenuBoundsViewModel(this.this$0);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<i84> {
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final i84 invoke() {
            return new i84(this.this$0);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<du5> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final du5 invoke() {
            return new du5(0);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<k84> {
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final k84 invoke() {
            return new k84(this.this$0);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<z84> {
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final z84 invoke() {
            return new z84(this.this$0);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<ea4> {
        final /* synthetic */ CollageViewModel this$0;

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Integer, Integer> {
            public a(Object obj) {
                super(1, obj, l71.class, "queryUserAssetSlotByLayoutSlot", "queryUserAssetSlotByLayoutSlot(I)I", 0);
            }

            public final Integer invoke(int i) {
                return Integer.valueOf(((l71) this.receiver).h0(i));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Integer, u74> {
            public b(Object obj) {
                super(1, obj, List.class, "get", "get(I)Ljava/lang/Object;", 0);
            }

            public final u74 invoke(int i) {
                return (u74) ((List) this.receiver).get(i);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ u74 invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<Integer, b71> {
            public c(Object obj) {
                super(1, obj, com.oplus.gallery.cobox.systemdependencies.asset.b.class, "getAsset", "getAsset(I)Lcom/oplus/gallery/cobox/assets/Asset;", 0);
            }

            public final b71 invoke(int i) {
                return ((com.oplus.gallery.cobox.systemdependencies.asset.b) this.receiver).a(i);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ b71 invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Integer> {
            public e(Object obj) {
                super(0, obj, CollageViewModel.class, "getPopoutLivePhotoAssetSize", "getPopoutLivePhotoAssetSize()I", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                Set<vhh> value = ((CollageViewModel) this.receiver).K().q.getValue();
                int i = 0;
                if (!(value instanceof Collection) || !value.isEmpty()) {
                    int i2 = 0;
                    for (vhh vhh : value) {
                        if ((vhh.c() && !vhh.b() && (vhh instanceof gih)) && (i2 = i2 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                    i = i2;
                }
                return Integer.valueOf(i);
            }
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<Integer, Boolean> {
            public f(Object obj) {
                super(1, obj, CollageViewModel.class, "isMotionPhoto", "isMotionPhoto(I)Z", 0);
            }

            public final Boolean invoke(int i) {
                return Boolean.valueOf(CollageViewModel.A((CollageViewModel) this.receiver, i));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return invoke(num.intValue());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ea4 invoke() {
            return new ea4(this.this$0, new a(this.this$0.D.f), new b(this.this$0.w), new c(this.this$0.D.f.h), new d(this.this$0), new e(this.this$0), new f(this.this$0));
        }

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Integer, Boolean> {
            public d(Object obj) {
                super(1, obj, CollageViewModel.class, "isPopoutAtLayoutSlot", "isPopoutAtLayoutSlot(I)Z", 0);
            }

            public final Boolean invoke(int i) {
                Configs.b bVar = ((CollageViewModel) this.receiver).D.c.k.j.get(i);
                return Boolean.valueOf(bVar != null && (bVar.c() || bVar.d() || bVar.b() || bVar.a()));
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return invoke(num.intValue());
            }
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<CollageInputArgumentViewModel> {
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final CollageInputArgumentViewModel invoke() {
            return new CollageInputArgumentViewModel(this.this$0);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<Boolean> {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_hdr_vision_brighten", false, 6));
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function0<Boolean> {
        public static final t INSTANCE = new t();

        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (bq4.e("feature_is_support_uhdr_edit", false, 6) && bq4.e("feature_is_support_uhdr_transform", false, 6)) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function0<pb4> {
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final pb4 invoke() {
            return new pb4(this.this$0);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class v extends Lambda implements Function0<ec4> {
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ec4 invoke() {
            return new ec4(this.this$0);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class w extends Lambda implements Function0<qc4> {
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final qc4 invoke() {
            return new qc4(this.this$0);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class x extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ CollageViewModel this$0;

        /* compiled from: CollageViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.CollageViewModel$notifyFinishPage$1$1", f = "CollageViewModel.kt", i = {}, l = {685}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $isConfirmed;
            int label;
            final /* synthetic */ CollageViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(CollageViewModel collageViewModel, boolean z, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = collageViewModel;
                this.$isConfirmed = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$isConfirmed, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ExecutingState executingState;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Channel<ExecutingState> channel = this.this$0.u;
                    if (this.$isConfirmed) {
                        executingState = ExecutingState.QUITED;
                    } else {
                        executingState = ExecutingState.ALIVE;
                    }
                    this.label = 1;
                    if (channel.send(executingState, this) == coroutine_suspended) {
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
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(CollageViewModel collageViewModel) {
            super(1);
            this.this$0 = collageViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.this$0), null, null, new a(this.this$0, z, null), 3, null);
            if (z) {
                this.this$0.H().a();
                this.this$0.H().c(2);
            }
        }
    }

    /* compiled from: CollageViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.CollageViewModel$notifyFinishPage$2", f = "CollageViewModel.kt", i = {}, l = {692}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class y extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(CollageViewModel collageViewModel, Continuation<? super y> continuation) {
            super(2, continuation);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new y(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Channel<ExecutingState> channel = this.this$0.u;
                ExecutingState executingState = ExecutingState.QUITED;
                this.label = 1;
                if (channel.send(executingState, this) == coroutine_suspended) {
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
            return ((y) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class z extends Lambda implements Function1<u1, Unit> {
        public static final z INSTANCE = new z();

        /* compiled from: CollageViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<u1.a, Unit> {
            public static final a INSTANCE = new a();

            public a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(u1.a aVar) {
                invoke(aVar);
                return Unit.INSTANCE;
            }

            public final void invoke(u1.a aVar) {
                Intrinsics.checkNotNullParameter(aVar, "$this$assetStates");
                int count = aVar.a().getCount();
                for (int i = 0; i < count; i++) {
                    aVar.a().set(i, Configs.SelectedState.UNSELECTED);
                }
            }
        }

        public z() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(u1 u1Var) {
            invoke(u1Var);
            return Unit.INSTANCE;
        }

        public final void invoke(u1 u1Var) {
            Intrinsics.checkNotNullParameter(u1Var, "$this$config");
            u1Var.d(a.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CollageViewModel(Application application) {
        super(application);
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        gg4 gg4;
        cx3 cx3;
        Intrinsics.checkNotNullParameter(application, "app");
        this.k = new s74(this, application);
        Context applicationContext = getApplication().getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(b7a.class);
        } else {
            autoCloseable = null;
        }
        b7a b7a = (b7a) autoCloseable;
        this.B = b7a;
        if (b7a != null) {
            gg4 = b7a.R(new fg4.a(0));
        } else {
            gg4 = null;
        }
        this.C = gg4;
        if (gg4 == null || (cx3 = gg4.b) == null) {
            throw new IllegalStateException("collage not supported!");
        }
        this.D = cx3;
        this.E = LazyKt.lazy(t.INSTANCE);
        this.F = LazyKt.lazy(s.INSTANCE);
        this.G = LazyKt.lazy(n.INSTANCE);
        this.P = new f(new i(cx3));
        cx3.d(new a(this, application));
        cx3.j.d = new b(this);
        cx3.f.B = new c();
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new oh4(this, null), 3, null);
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new c(this, null), 3, null);
        Job unused3 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new th4(this, null), 3, null);
        Job unused4 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new qh4(this, null), 3, null);
    }

    public static final boolean A(CollageViewModel collageViewModel, int i2) {
        boolean z2;
        qlc h2;
        List<fue> value = collageViewModel.I().c.getValue();
        if (i2 < 0 || i2 >= value.size()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 || (h2 = fwb.h(value.get(i2))) == null) {
            return false;
        }
        return vlc.r(h2);
    }

    public static final void B(CollageViewModel collageViewModel) {
        collageViewModel.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(collageViewModel), Dispatchers.getMain().getImmediate(), null, new ki4(collageViewModel, null), 2, null);
    }

    public static final void C(CollageViewModel collageViewModel, TemporaryFileCategory temporaryFileCategory, File file) {
        collageViewModel.getClass();
        int i2 = h.f13871a[temporaryFileCategory.ordinal()];
        s74 s74 = collageViewModel.k;
        if (i2 == 1) {
            s74.getClass();
            Intrinsics.checkNotNullParameter(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            uu2 d2 = s74.a().d();
            if (d2 != null) {
                d2.a(file);
            }
        } else if (i2 == 2) {
            s74.getClass();
            Intrinsics.checkNotNullParameter(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            uu2 c2 = s74.a().c();
            if (c2 != null) {
                c2.a(file);
            }
        } else if (i2 == 3) {
            s74.getClass();
            Intrinsics.checkNotNullParameter(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            uu2 b2 = s74.a().b();
            if (b2 != null) {
                b2.a(file);
            }
        } else if (i2 == 4) {
            s74.getClass();
            Intrinsics.checkNotNullParameter(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            uu2 a2 = s74.a().a();
            if (a2 != null) {
                a2.a(file);
            }
        }
    }

    public static h3b D(CollageViewModel collageViewModel, boolean z2, qlc qlc) {
        collageViewModel.getClass();
        h3b h3b = new h3b(qlc.R(), qlc.y());
        ArrayList arrayList = collageViewModel.w;
        Lazy lazy = collageViewModel.G;
        if (z2) {
            du5 du5 = (du5) lazy.getValue();
            int size = arrayList.size();
            du5.getClass();
            Intrinsics.checkNotNullParameter(h3b, "srcResolution");
            fin a2 = du5.b.a(w07.c(h3b), size);
            return new h3b(a2.f4158a, a2.b);
        }
        du5 du52 = (du5) lazy.getValue();
        int size2 = arrayList.size();
        du52.getClass();
        Intrinsics.checkNotNullParameter(h3b, "srcResolution");
        fin a3 = du52.f3416a.a(w07.c(h3b), size2);
        return new h3b(a3.f4158a, a3.b);
    }

    public static d81 X(vhh vhh) {
        if (vhh instanceof eih) {
            Uri a2 = vhh.a();
            Intrinsics.checkNotNullParameter(a2, MapBundleKey.MapObjKey.OBJ_SRC);
            return new d81(a2, null, ((eih) vhh).f, null);
        } else if (vhh instanceof gih) {
            gih gih = (gih) vhh;
            Uri uri = gih.f;
            Intrinsics.checkNotNullParameter(uri, "cover");
            return new d81(uri, gih.g, gih.h, gih.i);
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public static final File y(CollageViewModel collageViewModel, TemporaryFileCategory temporaryFileCategory, String str, String str2) {
        collageViewModel.getClass();
        int i2 = h.f13871a[temporaryFileCategory.ordinal()];
        s74 s74 = collageViewModel.k;
        if (i2 == 1) {
            s74.getClass();
            Intrinsics.checkNotNullParameter(str, "prefix");
            Intrinsics.checkNotNullParameter(str2, "extension");
            uu2 d2 = s74.a().d();
            if (d2 != null) {
                return d2.b(str, str2);
            }
            return null;
        } else if (i2 == 2) {
            s74.getClass();
            Intrinsics.checkNotNullParameter(str, "prefix");
            Intrinsics.checkNotNullParameter(str2, "extension");
            uu2 c2 = s74.a().c();
            if (c2 != null) {
                return c2.b(str, str2);
            }
            return null;
        } else if (i2 == 3) {
            s74.getClass();
            Intrinsics.checkNotNullParameter(str, "prefix");
            Intrinsics.checkNotNullParameter(str2, "extension");
            uu2 b2 = s74.a().b();
            if (b2 != null) {
                return b2.b(str, str2);
            }
            return null;
        } else if (i2 == 4) {
            s74.getClass();
            Intrinsics.checkNotNullParameter(str, "prefix");
            Intrinsics.checkNotNullParameter(str2, "extension");
            uu2 a2 = s74.a().a();
            if (a2 != null) {
                return a2.b(str, str2);
            }
            return null;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public static final int[] z(ArrayList arrayList, List list, CollageViewModel collageViewModel) {
        Uri uri;
        collageViewModel.getClass();
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            u74 u74 = (u74) CollectionsKt.getOrNull(arrayList, i2);
            Uri uri2 = ((u74) obj).f10686a;
            if (u74 != null) {
                uri = u74.f10686a;
            } else {
                uri = null;
            }
            if (!Intrinsics.areEqual(uri2, uri)) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2 = i3;
        }
        return CollectionsKt.toIntArray(arrayList2);
    }

    public final o84 E() {
        return (o84) this.t.getValue();
    }

    public final nd4 F() {
        return (nd4) this.s.getValue();
    }

    public final k84 H() {
        return (k84) this.r.getValue();
    }

    public final CollageInputArgumentViewModel I() {
        return (CollageInputArgumentViewModel) this.h.getValue();
    }

    public final qc4 J() {
        return (qc4) this.i.getValue();
    }

    public final ae4 K() {
        return (ae4) this.l.getValue();
    }

    public final v81 L() {
        return (v81) this.q.getValue();
    }

    public final vg4 M() {
        return (vg4) this.c.getValue();
    }

    public final lh4 N() {
        return (lh4) this.b.getValue();
    }

    public final void O() {
        this.D.e();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x005a, code lost:
        if (((java.lang.Boolean) r0.e.getValue(r0, r2[3])).booleanValue() != false) goto L_0x005c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void P() {
        /*
            r11 = this;
            kotlinx.coroutines.flow.MutableStateFlow<com.oplus.gallery.collagepage.viewmodel.CollageViewModel$FragmentState> r0 = r11.v
            java.lang.Object r1 = r0.getValue()
            com.oplus.gallery.collagepage.viewmodel.CollageViewModel$FragmentState r2 = com.oplus.gallery.collagepage.viewmodel.CollageViewModel.FragmentState.DETAILS_MENU
            if (r1 != r2) goto L_0x0010
            com.oplus.gallery.collagepage.viewmodel.CollageViewModel$FragmentState r11 = com.oplus.gallery.collagepage.viewmodel.CollageViewModel.FragmentState.COLLAGE_EDIT
            r0.setValue(r11)
            return
        L_0x0010:
            com.oplus.aiunit.vision.cx3 r0 = r11.D
            com.oplus.gallery.cobox.systemdependencies.config.c r0 = r0.c
            com.oplus.gallery.cobox.systemdependencies.config.c$k r0 = r0.p
            com.oplus.aiunit.vision.yfb r1 = r0.b
            kotlin.reflect.KProperty<java.lang.Object>[] r2 = com.oplus.gallery.cobox.systemdependencies.config.c.k.f
            r3 = 0
            r4 = r2[r3]
            java.lang.Object r1 = r1.getValue(r0, r4)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r4 = 1
            if (r1 != 0) goto L_0x005c
            com.oplus.aiunit.vision.yfb r1 = r0.c
            r5 = r2[r4]
            java.lang.Object r1 = r1.getValue(r0, r5)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L_0x005c
            r1 = 2
            r1 = r2[r1]
            com.oplus.aiunit.vision.yfb r5 = r0.d
            java.lang.Object r1 = r5.getValue(r0, r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L_0x005c
            r1 = 3
            r1 = r2[r1]
            com.oplus.aiunit.vision.yfb r2 = r0.e
            java.lang.Object r0 = r2.getValue(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x005d
        L_0x005c:
            r3 = r4
        L_0x005d:
            if (r3 == 0) goto L_0x0086
            com.oplus.aiunit.vision.qc4 r0 = r11.J()
            com.oplus.gallery.collagepage.viewmodel.CollageViewModel$x r1 = new com.oplus.gallery.collagepage.viewmodel.CollageViewModel$x
            r1.<init>(r11)
            r0.getClass()
            java.lang.String r11 = "onResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r11)
            com.oplus.aiunit.vision.qc4$b$b r11 = new com.oplus.aiunit.vision.qc4$b$b
            com.oplus.aiunit.vision.rc4 r2 = new com.oplus.aiunit.vision.rc4
            r2.<init>(r1)
            r11.<init>(r2)
            kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.qc4$b> r0 = r0.f
            r0.setValue(r11)
            com.oplus.aiunit.vision.qc4$b$a r11 = com.oplus.aiunit.vision.qc4.b.a.f8916a
            r0.setValue(r11)
            goto L_0x00a5
        L_0x0086:
            kotlinx.coroutines.CoroutineScope r5 = androidx.lifecycle.ViewModelKt.getViewModelScope(r11)
            r6 = 0
            r7 = 0
            com.oplus.gallery.collagepage.viewmodel.CollageViewModel$y r8 = new com.oplus.gallery.collagepage.viewmodel.CollageViewModel$y
            r0 = 0
            r8.<init>(r11, r0)
            r9 = 3
            r10 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
            com.oplus.aiunit.vision.k84 r0 = r11.H()
            r0.a()
            com.oplus.aiunit.vision.k84 r11 = r11.H()
            r11.c(r4)
        L_0x00a5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.collagepage.viewmodel.CollageViewModel.P():void");
    }

    public final void S(aqe aqe) {
        Intrinsics.checkNotNullParameter(aqe, "state");
        if (!Intrinsics.areEqual(aqe, aqe.a.f2029a)) {
            boolean areEqual = Intrinsics.areEqual(aqe, aqe.d.f2032a);
            cx3 cx3 = this.D;
            if (areEqual) {
                cx3.d(oi4.INSTANCE);
            } else if (Intrinsics.areEqual(aqe, aqe.c.f2031a)) {
                cx3.e();
                ae4 K = K();
                Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(K.f1884a), Dispatchers.getIO(), null, new nf4(K, null), 2, null);
            } else if (Intrinsics.areEqual(aqe, aqe.e.f2033a)) {
                cx3.getClass();
            } else if (Intrinsics.areEqual(aqe, aqe.b.f2030a)) {
                J().c.setValue(null);
            }
        }
    }

    public final void T(PlaybackState playbackState) {
        Intrinsics.checkNotNullParameter(playbackState, "playbackState");
        this.D.d(new ni4(playbackState));
        O();
    }

    public final void U() {
        this.D.d(z.INSTANCE);
        O();
    }

    public final void V(int i2, boolean z2) {
        boolean z3;
        kg8.c("CollageViewModel", 3, new a0(i2, z2));
        ae4 K = K();
        fx3 fx3 = this.D.f;
        fx3.getClass();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        g81 g81 = fx3.h;
        if (i2 < 0 || i2 >= g81.getCount()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            fx3.b.b().f11097a.f11474a.a(new mx3(c71.c(g81.a(i2)), intRef));
        }
        int i3 = intRef.element;
        MutableStateFlow<ae4.a> mutableStateFlow = K.u;
        int a2 = mutableStateFlow.getValue().a();
        CollageViewModel collageViewModel = K.f1884a;
        if (a2 == i3 && z2) {
            mutableStateFlow.setValue(new ae4.a.b(-1));
            collageViewModel.F().b(new nd4.a.e(0));
            K.h.invoke(new Runnable(i3) { // from class: com.oplus.aiunit.vision.zd4
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Object obj;
                    boolean z4;
                    boolean z5;
                    Configs.b.C0717b bVar;
                    float f2;
                    float f3;
                    tii tii;
                    djh.a aVar;
                    boolean z6;
                    ae4 ae4 = ae4.this;
                    Intrinsics.checkNotNullParameter(ae4, "this$0");
                    Function1<Integer, CollageViewModel.e> function1 = ae4.e;
                    int i4 = this.b;
                    CollageViewModel.e invoke = function1.invoke(Integer.valueOf(i4));
                    u74 invoke2 = ae4.f.invoke(Integer.valueOf(i4));
                    Iterator<T> it = ae4.q.getValue().iterator();
                    while (true) {
                        obj = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        vhh vhh = (vhh) next;
                        Uri a3 = vhh.a();
                        if (invoke2 != null) {
                            obj = invoke2.f10686a;
                        }
                        if (!Intrinsics.areEqual(a3, obj) || vhh.e() != invoke2.b) {
                            z6 = false;
                            continue;
                        } else {
                            z6 = true;
                            continue;
                        }
                        if (z6) {
                            obj = next;
                            break;
                        }
                    }
                    vhh vhh2 = (vhh) obj;
                    if (vhh2 == null || !vhh2.c()) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    CollageViewModel collageViewModel2 = ae4.f1884a;
                    if (!z4 || vhh2.b()) {
                        Configs.b.f13784a.getClass();
                        Configs.b.C0717b bVar2 = Configs.b.a.b;
                        collageViewModel2.getClass();
                        Intrinsics.checkNotNullParameter(bVar2, "popoutState");
                        collageViewModel2.D.d(new ci4(i4, bVar2));
                        kg8.c("CollagePopoutViewModel", 3, new of4(i4, vhh2));
                        return;
                    }
                    kg8.c("CollagePopoutViewModel", 3, new pf4(i4, vhh2));
                    Configs.b.f13784a.getClass();
                    Configs.b.C0717b e2 = Configs.b.a.c.e(Configs.b.a.e);
                    float f4 = invoke.b.f8797a[1];
                    tii tii2 = invoke.c;
                    if (f4 > tii2.f8797a[1]) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        bVar = Configs.b.a.d;
                    } else {
                        bVar = Configs.b.a.f;
                    }
                    Configs.b.C0717b e3 = e2.e(bVar);
                    collageViewModel2.getClass();
                    Intrinsics.checkNotNullParameter(e3, "popoutState");
                    collageViewModel2.D.d(new ci4(i4, e3));
                    ku4 invoke3 = ae4.i.invoke();
                    Rect rect = vhh2.d().b().b;
                    b71 invoke4 = ae4.d.invoke(Integer.valueOf(i4));
                    if (invoke4 != null) {
                        f2 = (float) c71.d(invoke4);
                    } else {
                        f2 = 0.0f;
                    }
                    if (invoke4 != null) {
                        f3 = (float) c71.b(invoke4);
                    } else {
                        f3 = 0.0f;
                    }
                    if (f2 <= 0.0f || f3 <= 0.0f) {
                        LinkedList linkedList = tii.d;
                        tii = tii.b.a();
                    } else {
                        tii = ae4.h(((float) rect.left) / f2, ((float) rect.top) / f3, ((float) rect.right) / f2, ((float) rect.bottom) / f3, new qf4(invoke3, i4));
                    }
                    float[] fArr = invoke.b.f8797a;
                    tii h2 = ae4.h(fArr[0], fArr[1], fArr[2], fArr[3], new rf4(invoke3));
                    djh djh = (djh) ae4.v.getValue();
                    djh.getClass();
                    Intrinsics.checkNotNullParameter(tii, "outerBounds");
                    Intrinsics.checkNotNullParameter(h2, "visibleBounds");
                    Intrinsics.checkNotNullParameter(tii2, "previewContentBounds");
                    Intrinsics.checkNotNullParameter(e3, "popoutState");
                    Iterator<T> it2 = djh.f3304a.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            aVar = djh.a.d;
                            break;
                        }
                        aVar = ((ejh) it2.next()).a(tii, h2, tii2, e3);
                        if (aVar != null) {
                            break;
                        }
                    }
                    collageViewModel2.D.d(new vh4(i4, aVar.f3305a, aVar.b, aVar.c));
                }
            });
        } else if (!z2) {
            Configs.b.f13784a.getClass();
            Configs.b.C0717b bVar = Configs.b.a.b;
            collageViewModel.getClass();
            Intrinsics.checkNotNullParameter(bVar, "popoutState");
            collageViewModel.D.d(new ci4(i3, bVar));
        }
    }

    /* JADX INFO: finally extract failed */
    public final void W(int i2, d81 d81, r71 r71, boolean z2) {
        g81 g81 = this.D.f.h;
        li4 li4 = new li4(this, i2, z2);
        g81.getClass();
        Intrinsics.checkNotNullParameter(d81, "source");
        Intrinsics.checkNotNullParameter(r71, "options");
        Intrinsics.checkNotNullParameter(li4, "onAssetReady");
        ReentrantReadWriteLock.WriteLock writeLock = g81.c;
        writeLock.lock();
        try {
            g81.e(i2, "replace");
            Object obj = g81.d.get(i2);
            ((h81.a) obj).e = true;
            h81.a aVar = (h81.a) obj;
            writeLock.unlock();
            String str = aVar.f;
            h81.c cVar = g81.f4950a;
            cVar.getClass();
            Intrinsics.checkNotNullParameter(str, "key");
            Function1<? super String, Unit> function1 = cVar.e;
            if (function1 != null) {
                function1.invoke(str);
                Unit unit = Unit.INSTANCE;
            }
            cVar.l(aVar.f, d81, r71, new j81(g81, aVar, d81, r71, li4));
        } catch (Throwable th) {
            writeLock.unlock();
            throw th;
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        b7a b7a;
        g5a.d P5;
        super.onCleared();
        l24 l24 = N().e;
        synchronized (l24) {
            for (Job job : l24.d.values()) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            l24.d.clear();
            l24.c.evictAll();
        }
        v81 L = L();
        uoa uoa = L.j;
        if (uoa != null) {
            uoa.release();
        }
        L.j = null;
        toa toa = L.i;
        if (toa != null) {
            toa.close();
        }
        L.i = null;
        Context applicationContext = this.k.a().f8367a.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(g5a.class);
        } else {
            autoCloseable = null;
        }
        g5a g5a = (g5a) autoCloseable;
        if (!(g5a == null || (P5 = g5a.P5()) == null)) {
            P5.clear();
        }
        ae4 K = K();
        K.f();
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(K.f1884a), null, null, new gf4(K, null), 3, null);
        fg4 fg4 = this.C;
        if (!(fg4 == null || (b7a = this.B) == null)) {
            b7a.e6(fg4);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g implements xi7 {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f13870a = true;
        public final qi7 b;
        public Function1<? super zi7, Unit> c;
        public Function1<? super Float, Unit> d;
        public Function1<? super com.oplus.gallery.cobox.systemdependencies.asset.b, ? extends Map<String, ? extends Object>> e;

        public g(qi7 qi7) {
            Intrinsics.checkNotNullParameter(qi7, "options");
            this.b = qi7;
        }

        @Override // com.oplus.aiunit.vision.xi7
        public final void c(j94 j94) {
            Intrinsics.checkNotNullParameter(j94, "<set-?>");
            this.d = j94;
        }

        @Override // com.oplus.aiunit.vision.xi7
        public final void e(i94 i94) {
            Intrinsics.checkNotNullParameter(i94, "<set-?>");
            this.e = i94;
        }

        @Override // com.oplus.aiunit.vision.xi7
        public final void f(k94 k94) {
            Intrinsics.checkNotNullParameter(k94, "<set-?>");
            this.c = k94;
        }

        @Override // com.oplus.aiunit.vision.xi7
        public final qi7 getOptions() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.xi7
        public final float getProgress() {
            return 0.0f;
        }

        @Override // com.oplus.aiunit.vision.xi7
        public final boolean isCancelled() {
            return this.f13870a;
        }

        @Override // com.oplus.aiunit.vision.xi7
        public final void cancel() {
        }
    }
}
