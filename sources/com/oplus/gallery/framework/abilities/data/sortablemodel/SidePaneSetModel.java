package com.oplus.gallery.framework.abilities.data.sortablemodel;

import android.content.Context;
import android.os.Bundle;
import androidx.webkit.ProxyConfig;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.a2l;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.efk;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.hj0;
import com.oplus.aiunit.vision.hrk;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jlk;
import com.oplus.aiunit.vision.ju5;
import com.oplus.aiunit.vision.kda;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.kji;
import com.oplus.aiunit.vision.kyc;
import com.oplus.aiunit.vision.nmk;
import com.oplus.aiunit.vision.shc;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.vi0;
import com.oplus.aiunit.vision.wke;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.zah;
import com.oplus.aiunit.vision.zb0;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SidePaneSetModel.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 ,2\u00020\u0001:\u0001-B!\u0012\u0006\u0010'\u001a\u00020\u0016\u0012\u0006\u0010(\u001a\u00020\u0005\u0012\b\b\u0002\u0010)\u001a\u00020\u000e¢\u0006\u0004\b*\u0010+J\u0012\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0016\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00020\u0007H\u0014J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014J\b\u0010\r\u001a\u00020\u000bH\u0014J\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eJ\u0018\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0014J\b\u0010\u0015\u001a\u00020\u0005H\u0014J\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0007H\u0016R\u001a\u0010\u001b\u001a\u00020\u000e8\u0016XD¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006."}, d2 = {"Lcom/oplus/gallery/framework/abilities/data/sortablemodel/SidePaneSetModel;", "Lcom/oplus/gallery/framework/abilities/data/sortablemodel/SortableAlbumSetModel;", "Lcom/oplus/gallery/framework/abilities/data/model/a;", "Lcom/oplus/gallery/business_lib/model/data/base/MediaObject;", "getCloudShareAlbumSetModel", "", "hasCloudData", "", "composeChildModel", "Lcom/oplus/aiunit/vision/wmc;", "mediaSet", "", "onPrepareMediaSet", "loadAndSortAlbumSets", "", "path", "removeFromSidePane", "Lcom/oplus/aiunit/vision/ju5;", "fromData", "toData", "onUpdateUserOrder", "loadFromCache", "", "getCloudShareAlbumCount", "isItemExist", "Lcom/oplus/aiunit/vision/fue;", "getAllPath", "logTag", "Ljava/lang/String;", "getLogTag", "()Ljava/lang/String;", "needCache", "Z", "Lcom/oplus/aiunit/vision/vi0;", "sharedAlbumSetModel$delegate", "Lkotlin/Lazy;", "getSharedAlbumSetModel", "()Lcom/oplus/aiunit/vision/vi0;", "sharedAlbumSetModel", RequestParamConstant.RSP_KEY_MODE, "isPositiveOrder", "modelName", "<init>", "(IZLjava/lang/String;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSidePaneSetModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SidePaneSetModel.kt\ncom/oplus/gallery/framework/abilities/data/sortablemodel/SidePaneSetModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,257:1\n1#2:258\n1855#3,2:259\n766#3:261\n857#3,2:262\n*S KotlinDebug\n*F\n+ 1 SidePaneSetModel.kt\ncom/oplus/gallery/framework/abilities/data/sortablemodel/SidePaneSetModel\n*L\n147#1:259,2\n163#1:261\n163#1:262,2\n*E\n"})
/* loaded from: classes9.dex */
public final class SidePaneSetModel extends SortableAlbumSetModel {
    public static final a Companion = new a();
    private static final String TAG = "SidePaneSetModel";
    private final String logTag;
    private boolean needCache;
    private final Lazy sharedAlbumSetModel$delegate;

