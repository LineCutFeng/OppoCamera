package com.oplus.aiunit.vision;

import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import androidx.collection.LruCache;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.sharepage.widget.HorizontalScrollItemAdapter;
import java.util.LinkedHashMap;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class wz9 implements wd8 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HorizontalScrollItemAdapter f11914a;
    public final /* synthetic */ HorizontalScrollItemAdapter.HorizontalScrollItemHolder b;
    public final /* synthetic */ ActivityInfo c;

    public /* synthetic */ wz9(HorizontalScrollItemAdapter horizontalScrollItemAdapter, HorizontalScrollItemAdapter.HorizontalScrollItemHolder horizontalScrollItemHolder, ActivityInfo activityInfo) {
        this.f11914a = horizontalScrollItemAdapter;
        this.b = horizontalScrollItemHolder;
        this.c = activityInfo;
    }

    @Override // com.oplus.aiunit.vision.wd8
    public final void a(Future future) {
        int i = HorizontalScrollItemAdapter.HorizontalScrollItemHolder.i;
        HorizontalScrollItemAdapter horizontalScrollItemAdapter = this.f11914a;
        Intrinsics.checkNotNullParameter(horizontalScrollItemAdapter, "this$0");
        HorizontalScrollItemAdapter.HorizontalScrollItemHolder horizontalScrollItemHolder = this.b;
        Intrinsics.checkNotNullParameter(horizontalScrollItemHolder, "this$1");
        Intrinsics.checkNotNullParameter(future, "future");
        ys ysVar = (ys) d65.b(future);
        if (ysVar == null || ysVar.a()) {
            kg8.b("HorizontalScrollItemAdapter", 3, "onBindViewHolder,resolverInfo is null or empty");
            return;
        }
        LruCache<String, ys> lruCache = horizontalScrollItemAdapter.d;
        String str = ysVar.d;
        lruCache.put(str, ysVar);
        if (Intrinsics.areEqual(horizontalScrollItemHolder.b, str)) {
            kg8.b("HorizontalScrollItemAdapter", 3, "onBindViewHolder,actionSendItemInfo = " + ysVar);
            String d = y11.f.d();
            ResolveInfo resolveInfo = ysVar.e;
            if (d.equals(resolveInfo.activityInfo.packageName) || "com.google.android.gms".equals(resolveInfo.activityInfo.packageName)) {
                ysVar.f12689a = null;
            }
            horizontalScrollItemAdapter.f.post(new Runnable(horizontalScrollItemAdapter, this.c, horizontalScrollItemHolder) { // from class: com.oplus.aiunit.vision.xz9
                public final /* synthetic */ HorizontalScrollItemAdapter b;
                public final /* synthetic */ ActivityInfo c;
                public final /* synthetic */ HorizontalScrollItemAdapter.HorizontalScrollItemHolder d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = HorizontalScrollItemAdapter.HorizontalScrollItemHolder.i;
                    HorizontalScrollItemAdapter horizontalScrollItemAdapter2 = this.b;
                    Intrinsics.checkNotNullParameter(horizontalScrollItemAdapter2, "this$0");
                    HorizontalScrollItemAdapter.HorizontalScrollItemHolder horizontalScrollItemHolder2 = this.d;
                    Intrinsics.checkNotNullParameter(horizontalScrollItemHolder2, "this$1");
                    ys ysVar2 = ys.this;
                    ActivityInfo activityInfo = ysVar2.e.activityInfo;
                    LinkedHashMap linkedHashMap = horizontalScrollItemAdapter2.m;
                    Integer num = (Integer) linkedHashMap.get(activityInfo.packageName + this.c.name);
                    int adapterPosition = horizontalScrollItemHolder2.getAdapterPosition();
                    if (num != null && num.intValue() == adapterPosition) {
                        horizontalScrollItemHolder2.F(ysVar2);
                    }
                }
            });
        }
    }
}
