package com.oplus.gallery.framework.abilities.data.sortablemodel;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.aim;
import com.oplus.aiunit.vision.b2l;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.efk;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.hh0;
import com.oplus.aiunit.vision.hj0;
import com.oplus.aiunit.vision.hrk;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.ju5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mp0;
import com.oplus.aiunit.vision.nd5;
import com.oplus.aiunit.vision.nmk;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.vi0;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.ys2;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: AllAlbumSetModel.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 D2\u00020\u0001:\u0001EB!\u0012\u0006\u0010?\u001a\u00020\u0007\u0012\u0006\u0010@\u001a\u00020\u0005\u0012\b\b\u0002\u0010A\u001a\u00020&¢\u0006\u0004\bB\u0010CJ\u0012\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0016\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00020\tH\u0014J\b\u0010\u000f\u001a\u00020\fH\u0014J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0014J*\u0010\u0018\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\t2\b\b\u0002\u0010\u0017\u001a\u00020\nH\u0007J*\u0010\u0019\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\t2\b\b\u0002\u0010\u0017\u001a\u00020\nH\u0007J\u000e\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0005J\u0006\u0010\u001c\u001a\u00020\u0007J\u0016\u0010\u001f\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\tH\u0016J\b\u0010 \u001a\u00020\u0007H\u0016J\u001e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007H\u0016J\b\u0010#\u001a\u00020\u0005H\u0016J\u000e\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u0007R\u001a\u0010'\u001a\u00020&8\u0016XD¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u0010/\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R$\u00101\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u00078\u0006@BX\u000e¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u00109\u001a\u0002058BX\u0002¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010=\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006F"}, d2 = {"Lcom/oplus/gallery/framework/abilities/data/sortablemodel/AllAlbumSetModel;", "Lcom/oplus/gallery/framework/abilities/data/sortablemodel/SortableAlbumSetModel;", "Lcom/oplus/gallery/framework/abilities/data/model/a;", "Lcom/oplus/gallery/business_lib/model/data/base/MediaObject;", "getCloudShareAlbumSetModel", "", "hasCloudData", "", "start", "", "Lcom/oplus/aiunit/vision/wmc;", "list", "", "findMoreTitleIndexIfNeed", "composeChildModel", "loadAndSortAlbumSets", "Lcom/oplus/aiunit/vision/ju5;", TypedValues.TransitionType.S_FROM, TypedValues.TransitionType.S_TO, "onUpdateUserOrder", "targetAlbum", "Lcom/oplus/aiunit/vision/hh0;", "orderList", "moreTitle", "isAlbumInLastOfFrequentAlbum", "isAlbumInFirstOfMoreAlbum", "show", "setShareAlbumCoverShow", "getCloudShareAlbumCount", "Lcom/oplus/aiunit/vision/fue;", "pathList", "moveInSidePane", "getCount", GalleryOpenProvider.COLUMN_COUNT, "getItems", "isLoading", "titleIndex", "setMoreAlbumTitleIndex", "", "logTag", "Ljava/lang/String;", "getLogTag", "()Ljava/lang/String;", "moreAlbumTitle$delegate", "Lkotlin/Lazy;", "getMoreAlbumTitle", "()Lcom/oplus/aiunit/vision/wmc;", "moreAlbumTitle", "<set-?>", "moreAlbumTitleIndex", "I", "getMoreAlbumTitleIndex", "()I", "Lcom/oplus/aiunit/vision/vi0;", "sharedAlbumSetModel$delegate", "getSharedAlbumSetModel", "()Lcom/oplus/aiunit/vision/vi0;", "sharedAlbumSetModel", "Lcom/oplus/aiunit/vision/mp0;", "cacheAlbumSetModel", "Lcom/oplus/aiunit/vision/mp0;", "needFindMoreIndex", "Z", RequestParamConstant.RSP_KEY_MODE, "isPositiveOrder", "modelName", "<init>", "(IZLjava/lang/String;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAllAlbumSetModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AllAlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/sortablemodel/AllAlbumSetModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,219:1\n1#2:220\n1855#3,2:221\n350#3,7:223\n*S KotlinDebug\n*F\n+ 1 AllAlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/sortablemodel/AllAlbumSetModel\n*L\n171#1:221,2\n195#1:223,7\n*E\n"})
/* loaded from: classes9.dex */
public final class AllAlbumSetModel extends SortableAlbumSetModel {
    public static final a Companion = new a();
    private static final String TAG = "AllAlbumSetModel";
    private mp0 cacheAlbumSetModel;
    private final String logTag;
    private final Lazy moreAlbumTitle$delegate;
    private int moreAlbumTitleIndex;
    private boolean needFindMoreIndex;
    private final Lazy sharedAlbumSetModel$delegate;

