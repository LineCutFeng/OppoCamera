package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlgoSourcePool.kt */
@SourceDebugExtension({"SMAP\nAlgoSourcePool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlgoSourcePool.kt\ncom/oplus/gallery/framework/editingability/pipeline/pool/AlgoSourcePool\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n215#2,2:101\n1855#3,2:103\n*S KotlinDebug\n*F\n+ 1 AlgoSourcePool.kt\ncom/oplus/gallery/framework/editingability/pipeline/pool/AlgoSourcePool\n*L\n48#1:101,2\n61#1:103,2\n*E\n"})
/* loaded from: classes9.dex */
public final class jo0 {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, io0> f5970a;

    /* compiled from: AlgoSourcePool.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final List<ow5> f5971a;
        public final int b;
        public final String c;

        public a(int i, String str, List list) {
            Intrinsics.checkNotNullParameter(list, "driverAlgoDataList");
            Intrinsics.checkNotNullParameter(str, "resultMsg");
            this.f5971a = list;
            this.b = i;
            this.c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f5971a, aVar.f5971a) && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + l65.a(this.b, this.f5971a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AlgoSourceResult(driverAlgoDataList=");
            sb.append(this.f5971a);
            sb.append(", resultCode=");
            sb.append(this.b);
            sb.append(", resultMsg=");
            return q15.a(sb, this.c, ')');
        }
    }

    /* compiled from: AlgoSourcePool.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $resultCode;
        final /* synthetic */ String $resultMsg;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, String str) {
            super(0);
            this.$resultCode = i;
            this.$resultMsg = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareAlgoSource] failed: algo instance initialize failed. " + this.$resultCode + ", " + this.$resultMsg;
        }
    }

    /* compiled from: AlgoSourcePool.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareAlgoSource] failed: algo instance is null.";
        }
    }

    public jo0() {
        Map<String, io0> synchronizedMap = Collections.synchronizedMap(new HashMap());
        Intrinsics.checkNotNullExpressionValue(synchronizedMap, "synchronizedMap(...)");
        this.f5970a = synchronizedMap;
    }

    public final a a(List<fh1> list, rg1 rg1) {
        Intrinsics.checkNotNullParameter(list, "effectUsages");
        Intrinsics.checkNotNullParameter(rg1, "algoManager");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            int i = 0;
            String str = "";
            if (!it.hasNext()) {
                return new a(0, str, arrayList);
            }
            fh1 fh1 = (fh1) it.next();
            String b2 = fh1.f4131a.b();
            Map<String, io0> map = this.f5970a;
            io0 io0 = map.get(b2);
            if (io0 == null) {
                fo0 fo0 = rg1.c;
                fo0.getClass();
                AvEffect avEffect = fh1.f4131a;
                Intrinsics.checkNotNullParameter(avEffect, "effect");
                y3a y3a = fo0.f4219a.get(avEffect);
                if (y3a != null) {
                    og1 og1 = (og1) fo0.b.get(y3a.d());
                    xn0 xn0 = fo0.c;
                    if (og1 == null) {
                        og1 = new og1(y3a.d(), y3a, xn0.a(y3a.d()));
                    } else if (og1.b == null) {
                        og1.b = xn0.a(y3a.d());
                        Unit unit = Unit.INSTANCE;
                    }
                    IPluginFuncDelegate iPluginFuncDelegate = og1.b;
                    if (iPluginFuncDelegate == null) {
                        f96.b(kg8.f6299a, "AlgoSourcePool", c.INSTANCE);
                    } else {
                        yn0 yn0 = new yn0(fh1);
                        if (iPluginFuncDelegate.hasInitialized() || iPluginFuncDelegate.initialize(yn0)) {
                            io0 io02 = new io0(avEffect.b(), iPluginFuncDelegate, og1.f8032a, yn0);
                            map.put(avEffect.b(), io02);
                            io0 = io02;
                        } else {
                            Integer num = (Integer) yn0.getArg(Constants.GLOBAL_KEY_RESULT_CODE, 0);
                            if (num != null) {
                                i = num.intValue();
                            }
                            String str2 = (String) yn0.getArg(Constants.GLOBAL_KEY_RESULT_MSG, str);
                            if (str2 != null) {
                                str = str2;
                            }
                            f96.b(kg8.f6299a, "AlgoSourcePool", new b(i, str));
                            return new a(i, str, CollectionsKt.emptyList());
                        }
                    }
                } else {
                    throw new IllegalArgumentException("You need to register the algo corresponding to the effect first effect name is " + avEffect.b());
                }
            }
            arrayList.add(new ow5(io0, fh1));
        }
    }
}
