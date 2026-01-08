package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.bootstrap.InputSourceType;
import com.oplus.gallery.framework.editingability.algo.IpuExtraParameter;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AvAlgoInfo.kt */
@SourceDebugExtension({"SMAP\nAvAlgoInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvAlgoInfo.kt\ncom/oplus/gallery/framework/editingability/algo/AvAlgoInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n766#2:209\n857#2,2:210\n1549#2:212\n1620#2,3:213\n1#3:216\n*S KotlinDebug\n*F\n+ 1 AvAlgoInfo.kt\ncom/oplus/gallery/framework/editingability/algo/AvAlgoInfo\n*L\n104#1:209\n104#1:210,2\n105#1:212\n105#1:213,3\n*E\n"})
/* loaded from: classes9.dex */
public final class pg1 implements y3a {
    public static final List<String> d = CollectionsKt.listOf(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME);

    /* renamed from: a  reason: collision with root package name */
    public final IPluginMetaDelegate f8490a;
    public final InputSourceType b;
    public final boolean c;

    /* compiled from: AvAlgoInfo.kt */
    /* loaded from: classes9.dex */
    public static final class a<T> implements r7a<T> {

        /* renamed from: a  reason: collision with root package name */
        public final String f8491a;
        public final T b;
        public final T c;
        public final T d;
        public final String e;
        public final String f;

        public a(String str, String str2, T t, T t2, T t3, String str3, String str4) {
            Intrinsics.checkNotNullParameter(str, PluginConfig.XML_ATTR_IDENTIFIER);
            Intrinsics.checkNotNullParameter(str2, "description");
            Intrinsics.checkNotNullParameter(str3, "valueType");
            Intrinsics.checkNotNullParameter(str4, "extras");
            this.f8491a = str;
            this.b = t;
            this.c = t2;
            this.d = t3;
            this.e = str3;
            this.f = str4;
        }

        @Override // com.oplus.aiunit.vision.aia
        public final String a() {
            return this.e;
        }

        @Override // com.oplus.aiunit.vision.aia
        public final T getDefaultValue() {
            return this.d;
        }

        @Override // com.oplus.aiunit.vision.aia
        public final String getExtras() {
            return this.f;
        }

        @Override // com.oplus.aiunit.vision.aia
        public final String getIdentifier() {
            return this.f8491a;
        }

        @Override // com.oplus.aiunit.vision.r7a
        public final T getMax() {
            return this.c;
        }

        @Override // com.oplus.aiunit.vision.r7a
        public final T getMin() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.aia
        public final boolean isDiscrete() {
            return false;
        }
    }

    /* compiled from: AvAlgoInfo.kt */
    /* loaded from: classes9.dex */
    public static final class b<T> implements m8a<T> {

        /* renamed from: a  reason: collision with root package name */
        public final String f8492a;
        public final List<T> b;
        public final T c;
        public final String d;
        public final String e;

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.List<? extends T> */
        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, String str2, List<? extends T> list, T t, String str3, String str4) {
            Intrinsics.checkNotNullParameter(str, PluginConfig.XML_ATTR_IDENTIFIER);
            Intrinsics.checkNotNullParameter(str2, "description");
            Intrinsics.checkNotNullParameter(list, "discreteValues");
            Intrinsics.checkNotNullParameter(str3, "valueType");
            Intrinsics.checkNotNullParameter(str4, "extras");
            this.f8492a = str;
            this.b = list;
            this.c = t;
            this.d = str3;
            this.e = str4;
        }

        @Override // com.oplus.aiunit.vision.aia
        public final String a() {
            return this.d;
        }

        @Override // com.oplus.aiunit.vision.aia
        public final T getDefaultValue() {
            return this.c;
        }

        @Override // com.oplus.aiunit.vision.m8a
        public final List<T> getDiscreteValues() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.aia
        public final String getExtras() {
            return this.e;
        }

        @Override // com.oplus.aiunit.vision.aia
        public final String getIdentifier() {
            return this.f8492a;
        }

