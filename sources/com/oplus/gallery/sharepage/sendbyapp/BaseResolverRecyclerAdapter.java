package com.oplus.gallery.sharepage.sendbyapp;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.collection.LruCache;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.addon.util.OplusChangeTextUtil;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lwi;
import com.oplus.aiunit.vision.tge;
import com.oplus.aiunit.vision.wd8;
import com.oplus.aiunit.vision.ys;
import com.oplus.aiunit.vision.z63;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.R$layout;
import com.oplus.gallery.sharepage.sendbyapp.BaseResolverRecyclerAdapter;
import java.util.ArrayList;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseResolverRecyclerAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/sharepage/sendbyapp/BaseResolverRecyclerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/sharepage/sendbyapp/BaseResolverRecyclerAdapter$ResolverViewHolder;", com.baidu.mapauto.auth.net.a.b, "ResolverViewHolder", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class BaseResolverRecyclerAdapter extends RecyclerView.Adapter<ResolverViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public Intent f15475a;
    public a c;
    public final int d;
    public final lwi f;
    public final LruCache<String, ys> b = new LruCache<>(100);
    public final Handler e = new Handler(Looper.getMainLooper());
    public final ArrayList<ResolveInfo> g = new ArrayList<>();

    /* compiled from: BaseResolverRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/sharepage/sendbyapp/BaseResolverRecyclerAdapter$ResolverViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public final class ResolverViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public String f15476a = "";
        public final ImageView b;
        public final TextView c;
        public final TextView d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public ResolverViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View findViewById = view.findViewById(R$id.resolver_item_icon);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.b = (ImageView) findViewById;
            View findViewById2 = view.findViewById(R$id.resolver_item_label);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.c = (TextView) findViewById2;
            View findViewById3 = view.findViewById(R$id.resolver_item_name);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.d = (TextView) findViewById3;
        }
    }

    /* compiled from: BaseResolverRecyclerAdapter.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void e(int i);
    }

    public BaseResolverRecyclerAdapter(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15475a = intent;
        this.d = -1;
        this.f = new lwi(context);
        this.d = (int) OplusChangeTextUtil.getSuitableFontSize((float) context.getResources().getDimensionPixelSize(R$dimen.common_oplus_resolve_dialog_app_name_font_size), context.getResources().getConfiguration().fontScale, tge.f10344a);
    }

    public final void A(ys ysVar, ResolverViewHolder resolverViewHolder) {
        resolverViewHolder.b.setImageDrawable(ysVar.c);
        String str = ysVar.f12689a;
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView = resolverViewHolder.c;
        if (!isEmpty) {
            textView.setVisibility(0);
            textView.setText(str);
        } else {
            textView.setVisibility(8);
        }
        TextView textView2 = resolverViewHolder.d;
        textView2.setText(ysVar.b);
        textView2.setTextSize(0, (float) this.d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.g.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(ResolverViewHolder resolverViewHolder, int i) {
        Unit unit;
        ResolverViewHolder resolverViewHolder2 = resolverViewHolder;
        Intrinsics.checkNotNullParameter(resolverViewHolder2, "holder");
        if (getItemCount() <= i) {
            kg8.i("BaseResolverRecyclerAdapter", new a(this, i), 2);
            return;
        }
        ResolveInfo z = z(i);
        if (z != null) {
            ActivityInfo activityInfo = z.activityInfo;
            String str = activityInfo.applicationInfo.packageName + activityInfo.name;
            ys ysVar = this.b.get(str);
            if (ysVar != null) {
                A(ysVar, resolverViewHolder2);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                resolverViewHolder2.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                resolverViewHolder2.f15476a = str;
                Intent intent = this.f15475a;
                if (intent != null) {
                    this.f.a(intent, z, new wd8(resolverViewHolder2) { // from class: com.oplus.aiunit.vision.uu1
                        public final /* synthetic */ BaseResolverRecyclerAdapter.ResolverViewHolder b;

                        {
                            this.b = r2;
                        }

                        @Override // com.oplus.aiunit.vision.wd8
                        public final void a(Future future) {
                            BaseResolverRecyclerAdapter baseResolverRecyclerAdapter = BaseResolverRecyclerAdapter.this;
                            Intrinsics.checkNotNullParameter(baseResolverRecyclerAdapter, "this$0");
                            BaseResolverRecyclerAdapter.ResolverViewHolder resolverViewHolder3 = this.b;
                            Intrinsics.checkNotNullParameter(resolverViewHolder3, "$holder");
                            Intrinsics.checkNotNullParameter(future, "future");
                            ys ysVar2 = (ys) d65.b(future);
                            if (ysVar2 == null || ysVar2.a()) {
                                kg8.e("BaseResolverRecyclerAdapter", "onBindViewHolder,resolverInfo is null or empty", null);
                                return;
                            }
                            LruCache<String, ys> lruCache = baseResolverRecyclerAdapter.b;
                            String str2 = ysVar2.d;
                            lruCache.put(str2, ysVar2);
                            if (Intrinsics.areEqual(resolverViewHolder3.f15476a, str2)) {
                                kg8.e("BaseResolverRecyclerAdapter", "onBindViewHolder,actionSendItemInfo = " + ysVar2, null);
                                baseResolverRecyclerAdapter.e.post(
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x004c: INVOKE  
                                      (wrap: android.os.Handler : 0x0045: IGET  (r1v4 android.os.Handler A[REMOVE]) = (r0v0 'baseResolverRecyclerAdapter' com.oplus.gallery.sharepage.sendbyapp.BaseResolverRecyclerAdapter) com.oplus.gallery.sharepage.sendbyapp.BaseResolverRecyclerAdapter.e android.os.Handler)
                                      (wrap: com.oplus.aiunit.vision.xu1 : 0x0049: CONSTRUCTOR  (r2v1 com.oplus.aiunit.vision.xu1 A[REMOVE]) = 
                                      (r0v0 'baseResolverRecyclerAdapter' com.oplus.gallery.sharepage.sendbyapp.BaseResolverRecyclerAdapter)
                                      (r6v2 'ysVar2' com.oplus.aiunit.vision.ys)
                                      (r5v1 'resolverViewHolder3' com.oplus.gallery.sharepage.sendbyapp.BaseResolverRecyclerAdapter$ResolverViewHolder)
                                     call: com.oplus.aiunit.vision.xu1.<init>(com.oplus.gallery.sharepage.sendbyapp.BaseResolverRecyclerAdapter, com.oplus.aiunit.vision.ys, com.oplus.gallery.sharepage.sendbyapp.BaseResolverRecyclerAdapter$ResolverViewHolder):void type: CONSTRUCTOR)
                                     type: VIRTUAL call: android.os.Handler.post(java.lang.Runnable):boolean in method: com.oplus.aiunit.vision.uu1.a(java.util.concurrent.Future):void, file: classes10.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                    	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.xu1, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                                    	... 27 more
                                    */
                                /*
                                    this = this;
                                    com.oplus.gallery.sharepage.sendbyapp.BaseResolverRecyclerAdapter r0 = com.oplus.gallery.sharepage.sendbyapp.BaseResolverRecyclerAdapter.this
                                    java.lang.String r1 = "this$0"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                                    com.oplus.gallery.sharepage.sendbyapp.BaseResolverRecyclerAdapter$ResolverViewHolder r5 = r5.b
                                    java.lang.String r1 = "$holder"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
                                    java.lang.String r1 = "future"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
                                    java.lang.Object r6 = com.oplus.aiunit.vision.d65.b(r6)
                                    com.oplus.aiunit.vision.ys r6 = (com.oplus.aiunit.vision.ys) r6
                                    r1 = 0
                                    java.lang.String r2 = "BaseResolverRecyclerAdapter"
                                    if (r6 == 0) goto L_0x0050
                                    boolean r3 = r6.a()
                                    if (r3 == 0) goto L_0x0025
                                    goto L_0x0050
                                L_0x0025:
                                    androidx.collection.LruCache<java.lang.String, com.oplus.aiunit.vision.ys> r3 = r0.b
                                    java.lang.String r4 = r6.d
                                    r3.put(r4, r6)
                                    java.lang.String r3 = r5.f15476a
                                    boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
                                    if (r3 == 0) goto L_0x0055
                                    java.lang.StringBuilder r3 = new java.lang.StringBuilder
                                    java.lang.String r4 = "onBindViewHolder,actionSendItemInfo = "
                                    r3.<init>(r4)
                                    r3.append(r6)
                                    java.lang.String r3 = r3.toString()
                                    com.oplus.aiunit.vision.kg8.e(r2, r3, r1)
                                    android.os.Handler r1 = r0.e
                                    com.oplus.aiunit.vision.xu1 r2 = new com.oplus.aiunit.vision.xu1
                                    r2.<init>(r0, r6, r5)
                                    r1.post(r2)
                                    goto L_0x0055
                                L_0x0050:
                                    java.lang.String r5 = "onBindViewHolder,resolverInfo is null or empty"
                                    com.oplus.aiunit.vision.kg8.e(r2, r5, r1)
                                L_0x0055:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uu1.a(java.util.concurrent.Future):void");
                            }
                        });
                    }
                }
                resolverViewHolder2.itemView.setOnClickListener(new View.OnClickListener(i) { // from class: com.oplus.aiunit.vision.vu1
                    public final /* synthetic */ int b;

                    {
                        this.b = r2;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BaseResolverRecyclerAdapter baseResolverRecyclerAdapter = BaseResolverRecyclerAdapter.this;
                        Intrinsics.checkNotNullParameter(baseResolverRecyclerAdapter, "this$0");
                        BaseResolverRecyclerAdapter.a aVar = baseResolverRecyclerAdapter.c;
                        if (aVar != null) {
                            aVar.e(this.b);
                        }
                    }
                });
                resolverViewHolder2.b.setOnClickListener(new View.OnClickListener(i) { // from class: com.oplus.aiunit.vision.wu1
                    public final /* synthetic */ int b;

                    {
                        this.b = r2;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BaseResolverRecyclerAdapter baseResolverRecyclerAdapter = BaseResolverRecyclerAdapter.this;
                        Intrinsics.checkNotNullParameter(baseResolverRecyclerAdapter, "this$0");
                        BaseResolverRecyclerAdapter.a aVar = baseResolverRecyclerAdapter.c;
                        if (aVar != null) {
                            aVar.e(this.b);
                        }
                    }
                });
            }
        }

        /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final ResolverViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            View inflate = z63.a(viewGroup, "parent").inflate(R$layout.main_oplus_resolver_item, viewGroup, false);
            Intrinsics.checkNotNull(inflate);
            return new ResolverViewHolder(inflate);
        }

        public final ResolveInfo z(int i) {
            if (i >= getItemCount() || i < 0) {
                return null;
            }
            return this.g.get(i);
        }
    }
