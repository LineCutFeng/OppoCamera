package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.abilities.album.MigrateStatus;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MainTabAlbumSetModel.kt */
@SourceDebugExtension({"SMAP\nMainTabAlbumSetModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabAlbumSetModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/model/MainTabAlbumSetModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,427:1\n1855#2,2:428\n1855#2,2:436\n1855#2,2:438\n1855#2,2:440\n1855#2,2:442\n1855#2,2:444\n1855#2,2:446\n1855#2,2:448\n1855#2,2:450\n17#3,6:430\n*S KotlinDebug\n*F\n+ 1 MainTabAlbumSetModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/model/MainTabAlbumSetModel\n*L\n169#1:428,2\n218#1:436,2\n224#1:438,2\n237#1:440,2\n343#1:442,2\n389#1:444,2\n394#1:446,2\n400#1:448,2\n407#1:450,2\n188#1:430,6\n*E\n"})
/* loaded from: classes8.dex */
public final class p4c extends com.oplus.gallery.framework.abilities.data.model.a<tf0<?>> implements o9e, qs4 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f8337a;
    public final wmc e;
    public final LinkedHashMap f;
    public final Lazy h;
    public final String b = "MainTabAlbumSetModel";
    public final Lazy c = LazyKt.lazy(c.INSTANCE);
    public final Lazy d = LazyKt.lazy(d.INSTANCE);
    public final Lazy g = LazyKt.lazy(a.INSTANCE);
    public volatile boolean i = true;
    public long j = -1;

    /* compiled from: MainTabAlbumSetModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<List<com.oplus.gallery.framework.abilities.data.model.a<wmc>>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<com.oplus.gallery.framework.abilities.data.model.a<wmc>> invoke() {
            return new ArrayList();
        }
    }

    /* compiled from: MainTabAlbumSetModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ int $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2) {
            super(0);
            this.$start = i;
            this.$count = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getItems. exception, start:" + this.$start + " count:" + this.$count;
        }
    }

    /* compiled from: MainTabAlbumSetModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<ArrayList<tf0<?>>> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayList<tf0<?>> invoke() {
            return new ArrayList<>();
        }
    }

    /* compiled from: MainTabAlbumSetModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<ig0> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ig0 invoke() {
            return new ig0(q1l.f8779a, "Local/AlbumGroupSort");
        }
    }

    /* compiled from: MainTabAlbumSetModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ Map<Integer, tf0<?>> $displayGroupMap;
        final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<wmc> $model;
        final /* synthetic */ StringBuilder $sbModelLog;
        final /* synthetic */ p4c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar, p4c p4c, StringBuilder sb, Map<Integer, tf0<?>> map) {
            super(0);
            this.$model = aVar;
            this.this$0 = p4c;
            this.$sbModelLog = sb;
            this.$displayGroupMap = map;
        }

        /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0090, code lost:
            if (r1.equals("/PersonPet/PersonPetAlbumSet") == false) goto L_0x00bd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0097, code lost:
            if (r1.equals("/Label/LabelAlbumSet") == false) goto L_0x00bd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x00a0, code lost:
            if (r1.equals("/local/MyAlbumSet") == false) goto L_0x00bd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x00a7, code lost:
            if (r1.equals("/Memories/MemoriesAlbumSet") == false) goto L_0x00bd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x00aa, code lost:
            r2 = 2;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 342
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.p4c.e.invoke():void");
        }
    }

    /* compiled from: MainTabAlbumSetModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ StringBuilder $sbModelLog;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(StringBuilder sb) {
            super(0);
            this.$sbModelLog = sb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadGroupInfo: " + ((Object) this.$sbModelLog);
        }
    }

    /* compiled from: MainTabAlbumSetModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.model.MainTabAlbumSetModel$notifyDirty$1", f = "MainTabAlbumSetModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Uri $uri;
        int label;
        final /* synthetic */ p4c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(p4c p4c, Uri uri, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = p4c;
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.this$0, this.$uri, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.notifyContentChanged(this.$uri);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MainTabAlbumSetModel.kt */
    @SourceDebugExtension({"SMAP\nMainTabAlbumSetModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabAlbumSetModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/model/MainTabAlbumSetModel$supportMap$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,427:1\n29#2:428\n81#3:429\n*S KotlinDebug\n*F\n+ 1 MainTabAlbumSetModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/model/MainTabAlbumSetModel$supportMap$2\n*L\n111#1:428\n111#1:429\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Boolean> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean T7;
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            Context applicationContext = context.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
            IMapAbility iMapAbility = (IMapAbility) (galleryApplication != null ? galleryApplication.a(IMapAbility.class) : th);
            if (iMapAbility != null) {
                try {
                    T7 = iMapAbility.T7();
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } else {
                T7 = false;
            }
            kg8.b("MainTabAlbumSetModel", 3, "MainTabAlbumSetModel isSupportMap " + T7);
            return Boolean.valueOf(T7);
        }
    }

    public p4c(boolean z) {
        super("/Local/mainTabAlbumSet");
        wmc wmc;
        this.f8337a = z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f = linkedHashMap;
        Lazy lazy = LazyKt.lazy(h.INSTANCE);
        this.h = lazy;
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_positive_order", this.f8337a);
        bundle.putBoolean("is_support_map", ((Boolean) lazy.getValue()).booleanValue());
        linkedHashMap.put("/Local/Shortcut", y45.d(ekl.a(bundle), "/Local/Shortcut"));
        linkedHashMap.put("/local/MyAlbumSet", y45.d(bundle, "/local/MyAlbumSet"));
        linkedHashMap.put("/Label/LabelAlbumSet", y45.d(bundle, "/Label/LabelAlbumSet"));
        linkedHashMap.put("/Memories/MemoriesAlbumSet", y45.d(bundle, "/Memories/MemoriesAlbumSet"));
        linkedHashMap.put("/PersonPet/PersonPetAlbumSet", y45.d(bundle, "/PersonPet/PersonPetAlbumSet"));
        linkedHashMap.put("/Local/mediaGroup", y45.d(bundle, "/Local/mediaGroup"));
        linkedHashMap.put("/local/MoreAlbumSet", y45.d(bundle, "/local/MoreAlbumSet"));
        MediaObject g2 = j45.g(t1l.g0);
        if (g2 instanceof wmc) {
            wmc = (wmc) g2;
        } else {
            wmc = null;
        }
        this.e = wmc;
    }

    public static int f(String str) {
        int hashCode = str.hashCode();
        if (hashCode != 202359635) {
            if (hashCode != 1446299101) {
                if (hashCode == 1577119753 && str.equals("/PersonPet/PersonPetAlbumSet")) {
                    return 2;
                }
            } else if (str.equals("/Label/LabelAlbumSet")) {
                return 5;
            }
        } else if (str.equals("/Memories/MemoriesAlbumSet")) {
            return 4;
        }
        return 1;
    }

    public final com.oplus.gallery.framework.abilities.data.model.a<wmc> e(String str) {
        com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar = (com.oplus.gallery.framework.abilities.data.model.a) this.f.get(str);
        if (aVar != null) {
            return aVar;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_positive_order", this.f8337a);
        bundle.putBoolean("is_support_map", ((Boolean) this.h.getValue()).booleanValue());
        return y45.d(bundle, str);
    }

    public final void g() {
        ((ArrayList) this.c.getValue()).clear();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StringBuilder sb = new StringBuilder();
        for (com.oplus.gallery.framework.abilities.data.model.a aVar : (List) this.g.getValue()) {
            qi8.b("AlbumTab#" + aVar.getModelType(), new e(aVar, this, sb, linkedHashMap));
        }
        kg8.c(this.b, 3, new f(sb));
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final List<fue> getAllPath() {
        ArrayList arrayList = new ArrayList();
        for (com.oplus.gallery.framework.abilities.data.model.a aVar : (List) this.g.getValue()) {
            arrayList.addAll(aVar.getAllPath());
        }
        return new ArrayList(arrayList);
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final int getCount() {
        return ((ArrayList) this.c.getValue()).size();
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final synchronized List<tf0<?>> getItems(int i, int i2) {
        int i3;
        ArrayList arrayList = (ArrayList) this.c.getValue();
        if (i >= 0 && i2 >= 1 && (i3 = i + i2) <= arrayList.size()) {
            List<tf0<?>> subList = arrayList.subList(i, i3);
            Intrinsics.checkNotNullExpressionValue(subList, "subList(...)");
            return subList;
        }
        kg8.H(this.b, 3, new b(i, i2));
        return CollectionsKt.emptyList();
    }

    public final void h(Uri uri) {
        this.i = true;
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO().plus(new CoroutineName("MainTabAlbumSetModel.notifyDirty")), null, new g(this, uri, null), 2, null);
    }

    public final void i(List<kg0> list) {
        Lazy lazy = this.g;
        ((List) lazy.getValue()).clear();
        List list2 = (List) lazy.getValue();
        for (kg0 kg0 : list) {
            int i = kg0.f6292a.f2347a;
            if (i == 0) {
                list2.add(e("/Local/Shortcut"));
            } else if (i == 1) {
                list2.add(e("/local/MyAlbumSet"));
            } else if (i == 2) {
                list2.add(e("/Label/LabelAlbumSet"));
                list2.add(e("/Memories/MemoriesAlbumSet"));
                list2.add(e("/PersonPet/PersonPetAlbumSet"));
            } else if (i == 3) {
                list2.add(e("/Local/mediaGroup"));
            } else if (i == 4) {
                list2.add(e("/local/MoreAlbumSet"));
            }
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final boolean isLoading() {
        for (com.oplus.gallery.framework.abilities.data.model.a aVar : (List) this.g.getValue()) {
            if (aVar.isLoading()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.o9e
    public final void onContentChanged(com.oplus.gallery.framework.abilities.data.model.a<?> aVar, Uri uri) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        h(uri);
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a, com.oplus.aiunit.vision.qs4
    public final void onContentDirty(Uri uri) {
        h(uri);
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void registerContentChangedListener(o9e o9e) {
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.registerContentChangedListener(o9e);
        for (com.oplus.gallery.framework.abilities.data.model.a aVar : this.f.values()) {
            aVar.registerContentChangedListener(this);
        }
        wmc wmc = this.e;
        if (wmc != null) {
            wmc.g0(this);
        }
        if (wmc != null) {
            wmc.Y(this);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final long reload() {
        if (yg0.f12544a == null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new xg0(null), 2, null);
        }
        if (!this.i) {
            return this.j;
        }
        synchronized (this) {
            fk0.f4173a.getClass();
            if (fk0.j.compareTo(MigrateStatus.START) <= 0) {
                fk0.j = MigrateStatus.MIGRATING;
                fk0.n().sendEmptyMessage(1);
            }
            this.i = false;
            StringBuilder sb = new StringBuilder();
            long currentTimeMillis = System.currentTimeMillis();
            if (!fk0.s()) {
                kg8.c(this.b, 3, s4c.INSTANCE);
                wmc wmc = this.e;
                if (wmc != null) {
                    wmc.l();
                }
                for (com.oplus.gallery.framework.abilities.data.model.a aVar : this.f.values()) {
                    aVar.clearDirty();
                }
            } else {
                wmc wmc2 = this.e;
                if (wmc2 != null) {
                    wmc2.a0();
                }
                List<kg0> list = (List) qi8.b("loadAlbumTabSort", new q4c(this));
                i(list);
                g();
                if (bi8.f2380a) {
                    for (kg0 kg0 : list) {
                        sb.append(kg0.f6292a.f2347a);
                        sb.append(",");
                    }
                }
            }
            kg8.c(this.b, 3, new r4c(System.currentTimeMillis() - currentTimeMillis, sb));
        }
        long k = MediaObject.k();
        this.j = k;
        return k;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void setPositiveOrder(boolean z) {
        this.f8337a = z;
        for (com.oplus.gallery.framework.abilities.data.model.a aVar : this.f.values()) {
            aVar.setPositiveOrder(z);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void unregisterContentChangedListener(o9e o9e) {
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.unregisterContentChangedListener(o9e);
        if (isEmptyListeners()) {
            for (com.oplus.gallery.framework.abilities.data.model.a aVar : this.f.values()) {
                aVar.unregisterContentChangedListener(this);
            }
            wmc wmc = this.e;
            if (wmc != null) {
                wmc.g0(this);
            }
        }
    }
}
