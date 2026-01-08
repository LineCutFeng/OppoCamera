package com.oplus.aiunit.vision;

import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.nlp.result.NlpEntity;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.supertext.core.data.LinkType;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import com.oplus.supertext.interfaces.PopupItem;
import com.oplus.supertext.ostatic.R$drawable;
import com.oplus.supertext.ostatic.R$id;
import com.oplus.supertext.ostatic.R$layout;
import com.oplus.supertext.ostatic.R$menu;
import com.oplus.supertext.ostatic.R$string;
import com.support.panel.R$style;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AddressLinkFeature.kt */
@SourceDebugExtension({"SMAP\nAddressLinkFeature.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddressLinkFeature.kt\ncom/oplus/supertext/core/deeplink/feature/AddressLinkFeature\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,243:1\n1855#2,2:244\n*S KotlinDebug\n*F\n+ 1 AddressLinkFeature.kt\ncom/oplus/supertext/core/deeplink/feature/AddressLinkFeature\n*L\n62#1:244,2\n*E\n"})
/* loaded from: classes5.dex */
public final class yu extends qnb {
    public COUIPopupListWindow b;
    public COUIBottomSheetDialog c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yu(SuperTextView.b.a aVar) {
        super(aVar);
        Intrinsics.checkNotNullParameter(aVar, "onDeepLinkItemClickListener");
    }

