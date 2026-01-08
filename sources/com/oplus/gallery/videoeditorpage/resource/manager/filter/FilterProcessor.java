package com.oplus.gallery.videoeditorpage.resource.manager.filter;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.v08;
import com.oplus.aiunit.vision.zt4;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.resource.room.entity.FilterEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterProcessor.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u000e\u001a\u00020\u000f2\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0004\u0012\u00020\u000f0\u0011H\u0007J<\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004*,\u0012(\u0012&\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015j\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u00170\u0004H\u0002J\u001a\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0004*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\n\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/filter/FilterProcessor;", "", "()V", "filterListFromAssets", "", "Lcom/oplus/gallery/videoeditorpage/resource/manager/filter/FilterItemAssets;", "getFilterListFromAssets", "()Ljava/util/List;", "filterListFromAssets$delegate", "Lkotlin/Lazy;", "isSupportIpuFilter", "", "()Z", "isSupportIpuFilter$delegate", "loadFilterEntityList", "", Constants.METHOD_CALLBACK, "Lkotlin/Function1;", "", "Lcom/oplus/gallery/videoeditorpage/resource/room/entity/FilterEntity;", "toFilterEntities", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "toFilterEntityList", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFilterProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterProcessor.kt\ncom/oplus/gallery/videoeditorpage/resource/manager/filter/FilterProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,186:1\n1#2:187\n766#3:188\n857#3,2:189\n1549#3:191\n1620#3,3:192\n766#3:195\n857#3,2:196\n1549#3:198\n1620#3,3:199\n*S KotlinDebug\n*F\n+ 1 FilterProcessor.kt\ncom/oplus/gallery/videoeditorpage/resource/manager/filter/FilterProcessor\n*L\n87#1:188\n87#1:189,2\n90#1:191\n90#1:192,3\n113#1:195\n113#1:196,2\n115#1:198\n115#1:199,3\n*E\n"})
/* loaded from: classes11.dex */
public final class FilterProcessor {
    public static final Companion Companion = new Companion(null);
    private static final String FILTER_JSON_PATH = "tbluniformeditor/filter/tbl_uniform_editor_filter_information.json";
    private static final String FILTER_PARENT_DIR = "assets:/tbluniformeditor/filter/";
    private static final String FILTER_PARENT_IPU_DIR = "/odm/etc/camera/meishe_lut/";
    private static final int IS_BUILD_IN = 1;
    private static final String TAG = "IpuFilterProcessor";
    private final Lazy isSupportIpuFilter$delegate = LazyKt.lazy(FilterProcessor$isSupportIpuFilter$2.INSTANCE);
    private final Lazy filterListFromAssets$delegate = LazyKt.lazy(FilterProcessor$filterListFromAssets$2.INSTANCE);

