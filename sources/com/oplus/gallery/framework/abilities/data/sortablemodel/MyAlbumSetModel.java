package com.oplus.gallery.framework.abilities.data.sortablemodel;

import android.content.Context;
import android.os.Bundle;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.ju5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kgd;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.lgd;
import com.oplus.aiunit.vision.nd5;
import com.oplus.aiunit.vision.nmk;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.ys2;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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

/* compiled from: MyAlbumSetModel.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 (2\u00020\u0001:\u0001)B)\u0012\u0006\u0010#\u001a\u00020\u0010\u0012\u0006\u0010$\u001a\u00020\r\u0012\b\b\u0002\u0010%\u001a\u00020\u001b\u0012\u0006\u0010\u0019\u001a\u00020\r¢\u0006\u0004\b&\u0010'J\u0016\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00030\u0002H\u0014J\u0016\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H\u0016J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014J\b\u0010\u000f\u001a\u00020\bH\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00022\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002J\u0014\u0010\u0018\u001a\u00020\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002R\u0014\u0010\u0019\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u001b8\u0016XD¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006*"}, d2 = {"Lcom/oplus/gallery/framework/abilities/data/sortablemodel/MyAlbumSetModel;", "Lcom/oplus/gallery/framework/abilities/data/sortablemodel/SortableAlbumSetModel;", "", "Lcom/oplus/gallery/framework/abilities/data/model/a;", "Lcom/oplus/gallery/business_lib/model/data/base/MediaObject;", "composeChildModel", "Lcom/oplus/aiunit/vision/fue;", "pathList", "", "moveInSidePane", "Lcom/oplus/aiunit/vision/ju5;", TypedValues.TransitionType.S_FROM, TypedValues.TransitionType.S_TO, "", "onUpdateUserOrder", "loadAndSortAlbumSets", "", "getCount", "start", GalleryOpenProvider.COLUMN_COUNT, "Lcom/oplus/aiunit/vision/wmc;", "getItems", "queryImmutablePath", "paths", "isCanMoveInSidePane", "supportMap", "Z", "", "logTag", "Ljava/lang/String;", "getLogTag", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/lgd;", "myCacheAlbumSetModel", "Lcom/oplus/aiunit/vision/lgd;", RequestParamConstant.RSP_KEY_MODE, "isPositiveOrder", "modelName", "<init>", "(IZLjava/lang/String;Z)V", "Companion", com.baidu.mapauto.auth.net.a.b, "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMyAlbumSetModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyAlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/sortablemodel/MyAlbumSetModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n1855#2:122\n1856#2:124\n1#3:123\n*S KotlinDebug\n*F\n+ 1 MyAlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/sortablemodel/MyAlbumSetModel\n*L\n67#1:122\n67#1:124\n*E\n"})
/* loaded from: classes9.dex */
public final class MyAlbumSetModel extends SortableAlbumSetModel {
    public static final a Companion = new a();
    private static final String TAG = "MyAlbumSetModel";
    private final String logTag;
    private lgd myCacheAlbumSetModel;
    private final boolean supportMap;

    /* compiled from: MyAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: MyAlbumSetModel.kt */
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

