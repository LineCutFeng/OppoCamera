package com.oplus.gallery.sharepage.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.collection.LruCache;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.kfd;
import com.oplus.aiunit.vision.lca;
import com.oplus.aiunit.vision.lwi;
import com.oplus.aiunit.vision.wz9;
import com.oplus.aiunit.vision.ys;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.sharepage.R$dimen;
import com.oplus.gallery.sharepage.R$drawable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: HorizontalScrollItemAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/sharepage/widget/HorizontalScrollItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/sharepage/widget/HorizontalScrollItemAdapter$HorizontalScrollItemHolder;", "HorizontalScrollItemHolder", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nHorizontalScrollItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HorizontalScrollItemAdapter.kt\ncom/oplus/gallery/sharepage/widget/HorizontalScrollItemAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,314:1\n1#2:315\n*E\n"})
/* loaded from: classes10.dex */
public final class HorizontalScrollItemAdapter extends RecyclerView.Adapter<HorizontalScrollItemHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final Intent f15498a;
    public final Context b;
    public final AsyncLayoutInflater c;
    public final lwi e;
    public lca h;
    public List<? extends ViewGroup> j;
    public int k;
    public Map<String, String> l;
    public final LruCache<String, ys> d = new LruCache<>(100);
    public final Handler f = new Handler(Looper.getMainLooper());
    public final ArrayList g = new ArrayList();
    public final Lazy i = LazyKt.lazy(new a(this));
    public final LinkedHashMap m = new LinkedHashMap();

    /* compiled from: HorizontalScrollItemAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/sharepage/widget/HorizontalScrollItemAdapter$HorizontalScrollItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public final class HorizontalScrollItemHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int i = 0;

        /* renamed from: a  reason: collision with root package name */
        public final ViewGroup f15499a;
        public String b = "";
        public ImageView c;
        public TextView d;
        public TextView e;
        public ResolveInfo f;
        public boolean g;
        public final /* synthetic */ HorizontalScrollItemAdapter h;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public HorizontalScrollItemHolder(HorizontalScrollItemAdapter horizontalScrollItemAdapter, ViewGroup viewGroup) {
            super(viewGroup);
            Intrinsics.checkNotNullParameter(viewGroup, "itemContainer");
            this.h = horizontalScrollItemAdapter;
            this.f15499a = viewGroup;
        }

        public final void D(ResolveInfo resolveInfo) {
            Unit unit;
            String str;
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            String str2 = activityInfo.applicationInfo.packageName + activityInfo.name;
            HorizontalScrollItemAdapter horizontalScrollItemAdapter = this.h;
            ys ysVar = horizontalScrollItemAdapter.d.get(str2);
            if (ysVar != null) {
                F(ysVar);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                this.b = str2;
                Intent intent = horizontalScrollItemAdapter.f15498a;
                if (intent != null) {
                    Map<String, String> map = horizontalScrollItemAdapter.l;
                    if (!(map == null || (str = map.get(str2)) == null)) {
                        TextView textView = this.e;
                        if (textView != null) {
                            textView.setText(str);
                        }
                        TextView textView2 = this.d;
                        if (textView2 != null) {
                            textView2.setText(str);
                        }
                    }
                    horizontalScrollItemAdapter.e.a(intent, resolveInfo, new wz9(horizontalScrollItemAdapter, this, activityInfo));
                }
            }
        }

        public final void E(ImageView imageView) {
            if (!csd.b(37) && imageView != null) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                HorizontalScrollItemAdapter horizontalScrollItemAdapter = this.h;
                layoutParams.height = ((Number) horizontalScrollItemAdapter.i.getValue()).intValue();
                layoutParams.width = ((Number) horizontalScrollItemAdapter.i.getValue()).intValue();
                imageView.setLayoutParams(layoutParams);
            }
        }

        public final void F(ys ysVar) {
            boolean z;
            Drawable drawable;
            ResolveInfo resolveInfo = ysVar.e;
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            String flattenToShortString = new ComponentName(activityInfo.packageName, activityInfo.name).flattenToShortString();
            Intrinsics.checkNotNullExpressionValue(flattenToShortString, "flattenToShortString(...)");
            HorizontalScrollItemAdapter horizontalScrollItemAdapter = this.h;
            String string = Settings.Secure.getString(horizontalScrollItemAdapter.b.getContentResolver(), "gallery_pin_list");
            if (!TextUtils.isEmpty(string)) {
                Intrinsics.checkNotNull(string);
                z = new HashSet(StringsKt__StringsKt.split$default(string, new String[]{Constants.DataMigration.SPLIT_TAG}, false, 0, 6, (Object) null)).contains(flattenToShortString);
            } else {
                z = false;
            }
            ysVar.f = z;
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setForceDarkAllowed(false);
            }
            String str = resolveInfo.activityInfo.packageName;
            int i2 = R$string.base_more;
            Context context = horizontalScrollItemAdapter.b;
            boolean areEqual = Intrinsics.areEqual(str, context.getString(i2));
            ImageView imageView2 = this.c;
            if (imageView2 != null) {
                if (!areEqual) {
                    drawable = ysVar.c;
                } else if (COUIDarkModeUtil.isNightMode(context)) {
                    drawable = ContextCompat.getDrawable(context, R$drawable.icon_shared_more_dark);
                } else {
                    drawable = ContextCompat.getDrawable(context, R$drawable.icon_shared_more_light);
                }
                imageView2.setImageDrawable(drawable);
            }
            if (areEqual) {
                int a2 = ResourceUtils.a(context, 3.0f);
                ImageView imageView3 = this.c;
                if (imageView3 != null) {
                    imageView3.setPadding(a2, a2, a2, a2);
                }
            } else {
                ImageView imageView4 = this.c;
                if (imageView4 != null) {
                    imageView4.setPadding(0, 0, 0, 0);
                }
            }
            TextView textView = this.e;
            if (textView != null) {
                textView.setText(ysVar.b);
            }
            kfd kfd = new kfd(1, horizontalScrollItemAdapter, this);
            this.itemView.setOnClickListener(kfd);
            ImageView imageView5 = this.c;
            if (imageView5 != null) {
                imageView5.setOnClickListener(kfd);
            }
        }
    }

    /* compiled from: HorizontalScrollItemAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ HorizontalScrollItemAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(HorizontalScrollItemAdapter horizontalScrollItemAdapter) {
            super(0);
            this.this$0 = horizontalScrollItemAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.b.getResources().getDimensionPixelSize(R$dimen.app_resolver_icon_old_height));
        }
    }

    public HorizontalScrollItemAdapter(Intent intent, Context context, AsyncLayoutInflater asyncLayoutInflater) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(asyncLayoutInflater, "asyncLayoutInflater");
        this.f15498a = intent;
        this.b = context;
        this.c = asyncLayoutInflater;
        this.e = new lwi(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.g.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(HorizontalScrollItemHolder horizontalScrollItemHolder, int i) {
        HorizontalScrollItemHolder horizontalScrollItemHolder2 = horizontalScrollItemHolder;
        Intrinsics.checkNotNullParameter(horizontalScrollItemHolder2, "holder");
        ArrayList arrayList = this.g;
        if (arrayList.size() > 0) {
            ResolveInfo resolveInfo = (ResolveInfo) arrayList.get(i);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            this.m.put(activityInfo.packageName + activityInfo.name, Integer.valueOf(i));
            horizontalScrollItemHolder2.getClass();
            Intrinsics.checkNotNullParameter(resolveInfo, MapController.ITEM_LAYER_TAG);
            if (horizontalScrollItemHolder2.g) {
                horizontalScrollItemHolder2.D(resolveInfo);
            } else {
                horizontalScrollItemHolder2.f = resolveInfo;
            }
        }
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0021, code lost:
        if (r1 != false) goto L_0x0025;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.sharepage.widget.HorizontalScrollItemAdapter.HorizontalScrollItemHolder onCreateViewHolder(android.view.ViewGroup r5, int r6) {
        /*
            r4 = this;
            java.lang.String r6 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r6)
            java.util.List<? extends android.view.ViewGroup> r6 = r4.j
            r0 = 1
            if (r6 == 0) goto L_0x0024
            int r1 = r4.k
            int r2 = r1 + 1
            r4.k = r2
            java.lang.Object r6 = kotlin.collections.CollectionsKt.getOrNull(r6, r1)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            if (r6 == 0) goto L_0x0024
            android.view.ViewParent r1 = r6.getParent()
            if (r1 != 0) goto L_0x0020
            r1 = r0
            goto L_0x0021
        L_0x0020:
            r1 = 0
        L_0x0021:
            if (r1 == 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r6 = 0
        L_0x0025:
            if (r6 != 0) goto L_0x0040
            android.content.Context r5 = r5.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
            android.widget.FrameLayout r1 = new android.widget.FrameLayout
            r1.<init>(r5)
            android.view.ViewGroup$LayoutParams r5 = new android.view.ViewGroup$LayoutParams
            r2 = -1
            r3 = -2
            r5.<init>(r2, r3)
            r1.setLayoutParams(r5)
            goto L_0x0041
        L_0x0040:
            r1 = r6
        L_0x0041:
            com.oplus.gallery.sharepage.widget.HorizontalScrollItemAdapter$HorizontalScrollItemHolder r5 = new com.oplus.gallery.sharepage.widget.HorizontalScrollItemAdapter$HorizontalScrollItemHolder
            r5.<init>(r4, r1)
            if (r6 != 0) goto L_0x0055
            int r6 = com.oplus.gallery.sharepage.R$layout.main_send_apps_resolver_item
            com.oplus.aiunit.vision.n4b r0 = new com.oplus.aiunit.vision.n4b
            r0.<init>(r5)
            androidx.asynclayoutinflater.view.AsyncLayoutInflater r4 = r4.c
            r4.inflate(r6, r1, r0)
            goto L_0x007a
        L_0x0055:
            int r4 = com.oplus.gallery.sharepage.R$id.resolver_item_icon
            android.view.ViewGroup r6 = r5.f15499a
            android.view.View r4 = r6.findViewById(r4)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r5.c = r4
            r5.E(r4)
            int r4 = com.oplus.gallery.sharepage.R$id.resolver_item_label
            android.view.View r4 = r6.findViewById(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r5.d = r4
            int r4 = com.oplus.gallery.sharepage.R$id.resolver_item_name
            android.view.View r4 = r6.findViewById(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r5.e = r4
            r5.g = r0
        L_0x007a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharepage.widget.HorizontalScrollItemAdapter.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(HorizontalScrollItemHolder horizontalScrollItemHolder) {
        HorizontalScrollItemHolder horizontalScrollItemHolder2 = horizontalScrollItemHolder;
        Intrinsics.checkNotNullParameter(horizontalScrollItemHolder2, "holder");
        super.onViewRecycled(horizontalScrollItemHolder2);
        TextView textView = horizontalScrollItemHolder2.e;
        if (textView != null) {
            textView.setTranslationY(0.0f);
            textView.setText((CharSequence) null);
        }
        TextView textView2 = horizontalScrollItemHolder2.d;
        if (textView2 != null) {
            textView2.setTranslationX(0.0f);
            horizontalScrollItemHolder2.h.getClass();
            Drawable[] compoundDrawables = textView2.getCompoundDrawables();
            Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
            if (!Intrinsics.areEqual(compoundDrawables[0], (Object) null)) {
                textView2.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i;
    }
}
