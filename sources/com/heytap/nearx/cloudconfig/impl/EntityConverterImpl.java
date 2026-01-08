package com.heytap.nearx.cloudconfig.impl;

import androidx.exifinterface.media.ExifInterface;
import com.android.providers.downloads.Downloads;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.anotation.FieldIndex;
import com.heytap.nearx.cloudconfig.api.EntityConverter;
import com.heytap.nearx.cloudconfig.api.QueryConverter;
import com.heytap.nearx.cloudconfig.bean.CoreEntity;
import com.heytap.nearx.cloudconfig.util.LogUtils;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: EntityConverterImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001e*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u00022&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004:\u0001\u001eB#\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0017\u0010\u0016\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0002\u0010\u0018J(\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0017\u0010\u001d\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001c\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010\u0018R\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/EntityConverterImpl;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/heytap/nearx/cloudconfig/api/EntityConverter;", "Lcom/heytap/nearx/cloudconfig/bean/CoreEntity;", "Lcom/heytap/nearx/cloudconfig/api/QueryConverter;", "", "", "type", "Ljava/lang/reflect/Type;", "annotations", "", "", "retrofit", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;)V", "getAnnotations", "()[Ljava/lang/annotation/Annotation;", "[Ljava/lang/annotation/Annotation;", "getRetrofit", "()Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "getType", "()Ljava/lang/reflect/Type;", "convert", "value", "(Lcom/heytap/nearx/cloudconfig/bean/CoreEntity;)Ljava/lang/Object;", "convertQuery", "convertToBase", "", Downloads.Impl.COLUMN_APP_DATA, "convertToObj", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class EntityConverterImpl<T> implements EntityConverter<CoreEntity, T>, QueryConverter<Map<String, ? extends String>, Map<String, ? extends String>> {
    private final Annotation[] annotations;
    private final CloudConfigCtrl retrofit;
    private final Type type;
    public static final Companion Companion = new Companion(null);
    private static final EntityConverter.Factory DEFAULT = new EntityConverter.Factory() { // from class: com.heytap.nearx.cloudconfig.impl.EntityConverterImpl$Companion$DEFAULT$1
        @Override // com.heytap.nearx.cloudconfig.api.EntityConverter.Factory
        public <T> EntityConverter<CoreEntity, T> entityConverter(Type type, Annotation[] annotationArr, CloudConfigCtrl cloudConfigCtrl) {
            Intrinsics.checkParameterIsNotNull(type, "type");
            Intrinsics.checkParameterIsNotNull(annotationArr, "annotations");
            Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "retrofit");
            return new EntityConverterImpl(type, annotationArr, cloudConfigCtrl);
        }
    };
    private static final EntityConverter.ConverterFactory CoreEntityFactory = new EntityConverter.ConverterFactory() { // from class: com.heytap.nearx.cloudconfig.impl.EntityConverterImpl$Companion$CoreEntityFactory$1
        @Override // com.heytap.nearx.cloudconfig.api.EntityConverter.ConverterFactory
        public <In, Out> EntityConverter<In, Out> createConverter(CloudConfigCtrl cloudConfigCtrl, Type type, Type type2) {
            Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "retrofit");
            Intrinsics.checkParameterIsNotNull(type, "inType");
            Intrinsics.checkParameterIsNotNull(type2, "outType");
            if (Intrinsics.areEqual(type, CoreEntity.class)) {
                return new EntityConverterImpl(type2, new Annotation[0], cloudConfigCtrl);
            }
            return super.createConverter(cloudConfigCtrl, type, type2);
        }
    };

    /* compiled from: EntityConverterImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/EntityConverterImpl$Companion;", "", "()V", "CoreEntityFactory", "Lcom/heytap/nearx/cloudconfig/api/EntityConverter$ConverterFactory;", "getCoreEntityFactory", "()Lcom/heytap/nearx/cloudconfig/api/EntityConverter$ConverterFactory;", "DEFAULT", "Lcom/heytap/nearx/cloudconfig/api/EntityConverter$Factory;", "getDEFAULT", "()Lcom/heytap/nearx/cloudconfig/api/EntityConverter$Factory;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public final EntityConverter.ConverterFactory getCoreEntityFactory() {
            return EntityConverterImpl.CoreEntityFactory;
        }

        public final EntityConverter.Factory getDEFAULT() {
            return EntityConverterImpl.DEFAULT;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public EntityConverterImpl(Type type, Annotation[] annotationArr, CloudConfigCtrl cloudConfigCtrl) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(annotationArr, "annotations");
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "retrofit");
        this.type = type;
        this.annotations = annotationArr;
        this.retrofit = cloudConfigCtrl;
    }

    private final Object convertToBase(String str, Type type) {
        if (Intrinsics.areEqual(type, String.class)) {
            return str;
        }
        if (Intrinsics.areEqual(type, Short.TYPE)) {
            return StringsKt.toShortOrNull(str);
        }
        if (Intrinsics.areEqual(type, Integer.TYPE)) {
            return StringsKt.toIntOrNull(str);
        }
        if (Intrinsics.areEqual(type, Long.TYPE)) {
            return StringsKt.toLongOrNull(str);
        }
        if (Intrinsics.areEqual(type, Float.TYPE)) {
            return StringsKt.toFloatOrNull(str);
        }
        if (Intrinsics.areEqual(type, Double.TYPE)) {
            return StringsKt.toDoubleOrNull(str);
        }
        if (Intrinsics.areEqual(type, Boolean.TYPE)) {
            return Boolean.valueOf(Boolean.parseBoolean(str));
        }
        return null;
    }

    private final T convertToObj(CoreEntity coreEntity) {
        Object obj;
        try {
            Type type = this.type;
            if (type != null) {
                Class cls = (Class) type;
                T t = (T) cls.newInstance();
                if (t == null) {
                    return null;
                }
                Field[] declaredFields = cls.getDeclaredFields();
                for (Field field : declaredFields) {
                    FieldIndex fieldIndex = (FieldIndex) field.getAnnotation(FieldIndex.class);
                    if (fieldIndex == null) {
                        fieldIndex = null;
                    }
                    if (fieldIndex != null) {
                        switch (fieldIndex.index()) {
                            case 1:
                                String data1 = coreEntity.getData1();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type2 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type2, "field.type");
                                obj = convertToBase(data1, type2);
                                break;
                            case 2:
                                String data2 = coreEntity.getData2();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type3 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type3, "field.type");
                                obj = convertToBase(data2, type3);
                                break;
                            case 3:
                                String data3 = coreEntity.getData3();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type4 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type4, "field.type");
                                obj = convertToBase(data3, type4);
                                break;
                            case 4:
                                String data4 = coreEntity.getData4();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type5 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type5, "field.type");
                                obj = convertToBase(data4, type5);
                                break;
                            case 5:
                                String data5 = coreEntity.getData5();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type6 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type6, "field.type");
                                obj = convertToBase(data5, type6);
                                break;
                            case 6:
                                String data6 = coreEntity.getData6();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type7 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type7, "field.type");
                                obj = convertToBase(data6, type7);
                                break;
                            case 7:
                                String data7 = coreEntity.getData7();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type8 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type8, "field.type");
                                obj = convertToBase(data7, type8);
                                break;
                            case 8:
                                String data8 = coreEntity.getData8();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type9 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type9, "field.type");
                                obj = convertToBase(data8, type9);
                                break;
                            case 9:
                                String data9 = coreEntity.getData9();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type10 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type10, "field.type");
                                obj = convertToBase(data9, type10);
                                break;
                            case 10:
                                String data10 = coreEntity.getData10();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type11 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type11, "field.type");
                                obj = convertToBase(data10, type11);
                                break;
                            case 11:
                                String data11 = coreEntity.getData11();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type12 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type12, "field.type");
                                obj = convertToBase(data11, type12);
                                break;
                            case 12:
                                String data12 = coreEntity.getData12();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type13 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type13, "field.type");
                                obj = convertToBase(data12, type13);
                                break;
                            case 13:
                                String data13 = coreEntity.getData13();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type14 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type14, "field.type");
                                obj = convertToBase(data13, type14);
                                break;
                            case 14:
                                String data14 = coreEntity.getData14();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type15 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type15, "field.type");
                                obj = convertToBase(data14, type15);
                                break;
                            case 15:
                                String data15 = coreEntity.getData15();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type16 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type16, "field.type");
                                obj = convertToBase(data15, type16);
                                break;
                            case 16:
                                String data16 = coreEntity.getData16();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type17 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type17, "field.type");
                                obj = convertToBase(data16, type17);
                                break;
                            case 17:
                                String data17 = coreEntity.getData17();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type18 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type18, "field.type");
                                obj = convertToBase(data17, type18);
                                break;
                            case 18:
                                String data18 = coreEntity.getData18();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type19 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type19, "field.type");
                                obj = convertToBase(data18, type19);
                                break;
                            case 19:
                                String data19 = coreEntity.getData19();
                                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                                Class<?> type20 = field.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type20, "field.type");
                                obj = convertToBase(data19, type20);
                                break;
                            default:
                                obj = null;
                                break;
                        }
                        if (obj != null) {
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            field.setAccessible(true);
                            field.set(t, obj);
                        }
                    }
                }
                return t;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<T>");
        } catch (Exception e) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "convertToObjError";
            }
            logUtils.w("EntityConverterImpl", message, e, new Object[0]);
            return null;
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.heytap.nearx.cloudconfig.api.QueryConverter
    public /* bridge */ /* synthetic */ Map<String, ? extends String> convertQuery(Map<String, ? extends String> map) {
        return convertQuery((Map<String, String>) map);
    }

    public final Annotation[] getAnnotations() {
        return this.annotations;
    }

    public final CloudConfigCtrl getRetrofit() {
        return this.retrofit;
    }

    public final Type getType() {
        return this.type;
    }

    public T convert(CoreEntity coreEntity) {
        Intrinsics.checkParameterIsNotNull(coreEntity, "value");
        Type type = this.type;
        if (Intrinsics.areEqual(type, String.class)) {
            return (T) coreEntity.getData1();
        }
        if (Intrinsics.areEqual(type, Short.TYPE)) {
            return (T) StringsKt.toShortOrNull(coreEntity.getData1());
        }
        if (Intrinsics.areEqual(type, Integer.TYPE)) {
            return (T) StringsKt.toIntOrNull(coreEntity.getData1());
        }
        if (Intrinsics.areEqual(type, Long.TYPE)) {
            return (T) StringsKt.toLongOrNull(coreEntity.getData1());
        }
        if (Intrinsics.areEqual(type, Float.TYPE)) {
            return (T) StringsKt.toFloatOrNull(coreEntity.getData1());
        }
        if (Intrinsics.areEqual(type, Double.TYPE)) {
            return (T) StringsKt.toDoubleOrNull(coreEntity.getData1());
        }
        if (Intrinsics.areEqual(type, Boolean.TYPE)) {
            return (T) Boolean.valueOf(Boolean.parseBoolean(coreEntity.getData1()));
        }
        return convertToObj(coreEntity);
    }

    public Map<String, String> convertQuery(Map<String, String> map) {
        Type type;
        Intrinsics.checkParameterIsNotNull(map, "value");
        try {
            type = this.type;
        } catch (Exception e) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "convertQueryError";
            }
            logUtils.w("EntityConverterImpl", message, e, new Object[0]);
        }
        if (type != null) {
            Class cls = (Class) type;
            if (Object.class.isAssignableFrom(cls) && (!Intrinsics.areEqual(cls, String.class))) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                Field[] declaredFields = cls.getDeclaredFields();
                Intrinsics.checkExpressionValueIsNotNull(declaredFields, "clazz.declaredFields");
                ArrayList<Field> arrayList = new ArrayList();
                for (Field field : declaredFields) {
                    Intrinsics.checkExpressionValueIsNotNull(field, "it");
                    if (map.containsKey(field.getName())) {
                        arrayList.add(field);
                    }
                }
                for (Field field2 : arrayList) {
                    FieldIndex fieldIndex = (FieldIndex) field2.getAnnotation(FieldIndex.class);
                    if (fieldIndex != null) {
                        Intrinsics.checkExpressionValueIsNotNull(field2, "field");
                        concurrentHashMap.put("data" + fieldIndex.index(), String.valueOf(map.get(field2.getName())));
                    }
                }
                return concurrentHashMap;
            }
            return map;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<T>");
    }
}
