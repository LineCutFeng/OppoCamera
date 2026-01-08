package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.di0;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.MoveAlbumAction$OperationType;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: AlbumSetMenuActionImpl.kt */
@SourceDebugExtension({"SMAP\nAlbumSetMenuActionImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetMenuActionImpl.kt\ncom/oplus/gallery/albumsetpage/selection/albums/ui/AlbumSetMenuActionImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,371:1\n1#2:372\n*E\n"})
/* loaded from: classes8.dex */
public final class di0 implements tae<zwc> {

    /* renamed from: a  reason: collision with root package name */
    public final qmb f3283a;
    public AlbumViewData d;
    public Bundle g;
    public final Lazy b = LazyKt.lazy(new e(this));
    public final Lazy c = LazyKt.lazy(new b(this));
    public final Lazy e = LazyKt.lazy(c.INSTANCE);
    public final Lazy f = LazyKt.lazy(new d(this));

    /* compiled from: AlbumSetMenuActionImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f3284a;
        public AlbumViewData b;
        public final Lazy c = LazyKt.lazy(C0153a.INSTANCE);
        public final Lazy d = LazyKt.lazy(new b(this));

        /* compiled from: AlbumSetMenuActionImpl.kt */
        /* renamed from: com.oplus.aiunit.vision.di0$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0153a extends Lambda implements Function0<MutableLiveData<pwc>> {
            public static final C0153a INSTANCE = new C0153a();

            public C0153a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<pwc> invoke() {
                return new MutableLiveData<>();
            }
        }

        /* compiled from: AlbumSetMenuActionImpl.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<MutableLiveData<pwc>> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<pwc> invoke() {
                return (MutableLiveData) this.this$0.c.getValue();
            }
        }

        public final void a(int i, List list) {
            ArrayList arrayList;
            MutableLiveData mutableLiveData = (MutableLiveData) this.c.getValue();
            String str = this.f3284a;
            AlbumViewData albumViewData = this.b;
            if (list != null) {
                arrayList = new ArrayList(list.size());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((fue) it.next()).toString();
                }
            } else {
                arrayList = null;
            }
            Bundle bundle = new Bundle();
            if (arrayList != null) {
                bundle.putSerializable("selectedPaths", arrayList);
            }
            bundle.putInt("actionState", i);
            bundle.putParcelable("selectedAlbumViewData", albumViewData);
            mutableLiveData.postValue(new pwc(str, bundle));
            if (i == 2) {
                this.f3284a = null;
            }
        }
    }

    /* compiled from: AlbumSetMenuActionImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<BottomMenuHelper> {
        final /* synthetic */ di0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(di0 di0) {
            super(0);
            this.this$0 = di0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final BottomMenuHelper invoke() {
            di0 di0 = this.this$0;
            return new BottomMenuHelper(di0.f3283a.f9062a, di0.f());
        }
    }

    /* compiled from: AlbumSetMenuActionImpl.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<a> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* compiled from: AlbumSetMenuActionImpl.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<LiveData<pwc>> {
        final /* synthetic */ di0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(di0 di0) {
            super(0);
            this.this$0 = di0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final LiveData<pwc> invoke() {
            return (LiveData) this.this$0.e().d.getValue();
        }
    }

    /* compiled from: AlbumSetMenuActionImpl.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<ej0> {
        final /* synthetic */ di0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(di0 di0) {
            super(0);
            this.this$0 = di0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ej0 invoke() {
            return new ej0(this.this$0.f3283a.b);
        }
    }

    public di0(qmb qmb) {
        Intrinsics.checkNotNullParameter(qmb, "lifecycleFields");
        this.f3283a = qmb;
    }

