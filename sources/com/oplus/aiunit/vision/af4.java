package com.oplus.aiunit.vision;

import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.ViewModelKt;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.ae4;
import com.oplus.aiunit.vision.nd4;
import com.oplus.aiunit.vision.pa4;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.systemdependencies.asset.a;
import com.oplus.gallery.collagepage.R$string;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class af4 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ u74 $dataSource;
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ ae4 this$0;

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSupportPopout;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isSupportPopout = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyPopout]: isSupportPopout: " + this.$isSupportPopout;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public af4(ae4 ae4, int i, u74 u74) {
        super(1);
        this.this$0 = ae4;
        this.$layoutSlot = i;
        this.$dataSource = u74;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        Object obj;
        Unit unit;
        boolean z2;
        boolean z3;
        r71 r71;
        d81 d81;
        int i = 3;
        kg8.c("CollagePopoutViewModel", 3, new a(z));
        ae4 ae4 = this.this$0;
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(ae4.f1884a), Dispatchers.getIO(), null, new nf4(ae4, null), 2, null);
        this.this$0.f1884a.F().b(new nd4.a.g(0));
        this.this$0.t.mo1583trySendJP2dKIU(new pa4.b());
        boolean z4 = true;
        if (z) {
            ae4 ae42 = this.this$0;
            int i2 = this.$layoutSlot;
            u74 u74 = this.$dataSource;
            ae42.getClass();
            long g = bq4.g("collage_popout_banned_time", 0);
            kg8.c("CollagePopoutViewModel", 3, new ve4(g));
            if ((g > System.currentTimeMillis() ? 1 : null) != null) {
                String a2 = uam.a(bq4.g("collage_popout_banned_time", 0));
                Intrinsics.checkNotNullExpressionValue(a2, "getAccurateTime(...)");
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                int i3 = R$string.picture3d_editor_text_banned_use_dialog_content;
                Application application = ae42.k;
                String string = application.getString(i3);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ae42.s.mo1583trySendJP2dKIU(new NotificationAction.b(application.getString(R$string.picture3d_editor_text_banned_use_dialog_title), gg8.b(new Object[]{a2}, 1, string, "format(...)"), Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_ok), null, new ee4(), EventType.SCENE_MODE_GAME));
            } else {
                Uri uri = u74.f10686a;
                int i4 = u74.b;
                MutableStateFlow<Set<vhh>> mutableStateFlow = ae42.q;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : mutableStateFlow.getValue()) {
                    vhh vhh = (vhh) obj2;
                    if (((vhh.c() || Intrinsics.areEqual(vhh.d().b(), xhh.f12123a)) ? null : 1) != null) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    CollageViewModel collageViewModel = ae42.f1884a;
                    if (hasNext) {
                        vhh vhh2 = (vhh) it.next();
                        collageViewModel.getClass();
                        Intrinsics.checkNotNullParameter(vhh2, "targetArtifact");
                        ArrayList arrayList2 = collageViewModel.z;
                        if (!arrayList2.contains(vhh2)) {
                            kg8.H("CollageViewModel", i, new hi4(vhh2));
                        } else {
                            arrayList2.remove(vhh2);
                            int e = vhh2.e();
                            qlc g2 = fwb.g(vhh2.a());
                            if (g2 != null) {
                                h3b D = CollageViewModel.D(collageViewModel, vhh2 instanceof gih, g2);
                                com.oplus.gallery.cobox.systemdependencies.asset.a.b.getClass();
                                r71 = a.C0716a.a(z4 ^ collageViewModel.A, D);
                            } else {
                                r71 = a.C0716a.b(com.oplus.gallery.cobox.systemdependencies.asset.a.b, z4 ^ collageViewModel.A, 2);
                            }
                            if (vhh2 instanceof eih) {
                                Uri a3 = vhh2.a();
                                Intrinsics.checkNotNullParameter(a3, MapBundleKey.MapObjKey.OBJ_SRC);
                                d81 = new d81(a3, null, null, null);
                            } else if (vhh2 instanceof gih) {
                                gih gih = (gih) vhh2;
                                Uri uri2 = gih.f;
                                Intrinsics.checkNotNullParameter(uri2, "cover");
                                d81 = new d81(uri2, gih.g, null, null);
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                            collageViewModel.W(e, d81, r71, vhh2.c());
                            z4 = true;
                            i = 3;
                        }
                    } else {
                        collageViewModel.U();
                        Iterator<T> it2 = mutableStateFlow.getValue().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it2.next();
                            vhh vhh3 = (vhh) obj;
                            if (!Intrinsics.areEqual(vhh3.a(), uri) || vhh3.e() != i4 || vhh3.b()) {
                                z3 = false;
                                continue;
                            } else {
                                z3 = true;
                                continue;
                            }
                            if (z3) {
                                break;
                            }
                        }
                        vhh vhh4 = (vhh) obj;
                        if (vhh4 != null) {
                            kg8.c("CollagePopoutViewModel", 3, new cf4(i2));
                            ae42.u.setValue(new ae4.a.b(i2));
                            Set<vhh> value = mutableStateFlow.getValue();
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
                            for (vhh vhh5 : value) {
                                if (vhh5 == vhh4) {
                                    Intrinsics.checkNotNullParameter(vhh5, "<this>");
                                    if (vhh5 instanceof eih) {
                                        vhh5 = eih.f((eih) vhh5, true, 0, false, 62);
                                    } else if (vhh5 instanceof gih) {
                                        vhh5 = gih.f((gih) vhh5, true, 0, false, 510);
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                arrayList3.add(vhh5);
                            }
                            z2 = false;
                            mutableStateFlow.setValue(CollectionsKt.toSet(arrayList3));
                            collageViewModel.F().b(new nd4.a.h(vhh4 instanceof gih ? 1 : 0));
                            collageViewModel.F().b(nd4.a.f.f7555a);
                            unit = Unit.INSTANCE;
                        } else {
                            z2 = false;
                            unit = null;
                        }
                        if (unit == null) {
                            LinkedHashMap linkedHashMap = ae42.m;
                            if (linkedHashMap.containsKey(uri)) {
                                ajh ajh = (ajh) linkedHashMap.get(uri);
                                if (ajh != null && !ajh.b()) {
                                    z2 = true;
                                }
                                if (z2) {
                                    kg8.c("CollagePopoutViewModel", 3, new df4(i2, uri));
                                }
                            }
                            kg8.c("CollagePopoutViewModel", 3, new ef4(i2));
                            Job job = ae42.n;
                            if (job != null) {
                                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                            }
                            ae42.n = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(collageViewModel), Dispatchers.getIO(), null, new ff4(ae42, i4, i2, uri, null), 2, null);
                        }
                    }
                }
            }
        }
        this.this$0.f1884a.H().i++;
    }
}
