package com.oplus.aiunit.vision;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DataConverter.kt */
@SourceDebugExtension({"SMAP\nDataConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataConverter.kt\ncom/oplus/gallery/framework/editingability/dataconver/DataConverter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,185:1\n1549#2:186\n1620#2,3:187\n1549#2:190\n1620#2,3:191\n1#3:194\n*S KotlinDebug\n*F\n+ 1 DataConverter.kt\ncom/oplus/gallery/framework/editingability/dataconver/DataConverter\n*L\n77#1:186\n77#1:187,3\n122#1:190\n122#1:191,3\n*E\n"})
/* loaded from: classes9.dex */
public final class q35 {

    /* renamed from: a  reason: collision with root package name */
    public static final Set<Class<?>> f8796a = SetsKt.setOf((Object[]) new Class[]{Integer.TYPE, Boolean.TYPE, Character.TYPE, Byte.TYPE, Short.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, String.class, Integer.class, Boolean.class, Character.class, Byte.class, Short.class, Long.class, Float.class, Double.class});

    /* compiled from: DataConverter.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[toMap] error, it = " + this.$it;
        }
    }

    public static Map a(Object obj) {
        Object obj2;
        Intrinsics.checkNotNullParameter(obj, "data");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        obj.getClass().getDeclaredFields();
        Map map = null;
        try {
            Result.Companion companion = Result.Companion;
            for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
                Field[] declaredFields = cls.getDeclaredFields();
                Intrinsics.checkNotNull(declaredFields);
                for (Field field : declaredFields) {
                    boolean z = true;
                    field.setAccessible(true);
                    if (!Modifier.isStatic(field.getModifiers())) {
                        Object obj3 = field.get(obj);
                        String name = field.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (obj3 == null) {
                            obj3 = null;
                        } else if (obj3.getClass().isArray()) {
                            int length = Array.getLength(obj3);
                            ArrayList arrayList = new ArrayList(length);
                            for (int i = 0; i < length; i++) {
                                arrayList.add(Array.get(obj3, i));
                            }
                            obj3 = arrayList;
                        } else if (obj3 instanceof ArrayList) {
                            Iterable<Object> iterable = (Iterable) obj3;
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                            for (Object obj4 : iterable) {
                                arrayList2.add(obj4);
                            }
                            obj3 = arrayList2;
                        } else if (obj3 instanceof Enum) {
                            obj3 = ((Enum) obj3).name();
                        } else {
                            Class<?> cls2 = obj3.getClass();
                            if (!cls2.isPrimitive() && !Number.class.isAssignableFrom(cls2) && !f8796a.contains(cls2)) {
                                z = false;
                            }
                            obj3 = a(obj3);
                        }
                        linkedHashMap.put(name, obj3);
                    }
                }
            }
            obj2 = Result.m99constructorimpl(linkedHashMap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
        if (r0 == null) {
            map = obj2;
        } else {
            kg8.s("DataConverter", 3, null, new a(r0), 4);
        }
        return map;
    }
}