    @Override // com.oplus.aiunit.vision.tae
    public final void a(zwc zwc) {
        AlbumMovable c2;
        Set<fue> set;
        Set<fue> set2;
        Set<fue> set3;
        Intrinsics.checkNotNullParameter(zwc, "menuEntry");
        if (!e8k.g() && zwc.d) {
            int i = R$string.base_album_hide_on_album_home_page;
            int i2 = zwc.f13168a;
            if (i2 == i) {
                AlbumViewData albumViewData = this.d;
                if (albumViewData == null) {
                    return;
                }
                if (zwc.c) {
                    om0 om0 = new om0();
                    om0.d = Integer.valueOf(albumViewData.getAlbumId());
                    om0.f8198a = b();
                    jxc.f(55, om0.a(), new Function2<String, Map<String, ? extends Object>, Unit>(this) { // from class: com.oplus.aiunit.vision.ei0
                        /* Return type fixed from 'java.lang.Object' to match base method */
                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
                            invoke(str, map);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(String str, Map<String, ? extends Object> map) {
                            Intrinsics.checkNotNullParameter(str, "p0");
                            di0 di0 = (di0) this.receiver;
                            di0.getClass();
                            if (Intrinsics.areEqual("result_success", str)) {
                                BuildersKt.launch(di0.f3283a.b, Dispatchers.getMain(), CoroutineStart.DEFAULT, new oi0(null));
                            }
                            kg8.c("AlbumSetMenuClickImpl", 3, new pi0(str, map));
                        }
                    }, 8);
                    return;
                }
                qg0 qg0 = new qg0();
                qg0.d = Integer.valueOf(albumViewData.getAlbumId());
                qg0.f8198a = b();
                jxc.f(54, qg0.a(), new Function2<String, Map<String, ? extends Object>, Unit>(this) { // from class: com.oplus.aiunit.vision.fi0
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
                        invoke(str, map);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(String str, Map<String, ? extends Object> map) {
                        Intrinsics.checkNotNullParameter(str, "p0");
                        di0 di0 = (di0) this.receiver;
                        di0.getClass();
                        if (Intrinsics.areEqual("result_success", str)) {
                            BuildersKt.launch(di0.f3283a.b, Dispatchers.getMain(), CoroutineStart.DEFAULT, new mi0(null));
                        }
                        kg8.c("AlbumSetMenuClickImpl", 3, new ni0(str, map));
                    }
                }, 8);
                return;
            }
            int i3 = R$string.base_safe_encryption_nemu;
            qmb qmb = this.f3283a;
            if (i2 == i3) {
                e().f3284a = "safeBoxAlbum";
                e().b = this.d;
                BottomMenuHelper d2 = d();
                BaseActivity baseActivity = qmb.f9062a;
                TrackCallerEntry b2 = b();
                ri0 ri0 = new Function2<List<? extends fue>, Integer, Unit>(e()) { // from class: com.oplus.aiunit.vision.ri0
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list, Integer num) {
                        invoke((List<fue>) list, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<fue> list, int i4) {
                        ((di0.a) this.receiver).a(i4, list);
                    }
                };
                Lifecycle lifecycle = qmb.c;
                d2.n(baseActivity, lifecycle, b2, new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle, ri0));
                return;
            }
            Unit unit = null;
            Unit unit2 = null;
            Unit unit3 = null;
            String str = null;
            if (i2 == R$string.base_rename_photo) {
                fn0.g(null, null, "24", null, null, null, null, null, null, null, null, 8183);
                BaseActivity baseActivity2 = qmb.f9062a;
                if (baseActivity2 != null) {
                    Lazy<Integer> lazy = BottomMenuHelper.o;
                    d().B(baseActivity2, b(), null, (fue) CollectionsKt.firstOrNull(f().getSelectedItems()));
                }
            } else if (i2 == R$string.shortcut_album_move_out_nemu) {
                AlbumMovable c3 = c();
                if (c3 != null) {
                    Set<fue> selectedItems = f().getSelectedItems();
                    if (!selectedItems.isEmpty()) {
                        set3 = selectedItems;
                    } else {
                        set3 = null;
                    }
                    if (set3 != null) {
                        e().f3284a = "moveOutShortcut";
                        e().b = this.d;
                        d().w(MoveAlbumAction$OperationType.MOVE_OUT_SHORTCUT_ALBUMSET, set3, c3, b(), new BottomMenuHelper.LifecycleCallbackWrapper(qmb.c, new Function2<List<? extends fue>, Integer, Unit>(e()) { // from class: com.oplus.aiunit.vision.ii0
                            /* Return type fixed from 'java.lang.Object' to match base method */
                            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list, Integer num) {
                                invoke((List<fue>) list, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(List<fue> list, int i4) {
                                ((di0.a) this.receiver).a(i4, list);
                            }
                        }));
                        unit2 = Unit.INSTANCE;
                    }
                    if (unit2 == null) {
                        kg8.H("AlbumSetMenuClickImpl", 3, new ji0(this));
                    }
                }
            } else if (i2 == R$string.add_to_short_cut_album_set) {
                AlbumMovable c4 = c();
                Set<fue> selectedItems2 = f().getSelectedItems();
                if (!selectedItems2.isEmpty()) {
                    set2 = selectedItems2;
                } else {
                    set2 = null;
                }
                if (set2 != null) {
                    e().f3284a = "moveInShortCut";
                    e().b = this.d;
                    d().w(MoveAlbumAction$OperationType.MOVE_IN_SHORTCUT_ALBUM_SET, set2, c4, b(), new BottomMenuHelper.LifecycleCallbackWrapper(qmb.c, new Function2<List<? extends fue>, Integer, Unit>(e()) { // from class: com.oplus.aiunit.vision.gi0
                        /* Return type fixed from 'java.lang.Object' to match base method */
                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list, Integer num) {
                            invoke((List<fue>) list, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(List<fue> list, int i4) {
                            ((di0.a) this.receiver).a(i4, list);
                        }
                    }));
                    unit3 = Unit.INSTANCE;
                }
                if (unit3 == null) {
                    kg8.H("AlbumSetMenuClickImpl", 3, new hi0(this));
                }
            } else if (i2 == R$string.base_comfirm_delete) {
                e().f3284a = "action_recycle_album";
                BottomMenuHelper d3 = d();
                TrackCallerEntry b3 = b();
                AlbumViewData albumViewData2 = this.d;
                if (albumViewData2 != null) {
                    str = albumViewData2.getTitle();
                }
                BottomMenuHelper.D(d3, "action_recycle_album", 0, null, b3, false, str, null, new BottomMenuHelper.LifecycleCallbackWrapper(qmb.c, new Function2<List<? extends fue>, Integer, Unit>(e()) { // from class: com.oplus.aiunit.vision.qi0
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list, Integer num) {
                        invoke((List<fue>) list, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<fue> list, int i4) {
                        ((di0.a) this.receiver).a(i4, list);
                    }
                }), 174);
            } else if (i2 == R$string.base_put_in_side_pane && (c2 = c()) != null) {
                Set<fue> selectedItems3 = f().getSelectedItems();
                if (!selectedItems3.isEmpty()) {
                    set = selectedItems3;
                } else {
                    set = null;
                }
                if (set != null) {
                    e().f3284a = "moveToSidePanel";
                    e().b = this.d;
                    d().w(MoveAlbumAction$OperationType.MOVE_TO_SIDEPANE, set, c2, b(), new BottomMenuHelper.LifecycleCallbackWrapper(qmb.c, new Function2<List<? extends fue>, Integer, Unit>(e()) { // from class: com.oplus.aiunit.vision.ki0
                        /* Return type fixed from 'java.lang.Object' to match base method */
                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list, Integer num) {
                            invoke((List<fue>) list, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(List<fue> list, int i4) {
                            ((di0.a) this.receiver).a(i4, list);
                        }
                    }));
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    kg8.H("AlbumSetMenuClickImpl", 3, new li0(this));
                }
            }
        }
    }

    public final TrackCallerEntry b() {
        String str;
        AlbumViewData albumViewData = this.d;
        if (albumViewData != null) {
            str = albumViewData.getId();
        } else {
            str = null;
        }
        return new TrackCallerEntry("main_tab_album_set_fragment", str, null, null, "main_album_set_page", 12, null);
    }

    public final AlbumMovable c() {
        Serializable serializable;
        Bundle bundle = this.g;
        if (bundle != null) {
            serializable = bundle.getSerializable("album_moveable_shortcut");
        } else {
            serializable = null;
        }
        if (serializable instanceof AlbumMovable) {
            return (AlbumMovable) serializable;
        }
        return null;
    }

    public final BottomMenuHelper d() {
        return (BottomMenuHelper) this.c.getValue();
    }

    public final a e() {
        return (a) this.e.getValue();
    }

    public final ej0 f() {
        return (ej0) this.b.getValue();
    }
}
