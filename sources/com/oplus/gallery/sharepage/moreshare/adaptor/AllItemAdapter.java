package com.oplus.gallery.sharepage.moreshare.adaptor;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.LruCache;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.fb5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l26;
import com.oplus.aiunit.vision.lwi;
import com.oplus.aiunit.vision.wd8;
import com.oplus.aiunit.vision.x6k;
import com.oplus.aiunit.vision.ys;
import com.oplus.aiunit.vision.z63;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.sharepage.R$layout;
import com.oplus.gallery.sharepage.moreshare.adaptor.AllItemAdapter;
import com.oplus.gallery.sharepage.moreshare.widget.ItemViewHolder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AllItemAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/sharepage/moreshare/adaptor/AllItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAllItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AllItemAdapter.kt\ncom/oplus/gallery/sharepage/moreshare/adaptor/AllItemAdapter\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,98:1\n215#2,2:99\n*S KotlinDebug\n*F\n+ 1 AllItemAdapter.kt\ncom/oplus/gallery/sharepage/moreshare/adaptor/AllItemAdapter\n*L\n78#1:99,2\n*E\n"})
/* loaded from: classes10.dex */
public final class AllItemAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15472a;
    public final List<ResolveInfo> b;
    public final LinkedHashMap<String, l26> c;
    public final x6k d;
    public final List<l26> e;
    public final List<l26> f;
    public final LruCache<String, ys> g = new LruCache<>(100);
    public final lwi h;
    public int i;

    /* compiled from: AllItemAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ AllItemAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AllItemAdapter allItemAdapter) {
            super(0);
            this.this$0 = allItemAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.i++;
            kg8.b("AllItemAdapter", 3, "loadCount:" + this.this$0.i + ",allItems.size:" + this.this$0.b.size());
            AllItemAdapter allItemAdapter = this.this$0;
            if (allItemAdapter.i == allItemAdapter.b.size()) {
                AllItemAdapter allItemAdapter2 = this.this$0;
                allItemAdapter2.getClass();
                kg8.b("AllItemAdapter", 3, "initEditFragmentData");
                for (Map.Entry<String, l26> entry : allItemAdapter2.c.entrySet()) {
                    l26 value = entry.getValue();
                    ys ysVar = value != null ? value.b : null;
                    if (ysVar != null) {
                        if (ysVar.f || fb5.a(ysVar.e)) {
                            allItemAdapter2.e.add(value);
                        } else {
                            allItemAdapter2.f.add(value);
                        }
                    }
                }
            }
        }
    }

    public AllItemAdapter(Context context, ArrayList arrayList, LinkedHashMap linkedHashMap, x6k x6k, ArrayList arrayList2, ArrayList arrayList3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "allItems");
        Intrinsics.checkNotNullParameter(linkedHashMap, "allShareSendData");
        Intrinsics.checkNotNullParameter(x6k, "shareData");
        Intrinsics.checkNotNullParameter(arrayList2, "pinnedList");
        Intrinsics.checkNotNullParameter(arrayList3, "pinnedAbleList");
        this.f15472a = context;
        this.b = arrayList;
        this.c = linkedHashMap;
        this.d = x6k;
        this.e = arrayList2;
        this.f = arrayList3;
        this.h = new lwi(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        ResolveInfo resolveInfo = this.b.get(i);
        if (viewHolder instanceof ItemViewHolder) {
            viewHolder.itemView.setOnClickListener(new View.OnClickListener(i, viewHolder) { // from class: com.oplus.aiunit.vision.np0
                public final /* synthetic */ int b;
                public final /* synthetic */ RecyclerView.ViewHolder c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AllItemAdapter allItemAdapter = AllItemAdapter.this;
                    Intrinsics.checkNotNullParameter(allItemAdapter, "this$0");
                    RecyclerView.ViewHolder viewHolder2 = this.c;
                    Intrinsics.checkNotNullParameter(viewHolder2, "$holder");
                    f3a f3a = allItemAdapter.d.b;
                    if (f3a != null) {
                        View view2 = viewHolder2.itemView;
                        Intrinsics.checkNotNullExpressionValue(view2, "itemView");
                        f3a.b(this.b, view2);
                    }
                }
            });
            Intent intent = this.d.f11996a;
            if (intent != null) {
                ItemViewHolder itemViewHolder = (ItemViewHolder) viewHolder;
                LruCache<String, ys> lruCache = this.g;
                a aVar = new a(this);
                Intrinsics.checkNotNullParameter(lruCache, "resolverLruCache");
                lwi lwi = this.h;
                Intrinsics.checkNotNullParameter(lwi, "resolveInfoLoader");
                Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
                LinkedHashMap<String, l26> linkedHashMap = this.c;
                Intrinsics.checkNotNullParameter(linkedHashMap, "allShareActionSend");
                Intrinsics.checkNotNullParameter(aVar, "onLoadFinish");
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                String str = activityInfo.applicationInfo.packageName + activityInfo.name;
                ys ysVar = lruCache.get(str);
                Unit unit = null;
                linkedHashMap.put(str, null);
                if (ysVar != null) {
                    itemViewHolder.D(ysVar, null, null, null);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    lwi.a(intent, resolveInfo, new wd8(aVar, str, itemViewHolder, resolveInfo, lruCache, linkedHashMap) { // from class: com.oplus.aiunit.vision.wbb

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ Function0 f11632a;
                        public final /* synthetic */ String b;
                        public final /* synthetic */ ItemViewHolder c;
                        public final /* synthetic */ ResolveInfo d;
                        public final /* synthetic */ LruCache e;
                        public final /* synthetic */ LinkedHashMap f;

                        {
                            this.f11632a = r1;
                            this.b = r2;
                            this.c = r3;
                            this.d = r4;
                            this.e = r5;
                            this.f = r6;
                        }

                        @Override // com.oplus.aiunit.vision.wd8
                        public final void a(Future future) {
                            int i2 = ItemViewHolder.m;
                            Function0 function0 = this.f11632a;
                            Intrinsics.checkNotNullParameter(function0, "$onLoadFinish");
                            String str2 = this.b;
                            Intrinsics.checkNotNullParameter(str2, "$tag");
                            ItemViewHolder itemViewHolder2 = this.c;
                            Intrinsics.checkNotNullParameter(itemViewHolder2, "this$0");
                            ResolveInfo resolveInfo2 = this.d;
                            Intrinsics.checkNotNullParameter(resolveInfo2, "$resolveInfo");
                            LruCache lruCache2 = this.e;
                            Intrinsics.checkNotNullParameter(lruCache2, "$resolverLruCache");
                            LinkedHashMap linkedHashMap2 = this.f;
                            Intrinsics.checkNotNullParameter(linkedHashMap2, "$allShareActionSend");
                            Intrinsics.checkNotNullParameter(future, "future");
                            ys ysVar2 = (ys) d65.b(future);
                            kg8.b("ItemViewHolder", 3, "bindItemToContentView:future:" + future);
                            if (ysVar2 == null || ysVar2.a()) {
                                function0.invoke();
                                kg8.b("ItemViewHolder", 3, "onBindViewHolder,resolverInfo is null or empty");
                                return;
                            }
                            String str3 = ysVar2.d;
                            if (Intrinsics.areEqual(str2, str3)) {
                                kg8.b("ItemViewHolder", 3, "onBindViewHolder,actionSendItemInfo = " + ysVar2);
                                itemViewHolder2.getClass();
                                ActivityInfo activityInfo2 = resolveInfo2.activityInfo;
                                String flattenToShortString = new ComponentName(activityInfo2.packageName, activityInfo2.name).flattenToShortString();
                                Intrinsics.checkNotNullExpressionValue(flattenToShortString, "flattenToShortString(...)");
                                boolean z = false;
                                try {
                                    Result.Companion companion = Result.Companion;
                                    String string = Settings.Secure.getString(itemViewHolder2.f15474a.getContentResolver(), "gallery_pin_list");
                                    if (!TextUtils.isEmpty(string)) {
                                        Intrinsics.checkNotNull(string);
                                        z = new HashSet(StringsKt__StringsKt.split$default(string, new String[]{Constants.DataMigration.SPLIT_TAG}, false, 0, 6, (Object) null)).contains(flattenToShortString);
                                    }
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.Companion;
                                    Throwable c = vp1.c(th);
                                    if (c != null) {
                                        v83.f("isPinned:onFailure:", c, "ItemViewHolder", 3, null);
                                    }
                                }
                                ysVar2.f = z;
                                lruCache2.put(str3, ysVar2);
                                linkedHashMap2.put(str3, new l26(resolveInfo2, ysVar2));
                                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new xbb(itemViewHolder2, ysVar2, function0, null), 2, null);
                            }
                        }
                    });
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.resolver_app_item, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        return new ItemViewHolder(inflate, this.f15472a, this, this.d.g);
    }
}
