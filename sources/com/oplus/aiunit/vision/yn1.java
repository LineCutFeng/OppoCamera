package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.HandlerThread;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import com.oplus.gallery.business_lib.timeline.view.BaseCloudSyncTipsContainer;
import com.oplus.gallery.business_lib.timeline.view.a;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.FuncAdapter;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.c;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class yn1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12621a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yn1(int i, Object obj, Object obj2) {
        this.f12621a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RecyclerView recyclerView;
        int i = this.f12621a;
        boolean z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                BaseCloudSyncTipsContainer baseCloudSyncTipsContainer = (BaseCloudSyncTipsContainer) obj2;
                SyncStateInfo.b bVar = (SyncStateInfo.b) obj;
                KProperty<Object>[] kPropertyArr = BaseCloudSyncTipsContainer.e;
                Intrinsics.checkNotNullParameter(baseCloudSyncTipsContainer, "this$0");
                Intrinsics.checkNotNullParameter(bVar, "$this_apply");
                baseCloudSyncTipsContainer.c();
                baseCloudSyncTipsContainer.e(false);
                Lazy<HandlerThread> lazy = a.f;
                Context context = baseCloudSyncTipsContainer.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                a.d.a(bVar, context);
                return;
            default:
                FuncAdapter.FuncViewHolder funcViewHolder = (FuncAdapter.FuncViewHolder) obj2;
                c cVar = (c) obj;
                int i2 = FuncAdapter.FuncViewHolder.e;
                Intrinsics.checkNotNullParameter(funcViewHolder, "this$0");
                Intrinsics.checkNotNullParameter(cVar, "$funcPresent");
                ViewParent parent = funcViewHolder.itemView.getParent();
                if (parent instanceof RecyclerView) {
                    recyclerView = (RecyclerView) parent;
                } else {
                    recyclerView = null;
                }
                if (recyclerView != null && recyclerView.isAnimating()) {
                    z = true;
                }
                if (z) {
                    kg8.b("FuncAdapter", 3, "bindViewHolder isAnimating");
                    return;
                } else if (!e8k.g()) {
                    cVar.a().invoke();
                    return;
                } else {
                    return;
                }
        }
    }
}
