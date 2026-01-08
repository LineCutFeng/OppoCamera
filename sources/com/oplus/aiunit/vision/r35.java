package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.index.IndexProtocol;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DataConverterMap.kt */
@SourceDebugExtension({"SMAP\nDataConverterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataConverterMap.kt\ncom/oplus/tbluniformeditor/common/DataConverterMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1549#2:167\n1620#2,3:168\n1549#2:171\n1620#2,3:172\n1#3:175\n*S KotlinDebug\n*F\n+ 1 DataConverterMap.kt\ncom/oplus/tbluniformeditor/common/DataConverterMap\n*L\n64#1:167\n64#1:168,3\n103#1:171\n103#1:172,3\n*E\n"})
/* loaded from: classes12.dex */
public final class r35 {
    static {
        SetsKt.setOf((Object[]) new Class[]{Integer.TYPE, Boolean.TYPE, Character.TYPE, Byte.TYPE, Short.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, String.class, Integer.class, Boolean.class, Character.class, Byte.class, Short.class, Long.class, Float.class, Double.class, String.class});
    }

    public static Object a(Class cls, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        Constructor declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
        Intrinsics.checkNotNullExpressionValue(declaredConstructor, "clazz.getDeclaredConstructor()");
        declaredConstructor.setAccessible(true);
        Object newInstance = declaredConstructor.newInstance(new Object[0]);
        Intrinsics.checkNotNullExpressionValue(newInstance, "constructor.newInstance()");
        Field[] declaredFields = cls.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, IndexProtocol.CONFIG_FIELDS);
        for (Field field : declaredFields) {
            if (!Modifier.isStatic(field.getModifiers())) {
                field.setAccessible(true);
                Object obj = map.get(field.getName());
                if (obj instanceof Map) {
                    Class<?> type = field.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "field.type");
                    field.set(newInstance, a(type, (Map) obj));
                } else if (obj instanceof List) {
                    if (Intrinsics.areEqual(field.getType(), ArrayList.class)) {
                        Iterable<Object> iterable = (Iterable) obj;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                        for (Object obj2 : iterable) {
                            arrayList.add(obj2);
                        }
                        field.set(newInstance, arrayList);
                    } else {
                        List list = (List) obj;
                        Class<?> type2 = field.getType();
                        Intrinsics.checkNotNullExpressionValue(type2, "field.type");
                        Class<?> componentType = type2.getComponentType();
                        Intrinsics.checkNotNull(componentType, "null cannot be cast to non-null type java.lang.Class<*>");
                        Object newInstance2 = Array.newInstance(componentType, list.size());
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            Array.set(newInstance2, i, list.get(i));
                        }
                        Intrinsics.checkNotNullExpressionValue(newInstance2, "array");
                        field.set(newInstance, newInstance2);
                    }
                } else if (!(obj instanceof String)) {
                    field.set(newInstance, obj);
                } else if (field.getType().isEnum()) {
                    Class<?> type3 = field.getType();
                    Intrinsics.checkNotNull(type3, "null cannot be cast to non-null type java.lang.Class<out kotlin.Enum<*>>");
                    field.set(newInstance, Enum.valueOf(type3, (String) obj));
                } else {
                    field.set(newInstance, obj);
                }
            }
        }
        return newInstance;
    }
}