    /* compiled from: SidePaneSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: SidePaneSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* compiled from: SidePaneSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SidePaneSetModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SidePaneSetModel sidePaneSetModel) {
            super(0);
            this.this$0 = sidePaneSetModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            if (e01.c().f()) {
                return Boolean.valueOf(this.this$0.hasCloudData());
            }
            return Boolean.FALSE;
        }
    }

    /* compiled from: SidePaneSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ List<nmk.a> $orderList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(List<nmk.a> list) {
            super(0);
            this.$orderList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("loadAndSortAlbumSets. order=");
            nmk nmk = nmk.f7656a;
            List<nmk.a> list = this.$orderList;
            Intrinsics.checkNotNullParameter(list, "<this>");
            StringBuilder sb2 = new StringBuilder();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                nmk.a aVar = (nmk.a) obj;
                sb2.append("[" + i + '|' + aVar.c() + '|' + aVar.a() + '|' + aVar.d() + "]\n");
                i = i2;
            }
            String sb3 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
            sb.append(sb3);
            return sb.toString();
        }
    }

    /* compiled from: SidePaneSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function1<wmc, Boolean> {
        final /* synthetic */ List<wmc> $allSystemAlbums;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<wmc> list) {
            super(1);
            this.$allSystemAlbums = list;
        }

        public final Boolean invoke(wmc wmc) {
            Intrinsics.checkNotNullParameter(wmc, "it");
            return Boolean.valueOf(this.$allSystemAlbums.contains(wmc) || (wmc instanceof nmk.b));
        }
    }

    /* compiled from: SidePaneSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $from;
        final /* synthetic */ int $to;
        final /* synthetic */ SidePaneSetModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i, int i2, SidePaneSetModel sidePaneSetModel) {
            super(0);
            this.$from = i;
            this.$to = i2;
            this.this$0 = sidePaneSetModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onUpdateUserOrder. out of range. from=" + this.$from + ", to=" + this.$to + ", count=" + this.this$0.getCount();
        }
    }

    /* compiled from: SidePaneSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $from;
        final /* synthetic */ int $fromIndex;
        final /* synthetic */ int $to;
        final /* synthetic */ int $toIndex;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i, int i2, int i3, int i4) {
            super(0);
            this.$from = i;
            this.$to = i2;
            this.$fromIndex = i3;
            this.$toIndex = i4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onUpdateUserOrder. invalid input. input index[");
            sb.append(this.$from);
            sb.append(", ");
            sb.append(this.$to);
            sb.append("], output index[");
            sb.append(this.$fromIndex);
            sb.append(", ");
            return kj1.a(sb, this.$toIndex, ']');
        }
    }

    /* compiled from: SidePaneSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $from;
        final /* synthetic */ int $fromIndex;
        final /* synthetic */ int $to;
        final /* synthetic */ int $toIndex;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i, int i2, int i3, int i4) {
            super(0);
            this.$from = i;
            this.$to = i2;
            this.$fromIndex = i3;
            this.$toIndex = i4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onUpdateUserOrder. success. input index[");
            sb.append(this.$from);
            sb.append(", ");
            sb.append(this.$to);
            sb.append("], output index[");
            sb.append(this.$fromIndex);
            sb.append(", ");
            return kj1.a(sb, this.$toIndex, ']');
        }
    }

    /* compiled from: SidePaneSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<vi0> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final vi0 invoke() {
            com.oplus.gallery.framework.abilities.data.model.a d = y45.d(new Bundle(), "/Shared/SharedAlbumSet");
            Intrinsics.checkNotNull(d, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.model.AlbumSetModel");
            return (vi0) d;
        }
    }

    public /* synthetic */ SidePaneSetModel(int i2, boolean z, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, z, (i3 & 4) != 0 ? "" : str);
    }

    private final com.oplus.gallery.framework.abilities.data.model.a<? extends MediaObject> getCloudShareAlbumSetModel() {
        getSharedAlbumSetModel().registerContentChangedListener(this);
        getSharedAlbumSetModel().reload();
        return new hrk(getSharedAlbumSetModel(), new c(this));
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

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public List<com.oplus.gallery.framework.abilities.data.model.a<? extends MediaObject>> composeChildModel() {
        com.oplus.gallery.framework.abilities.data.model.a<? extends MediaObject> cloudShareAlbumSetModel;
        Bundle bundle = new Bundle();
        int mode = getMode();
        int i2 = 3;
        if ((mode & 3) != 3) {
            int i3 = 4;
            if ((mode & 4) != 4) {
                i3 = 1;
                if ((mode & 1) != 1) {
                    i3 = 2;
                    if ((mode & 2) != 2) {
                        if ((mode & 512) == 512) {
                            i2 = 512;
                        }
                    }
                }
            }
            i2 = i3;
        }
        bundle.putInt(RequestParamConstant.RSP_KEY_MODE, i2);
        bundle.putBoolean("is_positive_order", isSubMediaSetPositiveOrder());
        ArrayList arrayList = new ArrayList();
        arrayList.add(y45.d(bundle, "Local/AllEntrySet"));
        fue e2 = t1l.g1.e(ProxyConfig.MATCH_ALL_SCHEMES);
        Intrinsics.checkNotNullExpressionValue(e2, "getChild(...)");
        arrayList.add(new zah(e2));
        arrayList.addAll(getCommonVirtualAlbums(bundle));
        arrayList.add(new hrk(y45.c(bundle, "/Local/RecycleAlbum"), b.INSTANCE));
        if ((getMode() & 1024) == 0 && (cloudShareAlbumSetModel = getCloudShareAlbumSetModel()) != null) {
            arrayList.add(cloudShareAlbumSetModel);
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel, com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public List<fue> getAllPath() {
        return new ArrayList(getPaths());
    }

    public final int getCloudShareAlbumCount() {
        return getSharedAlbumSetModel().getCount();
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public String getLogTag() {
        return this.logTag;
    }

    public final boolean isItemExist(wmc wmc) {
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        return getAlbumSets().contains(wmc);
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public void loadAndSortAlbumSets() {
        List<wmc> items;
        ArrayList arrayList;
        kyc kyc;
        List<Integer> c2;
        vi0 model = getModel();
        if (model != null) {
            int count = model.getCount();
            vi0 model2 = getModel();
            if (!(model2 == null || (items = model2.getItems(0, count)) == null)) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                wmc wmc = null;
                for (wmc wmc2 : items) {
                    if (wmc2.T() || !(wmc2 instanceof wke)) {
                        arrayList2.add(wmc2);
                        fue fue = wmc2.b;
                        Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
                        arrayList3.add(fue);
                        if (wmc2 instanceof kji) {
                            wmc = wmc2;
                        }
                    } else {
                        wke wke = (wke) wmc2;
                        arrayList2.addAll(new ArrayList(wke.O(0, wke.P())));
                        List<fue> o = wke.o();
                        Intrinsics.checkNotNullExpressionValue(o, "getAllPath(...)");
                        arrayList3.addAll(o);
                    }
                }
                List<nmk.a> c3 = nmk.f7656a.c();
                if (bi8.f2380a) {
                    kg8.c(getLogTag(), 3, new d(c3));
                }
                hj0 hj0 = hj0.f5100a;
                Intrinsics.checkNotNullParameter(arrayList2, "albumSets");
                ArrayList arrayList4 = new ArrayList();
                if (!arrayList2.isEmpty()) {
                    zb0 q = zb0.q();
                    q.getClass();
                    synchronized (zb0.G) {
                        arrayList = q.u;
                    }
                    Intrinsics.checkNotNullExpressionValue(arrayList, "getFixOrderAlbumBucketIds(...)");
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        Iterator it2 = arrayList2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                wmc wmc3 = (wmc) it2.next();
                                kda B = wmc3.B();
                                if (B instanceof kyc) {
                                    kyc = (kyc) B;
                                } else {
                                    kyc = null;
                                }
                                if (!(kyc == null || (c2 = kyc.c()) == null || !c2.contains(Integer.valueOf(intValue)) || arrayList4.contains(wmc3))) {
                                    arrayList4.add(wmc3);
                                    break;
                                }
                            }
                        }
                    }
                }
                if (wmc != null) {
                    arrayList4.add(wmc);
                }
                nmk nmk = nmk.f7656a;
                Intrinsics.checkNotNullParameter(arrayList4, "albumSets");
                Intrinsics.checkNotNullParameter(c3, "orderList");
                ArrayList arrayList5 = new ArrayList();
                if (!arrayList4.isEmpty()) {
                    Intrinsics.checkNotNullParameter(c3, "<this>");
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (nmk.a aVar : c3) {
                        linkedHashSet.add(Integer.valueOf(aVar.a()));
                    }
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        wmc wmc4 = (wmc) it3.next();
                        if (!linkedHashSet.contains(Integer.valueOf(wmc4.J()))) {
                            arrayList5.add(wmc4);
                        }
                    }
                }
                nmk nmk2 = nmk.f7656a;
                Intrinsics.checkNotNullParameter(arrayList2, "albumSets");
                Intrinsics.checkNotNullParameter(c3, "orderList");
                ArrayList arrayList6 = new ArrayList();
                if (!arrayList2.isEmpty() && !c3.isEmpty()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        wmc wmc5 = (wmc) it4.next();
                        linkedHashMap.put(Integer.valueOf(wmc5.J()), wmc5);
                    }
                    for (nmk.a aVar2 : c3) {
                        wmc wmc6 = (wmc) linkedHashMap.get(Integer.valueOf(aVar2.a()));
                        if (wmc6 == null) {
                            if (aVar2.e()) {
                                arrayList6.add(new nmk.b(aVar2, aVar2.b()));
                            }
                        } else if (!arrayList6.contains(wmc6)) {
                            arrayList6.add(wmc6);
                        }
                    }
                }
                Iterator it5 = arrayList5.iterator();
                while (it5.hasNext()) {
                    wmc wmc7 = (wmc) it5.next();
                    int indexOf = arrayList4.indexOf(wmc7);
                    if (indexOf > 0) {
                        arrayList6.add(arrayList6.indexOf((wmc) arrayList4.get(indexOf - 1)) + 1, wmc7);
                    } else {
                        arrayList6.add(0, wmc7);
                    }
                }
                nmk.f7656a.e(nmk.f(arrayList6, new e(arrayList4)));
                arrayList2.clear();
                ArrayList arrayList7 = new ArrayList();
                Iterator it6 = arrayList6.iterator();
                while (it6.hasNext()) {
                    Object next = it6.next();
                    if (!(((wmc) next) instanceof nmk.b)) {
                        arrayList7.add(next);
                    }
                }
                arrayList2.addAll(arrayList7);
                getAlbumSets().clear();
                getAlbumSets().addAll(arrayList2);
                getPaths().clear();
                getPaths().addAll(arrayList3);
            }
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public boolean loadFromCache() {
        if ((!getAlbumSets().isEmpty()) || !this.needCache) {
            return false;
        }
        for (nmk.a aVar : nmk.f7656a.c()) {
            fue b2 = fue.b(aVar.d());
            if (!aVar.f() && !Intrinsics.areEqual(b2, a2l.f1766a)) {
                ArrayList<wmc> albumSets = getAlbumSets();
                Intrinsics.checkNotNull(b2);
                jlk jlk = new jlk(b2, aVar.b());
                jlk.m = aVar.c();
                albumSets.add(jlk);
            }
        }
        this.needCache = false;
        return true;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public void onPrepareMediaSet(wmc wmc) {
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        wmc.q();
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public boolean onUpdateUserOrder(ju5 ju5, ju5 ju52) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(ju5, "fromData");
        Intrinsics.checkNotNullParameter(ju52, "toData");
        int i2 = ju5.f6050a;
        int i3 = ju52.f6050a;
        if (i2 < 0 || i2 >= getAlbumSets().size()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (i3 < 0 || i3 >= getAlbumSets().size()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                nmk nmk = nmk.f7656a;
                List<nmk.a> mutableList = CollectionsKt.toMutableList((Collection) nmk.c());
                int a2 = nmk.a(getAlbumSets().get(i2).J(), mutableList);
                int a3 = nmk.a(getAlbumSets().get(i3).J(), mutableList);
                if (a2 < 0 || a3 < 0 || a2 == a3) {
                    kg8.H(getLogTag(), 3, new g(i2, i3, a2, a3));
                    return false;
                }
                mutableList.add(a3, mutableList.remove(a2));
                nmk.e(mutableList);
                kg8.c(getLogTag(), 3, new h(i2, i3, a2, a3));
                return true;
            }
        }
        kg8.H(getLogTag(), 3, new f(i2, i3, this));
        return false;
    }

    public final void removeFromSidePane(String str) {
        shc shc;
        Intrinsics.checkNotNullParameter(str, "path");
        MediaObject f2 = fue.b(str).f();
        if (f2 instanceof shc) {
            shc = (shc) f2;
        } else {
            shc = null;
        }
        if (shc != null) {
            nmk nmk = nmk.f7656a;
            List<wmc> listOf = CollectionsKt.listOf(shc);
            Intrinsics.checkNotNullParameter(listOf, "mediaSets");
            List<nmk.a> mutableList = CollectionsKt.toMutableList((Collection) nmk.c());
            List<nmk.a> mutableList2 = CollectionsKt.toMutableList((Collection) nmk.c());
            ArrayList arrayList = new ArrayList();
            for (wmc wmc : listOf) {
                for (nmk.a aVar : mutableList2) {
                    if (wmc.J() == aVar.a()) {
                        arrayList.add(aVar);
                    }
                }
            }
            mutableList.removeAll(arrayList);
            nmk.e(mutableList);
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            context.getContentResolver().notifyChange(j45.f5743a, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SidePaneSetModel(int i2, boolean z, String str) {
        super(i2, "/Local/SidePaneSet", z, str);
        Intrinsics.checkNotNullParameter(str, "modelName");
        this.logTag = TAG;
        this.needCache = true;
        this.sharedAlbumSetModel$delegate = LazyKt.lazy(i.INSTANCE);
    }
}
