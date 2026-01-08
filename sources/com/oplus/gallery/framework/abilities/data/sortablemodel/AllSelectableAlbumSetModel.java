package com.oplus.gallery.framework.abilities.data.sortablemodel;

import android.os.Bundle;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mn4;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.vi0;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.zah;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: AllSelectableAlbumSetModel.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u0000 72\u00020\u0001:\u00018B!\u0012\u0006\u00102\u001a\u00020\u0004\u0012\u0006\u00103\u001a\u00020\u0006\u0012\b\b\u0002\u00104\u001a\u00020\u0014¢\u0006\u0004\b5\u00106J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0016\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\t0\bH\u0014J\b\u0010\f\u001a\u00020\u0004H\u0016J\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\u0006\u0010\u0013\u001a\u00020\u0004J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010\u0017\u001a\u00020\u0011R\u001a\u0010\u0018\u001a\u00020\u00148\u0016XD¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR$\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00048\u0006@BX\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0019R\u001b\u0010'\u001a\u00020\"8BX\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010*\u001a\u00020\"8BX\u0002¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010\u001eR\u0016\u0010,\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010\u001eR\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000f0\t8BX\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u000f0\t8BX\u0004¢\u0006\u0006\u001a\u0004\b0\u0010.¨\u00069"}, d2 = {"Lcom/oplus/gallery/framework/abilities/data/sortablemodel/AllSelectableAlbumSetModel;", "Lcom/oplus/gallery/framework/abilities/data/sortablemodel/SortableAlbumSetModel;", "Lcom/oplus/aiunit/vision/vi0;", RequestData.TYPE_MODEL, "", "ensureModelCount", "", "shouldAddNewTempAlbum", "", "Lcom/oplus/gallery/framework/abilities/data/model/a;", "Lcom/oplus/gallery/business_lib/model/data/base/MediaObject;", "composeChildModel", "getCount", "start", GalleryOpenProvider.COLUMN_COUNT, "Lcom/oplus/aiunit/vision/wmc;", "getItems", "", "loadAndSortAlbumSets", "getNewAlbumIndex", "", "name", "setNewAlbumName", "unregisterContentChangedListener", "logTag", "Ljava/lang/String;", "getLogTag", "()Ljava/lang/String;", "<set-?>", "myAlbumTitleIndex", "I", "getMyAlbumTitleIndex", "()I", "newAlbumName", "Lcom/oplus/aiunit/vision/zah;", "myAlbumSetTitleModel$delegate", "Lkotlin/Lazy;", "getMyAlbumSetTitleModel", "()Lcom/oplus/aiunit/vision/zah;", "myAlbumSetTitleModel", "emptyAlbumModel$delegate", "getEmptyAlbumModel", "emptyAlbumModel", "totalCount", "myAlbumSetModelCount", "getShortcutAlbumSetModel", "()Lcom/oplus/gallery/framework/abilities/data/model/a;", "shortcutAlbumSetModel", "getMyAlbumSetModel", "myAlbumSetModel", RequestParamConstant.RSP_KEY_MODE, "isPositiveOrder", "modelName", "<init>", "(IZLjava/lang/String;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class AllSelectableAlbumSetModel extends SortableAlbumSetModel {
    public static final a Companion = new a();
    private static final int INCREMENT_TWO = 2;
    private static final int INVALID_INDEX = -1;
    private static final String TAG = "AllSelectableAlbumSetModel";
    private final Lazy emptyAlbumModel$delegate;
    private final String logTag;
    private int myAlbumSetModelCount;
    private final Lazy myAlbumSetTitleModel$delegate;
    private int myAlbumTitleIndex;
    private String newAlbumName;
    private int totalCount;

    /* compiled from: AllSelectableAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: AllSelectableAlbumSetModel.kt */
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

    /* compiled from: AllSelectableAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<zah> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final zah invoke() {
            return new zah(t1l.Z0);
        }
    }

    /* compiled from: AllSelectableAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getItems: model as? ComplexSetModel fail";
        }
    }

    /* compiled from: AllSelectableAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<zah> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final zah invoke() {
            return new zah(t1l.b1);
        }
    }

    /* compiled from: AllSelectableAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ String $name;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(0);
            this.$name = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setNewAlbumName. name=" + this.$name;
        }
    }

    public /* synthetic */ AllSelectableAlbumSetModel(int i, boolean z, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, z, (i2 & 4) != 0 ? "" : str);
    }

    private final int ensureModelCount(vi0 vi0) {
        int count = vi0.getCount();
        if (count != -1) {
            return count;
        }
        vi0.reload();
        return vi0.getCount();
    }

    private final zah getEmptyAlbumModel() {
        return (zah) this.emptyAlbumModel$delegate.getValue();
    }

    private final com.oplus.gallery.framework.abilities.data.model.a<wmc> getMyAlbumSetModel() {
        Bundle bundle = new Bundle();
        bundle.putInt(RequestParamConstant.RSP_KEY_MODE, getMode());
        bundle.putBoolean("is_positive_order", isSubMediaSetPositiveOrder());
        return y45.d(bundle, "Local/CacheMyAlbum");
    }

    private final zah getMyAlbumSetTitleModel() {
        return (zah) this.myAlbumSetTitleModel$delegate.getValue();
    }

    private final com.oplus.gallery.framework.abilities.data.model.a<wmc> getShortcutAlbumSetModel() {
        Bundle bundle = new Bundle();
        bundle.putInt(RequestParamConstant.RSP_KEY_MODE, getMode());
        bundle.putBoolean("is_positive_order", isSubMediaSetPositiveOrder());
        return y45.d(bundle, "/Local/Shortcut/selection");
    }

    private final boolean shouldAddNewTempAlbum() {
        if (this.newAlbumName != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public List<com.oplus.gallery.framework.abilities.data.model.a<? extends MediaObject>> composeChildModel() {
        Object obj;
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            arrayList.add(getShortcutAlbumSetModel());
            arrayList.add(getMyAlbumSetTitleModel());
            arrayList.add(new zah(t1l.Y0));
            if (shouldAddNewTempAlbum()) {
                wmc packedMediaSet = getEmptyAlbumModel().getPackedMediaSet();
                if (packedMediaSet != null) {
                    packedMediaSet.e0(this.newAlbumName);
                }
                arrayList.add(getEmptyAlbumModel());
            }
            obj = Result.m99constructorimpl(Boolean.valueOf(arrayList.add(getMyAlbumSetModel())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            kg8.c(TAG, 3, b.INSTANCE);
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel, com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public int getCount() {
        int i;
        this.myAlbumTitleIndex = getShortcutAlbumSetModel().getCount();
        vi0 model = getModel();
        if (model != null) {
            i = model.getCount();
        } else {
            i = 0;
        }
        this.totalCount = i;
        return i;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel, com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public List<wmc> getItems(int i, int i2) {
        mn4 mn4;
        int i3 = this.totalCount;
        if (i3 <= 0) {
            return CollectionsKt.emptyList();
        }
        int i4 = i3 - 1;
        int intValue = ((Number) tgc.f(Integer.valueOf(i), 0, Integer.valueOf(i4))).intValue();
        int intValue2 = ((Number) tgc.f(Integer.valueOf((i + i2) - 1), 0, Integer.valueOf(i4))).intValue();
        vi0 model = getModel();
        if (model instanceof mn4) {
            mn4 = (mn4) model;
        } else {
            mn4 = null;
        }
        if (mn4 == null) {
            kg8.H(TAG, 3, d.INSTANCE);
            return CollectionsKt.emptyList();
        }
        List<vi0> mutableList = ArraysKt.toMutableList(mn4.d);
        if (this.myAlbumSetModelCount == 0 && !shouldAddNewTempAlbum()) {
            TypeIntrinsics.asMutableCollection(mutableList).remove(getMyAlbumSetModel());
        }
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        for (vi0 vi0 : mutableList) {
            int ensureModelCount = ensureModelCount(vi0);
            int intValue3 = ((Number) tgc.g(Integer.valueOf(intValue - i5), 0)).intValue();
            int intValue4 = ((Number) tgc.g(Integer.valueOf(intValue2 - i5), 0)).intValue() - intValue3;
            if (intValue4 >= 0 && ensureModelCount > 0 && arrayList.size() < i2) {
                int intValue5 = ((Number) tgc.s(Integer.valueOf(intValue4 + 1), Integer.valueOf(ensureModelCount - intValue3))).intValue();
                if (intValue3 >= 0 && intValue3 < ensureModelCount && intValue5 > 0) {
                    arrayList.addAll(vi0.getItems(intValue3, intValue5));
                }
                i5 += ensureModelCount;
            } else if (arrayList.size() >= i2) {
                break;
            }
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public String getLogTag() {
        return this.logTag;
    }

    public final int getMyAlbumTitleIndex() {
        return this.myAlbumTitleIndex;
    }

    public final int getNewAlbumIndex() {
        int i = this.myAlbumTitleIndex;
        if (i != -1) {
            return 2 + i;
        }
        return 2;
    }

    public final void setNewAlbumName(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        kg8.c(TAG, 3, new f(str));
        this.newAlbumName = str;
    }

    public final void unregisterContentChangedListener() {
        vi0 model = getModel();
        if (model != null) {
            model.unregisterContentChangedListener(this);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AllSelectableAlbumSetModel(int i, boolean z, String str) {
        super(i, "/Local/AllSelectableSet", z, str);
        Intrinsics.checkNotNullParameter(str, "modelName");
        this.logTag = TAG;
        this.myAlbumTitleIndex = -1;
        this.myAlbumSetTitleModel$delegate = LazyKt.lazy(e.INSTANCE);
        this.emptyAlbumModel$delegate = LazyKt.lazy(c.INSTANCE);
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public void loadAndSortAlbumSets() {
    }
}
