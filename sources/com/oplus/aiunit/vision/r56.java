package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditShortcutComplexSetModel.kt */
@SourceDebugExtension({"SMAP\nEditShortcutComplexSetModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditShortcutComplexSetModel.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/model/EditShortcutComplexSetModel\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,511:1\n215#2,2:512\n215#2,2:516\n215#2,2:551\n1855#3,2:514\n1855#3,2:518\n1855#3,2:520\n1855#3,2:522\n1855#3,2:524\n1855#3,2:526\n1855#3,2:528\n1855#3,2:530\n1855#3,2:532\n1603#3,9:534\n1855#3:543\n1856#3:545\n1612#3:546\n1855#3,2:547\n1855#3,2:549\n1#4:544\n1#4:553\n*S KotlinDebug\n*F\n+ 1 EditShortcutComplexSetModel.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/model/EditShortcutComplexSetModel\n*L\n75#1:512,2\n100#1:516,2\n444#1:551,2\n90#1:514,2\n139#1:518,2\n190#1:520,2\n196#1:522,2\n246#1:524,2\n254#1:526,2\n272#1:528,2\n281#1:530,2\n289#1:532,2\n364#1:534,9\n364#1:543\n364#1:545\n364#1:546\n391#1:547,2\n422#1:549,2\n364#1:544\n*E\n"})
/* loaded from: classes8.dex */
public final class r56 extends vi0 implements o9e {

    /* renamed from: a  reason: collision with root package name */
    public final v56 f9283a;
    public final HashMap<EditGroupType, com.oplus.gallery.framework.abilities.data.model.a<wmc>> b = new HashMap<>();
    public final HashMap<EditGroupType, List<wmc>> c = new HashMap<>();
    public final ConcurrentHashMap<EditGroupType, CopyOnWriteArrayList<AlbumViewData>> d = new ConcurrentHashMap<>();
    public final HashMap<EditGroupType, Long> e = new HashMap<>();
    public long f;

    /* compiled from: EditShortcutComplexSetModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutedit.model.EditShortcutComplexSetModel$onContentChanged$1", f = "EditShortcutComplexSetModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Uri $uri;
        int label;
        final /* synthetic */ r56 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(r56 r56, Uri uri, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = r56;
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$uri, continuation);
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
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r56(v56 v56) {
        super(v56.c, v56.d);
        Intrinsics.checkNotNullParameter(v56, "param");
        this.f9283a = v56;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final void clearDirty() {
        super.clearDirty();
        Collection<com.oplus.gallery.framework.abilities.data.model.a<wmc>> values = this.b.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            com.oplus.gallery.framework.abilities.data.model.a aVar = (com.oplus.gallery.framework.abilities.data.model.a) it.next();
            if (aVar != null) {
                aVar.clearDirty();
            }
        }
    }

    public final <T> T e(EditGroupType editGroupType, Function1<? super CopyOnWriteArrayList<AlbumViewData>, ? extends T> function1) {
        Intrinsics.checkNotNullParameter(editGroupType, "type");
        Intrinsics.checkNotNullParameter(function1, "opBlock");
        return (T) function1.invoke(i(editGroupType));
    }

