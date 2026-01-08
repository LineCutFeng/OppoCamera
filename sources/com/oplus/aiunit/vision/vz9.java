package com.oplus.aiunit.vision;

import androidx.collection.LruCache;
import com.oplus.gallery.sharepage.widget.HorizontalDirectShareRecyclerViewAdapter;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class vz9 implements wd8 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HorizontalDirectShareRecyclerViewAdapter f11498a;
    public final /* synthetic */ HorizontalDirectShareRecyclerViewAdapter.HorizontalScrollItemHolder b;

    public /* synthetic */ vz9(HorizontalDirectShareRecyclerViewAdapter horizontalDirectShareRecyclerViewAdapter, HorizontalDirectShareRecyclerViewAdapter.HorizontalScrollItemHolder horizontalScrollItemHolder) {
        this.f11498a = horizontalDirectShareRecyclerViewAdapter;
        this.b = horizontalScrollItemHolder;
    }

    @Override // com.oplus.aiunit.vision.wd8
    public final void a(Future future) {
        int i = HorizontalDirectShareRecyclerViewAdapter.HorizontalScrollItemHolder.e;
        HorizontalDirectShareRecyclerViewAdapter horizontalDirectShareRecyclerViewAdapter = this.f11498a;
        Intrinsics.checkNotNullParameter(horizontalDirectShareRecyclerViewAdapter, "this$0");
        HorizontalDirectShareRecyclerViewAdapter.HorizontalScrollItemHolder horizontalScrollItemHolder = this.b;
        Intrinsics.checkNotNullParameter(horizontalScrollItemHolder, "this$1");
        Intrinsics.checkNotNullParameter(future, "future");
        ys ysVar = (ys) d65.b(future);
        if (ysVar == null || ysVar.a()) {
            kg8.b("HorizontalDirectShareRecyclerViewAdapter", 3, "onBindViewHolder,itemInfo is null or empty");
            return;
        }
        LruCache<String, ys> lruCache = horizontalDirectShareRecyclerViewAdapter.d;
        String str = ysVar.d;
        lruCache.put(str, ysVar);
        if (Intrinsics.areEqual(horizontalScrollItemHolder.f15497a, str)) {
            kg8.b("HorizontalDirectShareRecyclerViewAdapter", 3, "onBindViewHolder,actionSendItemInfo = " + ysVar);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new HorizontalDirectShareRecyclerViewAdapter.HorizontalScrollItemHolder.a(horizontalScrollItemHolder, ysVar, null), 2, null);
        }
    }
}
