package com.oplus.aiunit.vision;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.prk;
import com.oplus.gallery.basebiz.R$string;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ManualCreateMemoryOperation.kt */
@SourceDebugExtension({"SMAP\nManualCreateMemoryOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManualCreateMemoryOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/ManualCreateMemoryOperation\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,303:1\n11065#2:304\n11400#2,3:305\n17#3,6:308\n*S KotlinDebug\n*F\n+ 1 ManualCreateMemoryOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/ManualCreateMemoryOperation\n*L\n169#1:304\n169#1:305,3\n217#1:308,6\n*E\n"})
/* loaded from: classes8.dex */
public final class p5c extends gxc<Unit> {
    public String i;
    public final ArrayList<fue> j = new ArrayList<>();
    public WeakReference<Fragment> k;
    public wx4 l;

    /* compiled from: ManualCreateMemoryOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f8350a;
        public final int b;
        public final long c;
        public final String d;

        public a() {
            this(0, 0, 0, null);
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f8350a == (aVar = (a) obj).f8350a && this.b == aVar.b && this.c == aVar.c && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = u8b.a(this.c, l65.a(this.b, Integer.hashCode(this.f8350a) * 31, 31), 31);
            String str = this.d;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            return a2 + i;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ResultEntry(filterCount=");
            sb.append(this.f8350a);
            sb.append(", count=");
            sb.append(this.b);
            sb.append(", costTime=");
            sb.append(this.c);
            sb.append(", exceptionMessage=");
            return q15.a(sb, this.d, ')');
        }

        public a(int i, int i2, long j, String str) {
            this.f8350a = i;
            this.b = i2;
            this.c = j;
            this.d = str;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p5c(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map c() {
        HashMap hashMap = new HashMap();
        hashMap.put("target_album_set_name", this.i);
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return gxc.d(this.j);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "manual_create_memory";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        WeakReference<Fragment> weakReference;
        Unit unit;
        Object obj = this.b.get("fragment");
        if (obj instanceof WeakReference) {
            weakReference = (WeakReference) obj;
        } else {
            weakReference = null;
        }
        if (weakReference != null) {
            this.k = weakReference;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit != null) {
            return true;
        }
        gxc.m(this, "result_error_no_data", null, iu.a("ManualCreateMemoryOperation", "onCheckAndPrepare, fragment = null", null, "failed_param_no_context", null), false, 10);
        return false;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final void i(int i) {
        wx4 wx4;
        prk prk;
        if (i == 1 && (wx4 = this.l) != null && (prk = wx4.b) != null && wx4.f11894a != null) {
            prk.d();
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Unit unit;
        FragmentActivity activity;
        WeakReference<Fragment> weakReference = this.k;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentFragmentRef");
            weakReference = null;
        }
        Fragment fragment = weakReference.get();
        if (fragment == null || (activity = fragment.getActivity()) == null) {
            unit = null;
        } else {
            wx4 wx4 = new wx4(activity, new r5c(this, activity));
            if (wx4.b == null) {
                String string = activity.getString(R$string.base_create_memories_album);
                String string2 = activity.getString(R$string.base_edit_memories_text_hint);
                prk.a aVar = new prk.a();
                Intrinsics.checkNotNullParameter(activity, "context");
                aVar.b = activity;
                aVar.d(string);
                aVar.c(string2);
                aVar.f = Integer.valueOf(R$string.common_memory_rename_error2);
                aVar.g = Integer.valueOf(R$string.common_create_memory_invalid_string);
                aVar.f8660a = wx4.d;
                prk a2 = aVar.a();
                wx4.b = a2;
                a2.c();
            }
            this.l = wx4;
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("ManualCreateMemoryOperation", "onRun currentFragmentRef.get() = null", null, "failed_param_no_context", null), false, 10);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