    public final void f(EditGroupType editGroupType, AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(editGroupType, "type");
        ConcurrentHashMap<EditGroupType, CopyOnWriteArrayList<AlbumViewData>> concurrentHashMap = this.d;
        CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList = concurrentHashMap.get(editGroupType);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            concurrentHashMap.put(editGroupType, copyOnWriteArrayList);
        }
        copyOnWriteArrayList.add(albumViewData);
    }

    public final List<wmc> g(EditGroupType editGroupType) {
        HashMap<EditGroupType, List<wmc>> hashMap = this.c;
        List<wmc> list = hashMap.get(editGroupType);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        hashMap.put(editGroupType, arrayList);
        return arrayList;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final List<fue> getAllPath() {
        ArrayList arrayList = new ArrayList();
        Collection<com.oplus.gallery.framework.abilities.data.model.a<wmc>> values = this.b.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            com.oplus.gallery.framework.abilities.data.model.a aVar = (com.oplus.gallery.framework.abilities.data.model.a) it.next();
            if (aVar != null) {
                arrayList.addAll(aVar.getAllPath());
            }
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final int getCount() {
        int i = 0;
        int i2 = 0;
        for (Map.Entry<EditGroupType, com.oplus.gallery.framework.abilities.data.model.a<wmc>> entry : this.b.entrySet()) {
            EditGroupType key = entry.getKey();
            com.oplus.gallery.framework.abilities.data.model.a<wmc> value = entry.getValue();
            if (value != null) {
                int count = value.getCount();
                i += count;
                if (count > 0 && this.f9283a.f.invoke(key) != null) {
                    i2++;
                }
            }
        }
        return i + i2;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final List<wmc> getItems(int i, int i2) {
        ArrayList arrayList;
        List<wmc> items;
        v56 v56 = this.f9283a;
        for (EditGroupType editGroupType : v56.e) {
            HashMap<EditGroupType, com.oplus.gallery.framework.abilities.data.model.a<wmc>> hashMap = this.b;
            com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar = hashMap.get(editGroupType);
            if (aVar != null) {
                int count = aVar.getCount();
                if (count <= 0) {
                    kg8.H("EditShortcutComplexSetModel", 3, new q56(editGroupType));
                } else {
                    com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar2 = hashMap.get(editGroupType);
                    if (!(aVar2 == null || (items = aVar2.getItems(0, count)) == null)) {
                        List<wmc> g = g(editGroupType);
                        g.clear();
                        if (!items.isEmpty()) {
                            wmc invoke = v56.f.invoke(editGroupType);
                            if (invoke != null) {
                                g.add(invoke);
                            }
                            g.addAll(items);
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (EditGroupType editGroupType2 : v56.e) {
            if (editGroupType2 == EditGroupType.My) {
                List<wmc> g2 = g(EditGroupType.Shortcut);
                HashMap hashMap2 = new HashMap();
                for (wmc wmc : g2) {
                    hashMap2.put(Integer.valueOf(MediaSetUtils.b(wmc)), wmc);
                }
                List<wmc> g3 = g(EditGroupType.My);
                ArrayList arrayList3 = new ArrayList();
                for (wmc wmc2 : g3) {
                    if (!hashMap2.containsKey(Integer.valueOf(MediaSetUtils.b(wmc2)))) {
                        arrayList3.add(wmc2);
                    }
                }
                g3.clear();
                g3.addAll(arrayList3);
                arrayList = arrayList3;
            } else {
                arrayList = g(editGroupType2);
            }
            if (!arrayList.isEmpty()) {
                arrayList2.addAll(arrayList);
            }
        }
        return arrayList2;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final String getName() {
        return this.f9283a.b;
    }

    public final EditGroupType h(AlbumViewData albumViewData) {
        AlbumViewData albumViewData2;
        boolean z;
        Object obj;
        boolean z2;
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        EditGroupType editGroupType = EditGroupType.More;
        ConcurrentHashMap<EditGroupType, CopyOnWriteArrayList<AlbumViewData>> concurrentHashMap = this.d;
        CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList = concurrentHashMap.get(editGroupType);
        Object obj2 = null;
        if (copyOnWriteArrayList != null) {
            Iterator<T> it = copyOnWriteArrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                AlbumViewData albumViewData3 = (AlbumViewData) obj;
                if (albumViewData3 == null || albumViewData3.getAlbumId() != albumViewData.getAlbumId()) {
                    z2 = false;
                    continue;
                } else {
                    z2 = true;
                    continue;
                }
                if (z2) {
                    break;
                }
            }
            albumViewData2 = (AlbumViewData) obj;
        } else {
            albumViewData2 = null;
        }
        if (albumViewData2 != null) {
            return editGroupType;
        }
        EditGroupType editGroupType2 = EditGroupType.MediaType;
        CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList2 = concurrentHashMap.get(editGroupType2);
        if (copyOnWriteArrayList2 != null) {
            Iterator<T> it2 = copyOnWriteArrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                AlbumViewData albumViewData4 = (AlbumViewData) next;
                if (albumViewData4 == null || albumViewData4.getAlbumId() != albumViewData.getAlbumId()) {
                    z = false;
                    continue;
                } else {
                    z = true;
                    continue;
                }
                if (z) {
                    obj2 = next;
                    break;
                }
            }
            obj2 = (AlbumViewData) obj2;
        }
        if (obj2 != null) {
            return editGroupType2;
        }
        return EditGroupType.My;
    }

    public final CopyOnWriteArrayList<AlbumViewData> i(EditGroupType editGroupType) {
        Intrinsics.checkNotNullParameter(editGroupType, "type");
        ConcurrentHashMap<EditGroupType, CopyOnWriteArrayList<AlbumViewData>> concurrentHashMap = this.d;
        CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList = concurrentHashMap.get(editGroupType);
        if (copyOnWriteArrayList != null) {
            return copyOnWriteArrayList;
        }
        CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
        concurrentHashMap.put(editGroupType, copyOnWriteArrayList2);
        return copyOnWriteArrayList2;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final boolean isLoading() {
        Collection<com.oplus.gallery.framework.abilities.data.model.a<wmc>> values = this.b.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            com.oplus.gallery.framework.abilities.data.model.a aVar = (com.oplus.gallery.framework.abilities.data.model.a) it.next();
            if (aVar != null && aVar.isLoading()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r1v5. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.List] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0307  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x030e  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x0319  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0325  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x0386 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x0387  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x0396  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x0398  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object j(int r20, java.util.ArrayList r21, kotlin.coroutines.Continuation r22) {
        /*
        // Method dump skipped, instructions count: 940
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r56.j(int, java.util.ArrayList, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.o9e
    public final void onContentChanged(com.oplus.gallery.framework.abilities.data.model.a<?> aVar, Uri uri) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO().plus(new CoroutineName("EditShortcutComplexSetModel.onContentChanged")), null, new a(this, uri, null), 2, null);
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final void registerContentChangedListener(o9e o9e) {
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.registerContentChangedListener(o9e);
        Collection<com.oplus.gallery.framework.abilities.data.model.a<wmc>> values = this.b.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            com.oplus.gallery.framework.abilities.data.model.a aVar = (com.oplus.gallery.framework.abilities.data.model.a) it.next();
            if (aVar != null) {
                aVar.registerContentChangedListener(this);
            }
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final long reload() {
        boolean z;
        Bundle bundle;
        p76 p76;
        lgd lgd;
        bpc bpc;
        vi0 vi0;
        boolean z2;
        HashMap<EditGroupType, com.oplus.gallery.framework.abilities.data.model.a<wmc>> hashMap = this.b;
        if (!(!hashMap.isEmpty())) {
            Bundle bundle2 = this.f9283a.f11103a;
            boolean isSubMediaSetPositiveOrder = isSubMediaSetPositiveOrder();
            HashMap hashMap2 = new HashMap();
            EditGroupType editGroupType = EditGroupType.Shortcut;
            if (bundle2 == null) {
                bundle = new Bundle();
            } else {
                bundle = bundle2;
            }
            ekl.a(bundle);
            bundle.putBoolean("is_support_map", ekl.b());
            com.oplus.gallery.framework.abilities.data.model.a d = y45.d(bundle, "/Local/Shortcut/Edit");
            vi0 vi02 = null;
            if (d instanceof p76) {
                p76 = (p76) d;
            } else {
                p76 = null;
            }
            if (p76 != null) {
                if (!bq4.e("feature_is_support_safe_box_album", false, 6) || !bq4.d("show_safe_box_album", true, true)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                p76.updateSafeBoxStatus(z2);
            }
            if (p76 != null) {
                p76.registerContentChangedListener(this);
                Unit unit = Unit.INSTANCE;
            } else {
                p76 = null;
            }
            hashMap2.put(editGroupType, p76);
            EditGroupType editGroupType2 = EditGroupType.My;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(RequestParamConstant.RSP_KEY_MODE, 69888);
            bundle3.putBoolean("is_positive_order", isSubMediaSetPositiveOrder);
            bundle3.putBoolean("is_support_map", ekl.b());
            com.oplus.gallery.framework.abilities.data.model.a d2 = y45.d(bundle3, "Local/CacheMyAlbum");
            if (d2 instanceof lgd) {
                lgd = (lgd) d2;
            } else {
                lgd = null;
            }
            if (lgd != null) {
                lgd.registerContentChangedListener(this);
                Unit unit2 = Unit.INSTANCE;
            } else {
                lgd = null;
            }
            hashMap2.put(editGroupType2, lgd);
            EditGroupType editGroupType3 = EditGroupType.MediaType;
            com.oplus.gallery.framework.abilities.data.model.a d3 = y45.d(ekl.a(bundle2), "/Local/mediaGroup");
            if (d3 instanceof bpc) {
                bpc = (bpc) d3;
            } else {
                bpc = null;
            }
            if (bpc != null) {
                bpc.registerContentChangedListener(this);
                Unit unit3 = Unit.INSTANCE;
            } else {
                bpc = null;
            }
            hashMap2.put(editGroupType3, bpc);
            EditGroupType editGroupType4 = EditGroupType.More;
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            com.oplus.gallery.framework.abilities.data.model.a d4 = y45.d(bundle2, "/local/MoreAlbumSet");
            if (d4 instanceof vi0) {
                vi0 = (vi0) d4;
            } else {
                vi0 = null;
            }
            if (vi0 != null) {
                vi0.registerContentChangedListener(this);
                Unit unit4 = Unit.INSTANCE;
                vi02 = vi0;
            }
            hashMap2.put(editGroupType4, vi02);
            hashMap.putAll(hashMap2);
            kg8.c("EditShortcutComplexSetModel", 3, new p56(this));
        }
        boolean z3 = false;
        for (Map.Entry<EditGroupType, com.oplus.gallery.framework.abilities.data.model.a<wmc>> entry : hashMap.entrySet()) {
            EditGroupType key = entry.getKey();
            com.oplus.gallery.framework.abilities.data.model.a<wmc> value = entry.getValue();
            if (value != null) {
                long reload = value.reload();
                HashMap<EditGroupType, Long> hashMap3 = this.e;
                Long l = hashMap3.get(key);
                if (l != null && l.longValue() == reload) {
                    z = false;
                } else {
                    z = true;
                }
                z3 |= z;
                hashMap3.put(key, Long.valueOf(reload));
            }
        }
        if (z3) {
            this.f = MediaObject.k();
        }
        return this.f;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final void setPositiveOrder(boolean z) {
        super.setPositiveOrder(z);
        Collection<com.oplus.gallery.framework.abilities.data.model.a<wmc>> values = this.b.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            com.oplus.gallery.framework.abilities.data.model.a aVar = (com.oplus.gallery.framework.abilities.data.model.a) it.next();
            if (aVar != null) {
                aVar.setPositiveOrder(z);
            }
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c
    public final String toString() {
        return super.toString() + "(modelMap=" + this.b + ')';
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final void unregisterContentChangedListener(o9e o9e) {
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.unregisterContentChangedListener(o9e);
        Collection<com.oplus.gallery.framework.abilities.data.model.a<wmc>> values = this.b.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            com.oplus.gallery.framework.abilities.data.model.a aVar = (com.oplus.gallery.framework.abilities.data.model.a) it.next();
            if (aVar != null) {
                aVar.unregisterContentChangedListener(this);
            }
        }
    }
}
