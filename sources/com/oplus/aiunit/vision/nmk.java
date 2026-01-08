package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.pdb;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* compiled from: SidePaneSortDataManager.kt */
@SourceDebugExtension({"SMAP\nSidePaneSortDataManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SidePaneSortDataManager.kt\ncom/oplus/gallery/framework/abilities/data/sortablemodel/sort/SidePaneSortDataManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,279:1\n1855#2,2:280\n1855#2,2:282\n1855#2,2:284\n1855#2,2:286\n1855#2:288\n1855#2,2:289\n1856#2:291\n1864#2,3:292\n1855#2,2:295\n1855#2,2:297\n1855#2,2:299\n1855#2,2:301\n1864#2,3:303\n*S KotlinDebug\n*F\n+ 1 SidePaneSortDataManager.kt\ncom/oplus/gallery/framework/abilities/data/sortablemodel/sort/SidePaneSortDataManager\n*L\n55#1:280,2\n91#1:282,2\n103#1:284,2\n122#1:286,2\n147#1:288\n148#1:289,2\n147#1:291\n159#1:292,3\n182#1:295,2\n185#1:297,2\n209#1:299,2\n219#1:301,2\n229#1:303,3\n*E\n"})
/* loaded from: classes9.dex */
public final class nmk {

    /* renamed from: a  reason: collision with root package name */
    public static final nmk f7656a = new nmk();
    public static final ArrayList b = new ArrayList();
    public static final String c;

    /* compiled from: SidePaneSortDataManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends pdb.a {
        @SerializedName("id")

        /* renamed from: a  reason: collision with root package name */
        private final int f7657a;
        @SerializedName("name")
        private final String b;
        @SerializedName("version")
        private final int c = 1;
        @SerializedName("revertible")
        private boolean d;
        @SerializedName("path")
        private final String e;
        @SerializedName("isPlaceHolder")
        private final boolean f;
        @SerializedName("modelType")
        private final String g;

        public a(int i, String str, boolean z, String str2, boolean z2, String str3) {
            Intrinsics.checkNotNullParameter(str2, "path");
            Intrinsics.checkNotNullParameter(str3, "modelType");
            this.f7657a = i;
            this.b = str;
            this.d = z;
            this.e = str2;
            this.f = z2;
            this.g = str3;
        }

        public final int a() {
            return this.f7657a;
        }

        public final String b() {
            return this.g;
        }

        public final String c() {
            return this.b;
        }

        public final String d() {
            return this.e;
        }

        public final boolean e() {
            return this.d;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f7657a == aVar.f7657a && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d && Intrinsics.areEqual(this.e, aVar.e) && this.f == aVar.f && Intrinsics.areEqual(this.g, aVar.g)) {
                return true;
            }
            return false;
        }

        public final boolean f() {
            return this.f;
        }

        public final int hashCode() {
            int i;
            int hashCode = Integer.hashCode(this.f7657a) * 31;
            String str = this.b;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            return this.g.hashCode() + rd5.a(this.f, nl.b(this.e, rd5.a(this.d, l65.a(this.c, (hashCode + i) * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SidePaneAlbumOrderInfo(id=");
            sb.append(this.f7657a);
            sb.append(", name=");
            sb.append(this.b);
            sb.append(", version=");
            sb.append(this.c);
            sb.append(", revertible=");
            sb.append(this.d);
            sb.append(", path=");
            sb.append(this.e);
            sb.append(", isPlaceHolder=");
            sb.append(this.f);
            sb.append(", modelType=");
            return q15.a(sb, this.g, ')');
        }
    }

    /* compiled from: SidePaneSortDataManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends wmc {
        public final a q;
        public final String r;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar, String str) {
            super(0);
            Intrinsics.checkNotNullParameter(aVar, "orderInfo");
            Intrinsics.checkNotNullParameter(str, "modelType");
            this.q = aVar;
            this.r = str;
            String c = aVar.c();
            this.m = c == null ? "" : c;
        }

        @Override // com.oplus.aiunit.vision.wmc
        public final int J() {
            return this.q.a();
        }

        @Override // com.oplus.aiunit.vision.wmc
        public final String Q() {
            return "SidePanePlaceHolderAlbum";
        }

        @Override // com.oplus.aiunit.vision.wmc
        public final boolean T() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.wmc
        public final long a0() {
            return 0;
        }
    }

    /* compiled from: SidePaneSortDataManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.data.sortablemodel.sort.SidePaneSortDataManager$saveSidePaneSetOrder$1", f = "SidePaneSortDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<a> $orderList;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<a> list, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$orderList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$orderList, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                pdb.b(nmk.c, this.$orderList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        sb.append(context.getFilesDir().getAbsoluteFile().toString());
        sb.append("/side_album_order");
        c = sb.toString();
    }

    public static int a(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((a) obj).a() == i) {
                return i2;
            }
            i2 = i3;
        }
        return -1;
    }

    public static ArrayList f(List list, Function1 function1) {
        boolean z;
        String str;
        String str2;
        ArrayList a2 = k90.a(list, "<this>");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wmc wmc = (wmc) it.next();
            int J = wmc.J();
            String E = wmc.E();
            if (function1 != null) {
                z = ((Boolean) function1.invoke(wmc)).booleanValue();
            } else {
                z = false;
            }
            boolean z2 = wmc instanceof b;
            if (z2) {
                str = ((b) wmc).q.d();
            } else {
                str = wmc.b.toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            }
            if (z2) {
                str2 = ((b) wmc).r;
            } else {
                y45.f12397a.getClass();
                str2 = y45.e(wmc);
            }
            a2.add(new a(J, E, z, str, z2, str2));
        }
        return a2;
    }

    public final boolean b(String str) {
        boolean z;
        wmc wmc;
        Intrinsics.checkNotNullParameter(str, "path");
        Iterator<T> it = c().iterator();
        do {
            z = false;
            if (!it.hasNext()) {
                return false;
            }
            a aVar = (a) it.next();
            fue b2 = fue.b(str);
            Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
            Uri uri = j45.f5743a;
            Intrinsics.checkNotNullParameter(b2, "path");
            MediaObject f = b2.f();
            if (f instanceof wmc) {
                wmc = (wmc) f;
            } else {
                wmc = null;
            }
            if (Intrinsics.areEqual(aVar.d(), str)) {
                break;
            } else if (wmc != null && aVar.a() == wmc.J()) {
                z = true;
                continue;
            }
        } while (!z);
        return true;
    }

    public final synchronized List<a> c() {
        ArrayList arrayList;
        arrayList = b;
        if (arrayList.isEmpty()) {
            arrayList.addAll(pdb.a(a[].class, c));
        }
        return CollectionsKt.toList(arrayList);
    }

    public final void d(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "mediaSets");
        List<a> mutableList = CollectionsKt.toMutableList((Collection) c());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = arrayList.iterator();
        while (true) {
            boolean z = false;
            if (it.hasNext()) {
                wmc wmc = (wmc) it.next();
                Iterator<T> it2 = f7656a.c().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((a) it2.next()).a() == wmc.J()) {
                            z = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (!z) {
                    linkedHashSet.add(wmc);
                }
            } else {
                mutableList.addAll(0, f(CollectionsKt.toList(linkedHashSet), null));
                e(mutableList);
                return;
            }
        }
    }

    public final synchronized void e(List<a> list) {
        Intrinsics.checkNotNullParameter(list, "orderList");
        ArrayList arrayList = b;
        arrayList.clear();
        arrayList.addAll(list);
        Job unused = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, tfj.h(Dispatchers.INSTANCE), null, new c(list, null), 2, null);
    }
}
