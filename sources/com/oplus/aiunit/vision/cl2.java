package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.widget.Button;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.coui.appcompat.reddot.COUIRedDotFrameLayout;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncMgr;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.a3a;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTabAdapter;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTabFragment;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import com.oplus.gallery.explorepage.location.LocationAlbumSetFragment;
import com.oplus.gallery.photopager.R$color;
import com.oplus.gallery.videoeditorpage.video.business.transition.EditorTransitionUIController;
import com.oplus.travelengine.common.entity.AddressInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class cl2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2833a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cl2(int i, Object obj, Object obj2) {
        this.f2833a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2833a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((COUIRedDotFrameLayout) obj2).lambda$addRedDot$0((COUIHintRedDot) obj);
                return;
            case 1:
                CloudMetaDataSyncMgr.d((CloudDataType) obj, (String) obj2);
                return;
            case 2:
                COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) obj2;
                SelectionTabFragment selectionTabFragment = (SelectionTabFragment) obj;
                int i2 = SelectionTabFragment.Q;
                Intrinsics.checkNotNullParameter(cOUIViewPager2, "$it");
                Intrinsics.checkNotNullParameter(selectionTabFragment, "this$0");
                SelectionTabAdapter selectionTabAdapter = selectionTabFragment.C;
                if (selectionTabAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                    selectionTabAdapter = null;
                }
                cOUIViewPager2.setOffscreenPageLimit(selectionTabAdapter.getItemCount());
                return;
            case 3:
                LocationAlbumSetFragment.a.a((LocationAlbumSetFragment) obj2, (FloatingTipsView) obj);
                return;
            case 4:
                Button button = (Button) obj2;
                Activity activity = (Activity) obj;
                Intrinsics.checkNotNullParameter(button, "$button");
                Intrinsics.checkNotNullParameter(activity, "$activity");
                button.setTextColor(activity.getColor(R$color.black));
                return;
            case 5:
                t2d t2d = (t2d) obj2;
                y2a y2a = (y2a) obj;
                Intrinsics.checkNotNullParameter(t2d, "this$0");
                Intrinsics.checkNotNullParameter(y2a, "$installAlert");
                a3a.a<D> aVar = t2d.f10877a;
                if (aVar != 0) {
                    aVar.a(t2d.b, t2d.d);
                }
                y2a.dismiss();
                return;
            case 6:
                ((hs6) obj2).e((zd6) obj);
                return;
            case 7:
                EditorTransitionUIController editorTransitionUIController = (EditorTransitionUIController) obj2;
                ArrayList arrayList = editorTransitionUIController.z;
                arrayList.clear();
                arrayList.addAll((List) obj);
                editorTransitionUIController.E.notifyDataSetChanged();
                return;
            default:
                Context context = (Context) obj2;
                String str = (String) obj;
                Intrinsics.checkNotNullParameter(context, "$context");
                Intrinsics.checkNotNullParameter(str, "$addressText");
                AddressInfo addressInfo = new AddressInfo();
                addressInfo.setAddress(str);
                ht7 ht7 = new ht7(context);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(ht7, "statusListener");
                new Thread(new Runnable(context, ht7, addressInfo) { // from class: com.oplus.aiunit.vision.wgd

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Context f11683a;
                    public final /* synthetic */ ht7 b;
                    public final /* synthetic */ AddressInfo c;

                    {
                        this.f11683a = r1;
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AddressInfo addressInfo2 = this.c;
                        String str2 = "roamNaviAddress";
                        Context context2 = this.f11683a;
                        Intrinsics.checkNotNullParameter(context2, "$context");
                        ht7 ht72 = this.b;
                        Intrinsics.checkNotNullParameter(ht72, "$statusListener");
                        try {
                            d0c.a("NavigationControl", str2);
                            if (!tnd.c(context2)) {
                                d0c.g("NavigationControl", "Car not support.");
                                ht72.a(4, o8l.a(4), false);
                                return;
                            }
                            Intent intent = new Intent("com.oplus.ocar.ability.service.startservice");
                            intent.setPackage("com.oplus.ocar");
                            if (context2.getPackageManager().resolveService(intent, 131072) == null) {
                                ht72.a(-1004, o8l.a(-1004), false);
                                return;
                            }
                            xgd xgd = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0050: CONSTRUCTOR  (r5v3 'xgd' com.oplus.aiunit.vision.xgd) = 
                                  (r3v0 'context2' android.content.Context)
                                  (r8v1 'ht72' com.oplus.aiunit.vision.ht7)
                                  (r0v0 'addressInfo2' com.oplus.travelengine.common.entity.AddressInfo)
                                 call: com.oplus.aiunit.vision.xgd.<init>(android.content.Context, com.oplus.aiunit.vision.ht7, com.oplus.travelengine.common.entity.AddressInfo):void type: CONSTRUCTOR in method: com.oplus.aiunit.vision.wgd.run():void, file: classes4.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:314)
                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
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
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.xgd, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                                	... 29 more
                                */
                            /*
                                this = this;
                                com.oplus.travelengine.common.entity.AddressInfo r0 = r8.c
                                java.lang.String r1 = "roamNaviAddress"
                                java.lang.String r2 = "NavigationControl"
                                android.content.Context r3 = r8.f11683a
                                java.lang.String r4 = "$context"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r4)
                                com.oplus.aiunit.vision.ht7 r8 = r8.b
                                java.lang.String r4 = "$statusListener"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r4)
                                r4 = 0
                                com.oplus.aiunit.vision.d0c.a(r2, r1)     // Catch: all -> 0x0063
                                boolean r5 = com.oplus.aiunit.vision.tnd.c(r3)     // Catch: all -> 0x0063
                                if (r5 != 0) goto L_0x002c
                                java.lang.String r0 = "Car not support."
                                com.oplus.aiunit.vision.d0c.g(r2, r0)     // Catch: all -> 0x0063
                                r0 = 4
                                java.lang.String r3 = com.oplus.aiunit.vision.o8l.a(r0)     // Catch: all -> 0x0063
                                r8.a(r0, r3, r4)     // Catch: all -> 0x0063
                                goto L_0x0070
                            L_0x002c:
                                android.content.Intent r5 = new android.content.Intent     // Catch: all -> 0x0063
                                java.lang.String r6 = "com.oplus.ocar.ability.service.startservice"
                                r5.<init>(r6)     // Catch: all -> 0x0063
                                java.lang.String r6 = "com.oplus.ocar"
                                r5.setPackage(r6)     // Catch: all -> 0x0063
                                android.content.pm.PackageManager r6 = r3.getPackageManager()     // Catch: all -> 0x0063
                                r7 = 131072(0x20000, float:1.83671E-40)
                                android.content.pm.ResolveInfo r5 = r6.resolveService(r5, r7)     // Catch: all -> 0x0063
                                if (r5 != 0) goto L_0x004e
                                r0 = -1004(0xfffffffffffffc14, float:NaN)
                                java.lang.String r3 = com.oplus.aiunit.vision.o8l.a(r0)     // Catch: all -> 0x0063
                                r8.a(r0, r3, r4)     // Catch: all -> 0x0063
                                goto L_0x0070
                            L_0x004e:
                                com.oplus.aiunit.vision.xgd r5 = new com.oplus.aiunit.vision.xgd     // Catch: all -> 0x0063
                                r5.<init>(r3, r8, r0)     // Catch: all -> 0x0063
                                java.lang.String r0 = "context"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)     // Catch: all -> 0x0063
                                java.lang.String r0 = "callback"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)     // Catch: all -> 0x0063
                                java.lang.String r0 = "feature_cal_navigation"
                                com.oplus.aiunit.vision.ks7.a(r3, r0, r5)     // Catch: all -> 0x0063
                                goto L_0x0070
                            L_0x0063:
                                r0 = move-exception
                                com.oplus.aiunit.vision.d0c.d(r2, r1, r0)
                                r0 = -1002(0xfffffffffffffc16, float:NaN)
                                java.lang.String r1 = com.oplus.aiunit.vision.o8l.a(r0)
                                r8.a(r0, r1, r4)
                            L_0x0070:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wgd.run():void");
                        }
                    }).start();
                    return;
            }
        }
    }
