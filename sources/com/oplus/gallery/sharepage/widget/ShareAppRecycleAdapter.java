package com.oplus.gallery.sharepage.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.LruCache;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.aiunit.vision.i6k;
import com.oplus.aiunit.vision.lwi;
import com.oplus.aiunit.vision.rs;
import com.oplus.aiunit.vision.wd8;
import com.oplus.aiunit.vision.ys;
import com.oplus.aiunit.vision.z63;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.sharepage.R$drawable;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.R$layout;
import com.oplus.gallery.sharepage.widget.ShareAppRecycleAdapter;
import com.oplus.gallery.sharepage.widget.d;
import java.util.ArrayList;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ShareAppRecycleAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/sharepage/widget/ShareAppRecycleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/sharepage/widget/ShareAppRecycleAdapter$HorizontalScrollItemHolder;", "HorizontalScrollItemHolder", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class ShareAppRecycleAdapter extends RecyclerView.Adapter<HorizontalScrollItemHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15503a;
    public final rs b;
    public final lwi d;
    public Intent f;
    public final LruCache<String, ys> c = new LruCache<>(100);
    public final ArrayList e = new ArrayList();

    /* compiled from: ShareAppRecycleAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/sharepage/widget/ShareAppRecycleAdapter$HorizontalScrollItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public final class HorizontalScrollItemHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int e = 0;

        /* renamed from: a  reason: collision with root package name */
        public String f15504a = "";
        public final GalleryFadeBackImageView b;
        public final TextView c;
        public final /* synthetic */ ShareAppRecycleAdapter d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public HorizontalScrollItemHolder(ShareAppRecycleAdapter shareAppRecycleAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.d = shareAppRecycleAdapter;
            View findViewById = view.findViewById(R$id.resolver_item_icon);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.b = (GalleryFadeBackImageView) findViewById;
            View findViewById2 = view.findViewById(R$id.resolver_item_name);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.c = (TextView) findViewById2;
        }

        public final void D(ys ysVar) {
            Drawable drawable;
            GalleryFadeBackImageView galleryFadeBackImageView = this.b;
            galleryFadeBackImageView.setForceDarkAllowed(false);
            String str = ysVar.e.activityInfo.packageName;
            ShareAppRecycleAdapter shareAppRecycleAdapter = this.d;
            boolean areEqual = Intrinsics.areEqual(str, shareAppRecycleAdapter.f15503a.getString(R$string.base_more));
            if (!areEqual) {
                drawable = ysVar.c;
            } else if (COUIDarkModeUtil.isNightMode(shareAppRecycleAdapter.f15503a)) {
                drawable = ContextCompat.getDrawable(shareAppRecycleAdapter.f15503a, R$drawable.icon_shared_more_dark);
            } else {
                drawable = ContextCompat.getDrawable(shareAppRecycleAdapter.f15503a, R$drawable.icon_shared_more_light);
            }
            galleryFadeBackImageView.setImageDrawable(drawable);
            if (areEqual) {
                int a2 = ResourceUtils.a(shareAppRecycleAdapter.f15503a, 3.0f);
                galleryFadeBackImageView.setPadding(a2, a2, a2, a2);
            } else {
                galleryFadeBackImageView.setPadding(0, 0, 0, 0);
            }
            this.c.setText(ysVar.b);
        }
    }

    public ShareAppRecycleAdapter(Context context, rs rsVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rsVar, "actionListener");
        this.f15503a = context;
        this.b = rsVar;
        this.d = new lwi(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(HorizontalScrollItemHolder horizontalScrollItemHolder, int i) {
        Unit unit;
        HorizontalScrollItemHolder horizontalScrollItemHolder2 = horizontalScrollItemHolder;
        Intrinsics.checkNotNullParameter(horizontalScrollItemHolder2, "holder");
        ArrayList arrayList = this.e;
        if (arrayList.size() > 0) {
            i6k i6k = new View.OnClickListener(i, horizontalScrollItemHolder2) { // from class: com.oplus.aiunit.vision.i6k
                public final /* synthetic */ int b;
                public final /* synthetic */ ShareAppRecycleAdapter.HorizontalScrollItemHolder c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShareAppRecycleAdapter shareAppRecycleAdapter = ShareAppRecycleAdapter.this;
                    Intrinsics.checkNotNullParameter(shareAppRecycleAdapter, "this$0");
                    ShareAppRecycleAdapter.HorizontalScrollItemHolder horizontalScrollItemHolder3 = this.c;
                    Intrinsics.checkNotNullParameter(horizontalScrollItemHolder3, "$holder");
                    if (!e8k.g()) {
                        shareAppRecycleAdapter.b.b(this.b, horizontalScrollItemHolder3.itemView);
                    }
                }
            };
            horizontalScrollItemHolder2.itemView.setOnClickListener(i6k);
            horizontalScrollItemHolder2.b.setOnClickListener(i6k);
            ResolveInfo resolveInfo = (ResolveInfo) arrayList.get(i);
            Intrinsics.checkNotNullParameter(resolveInfo, MapController.ITEM_LAYER_TAG);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            String str = activityInfo.applicationInfo.packageName + activityInfo.name;
            ShareAppRecycleAdapter shareAppRecycleAdapter = horizontalScrollItemHolder2.d;
            ys ysVar = shareAppRecycleAdapter.c.get(str);
            if (ysVar != null) {
                horizontalScrollItemHolder2.D(ysVar);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                horizontalScrollItemHolder2.f15504a = str;
                Intent intent = shareAppRecycleAdapter.f;
                if (intent != null) {
                    shareAppRecycleAdapter.d.a(intent, resolveInfo, new wd8(horizontalScrollItemHolder2) { // from class: com.oplus.aiunit.vision.j6k
                        public final /* synthetic */ ShareAppRecycleAdapter.HorizontalScrollItemHolder b;

                        {
                            this.b = r2;
                        }

                        @Override // com.oplus.aiunit.vision.wd8
                        public final void a(Future future) {
                            int i2 = ShareAppRecycleAdapter.HorizontalScrollItemHolder.e;
                            ShareAppRecycleAdapter shareAppRecycleAdapter2 = ShareAppRecycleAdapter.this;
                            Intrinsics.checkNotNullParameter(shareAppRecycleAdapter2, "this$0");
                            ShareAppRecycleAdapter.HorizontalScrollItemHolder horizontalScrollItemHolder3 = this.b;
                            Intrinsics.checkNotNullParameter(horizontalScrollItemHolder3, "this$1");
                            Intrinsics.checkNotNullParameter(future, "future");
                            ys ysVar2 = (ys) d65.b(future);
                            if (ysVar2 == null || ysVar2.a()) {
                                kg8.b("ShareAppRecycleAdapter", 3, "onBindViewHolder,resolverInfo is null or empty");
                                return;
                            }
                            LruCache<String, ys> lruCache = shareAppRecycleAdapter2.c;
                            String str2 = ysVar2.d;
                            lruCache.put(str2, ysVar2);
                            if (Intrinsics.areEqual(horizontalScrollItemHolder3.f15504a, str2)) {
                                kg8.b("ShareAppRecycleAdapter", 3, "onBindViewHolder,actionSendItemInfo = " + ysVar2);
                                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new d(horizontalScrollItemHolder3, ysVar2, null), 2, null);
                            }
                        }
                    });
                }
            }
        }
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final HorizontalScrollItemHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.main_send_apps_resolver_item, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        return new HorizontalScrollItemHolder(this, inflate);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(HorizontalScrollItemHolder horizontalScrollItemHolder) {
        HorizontalScrollItemHolder horizontalScrollItemHolder2 = horizontalScrollItemHolder;
        Intrinsics.checkNotNullParameter(horizontalScrollItemHolder2, "holder");
        super.onViewRecycled(horizontalScrollItemHolder2);
        TextView textView = horizontalScrollItemHolder2.c;
        textView.setTranslationY(0.0f);
        horizontalScrollItemHolder2.d.getClass();
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        if (!Intrinsics.areEqual(compoundDrawables[0], (Object) null)) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i;
    }
}
