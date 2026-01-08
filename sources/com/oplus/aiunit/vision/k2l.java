package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import com.oplus.aiunit.vision.iq4;
import com.oplus.backup.sdk.common.utils.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SpStorage.kt */
/* loaded from: classes9.dex */
public final class k2l implements dna {
    public static final a d = new a();
    public static volatile LinkedHashMap e = new LinkedHashMap();
    public final SharedPreferences b;

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f6136a = new LinkedHashMap();
    public final c c = new c(this);

    /* compiled from: SpStorage.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public final k2l a(Context context, String str) {
            k2l k2l;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "spName");
            k2l k2l2 = (k2l) k2l.e.get(str);
            if (k2l2 != null) {
                return k2l2;
            }
            synchronized (this) {
                a aVar = k2l.d;
                k2l = (k2l) k2l.e.get(str);
                if (k2l == null) {
                    k2l = new k2l(context, str);
                    k2l.e.put(str, k2l);
                }
            }
            return k2l;
        }
    }

    /* compiled from: SpStorage.kt */
    @SourceDebugExtension({"SMAP\nSpStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpStorage.kt\ncom/oplus/gallery/framework/abilities/config/storage/SpStorage$deleteBatch$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,213:1\n1855#2,2:214\n*S KotlinDebug\n*F\n+ 1 SpStorage.kt\ncom/oplus/gallery/framework/abilities/config/storage/SpStorage$deleteBatch$1\n*L\n135#1:214,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<SharedPreferences.Editor, Unit> {
        final /* synthetic */ Set<rq4> $configNodeSet;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Set<rq4> set) {
            super(1);
            this.$configNodeSet = set;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SharedPreferences.Editor editor) {
            invoke(editor);
            return Unit.INSTANCE;
        }

        public final void invoke(SharedPreferences.Editor editor) {
            Intrinsics.checkNotNullParameter(editor, "$this$applyPref");
            for (rq4 rq4 : this.$configNodeSet) {
                editor.remove(rq4.f);
            }
        }
    }

    /* compiled from: SpStorage.kt */
    @SourceDebugExtension({"SMAP\nSpStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpStorage.kt\ncom/oplus/gallery/framework/abilities/config/storage/SpStorage$spListener$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,213:1\n215#2:214\n216#2:217\n1855#3,2:215\n*S KotlinDebug\n*F\n+ 1 SpStorage.kt\ncom/oplus/gallery/framework/abilities/config/storage/SpStorage$spListener$1\n*L\n40#1:214\n40#1:217\n43#1:215,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class c implements SharedPreferences.OnSharedPreferenceChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ k2l f6137a;

        public c(k2l k2l) {
            this.f6137a = k2l;
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            List<l7a> list;
            if (str != null) {
                k2l k2l = this.f6137a;
                for (Map.Entry entry : k2l.f6136a.entrySet()) {
                    rq4 rq4 = (rq4) entry.getKey();
                    if (Intrinsics.areEqual(rq4.f, str) && (list = (List) k2l.f6136a.get(rq4)) != null) {
                        for (l7a l7a : list) {
                            l7a.a(rq4.f9574a);
                        }
                    }
                }
            }
        }
    }

    public k2l(Context context, String str) {
        this.b = r8j.f(context, str);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final synchronized void a(rq4 rq4, l7a l7a) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(l7a, "listener");
        if (this.f6136a.isEmpty()) {
            this.b.registerOnSharedPreferenceChangeListener(this.c);
        }
        List list = (List) this.f6136a.get(rq4);
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(l7a);
            this.f6136a.put(rq4, arrayList);
        } else if (!list.contains(l7a)) {
            list.add(l7a);
        }
        kg8.e("SpStorage", "register: map: " + this.f6136a, null);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Object b(Object obj, rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        throw new IllegalArgumentException("Sp don't support object reading, set right disk storage for this config");
    }

    @Override // com.oplus.aiunit.vision.dna
    public final String c(rq4 rq4, String str) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        return this.b.getString(rq4.f, str);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Object d(rq4 rq4, iq4.a aVar, Object obj) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(aVar, Constants.MessagerConstants.ARGS_KEY);
        throw new UnsupportedOperationException("SPStorage not support read with params! config:" + rq4.f9574a);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void e(Set<rq4> set) {
        Intrinsics.checkNotNullParameter(set, "configNodeSet");
        s8j.a(this.b, new b(set));
    }

    @Override // com.oplus.aiunit.vision.dna
    public final boolean f(rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        return this.b.contains(rq4.f);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Boolean g(rq4 rq4, boolean z) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        return Boolean.valueOf(this.b.getBoolean(rq4.f, z));
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Long h(rq4 rq4, long j) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        return Long.valueOf(this.b.getLong(rq4.f, j));
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Integer i(rq4 rq4, int i) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        return Integer.valueOf(this.b.getInt(rq4.f, i));
    }

    @Override // com.oplus.aiunit.vision.dna
    public final synchronized void j(rq4 rq4, l7a l7a) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(l7a, "listener");
        kg8.e("SpStorage", "unregister: " + this.f6136a, null);
        List list = (List) this.f6136a.get(rq4);
        if (list == null) {
            kg8.K("SpStorage", "unregister,The key have not registered any listeners", null);
        } else if (list.contains(l7a)) {
            list.remove(l7a);
            if (list.size() == 0) {
                this.f6136a.remove(rq4);
            }
        }
        if (this.f6136a.isEmpty()) {
            this.b.unregisterOnSharedPreferenceChangeListener(this.c);
        }
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void k(Object obj, rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        s8j.a(this.b, new l2l(obj, rq4));
    }

    public final boolean l(Object obj, rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        m2l m2l = new m2l(obj, rq4);
        SharedPreferences sharedPreferences = this.b;
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(m2l, "func");
        SharedPreferences.Editor edit = sharedPreferences.edit();
        m2l.invoke((m2l) edit);
        return edit.commit();
    }
}