    /* compiled from: FilterProcessor.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/filter/FilterProcessor$Companion;", "", "()V", "FILTER_JSON_PATH", "", "FILTER_PARENT_DIR", "FILTER_PARENT_IPU_DIR", "IS_BUILD_IN", "", "TAG", "getIpuFilterFilePath", "fileName", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getIpuFilterFilePath(String str) {
            Intrinsics.checkNotNullParameter(str, "fileName");
            return FilterProcessor.FILTER_PARENT_IPU_DIR + str;
        }

        private Companion() {
        }
    }

    private final List<FilterItemAssets> getFilterListFromAssets() {
        return (List) this.filterListFromAssets$delegate.getValue();
    }

    private final boolean isSupportIpuFilter() {
        return ((Boolean) this.isSupportIpuFilter$delegate.getValue()).booleanValue();
    }

    private final List<FilterEntity> toFilterEntities(List<? extends HashMap<String, Object>> list) {
        String str;
        String str2;
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z = true;
            String str3 = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Object obj = ((HashMap) next).get("drawing_item_filter_type");
            if (obj instanceof String) {
                str3 = (String) obj;
            }
            if (str3 == null) {
                str3 = "";
            }
            if (!v08.b(str3) || !v08.a(str3) || Intrinsics.areEqual(str3, "800t.bin")) {
                z = false;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            HashMap hashMap = (HashMap) it2.next();
            Object obj2 = hashMap.get("drawing_item_filter_type");
            if (obj2 instanceof String) {
                str = (String) obj2;
            } else {
                str = null;
            }
            Object obj3 = hashMap.get("drawing_item_filter_name");
            if (obj3 instanceof String) {
                str2 = (String) obj3;
            } else {
                str2 = null;
            }
            Object obj4 = hashMap.get("drawing_item_is_master");
            if (obj4 instanceof Integer) {
                i = ((Number) obj4).intValue();
            } else {
                i = 0;
            }
            FilterEntity filterEntity = new FilterEntity();
            filterEntity.setFilePath(FILTER_PARENT_IPU_DIR + str);
            filterEntity.setFilterName(str2);
            filterEntity.setZhName(str2);
            filterEntity.setChName(str2);
            filterEntity.setEnName(str2);
            filterEntity.setIsBuiltin(1);
            filterEntity.setType(i);
            Integer num = VideoFilterConstant.INSTANCE.getIPU_FILTER_CONFIG().getValue().get(str);
            if (num != null) {
                i2 = num.intValue();
            } else {
                i2 = R$drawable.videoeditor_filter_default;
            }
            filterEntity.setIcon(i2);
            arrayList2.add(filterEntity);
        }
        return arrayList2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: com.oplus.gallery.videoeditorpage.resource.room.entity.FilterEntity */
    /* JADX WARN: Multi-variable type inference failed */
    private final List<FilterEntity> toFilterEntityList(List<FilterItemAssets> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            FilterItemAssets filterItemAssets = (FilterItemAssets) next;
            if (!v08.b(filterItemAssets.getFxKey()) || !v08.a(filterItemAssets.getFxKey())) {
                z = false;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            FilterItemAssets filterItemAssets2 = (FilterItemAssets) it2.next();
            kg8.b(TAG, 3, "[toFilterEntities] filterItem = " + filterItemAssets2);
            Pair<Integer, Integer> pair = VideoFilterConstant.INSTANCE.getFILTER_CONFIG().getValue().get(filterItemAssets2.getFxKey());
            Context context = null;
            if (pair != null) {
                Context context2 = zt4.f13129a;
                if (context2 != null) {
                    context = context2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                String string = context.getString(pair.getFirst().intValue());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                FilterEntity filterEntity = new FilterEntity();
                filterEntity.setFilePath(FILTER_PARENT_DIR + filterItemAssets2.getFxPath());
                filterEntity.setFilterName(string);
                filterEntity.setZhName(string);
                filterEntity.setChName(string);
                filterEntity.setEnName(string);
                filterEntity.setIsBuiltin(1);
                filterEntity.setIcon(pair.getSecond().intValue());
                context = filterEntity;
            }
            arrayList2.add(context);
        }
        return arrayList2;
    }

    @WorkerThread
    public final void loadFilterEntityList(Function1<? super List<FilterEntity>, Unit> function1) {
        Object obj;
        Boolean bool;
        List<FilterEntity> list;
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        if (isSupportIpuFilter()) {
            Context context = zt4.f13129a;
            List<? extends HashMap<String, Object>> list2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            IpuFilterManager ipuFilterManager = new IpuFilterManager(context);
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(ipuFilterManager.getIpuFilterItems());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                kg8.l(TAG, 3, "getIpuFilterItems error", r3);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            android.util.Pair pair = (android.util.Pair) obj;
            kg8.b(TAG, 3, "[loadFilterEntityList] ipu filterItems:" + pair);
            if (pair != null) {
                list2 = (List) pair.first;
                bool = (Boolean) pair.second;
            } else {
                bool = null;
            }
            if (list2 == null || (list = toFilterEntities(list2)) == null) {
                list = CollectionsKt.emptyList();
            }
            kg8.b(TAG, 3, "[loadFilterEntityList] supportHdr:" + bool);
            function1.invoke(CollectionsKt.toMutableList((Collection) list));
            return;
        }
        kg8.b(TAG, 3, "[loadFilterEntityList] filterListFromAssets = " + getFilterListFromAssets());
        function1.invoke(CollectionsKt.toMutableList((Collection) CollectionsKt.filterNotNull(toFilterEntityList(getFilterListFromAssets()))));
    }
}