        @Override // com.oplus.aiunit.vision.aia
        public final boolean isDiscrete() {
            return true;
        }
    }

    public pg1(IPluginMetaDelegate iPluginMetaDelegate, InputSourceType inputSourceType, boolean z) {
        Intrinsics.checkNotNullParameter(iPluginMetaDelegate, "meta");
        Intrinsics.checkNotNullParameter(inputSourceType, "sourceType");
        this.f8490a = iPluginMetaDelegate;
        this.b = inputSourceType;
        this.c = z;
    }

    public static aia g(IPluginMetaDelegate.Parameter parameter) {
        String str;
        String str2;
        String str3;
        String str4;
        if (parameter.isDiscrete()) {
            String identifier = parameter.getIdentifier();
            Intrinsics.checkNotNullExpressionValue(identifier, "getIdentifier(...)");
            String description = parameter.getDescription();
            if (description == null) {
                str3 = "";
            } else {
                str3 = description;
            }
            List discreteValues = parameter.getDiscreteValues();
            Intrinsics.checkNotNullExpressionValue(discreteValues, "getDiscreteValues(...)");
            Object obj = parameter.getDefault();
            String type = parameter.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            String extras = parameter.getExtras();
            if (extras == null) {
                str4 = "";
            } else {
                str4 = extras;
            }
            return new b(identifier, str3, discreteValues, obj, type, str4);
        }
        String identifier2 = parameter.getIdentifier();
        Intrinsics.checkNotNullExpressionValue(identifier2, "getIdentifier(...)");
        String description2 = parameter.getDescription();
        if (description2 == null) {
            str = "";
        } else {
            str = description2;
        }
        Object min = parameter.getMin();
        Object max = parameter.getMax();
        Object obj2 = parameter.getDefault();
        String type2 = parameter.getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        String extras2 = parameter.getExtras();
        if (extras2 == null) {
            str2 = "";
        } else {
            str2 = extras2;
        }
        return new a(identifier2, str, min, max, obj2, type2, str2);
    }

    @Override // com.oplus.aiunit.vision.y3a
    public final boolean a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.y3a
    public final List<String> b() {
        List<String> hDRSchemes = this.f8490a.getHDRSchemes();
        Intrinsics.checkNotNullExpressionValue(hDRSchemes, "getHDRSchemes(...)");
        return hDRSchemes;
    }

    @Override // com.oplus.aiunit.vision.y3a
    public final InputSourceType c() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.y3a
    public final String d() {
        String name = this.f8490a.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.oplus.aiunit.vision.y3a
    public final boolean e() {
        return this.f8490a.supportHDR();
    }

    @Override // com.oplus.aiunit.vision.y3a
    public final List<String> f() {
        String extras;
        List<String> list = null;
        aia h = h(null);
        if (!(h == null || (extras = h.getExtras()) == null)) {
            list = ((IpuExtraParameter) ydb.c(extras, IpuExtraParameter.class)).getHdrEditSchemes();
        }
        kg8.c("AvAlgoInfo", 3, new qg1(this, list));
        if (list != null) {
            return list;
        }
        List<String> hDREditSchemes = this.f8490a.getHDREditSchemes();
        Intrinsics.checkNotNullExpressionValue(hDREditSchemes, "getHDREditSchemes(...)");
        return hDREditSchemes;
    }

    @Override // com.oplus.aiunit.vision.y3a
    public final ArrayList getParameters() {
        List<IPluginMetaDelegate.Parameter<?>> parameters = this.f8490a.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : parameters) {
            if (!d.contains(((IPluginMetaDelegate.Parameter) obj).getIdentifier())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IPluginMetaDelegate.Parameter parameter = (IPluginMetaDelegate.Parameter) it.next();
            Intrinsics.checkNotNull(parameter);
            arrayList2.add(g(parameter));
        }
        return arrayList2;
    }

    public final aia h(aia aia) {
        Intrinsics.checkNotNullParameter(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, "parameterKey");
        IPluginMetaDelegate.Parameter parameter = this.f8490a.getParameter(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null);
        if (parameter != null) {
            return g(parameter);
        }
        return aia;
    }
}
