package com.oplus.gallery.sharepage.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.LruCache;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.pj5;
import com.oplus.aiunit.vision.pkk;
import com.oplus.aiunit.vision.rs;
import com.oplus.aiunit.vision.uz9;
import com.oplus.aiunit.vision.vz9;
import com.oplus.aiunit.vision.ys;
import com.oplus.aiunit.vision.z63;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.R$layout;
import com.oplus.gallery.sharepage.widget.HorizontalDirectShareRecyclerViewAdapter;
import com.oplus.shortcuts.chooser.TargetInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: HorizontalDirectShareRecyclerViewAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/sharepage/widget/HorizontalDirectShareRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/sharepage/widget/HorizontalDirectShareRecyclerViewAdapter$HorizontalScrollItemHolder;", "HorizontalScrollItemHolder", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nHorizontalDirectShareRecyclerViewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HorizontalDirectShareRecyclerViewAdapter.kt\ncom/oplus/gallery/sharepage/widget/HorizontalDirectShareRecyclerViewAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"})
/* loaded from: classes10.dex */
public final class HorizontalDirectShareRecyclerViewAdapter extends RecyclerView.Adapter<HorizontalScrollItemHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15496a;
    public final rs b;
    public final pj5 e;
    public Intent g;
    public final LruCache<String, ys> d = new LruCache<>(100);
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final pkk c = new pkk();

    /* compiled from: HorizontalDirectShareRecyclerViewAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/sharepage/widget/HorizontalDirectShareRecyclerViewAdapter$HorizontalScrollItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public final class HorizontalScrollItemHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int e = 0;

        /* renamed from: a  reason: collision with root package name */
        public String f15497a = "";
        public final GalleryFadeBackImageView b;
        public final TextView c;
        public final /* synthetic */ HorizontalDirectShareRecyclerViewAdapter d;

        /* compiled from: HorizontalDirectShareRecyclerViewAdapter.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharepage.widget.HorizontalDirectShareRecyclerViewAdapter$HorizontalScrollItemHolder$bindItemToContentView$2$1$1", f = "HorizontalDirectShareRecyclerViewAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ys $itemInfo;
            int label;
            final /* synthetic */ HorizontalScrollItemHolder this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(HorizontalScrollItemHolder horizontalScrollItemHolder, ys ysVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = horizontalScrollItemHolder;
                this.$itemInfo = ysVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$itemInfo, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    HorizontalScrollItemHolder horizontalScrollItemHolder = this.this$0;
                    ys ysVar = this.$itemInfo;
                    int i = HorizontalScrollItemHolder.e;
                    horizontalScrollItemHolder.getClass();
                    horizontalScrollItemHolder.c.setText(ysVar.b);
                    GalleryFadeBackImageView galleryFadeBackImageView = horizontalScrollItemHolder.b;
                    galleryFadeBackImageView.setForceDarkAllowed(false);
                    galleryFadeBackImageView.setImageDrawable(ysVar.c);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public HorizontalScrollItemHolder(HorizontalDirectShareRecyclerViewAdapter horizontalDirectShareRecyclerViewAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.d = horizontalDirectShareRecyclerViewAdapter;
            View findViewById = view.findViewById(R$id.direct_item_icon);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.b = (GalleryFadeBackImageView) findViewById;
            View findViewById2 = view.findViewById(R$id.direct_item_name);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.c = (TextView) findViewById2;
        }

        public final void D(TargetInfo targetInfo) {
            Intrinsics.checkNotNullParameter(targetInfo, MapController.ITEM_LAYER_TAG);
            E(targetInfo);
        }

        public final void E(TargetInfo targetInfo) {
            String str;
            ActivityInfo activityInfo = targetInfo.getResolveInfo().activityInfo;
            StringBuilder sb = new StringBuilder();
            sb.append(activityInfo.applicationInfo.packageName);
            sb.append(activityInfo.name);
            ShortcutInfo directShareShortcutInfo = targetInfo.getDirectShareShortcutInfo();
            Unit unit = null;
            if (directShareShortcutInfo != null) {
                str = directShareShortcutInfo.getId();
            } else {
                str = null;
            }
            sb.append(str);
            String sb2 = sb.toString();
            HorizontalDirectShareRecyclerViewAdapter horizontalDirectShareRecyclerViewAdapter = this.d;
            ys ysVar = (ys) horizontalDirectShareRecyclerViewAdapter.d.get(sb2);
            if (ysVar != null) {
                this.c.setText(ysVar.b);
                GalleryFadeBackImageView galleryFadeBackImageView = this.b;
                galleryFadeBackImageView.setForceDarkAllowed(false);
                galleryFadeBackImageView.setImageDrawable(ysVar.c);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                this.f15497a = sb2;
                Intent intent = horizontalDirectShareRecyclerViewAdapter.g;
                if (intent != null) {
                    pj5 pj5 = horizontalDirectShareRecyclerViewAdapter.e;
                    ResolveInfo resolveInfo = targetInfo.getResolveInfo();
                    Intrinsics.checkNotNullExpressionValue(resolveInfo, "getResolveInfo(...)");
                    pj5.a(intent, resolveInfo, targetInfo.getDirectShareShortcutInfo(), targetInfo.getDisplayLabel().toString(), new vz9(horizontalDirectShareRecyclerViewAdapter, this));
                }
            }
        }

        public final GalleryFadeBackImageView F() {
            return this.b;
        }
    }

    public HorizontalDirectShareRecyclerViewAdapter(Context context, rs rsVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rsVar, "actionListener");
        this.f15496a = context;
        this.b = rsVar;
        this.e = new pj5(context);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void C(android.content.Intent r15, com.oplus.shortcuts.chooser.DisplayResolveInfo r16, java.util.List r17, int r18, java.util.HashMap r19, java.util.HashMap r20) {
        /*
            r14 = this;
            r0 = r14
            r1 = r18
            r2 = 0
            if (r15 == 0) goto L_0x0021
            android.net.Uri r3 = r15.getData()
            if (r3 == 0) goto L_0x0021
            java.lang.String r4 = r3.getScheme()
            java.lang.String r5 = "android-app"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L_0x0019
            goto L_0x001a
        L_0x0019:
            r3 = r2
        L_0x001a:
            if (r3 == 0) goto L_0x0021
            java.lang.String r3 = r3.getAuthority()
            goto L_0x0022
        L_0x0021:
            r3 = r2
        L_0x0022:
            android.content.Intent r12 = new android.content.Intent
            r12.<init>()
            if (r3 == 0) goto L_0x0038
            java.lang.String r4 = "android-app://"
            java.lang.String r3 = r4.concat(r3)
            android.net.Uri r3 = android.net.Uri.parse(r3)
            java.lang.String r4 = "android.intent.extra.REFERRER"
            r12.putExtra(r4, r3)
        L_0x0038:
            r3 = 2
            r4 = 1
            if (r1 == r4) goto L_0x0042
            if (r1 != r3) goto L_0x003f
            goto L_0x0042
        L_0x003f:
            r5 = 0
            r7 = r5
            goto L_0x0043
        L_0x0042:
            r7 = r4
        L_0x0043:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "addServiceResults targets size "
            r5.<init>(r6)
            if (r17 == 0) goto L_0x0054
            int r2 = r17.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L_0x0054:
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            java.lang.String r5 = "HorizontalDirectShareRecyclerViewAdapter"
            r6 = 3
            com.oplus.aiunit.vision.kg8.b(r5, r6, r2)
            com.oplus.aiunit.vision.pkk r2 = r0.c
            if (r2 == 0) goto L_0x0086
            if (r16 != 0) goto L_0x006b
            r1 = 1147207680(0x44610000, float:900.0)
        L_0x0069:
            r5 = r1
            goto L_0x0075
        L_0x006b:
            if (r1 == r4) goto L_0x0072
            if (r1 == r3) goto L_0x0072
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L_0x0069
        L_0x0072:
            r1 = 1119092736(0x42b40000, float:90.0)
            goto L_0x0069
        L_0x0075:
            android.content.Context r10 = r0.f15496a
            java.util.ArrayList r13 = r0.h
            r3 = r2
            r4 = r16
            r6 = r17
            r8 = r19
            r9 = r20
            r11 = r15
            r3.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        L_0x0086:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharepage.widget.HorizontalDirectShareRecyclerViewAdapter.C(android.content.Intent, com.oplus.shortcuts.chooser.DisplayResolveInfo, java.util.List, int, java.util.HashMap, java.util.HashMap):void");
    }

    public final void D(Intent intent) {
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            ArrayList arrayList2 = this.f;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            this.g = intent;
            notifyDataSetChanged();
        }
    }

    public final TargetInfo E(int i) {
        if (i >= getItemCount() || i < 0) {
            return null;
        }
        return (TargetInfo) this.f.get(i);
    }

    /* renamed from: F */
    public final void onBindViewHolder(HorizontalScrollItemHolder horizontalScrollItemHolder, int i) {
        Intrinsics.checkNotNullParameter(horizontalScrollItemHolder, "holder");
        ArrayList arrayList = this.f;
        if (arrayList.size() > 0) {
            uz9 uz9 = new View.OnClickListener(i) { // from class: com.oplus.aiunit.vision.uz9
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HorizontalDirectShareRecyclerViewAdapter horizontalDirectShareRecyclerViewAdapter = HorizontalDirectShareRecyclerViewAdapter.this;
                    Intrinsics.checkNotNullParameter(horizontalDirectShareRecyclerViewAdapter, "this$0");
                    if (!e8k.g()) {
                        horizontalDirectShareRecyclerViewAdapter.b.C(this.b);
                    }
                }
            };
            horizontalScrollItemHolder.itemView.setOnClickListener(uz9);
            horizontalScrollItemHolder.F().setOnClickListener(uz9);
            horizontalScrollItemHolder.D((TargetInfo) arrayList.get(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f.size();
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final HorizontalScrollItemHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.main_resolver_direct_share_item, viewGroup, false);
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
}
