package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import com.oplus.gallery.basebiz.dfm.IPhotoRouterRegister;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import com.oplus.gallery.photo_page.PhotoModule;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection;
import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import com.oplus.supertext.ostatic.SuperTextStatic;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ski implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9969a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ski(Object obj, int i) {
        this.f9969a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f9969a;
        boolean z = false;
        Object obj = this.b;
        switch (i) {
            case 0:
                tki tki = (tki) obj;
                Intrinsics.checkNotNullParameter(tki, "this$0");
                COUIDefaultTopTips cOUIDefaultTopTips = tki.d;
                if (cOUIDefaultTopTips != null) {
                    kg8.c("RecycleHeadViewDataBinding", 3, uki.INSTANCE);
                    cOUIDefaultTopTips.setTipsText(tki.f10395a);
                    cOUIDefaultTopTips.requestLayout();
                    return;
                }
                return;
            case 1:
                cnn cnn = (cnn) obj;
                PathInterpolator pathInterpolator = cnn.j;
                Intrinsics.checkNotNullParameter(cnn, "this$0");
                cnn.f = true;
                return;
            case 2:
                au3 au3 = (au3) obj;
                boolean z2 = au3.p;
                au3.getClass();
                kg8.b("CloudSyncStatusManager", 3, "registerStatusChangeListeners");
                if (au3.f == null) {
                    qi8.d("CloudSyncStatusManager.registerStatusChangeListeners");
                    s8n s8n = new s8n(au3);
                    au3.f = s8n;
                    sr3.a(s8n);
                    qi8.g();
                    return;
                }
                return;
            case 3:
                PhotoModule photoModule = (PhotoModule) obj;
                Intrinsics.checkNotNullParameter(photoModule, "this$0");
                boolean O = bi8.O();
                if (O) {
                    ing ing = new ing(O, 6);
                    Intrinsics.checkNotNullParameter(ing, "config");
                    ing ing2 = n85.f7485a;
                    Intrinsics.checkNotNullParameter(ing, "<set-?>");
                    n85.f7485a = ing;
                }
                kg8 kg8 = kg8.f6299a;
                ofg ofg = new Function3<String, Throwable, Function0<? extends String>, Unit>(kg8) { // from class: com.oplus.aiunit.vision.ofg
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(String str, Throwable th, Function0<? extends String> function0) {
                        invoke(str, th, (Function0<String>) function0);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(String str, Throwable th, Function0<String> function0) {
                        Intrinsics.checkNotNullParameter(function0, "p2");
                        kg8.C(str, th, function0);
                    }
                };
                pfg pfg = new Function3<String, Throwable, Function0<? extends String>, Unit>(kg8) { // from class: com.oplus.aiunit.vision.pfg
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(String str, Throwable th, Function0<? extends String> function0) {
                        invoke(str, th, (Function0<String>) function0);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(String str, Throwable th, Function0<String> function0) {
                        Intrinsics.checkNotNullParameter(function0, "p2");
                        kg8.f(str, th, function0);
                    }
                };
                qfg qfg = new Function3<String, Throwable, Function0<? extends String>, Unit>(kg8) { // from class: com.oplus.aiunit.vision.qfg
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(String str, Throwable th, Function0<? extends String> function0) {
                        invoke(str, th, (Function0<String>) function0);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(String str, Throwable th, Function0<String> function0) {
                        Intrinsics.checkNotNullParameter(function0, "p2");
                        kg8.z(str, th, function0);
                    }
                };
                rfg rfg = new Function3<String, Throwable, Function0<? extends String>, Unit>(kg8) { // from class: com.oplus.aiunit.vision.rfg
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(String str, Throwable th, Function0<? extends String> function0) {
                        invoke(str, th, (Function0<String>) function0);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(String str, Throwable th, Function0<String> function0) {
                        Intrinsics.checkNotNullParameter(function0, "p2");
                        kg8.N(str, th, function0);
                    }
                };
                sfg sfg = new Function3<String, Throwable, Function0<? extends String>, Unit>(kg8) { // from class: com.oplus.aiunit.vision.sfg
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(String str, Throwable th, Function0<? extends String> function0) {
                        invoke(str, th, (Function0<String>) function0);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(String str, Throwable th, Function0<String> function0) {
                        Intrinsics.checkNotNullParameter(function0, "p2");
                        kg8.q(str, th, function0);
                    }
                };
                ing ing3 = n85.f7485a;
                Intrinsics.checkNotNullParameter(ofg, "<set-?>");
                n85.b = ofg;
                Intrinsics.checkNotNullParameter(pfg, "<set-?>");
                n85.c = pfg;
                Intrinsics.checkNotNullParameter(qfg, "<set-?>");
                n85.d = qfg;
                Intrinsics.checkNotNullParameter(rfg, "<set-?>");
                n85.e = rfg;
                Intrinsics.checkNotNullParameter(sfg, "<set-?>");
                n85.f = sfg;
                Function3<? super String, ? super Throwable, ? super Function0<String>, Unit> function3 = n85.g;
                Intrinsics.checkNotNullParameter(function3, "<set-?>");
                n85.g = function3;
                photoModule.getClass();
                if (!zdh.a(IPhotoRouterRegister.class)) {
                    zdh.b(IPhotoRouterRegister.class);
                    return;
                }
                return;
            case 4:
                zzg.a((PhotoThumbLineSection) obj);
                return;
            case 5:
                DoodleSection doodleSection = (DoodleSection) obj;
                doj doj = DoodleSection.D;
                Intrinsics.checkNotNullParameter(doodleSection, "this$0");
                Toolkit toolkit = doodleSection.t;
                if (toolkit != null) {
                    toolkit.setPadding(toolkit.getPaddingLeft(), 0, toolkit.getPaddingRight(), 0);
                    return;
                }
                return;
            case 6:
                TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = (TimeLineHeaderCloudSyncTipsContainer) obj;
                TimeLineHeaderCloudSyncTipsContainer.c cVar = TimeLineHeaderCloudSyncTipsContainer.x;
                Intrinsics.checkNotNullParameter(timeLineHeaderCloudSyncTipsContainer, "this$0");
                SyncStateInfo currentSyncStateInfo = timeLineHeaderCloudSyncTipsContainer.getCurrentSyncStateInfo();
                if (currentSyncStateInfo != null) {
                    if (timeLineHeaderCloudSyncTipsContainer.i == null) {
                        z = true;
                    }
                    if (!z) {
                        currentSyncStateInfo = null;
                    }
                    if (currentSyncStateInfo != null) {
                        kg8.c("TimeLineHeaderCloudSyncTipsContainer", 3, new TimeLineHeaderCloudSyncTipsContainer.o(currentSyncStateInfo));
                        timeLineHeaderCloudSyncTipsContainer.j(currentSyncStateInfo);
                        return;
                    }
                    return;
                }
                return;
            default:
                SuperTextStatic.a aVar = (SuperTextStatic.a) obj;
                Intrinsics.checkNotNullParameter(aVar, "$callback");
                aVar.onError(1008);
                return;
        }
    }
}