    public static void f(Context context, String str, boolean z) {
        String str2;
        Context context2 = xhl.f12126a;
        Intrinsics.checkNotNullParameter(str, "text");
        if (xhl.a()) {
            Context context3 = gjl.f4611a;
            Context context4 = xhl.f12126a;
            if (z) {
                str2 = "2";
            } else {
                str2 = "3";
            }
            Intrinsics.checkNotNullParameter(str, "text");
            Intrinsics.checkNotNullParameter(str2, "type");
            HashMap hashMap = new HashMap();
            hashMap.put("text", str);
            hashMap.put("type", str2);
            gjl.a(context4, "recognize_navigate_to", hashMap);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "linkText");
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            String concat = "geo:,?q=".concat(str);
            intent.setData(Uri.parse(concat));
            intent.setFlags(32768);
            if (z) {
                intent.setPackage("com.autonavi.minimap");
            } else {
                intent.setPackage("com.baidu.BaiduMap");
            }
            context.startActivity(intent);
            c0c.c("MapAppUtils", "openMapApp success, pkg= " + intent.getPackage() + ", scheme= " + concat);
        } catch (Exception e) {
            c0c.b("MapAppUtils", "openMapApp error, " + e.getMessage());
        }
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final void a() {
        COUIPopupListWindow cOUIPopupListWindow = this.b;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.dismiss();
        }
        this.b = null;
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "inputStr");
        return false;
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final LinkType c() {
        return LinkType.Address;
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final ArrayList d(Context context, String str) {
        Intrinsics.checkNotNullParameter(str, "inputStr");
        Intrinsics.checkNotNullParameter(context, "context");
        sjd sjd = new sjd(context);
        List<NlpEntity> list = (List) sjd.d(str);
        c0c.c("AddressLinkFeature", "AddressExtractDetector: inputStr= " + jpl.b(str));
        ArrayList arrayList = new ArrayList();
        sjd.g();
        if (list != null) {
            for (NlpEntity nlpEntity : list) {
                vgl vgl = new vgl();
                vgl.b = nlpEntity.getStartIndex();
                vgl.c = nlpEntity.getEndIndex() - 1;
                vgl.f11256a = LinkType.Address;
                vgl.d = nlpEntity.getContent();
                c0c.c("AddressLinkFeature", "AddressExtractDetector: process= " + jpl.b(nlpEntity.getContent()));
                arrayList.add(vgl);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final void e(Context context, View view, String str, int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "inputStr");
        Intrinsics.checkNotNullParameter(view, "archView");
        try {
            Result.Companion companion = Result.Companion;
            v0m.c(new Runnable(i, context, view, this, str) { // from class: com.oplus.aiunit.vision.su

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Context f10077a;
                public final /* synthetic */ yu b;
                public final /* synthetic */ String c;
                public final /* synthetic */ int d;
                public final /* synthetic */ View e;

                {
                    this.f10077a = r2;
                    this.b = r4;
                    this.c = r5;
                    this.d = r1;
                    this.e = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Context context2 = this.f10077a;
                    yu yuVar = this.b;
                    String str2 = this.c;
                    int i2 = this.d;
                    View view2 = this.e;
                    Intrinsics.checkNotNullParameter(context2, "$context");
                    Intrinsics.checkNotNullParameter(yuVar, "this$0");
                    Intrinsics.checkNotNullParameter(str2, "$inputStr");
                    Intrinsics.checkNotNullParameter(view2, "$archView");
                    ks7.a(context2, "feature_address_to_car", 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0028: INVOKE  
                          (r6v0 'context2' android.content.Context)
                          ("feature_address_to_car")
                          (wrap: com.oplus.aiunit.vision.tu : 0x0023: CONSTRUCTOR  (r7v5 com.oplus.aiunit.vision.tu A[REMOVE]) = 
                          (r1v0 'i2' int)
                          (r6v0 'context2' android.content.Context)
                          (r3v0 'view2' android.view.View)
                          (r4v0 'yuVar' com.oplus.aiunit.vision.yu)
                          (r5v0 'str2' java.lang.String)
                         call: com.oplus.aiunit.vision.tu.<init>(int, android.content.Context, android.view.View, com.oplus.aiunit.vision.yu, java.lang.String):void type: CONSTRUCTOR)
                         type: STATIC call: com.oplus.aiunit.vision.ks7.a(android.content.Context, java.lang.String, com.oplus.aiunit.vision.is7):void in method: com.oplus.aiunit.vision.su.run():void, file: classes5.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.tu, state: NOT_LOADED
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
                        	... 15 more
                        */
                    /*
                        this = this;
                        android.content.Context r6 = r7.f10077a
                        com.oplus.aiunit.vision.yu r4 = r7.b
                        java.lang.String r5 = r7.c
                        int r1 = r7.d
                        android.view.View r3 = r7.e
                        java.lang.String r7 = "$context"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r7)
                        java.lang.String r7 = "this$0"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r7)
                        java.lang.String r7 = "$inputStr"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r7)
                        java.lang.String r7 = "$archView"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r7)
                        com.oplus.aiunit.vision.tu r7 = new com.oplus.aiunit.vision.tu
                        r0 = r7
                        r2 = r6
                        r0.<init>(r1, r2, r3, r4, r5)
                        java.lang.String r0 = "feature_address_to_car"
                        com.oplus.aiunit.vision.ks7.a(r6, r0, r7)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.su.run():void");
                }
            });
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            c0c.b("AddressLinkFeature", "getCarConnectState error: " + r0.getMessage());
            g(context, str, i, false, view);
        }
    }

    public final void g(Context context, String str, int i, boolean z, View view) {
        COUIPopupListWindow cOUIPopupListWindow = new COUIPopupListWindow(context);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            Drawable drawable = ContextCompat.getDrawable(context, R$drawable.address_ic_send_to_car);
            int i2 = R$string.send_address_to_car;
            arrayList.add(new PopupListItem(drawable, context.getString(i2), true));
            arrayList2.add(Integer.valueOf(i2));
        }
        Drawable drawable2 = ContextCompat.getDrawable(context, R$drawable.address_ic_navigate);
        int i3 = R$string.navigate_to;
        arrayList.add(new PopupListItem(drawable2, context.getString(i3), true));
        arrayList2.add(Integer.valueOf(i3));
        Drawable drawable3 = ContextCompat.getDrawable(context, R$drawable.address_ic_copy);
        int i4 = R$string.copy_address;
        arrayList.add(new PopupListItem(drawable3, context.getString(i4), true));
        arrayList2.add(Integer.valueOf(i4));
        cOUIPopupListWindow.setItemList(arrayList);
        cOUIPopupListWindow.setOnItemClickListener(new AdapterView.OnItemClickListener(this, context, str, arrayList2) { // from class: com.oplus.aiunit.vision.uu
            public final /* synthetic */ yu b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ String d;
            public final /* synthetic */ ArrayList e;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i5, long j) {
                boolean z2;
                int i6;
                int i7;
                Object obj;
                COUIPopupListWindow cOUIPopupListWindow2 = COUIPopupListWindow.this;
                Intrinsics.checkNotNullParameter(cOUIPopupListWindow2, "$popWindow");
                yu yuVar = this.b;
                Intrinsics.checkNotNullParameter(yuVar, "this$0");
                Context context2 = this.c;
                Intrinsics.checkNotNullParameter(context2, "$context");
                String str2 = this.d;
                Intrinsics.checkNotNullParameter(str2, "$inputStr");
                ArrayList arrayList3 = this.e;
                Intrinsics.checkNotNullParameter(arrayList3, "$descIdList");
                cOUIPopupListWindow2.dismiss();
                Integer num = (Integer) arrayList3.get(i5);
                yuVar.getClass();
                int i8 = R$string.send_address_to_car;
                s9e s9e = yuVar.f9071a;
                if (num != null && num.intValue() == i8) {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(str2, "addressText");
                    c0c.a("CarControlUtils", "sendAddressToCar start");
                    try {
                        Result.Companion companion = Result.Companion;
                        v0m.c(new cl2(8, context2, str2));
                        obj = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                    if (r0 != null) {
                        c0c.a("CarControlUtils", "sendAddressToCar error, " + r0.getMessage());
                        v0m.b(new to4(context2, 8));
                    }
                    Context context3 = xhl.f12126a;
                    Intrinsics.checkNotNullParameter(str2, "text");
                    if (xhl.a()) {
                        Context context4 = gjl.f4611a;
                        Context context5 = xhl.f12126a;
                        Intrinsics.checkNotNullParameter(str2, "value");
                        HashMap hashMap = new HashMap();
                        hashMap.put("text", str2);
                        gjl.a(context5, "recognize_send_address_to_car", hashMap);
                        Context context6 = xhl.f12126a;
                        Intrinsics.checkNotNull(context6);
                        gjl.d(context6, GalleryOpenProvider.COLUMN_ADDRESS, "send_address_to_car");
                        gjl.e(gjl.c, "e", "f17", true);
                    }
                    s9e.a(PopupItem.SEND_ADDRESS_TO_CAR);
                    return;
                }
                int i9 = R$string.navigate_to;
                if (num != null && num.intValue() == i9) {
                    c0c.a("AddressLinkFeature", "checkMapAppInstalled start");
                    boolean a2 = jpl.a(context2, "com.autonavi.minimap");
                    boolean a3 = jpl.a(context2, "com.baidu.BaiduMap");
                    if (a2 && a3) {
                        c0c.a("AddressLinkFeature", "all maps are installed, getRecentMapApp");
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Object systemService = context2.getSystemService("usagestats");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.usage.UsageStatsManager");
                        List<UsageStats> queryUsageStats = ((UsageStatsManager) systemService).queryUsageStats(4, 0, System.currentTimeMillis());
                        boolean z3 = false;
                        if (queryUsageStats == null || queryUsageStats.size() == 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            Intrinsics.checkNotNullParameter(context2, "context");
                            Object systemService2 = context2.getSystemService("usagestats");
                            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.usage.UsageStatsManager");
                            long currentTimeMillis = System.currentTimeMillis();
                            List<UsageStats> queryUsageStats2 = ((UsageStatsManager) systemService2).queryUsageStats(0, currentTimeMillis - ((long) 86400000), currentTimeMillis);
                            if (queryUsageStats2 == null || queryUsageStats2.size() <= 0) {
                                i7 = 0;
                                i6 = 0;
                            } else {
                                i7 = 0;
                                i6 = 0;
                                for (UsageStats usageStats : queryUsageStats2) {
                                    if (Intrinsics.areEqual("com.autonavi.minimap", usageStats.getPackageName())) {
                                        Intrinsics.checkNotNull(usageStats);
                                        try {
                                            i7 = usageStats.getClass().getDeclaredField("mLaunchCount").getInt(usageStats);
                                        } catch (IllegalAccessException e) {
                                            throw new RuntimeException(e);
                                        } catch (NoSuchFieldException e2) {
                                            throw new RuntimeException(e2);
                                        }
                                    }
                                    if (Intrinsics.areEqual("com.baidu.BaiduMap", usageStats.getPackageName())) {
                                        Intrinsics.checkNotNull(usageStats);
                                        try {
                                            i6 = usageStats.getClass().getDeclaredField("mLaunchCount").getInt(usageStats);
                                        } catch (IllegalAccessException e3) {
                                            throw new RuntimeException(e3);
                                        } catch (NoSuchFieldException e4) {
                                            throw new RuntimeException(e4);
                                        }
                                    }
                                }
                            }
                            c0c.a("MapAppUtils", "getRecentMapApp: launchCountGaode= " + i7 + ", launchCountBaidu= " + i6);
                            if (Math.max(i7, i6) == i7) {
                                z3 = true;
                            }
                            yu.f(context2, str2, z3);
                        } else {
                            c0c.a("AddressLinkFeature", "getUsageStats failed");
                            yu.f(context2, str2, true);
                        }
                    } else if (a2 || a3) {
                        c0c.a("AddressLinkFeature", "just only one map are installed, jumpMapApp");
                        yu.f(context2, str2, a2);
                    } else {
                        c0c.a("AddressLinkFeature", "all maps are not installed, showAppDownloadDialog");
                        Context context7 = xhl.f12126a;
                        Intrinsics.checkNotNullParameter(str2, "text");
                        if (xhl.a()) {
                            Context context8 = gjl.f4611a;
                            Context context9 = xhl.f12126a;
                            Intrinsics.checkNotNullParameter(str2, "text");
                            Intrinsics.checkNotNullParameter("1", "type");
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put("text", str2);
                            hashMap2.put("type", "1");
                            gjl.a(context9, "recognize_navigate_to", hashMap2);
                        }
                        COUIBottomSheetDialog cOUIBottomSheetDialog = yuVar.c;
                        if (cOUIBottomSheetDialog == null) {
                            yuVar.c = new COUIBottomSheetDialog(context2, R$style.DefaultBottomSheetDialog);
                        } else if (cOUIBottomSheetDialog != null && cOUIBottomSheetDialog.isShowing()) {
                            cOUIBottomSheetDialog.dismiss();
                        }
                        View inflate = LayoutInflater.from(context2).inflate(R$layout.address_dialog_layout_map_download, (ViewGroup) null);
                        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                        View findViewById = inflate.findViewById(R$id.toolbar);
                        Intrinsics.checkNotNull(findViewById, "null cannot be cast to non-null type com.coui.appcompat.toolbar.COUIToolbar");
                        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById;
                        cOUIToolbar.setTitle(context2.getString(R$string.app_install));
                        cOUIToolbar.setIsTitleCenterStyle(true);
                        cOUIToolbar.inflateMenu(R$menu.menu_panel_cancel);
                        cOUIToolbar.getMenu().findItem(R$id.cancel).setOnMenuItemClickListener(
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x027e: INVOKE  
                              (wrap: android.view.MenuItem : 0x0275: INVOKE  (r1v19 android.view.MenuItem A[REMOVE]) = 
                              (wrap: android.view.Menu : 0x026f: INVOKE  (r1v18 android.view.Menu A[REMOVE]) = (r1v17 'cOUIToolbar' com.coui.appcompat.toolbar.COUIToolbar) type: VIRTUAL call: com.coui.appcompat.toolbar.COUIToolbar.getMenu():android.view.Menu)
                              (wrap: int : 0x0273: SGET  (r4v7 int A[REMOVE]) =  com.oplus.supertext.ostatic.R$id.cancel int)
                             type: INTERFACE call: android.view.Menu.findItem(int):android.view.MenuItem)
                              (wrap: com.oplus.aiunit.vision.vu : 0x027b: CONSTRUCTOR  (r4v8 com.oplus.aiunit.vision.vu A[REMOVE]) = (r2v1 'yuVar' com.oplus.aiunit.vision.yu) call: com.oplus.aiunit.vision.vu.<init>(com.oplus.aiunit.vision.yu):void type: CONSTRUCTOR)
                             type: INTERFACE call: android.view.MenuItem.setOnMenuItemClickListener(android.view.MenuItem$OnMenuItemClickListener):android.view.MenuItem in method: com.oplus.aiunit.vision.uu.onItemClick(android.widget.AdapterView, android.view.View, int, long):void, file: classes5.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:151)
                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:170)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:147)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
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
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.vu, state: NOT_LOADED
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
                            	... 35 more
                            */
                        /*
                        // Method dump skipped, instructions count: 850
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uu.onItemClick(android.widget.AdapterView, android.view.View, int, long):void");
                    }
                });
                cOUIPopupListWindow.setDismissTouchOutside(true);
                cOUIPopupListWindow.setOnDismissListener(new ijh(this, 1));
                if (i != Integer.MAX_VALUE) {
                    cOUIPopupListWindow.setWindowLayoutType(i);
                }
                cOUIPopupListWindow.show(view);
                if (xhl.a()) {
                    Context context2 = gjl.f4611a;
                    Context context3 = xhl.f12126a;
                    Intrinsics.checkNotNull(context3);
                    gjl.g(context3, TrackHelper.VALUE_SOURCE_QQ_0);
                }
                this.b = cOUIPopupListWindow;
            }
        }
