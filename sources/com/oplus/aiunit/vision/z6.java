package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Size;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecordFindType;
import com.oplus.tbluniformeditor.plugins.aibesttake.constvalue.Const;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIBestTakeVM.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM$confirmFinalEffect$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2043:1\n1#2:2044\n*E\n"})
/* loaded from: classes10.dex */
public final class z6 extends Lambda implements Function1<a0k, Unit> {
    final /* synthetic */ u6 this$0;

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return " has no effect and no need re add final effect";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z6(u6 u6Var) {
        super(1);
        this.this$0 = u6Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a0k a0k) {
        invoke(a0k);
        return Unit.INSTANCE;
    }

    public final void invoke(a0k a0k) {
        List list;
        Object obj;
        Object obj2;
        String str;
        List list2;
        Object obj3;
        boolean z;
        List<yde> list3;
        Intrinsics.checkNotNullParameter(a0k, "$this$renderOnce");
        xpa xpa = this.this$0.c;
        Boolean bool = xpa != null ? (Boolean) han.b(xpa, "OperatingVM/ModifyState") : null;
        u6 u6Var = this.this$0;
        u6Var.getClass();
        x18 x18 = new x18(2, RecordFindType.FIND_ALL, x6.INSTANCE);
        xpa xpa2 = u6Var.c;
        if (!(xpa2 == null || (list3 = (List) han.d(xpa2, "OperatingVM/FindSpecificRecords", x18)) == null)) {
            for (yde yde : list3) {
                a0k.H(u6Var.f9810a.b, yde, false, false, 10);
            }
        }
        String str2 = "AIBestTakeVM";
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            kg8.c(str2, 3, a.INSTANCE);
            return;
        }
        u6 u6Var2 = this.this$0;
        u6Var2.getClass();
        ArrayList arrayList = new ArrayList();
        xpa xpa3 = u6Var2.c;
        if (!(xpa3 == null || (list = (List) han.b(xpa3, "AIBestTakeVM/AIBestTakeFaceFrames")) == null)) {
            for (Map.Entry<y15, ? extends List<? extends y15>> entry : u6Var2.p.entrySet()) {
                long j = entry.getKey().f12357a;
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((wn7) obj).f11778a == j) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (z) {
                        break;
                    }
                }
                wn7 wn7 = (wn7) obj;
                if (wn7 != null) {
                    Iterator<T> it2 = wn7.h.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it2.next();
                        if (((gn7) obj2).c) {
                            break;
                        }
                    }
                    gn7 gn7 = (gn7) obj2;
                    if (gn7 != null) {
                        Iterator it3 = ((Iterable) entry.getValue()).iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                str = str2;
                                list2 = list;
                                obj3 = null;
                                break;
                            }
                            obj3 = it3.next();
                            list2 = list;
                            str = str2;
                            if (((y15) obj3).f12357a == gn7.b) {
                                break;
                            }
                            str2 = str;
                            list = list2;
                        }
                        y15 y15 = (y15) obj3;
                        if (y15 == null) {
                            str2 = str;
                        } else {
                            y15 y152 = new y15();
                            y152.f12357a = y15.f12357a;
                            y152.F = y15.F;
                            y152.G = y15.G;
                            y152.d = y15.d;
                            y152.i = entry.getKey().i;
                            Rect t = u6.t(y15, entry.getKey().b);
                            Intrinsics.checkNotNullParameter(t, "<set-?>");
                            y152.b = t;
                            y152.g = entry.getKey().g;
                            y152.h = entry.getKey().h;
                            arrayList.add(y152);
                            str2 = str;
                            kg8.c(str2, 3, new p7(j, gn7));
                        }
                        list = list2;
                    }
                }
            }
            kg8.c(str2, 3, new q7(arrayList));
        }
        ArrayList arrayList2 = arrayList.isEmpty() ^ true ? arrayList : null;
        if (arrayList2 != null) {
            u6 u6Var3 = this.this$0;
            l4 l4Var = new l4();
            u6Var3.getClass();
            l4Var.o(u6.r(arrayList2), "key_group_face_id");
            l4Var.o(Boolean.TRUE, "should_cached_for_user");
            Size size = u6Var3.s;
            if (size != null) {
                l4Var.o(Integer.valueOf(size.getWidth()), Const.PARAM_KEY_ORIGIN_IMAGE_WIDTH);
                l4Var.o(Integer.valueOf(size.getHeight()), Const.PARAM_KEY_ORIGIN_IMAGE_HEIGHT);
            }
            u6Var3.u = arrayList2;
            Intrinsics.checkNotNullParameter(arrayList2, "list");
            ArrayList arrayList3 = l4Var.i;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            l4Var.j.clear();
            l4Var.k = true;
            s96.g(u6Var3, l4Var, OperatingType.RECORD_AND_EFFECT, false, null, 8);
        }
    }
}
