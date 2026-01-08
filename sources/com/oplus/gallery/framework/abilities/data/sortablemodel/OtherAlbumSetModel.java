package com.oplus.gallery.framework.abilities.data.sortablemodel;

import android.content.Context;
import android.os.Bundle;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.dle;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.ju5;
import com.oplus.aiunit.vision.kg8;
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

/* compiled from: OtherAlbumSetModel.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 #2\u00020\u0001:\u0001$B!\u0012\u0006\u0010\u001e\u001a\u00020\u0010\u0012\u0006\u0010\u001f\u001a\u00020\u000b\u0012\b\b\u0002\u0010 \u001a\u00020\u0016¢\u0006\u0004\b!\u0010\"J\u0016\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00030\u0002H\u0014J\b\u0010\u0007\u001a\u00020\u0006H\u0014J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0014J\u0016\u0010\u000f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00022\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0016R\u001a\u0010\u0017\u001a\u00020\u00168\u0016XD¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006%"}, d2 = {"Lcom/oplus/gallery/framework/abilities/data/sortablemodel/OtherAlbumSetModel;", "Lcom/oplus/gallery/framework/abilities/data/sortablemodel/SortableAlbumSetModel;", "", "Lcom/oplus/gallery/framework/abilities/data/model/a;", "Lcom/oplus/gallery/business_lib/model/data/base/MediaObject;", "composeChildModel", "", "loadAndSortAlbumSets", "Lcom/oplus/aiunit/vision/ju5;", TypedValues.TransitionType.S_FROM, TypedValues.TransitionType.S_TO, "", "onUpdateUserOrder", "Lcom/oplus/aiunit/vision/fue;", "pathList", "moveInSidePane", "", "getCount", "start", GalleryOpenProvider.COLUMN_COUNT, "Lcom/oplus/aiunit/vision/wmc;", "getItems", "", "logTag", "Ljava/lang/String;", "getLogTag", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/dle;", "otherCacheAlbumSetModel", "Lcom/oplus/aiunit/vision/dle;", RequestParamConstant.RSP_KEY_MODE, "isPositiveOrder", "modelName", "<init>", "(IZLjava/lang/String;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOtherAlbumSetModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OtherAlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/sortablemodel/OtherAlbumSetModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n1855#2,2:109\n*S KotlinDebug\n*F\n+ 1 OtherAlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/sortablemodel/OtherAlbumSetModel\n*L\n87#1:109,2\n*E\n"})
/* loaded from: classes9.dex */
public final class OtherAlbumSetModel extends SortableAlbumSetModel {
    public static final a Companion = new a();
    private static final String TAG = "OtherAlbumSetModel";
    private final String logTag;
    private dle otherCacheAlbumSetModel;

    /* compiled from: OtherAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: OtherAlbumSetModel.kt */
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

    public /* synthetic */ OtherAlbumSetModel(int i, boolean z, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, z, (i2 & 4) != 0 ? "" : str);
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public List<com.oplus.gallery.framework.abilities.data.model.a<? extends MediaObject>> composeChildModel() {
        Object obj;
        dle dle;
        Bundle bundle = new Bundle();
        bundle.putInt(RequestParamConstant.RSP_KEY_MODE, getMode());
        bundle.putBoolean("is_positive_order", isSubMediaSetPositiveOrder());
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            com.oplus.gallery.framework.abilities.data.model.a d = y45.d(bundle, "Local/CacheOtherAlbum");
            if (d instanceof dle) {
                dle = (dle) d;
            } else {
                dle = null;
            }
            this.otherCacheAlbumSetModel = dle;
            obj = Result.m99constructorimpl(Boolean.valueOf(arrayList.add(d)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            kg8.u(TAG, null, b.INSTANCE, 2);
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel, com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public int getCount() {
        dle dle = this.otherCacheAlbumSetModel;
        if (dle != null) {
            return dle.getCount();
        }
        return -1;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel, com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public List<wmc> getItems(int i, int i2) {
        List<wmc> items;
        dle dle = this.otherCacheAlbumSetModel;
        if (dle == null || (items = dle.getItems(i, i2)) == null) {
            return CollectionsKt.emptyList();
        }
        return items;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public String getLogTag() {
        return this.logTag;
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
        Intrinsics.checkNotNullParameter(ju5, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(ju52, TypedValues.TransitionType.S_TO);
        int i = ju5.f6050a;
        int i2 = ju52.f6050a;
        if (i < 0 || i2 < 0 || i == i2) {
            kg8.K(getLogTag(), "onUpdateUserOrder. invalid input. from=" + ju5 + ", to=" + ju52, null);
            return false;
        }
        ys2 ys2 = ys2.f12691a;
        if (i > i2) {
            z = true;
        } else {
            z = false;
        }
        ys2.getClass();
        int i3 = ju5.c;
        int i4 = ju52.c;
        ys2.l(i3, i4, z, false);
        kg8.e(TAG, "onUpdateUserOrder. input index[" + i + ", " + i2 + "] albumId[" + i3 + ", " + i4 + ']', null);
        return true;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OtherAlbumSetModel(int i, boolean z, String str) {
        super(i, "/Local/OtherAlbumSet", z, str);
        Intrinsics.checkNotNullParameter(str, "modelName");
        this.logTag = TAG;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel
    public void loadAndSortAlbumSets() {
    }
}