    /* compiled from: AllAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: AllAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "composeChildModel: get cacheAlbum err";
        }
    }

    /* compiled from: AllAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ AllAlbumSetModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AllAlbumSetModel allAlbumSetModel) {
            super(0);
            this.this$0 = allAlbumSetModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            if (e01.c().f()) {
                return Boolean.valueOf(this.this$0.hasCloudData());
            }
            return Boolean.FALSE;
        }
    }

    /* compiled from: AllAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<wmc> {
        final /* synthetic */ int $mode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i) {
            super(0);
            this.$mode = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wmc invoke() {
            int i = this.$mode;
            fue fue = t1l.b1;
            Intrinsics.checkNotNullParameter(fue, "path");
            if ((i & 2048) != 0) {
                fue = b2l.a(fue, "FilterLocal");
            }
            wmc h = j45.h(fue);
            Intrinsics.checkNotNull(h);
            return h;
        }
    }

    /* compiled from: AllAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ List<wmc> $clickedSets;
        final /* synthetic */ List<fue> $pathList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<fue> list, List<wmc> list2) {
            super(0);
            this.$pathList = list;
            this.$clickedSets = list2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("moveInSidePane pathList.size=");
            nd5.a(this.$pathList, sb, " clickedSets.size=");
            return dic.a(this.$clickedSets, sb);
        }
    }

    /* compiled from: AllAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<vi0> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final vi0 invoke() {
            com.oplus.gallery.framework.abilities.data.model.a d = y45.d(new Bundle(), "/Shared/SharedAlbumSet");
            Intrinsics.checkNotNull(d, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.model.AlbumSetModel");
            return (vi0) d;
        }
    }

    public /* synthetic */ AllAlbumSetModel(int i, boolean z, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, z, (i2 & 4) != 0 ? "" : str);
    }

    private final void findMoreTitleIndexIfNeed(int i, List<? extends wmc> list) {
        boolean z;
        if (this.needFindMoreIndex) {
            Iterator<? extends wmc> it = list.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (((wmc) it.next()) instanceof aim) {
                    break;
                } else {
                    i2++;
                }
            }
            Integer valueOf = Integer.valueOf(i2);
            if (valueOf.intValue() != -1) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                valueOf = null;
            }
            if (valueOf != null) {
                this.moreAlbumTitleIndex = valueOf.intValue() + i;
                this.needFindMoreIndex = false;
            }
        }
    }

    private final com.oplus.gallery.framework.abilities.data.model.a<? extends MediaObject> getCloudShareAlbumSetModel() {
        getSharedAlbumSetModel().registerContentChangedListener(this);
        getSharedAlbumSetModel().reload();
        return new hrk(getSharedAlbumSetModel(), new c(this));
    }

    private final wmc getMoreAlbumTitle() {
        return (wmc) this.moreAlbumTitle$delegate.getValue();
    }

    private final vi0 getSharedAlbumSetModel() {
        return (vi0) this.sharedAlbumSetModel$delegate.getValue();
    }

    /* access modifiers changed from: private */
    public final boolean hasCloudData() {
        vi0 sharedAlbumSetModel = getSharedAlbumSetModel();
        if (sharedAlbumSetModel.getCount() <= 0) {
            wmc packedMediaSet = sharedAlbumSetModel.getPackedMediaSet();
            Intrinsics.checkNotNull(packedMediaSet, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.share.SharedAlbumSet");
            if (((efk) packedMediaSet).x <= 0) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean isAlbumInFirstOfMoreAlbum$default(AllAlbumSetModel allAlbumSetModel, wmc wmc, List list, wmc wmc2, int i, Object obj) {
        if ((i & 4) != 0) {
            wmc2 = allAlbumSetModel.getMoreAlbumTitle();
        }
        return allAlbumSetModel.isAlbumInFirstOfMoreAlbum(wmc, list, wmc2);
    }

    public static /* synthetic */ boolean isAlbumInLastOfFrequentAlbum$default(AllAlbumSetModel allAlbumSetModel, wmc wmc, List list, wmc wmc2, int i, Object obj) {
        if ((i & 4) != 0) {
            wmc2 = allAlbumSetModel.getMoreAlbumTitle();
        }
        return allAlbumSetModel.isAlbumInLastOfFrequentAlbum(wmc, list, wmc2);
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public List<com.oplus.gallery.framework.abilities.data.model.a<? extends MediaObject>> composeChildModel() {
        Object obj;
        com.oplus.gallery.framework.abilities.data.model.a<? extends MediaObject> cloudShareAlbumSetModel;
        mp0 mp0;
        Bundle bundle = new Bundle();
        bundle.putInt(RequestParamConstant.RSP_KEY_MODE, getMode());
        bundle.putBoolean("is_positive_order", isSubMediaSetPositiveOrder());
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            com.oplus.gallery.framework.abilities.data.model.a d2 = y45.d(bundle, "Local/CacheAlbum");
            if (d2 instanceof mp0) {
                mp0 = (mp0) d2;
            } else {
                mp0 = null;
            }
            this.cacheAlbumSetModel = mp0;
            obj = Result.m99constructorimpl(Boolean.valueOf(arrayList.add(d2)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            kg8.u(TAG, null, b.INSTANCE, 2);
        }
        if ((getMode() & 1024) == 0 && (cloudShareAlbumSetModel = getCloudShareAlbumSetModel()) != null) {
            arrayList.add(cloudShareAlbumSetModel);
        }
        return arrayList;
    }

    public final int getCloudShareAlbumCount() {
        return getSharedAlbumSetModel().getCount();
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel, com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public int getCount() {
        mp0 mp0 = this.cacheAlbumSetModel;
        if (mp0 != null) {
            return mp0.getCount();
        }
        return -1;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel, com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public List<wmc> getItems(int i, int i2) {
        List<wmc> list;
        mp0 mp0 = this.cacheAlbumSetModel;
        if (mp0 == null || (list = mp0.getItems(i, i2)) == null) {
            list = CollectionsKt.emptyList();
        }
        findMoreTitleIndexIfNeed(i, list);
        return list;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public String getLogTag() {
        return this.logTag;
    }

    public final int getMoreAlbumTitleIndex() {
        return this.moreAlbumTitleIndex;
    }

    @VisibleForTesting(otherwise = 2)
    public final boolean isAlbumInFirstOfMoreAlbum(wmc wmc, List<hh0> list, wmc wmc2) {
        Intrinsics.checkNotNullParameter(list, "orderList");
        Intrinsics.checkNotNullParameter(wmc2, "moreTitle");
        if (wmc == null) {
            return false;
        }
        hj0 hj0 = hj0.f5100a;
        int a2 = hj0.a(wmc2, list);
        int a3 = hj0.a(wmc, list);
        if (a2 < 0 || a3 <= 0 || a3 - a2 != 1) {
            return false;
        }
        return true;
    }

    @VisibleForTesting(otherwise = 2)
    public final boolean isAlbumInLastOfFrequentAlbum(wmc wmc, List<hh0> list, wmc wmc2) {
        Intrinsics.checkNotNullParameter(list, "orderList");
        Intrinsics.checkNotNullParameter(wmc2, "moreTitle");
        if (wmc == null) {
            return false;
        }
        hj0 hj0 = hj0.f5100a;
        int a2 = hj0.a(wmc2, list);
        int a3 = hj0.a(wmc, list);
        if (a2 <= 0 || a3 < 0 || a2 - a3 != 1) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel, com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public boolean isLoading() {
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public void loadAndSortAlbumSets() {
        this.needFindMoreIndex = true;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel, com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable
    public synchronized void moveInSidePane(List<fue> list) {
        Intrinsics.checkNotNullParameter(list, "pathList");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            wmc wmc = null;
            if (!it.hasNext()) {
                break;
            }
            MediaObject l = j45.l((fue) it.next());
            if (l instanceof wmc) {
                wmc = (wmc) l;
            }
            if (wmc != null) {
                arrayList.add(wmc);
            }
        }
        kg8.i(TAG, new e(list, arrayList), 2);
        nmk.f7656a.d(arrayList);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.getContentResolver().notifyChange(j45.f5743a, null);
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public boolean onUpdateUserOrder(ju5 ju5, ju5 ju52) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(ju5, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(ju52, TypedValues.TransitionType.S_TO);
        int count = getCount();
        IntRange intRange = new IntRange(0, count);
        int i = ju5.f6050a;
        int i2 = ju52.f6050a;
        int first = intRange.getFirst();
        if (i > intRange.getLast() || first > i) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            int first2 = intRange.getFirst();
            if (i2 > intRange.getLast() || first2 > i2) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                ys2 ys2 = ys2.f12691a;
                if (i > i2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ys2.getClass();
                int i3 = ju5.c;
                int i4 = ju52.c;
                ys2.l(i3, i4, z3, false);
                kg8.e(TAG, "onUpdateUserOrder. input index[" + i + ", " + i2 + "] albumId[" + i3 + ", " + i4 + ']', null);
                return true;
            }
        }
        String logTag = getLogTag();
        StringBuilder a2 = bl2.a("onUpdateUserOrder. out of range. from=", i, ", to=", i2, ", count=");
        a2.append(count);
        kg8.K(logTag, a2.toString(), null);
        return false;
    }

    public final void setMoreAlbumTitleIndex(int i) {
        this.moreAlbumTitleIndex = i;
    }

    public final void setShareAlbumCoverShow(boolean z) {
        efk efk;
        wmc packedMediaSet = getSharedAlbumSetModel().getPackedMediaSet();
        if (packedMediaSet instanceof efk) {
            efk = (efk) packedMediaSet;
        } else {
            efk = null;
        }
        if (efk != null) {
            efk.z = z;
            efk.W(null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AllAlbumSetModel(int i, boolean z, String str) {
        super(i, "/Local/AllSet", z, str);
        Intrinsics.checkNotNullParameter(str, "modelName");
        this.logTag = TAG;
        this.moreAlbumTitle$delegate = LazyKt.lazy(new d(i));
        this.moreAlbumTitleIndex = -1;
        this.sharedAlbumSetModel$delegate = LazyKt.lazy(f.INSTANCE);
    }
}