    /* compiled from: MyAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ List<wmc> $clickedSets;
        final /* synthetic */ List<fue> $pathList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<fue> list, List<wmc> list2) {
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

    /* compiled from: MyAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $albumTotalCount;
        final /* synthetic */ int $fromIndex;
        final /* synthetic */ int $toIndex;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, int i2, int i3) {
            super(0);
            this.$fromIndex = i;
            this.$toIndex = i2;
            this.$albumTotalCount = i3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onUpdateUserOrder. out of range. from=" + this.$fromIndex + ", to=" + this.$toIndex + ", count=" + this.$albumTotalCount;
        }
    }

    /* compiled from: MyAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ ju5 $from;
        final /* synthetic */ int $fromIndex;
        final /* synthetic */ ju5 $to;
        final /* synthetic */ int $toIndex;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, int i2, ju5 ju5, ju5 ju52) {
            super(0);
            this.$fromIndex = i;
            this.$toIndex = i2;
            this.$from = ju5;
            this.$to = ju52;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onUpdateUserOrder. input index[");
            sb.append(this.$fromIndex);
            sb.append(", ");
            sb.append(this.$toIndex);
            sb.append("] albumId[");
            sb.append(this.$from.c);
            sb.append(", ");
            return kj1.a(sb, this.$to.c, ']');
        }
    }

    public /* synthetic */ MyAlbumSetModel(int i, boolean z, String str, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, z, (i2 & 4) != 0 ? "" : str, z2);
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public List<com.oplus.gallery.framework.abilities.data.model.a<? extends MediaObject>> composeChildModel() {
        Object obj;
        lgd lgd;
        Bundle bundle = new Bundle();
        bundle.putInt(RequestParamConstant.RSP_KEY_MODE, getMode());
        bundle.putBoolean("is_positive_order", isSubMediaSetPositiveOrder());
        bundle.putBoolean("is_support_map", this.supportMap);
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            com.oplus.gallery.framework.abilities.data.model.a d2 = y45.d(bundle, "Local/CacheMyAlbum");
            if (d2 instanceof lgd) {
                lgd = (lgd) d2;
            } else {
                lgd = null;
            }
            this.myCacheAlbumSetModel = lgd;
            obj = Result.m99constructorimpl(Boolean.valueOf(arrayList.add(d2)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            kg8.s(TAG, 3, null, b.INSTANCE, 4);
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel, com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public int getCount() {
        lgd lgd = this.myCacheAlbumSetModel;
        if (lgd != null) {
            return lgd.getCount();
        }
        return -1;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel, com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public List<wmc> getItems(int i, int i2) {
        List<wmc> items;
        lgd lgd = this.myCacheAlbumSetModel;
        if (lgd == null || (items = lgd.getItems(i, i2)) == null) {
            return CollectionsKt.emptyList();
        }
        return items;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public String getLogTag() {
        return this.logTag;
    }

    public final boolean isCanMoveInSidePane(List<fue> list) {
        Intrinsics.checkNotNullParameter(list, "paths");
        if (this.myCacheAlbumSetModel == null) {
            return false;
        }
        Intrinsics.checkNotNullParameter(list, "paths");
        for (fue fue : list) {
            nmk nmk = nmk.f7656a;
            String fue2 = fue.toString();
            Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
            if (!nmk.b(fue2)) {
                return true;
            }
        }
        return false;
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
        kg8.c(TAG, 3, new c(list, arrayList));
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
        Intrinsics.checkNotNullParameter(ju5, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(ju52, TypedValues.TransitionType.S_TO);
        int count = getCount();
        boolean z3 = false;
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
                }
                ys2.getClass();
                ys2.l(ju5.c, ju52.c, z3, true);
                kg8.c(TAG, 3, new e(i, i2, ju5, ju52));
                return true;
            }
        }
        kg8.H(getLogTag(), 3, new d(i, i2, count));
        return false;
    }

    public final List<fue> queryImmutablePath() {
        kgd kgd;
        List<fue> list;
        lgd lgd = this.myCacheAlbumSetModel;
        if (lgd != null) {
            wmc mediaSet = lgd.getMediaSet();
            if (mediaSet instanceof kgd) {
                kgd = (kgd) mediaSet;
            } else {
                kgd = null;
            }
            if (kgd != null) {
                int j0 = kgd.j0();
                ys2.f12691a.getClass();
                list = ys2.e(j0, CollectionsKt.emptyList(), kgd.r);
            } else {
                list = CollectionsKt.emptyList();
            }
            if (list != null) {
                return list;
            }
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MyAlbumSetModel(int i, boolean z, String str, boolean z2) {
        super(i, "/local/MyAlbumSet", z, str);
        Intrinsics.checkNotNullParameter(str, "modelName");
        this.supportMap = z2;
        this.logTag = TAG;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public void loadAndSortAlbumSets() {
    }
}
