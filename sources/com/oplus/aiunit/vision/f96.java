package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditingLogExt.kt */
@SourceDebugExtension({"SMAP\nEditingLogExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditingLogExt.kt\ncom/oplus/gallery/framework/editingability/util/EditingLogExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
/* loaded from: classes9.dex */
public final class f96 {

    /* renamed from: a  reason: collision with root package name */
    public static final LinkedHashMap f4043a = new LinkedHashMap();

    public static void a(kg8 kg8, String str, Function0 function0) {
        Intrinsics.checkNotNullParameter(kg8, "<this>");
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        kg8.f("Editor#" + str, null, function0);
    }

    public static void b(kg8 kg8, String str, Function0 function0) {
        Intrinsics.checkNotNullParameter(kg8, "<this>");
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        kg8.q("Editor#" + str, null, function0);
    }

    public static final void c(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(qi8.f9002a, "<this>");
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        LinkedHashMap linkedHashMap = f4043a;
        synchronized (linkedHashMap) {
            tkm tkm = new tkm(i, str, "<TracingPipeline> " + str2);
            kg8.c(str, 3, new d96(tkm, i));
            ((List) linkedHashMap.computeIfAbsent(Integer.valueOf(i), new Function(c96.INSTANCE) { // from class: com.oplus.aiunit.vision.b96

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Function1 f2267a;

                {
                    this.f2267a = r1;
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    Function1 function1 = this.f2267a;
                    Intrinsics.checkNotNullParameter(function1, "$tmp0");
                    return (List) function1.invoke(obj);
                }
            })).add(tkm);
        }
        qi8.d(str2);
    }

    public static final void d(int i) {
        tkm tkm;
        Intrinsics.checkNotNullParameter(qi8.f9002a, "<this>");
        qi8.g();
        LinkedHashMap linkedHashMap = f4043a;
        synchronized (linkedHashMap) {
            List list = (List) linkedHashMap.get(Integer.valueOf(i));
            if (list != null) {
                if (!(!list.isEmpty())) {
                    list = null;
                }
                if (!(list == null || (tkm = (tkm) CollectionsKt.removeLast(list)) == null)) {
                    tkm.e = System.currentTimeMillis();
                    kg8.c(tkm.b, 3, new e96(tkm, i));
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    public static void e(kg8 kg8, String str, Function0 function0) {
        Intrinsics.checkNotNullParameter(kg8, "<this>");
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        kg8.C("Editor#" + str, null, function0);
    }

    public static void f(kg8 kg8, String str, Function0 function0) {
        Intrinsics.checkNotNullParameter(kg8, "<this>");
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        kg8.N("Editor#" + str, null, function0);
    }
}
