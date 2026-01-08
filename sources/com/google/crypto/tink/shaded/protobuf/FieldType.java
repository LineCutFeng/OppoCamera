package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;

/* JADX WARN: Init of enum DOUBLE can be incorrect */
/* JADX WARN: Init of enum FLOAT can be incorrect */
/* JADX WARN: Init of enum INT64 can be incorrect */
/* JADX WARN: Init of enum UINT64 can be incorrect */
/* JADX WARN: Init of enum INT32 can be incorrect */
/* JADX WARN: Init of enum FIXED64 can be incorrect */
/* JADX WARN: Init of enum FIXED32 can be incorrect */
/* JADX WARN: Init of enum BOOL can be incorrect */
/* JADX WARN: Init of enum STRING can be incorrect */
/* JADX WARN: Init of enum MESSAGE can be incorrect */
/* JADX WARN: Init of enum BYTES can be incorrect */
/* JADX WARN: Init of enum UINT32 can be incorrect */
/* JADX WARN: Init of enum ENUM can be incorrect */
/* JADX WARN: Init of enum SFIXED32 can be incorrect */
/* JADX WARN: Init of enum SFIXED64 can be incorrect */
/* JADX WARN: Init of enum SINT32 can be incorrect */
/* JADX WARN: Init of enum SINT64 can be incorrect */
/* JADX WARN: Init of enum GROUP can be incorrect */
/* JADX WARN: Init of enum DOUBLE_LIST can be incorrect */
/* JADX WARN: Init of enum FLOAT_LIST can be incorrect */
/* JADX WARN: Init of enum INT64_LIST can be incorrect */
/* JADX WARN: Init of enum UINT64_LIST can be incorrect */
/* JADX WARN: Init of enum INT32_LIST can be incorrect */
/* JADX WARN: Init of enum FIXED64_LIST can be incorrect */
/* JADX WARN: Init of enum FIXED32_LIST can be incorrect */
/* JADX WARN: Init of enum BOOL_LIST can be incorrect */
/* JADX WARN: Init of enum STRING_LIST can be incorrect */
/* JADX WARN: Init of enum MESSAGE_LIST can be incorrect */
/* JADX WARN: Init of enum BYTES_LIST can be incorrect */
/* JADX WARN: Init of enum UINT32_LIST can be incorrect */
/* JADX WARN: Init of enum ENUM_LIST can be incorrect */
/* JADX WARN: Init of enum SFIXED32_LIST can be incorrect */
/* JADX WARN: Init of enum SFIXED64_LIST can be incorrect */
/* JADX WARN: Init of enum SINT32_LIST can be incorrect */
/* JADX WARN: Init of enum SINT64_LIST can be incorrect */
/* JADX WARN: Init of enum DOUBLE_LIST_PACKED can be incorrect */
/* JADX WARN: Init of enum FLOAT_LIST_PACKED can be incorrect */
/* JADX WARN: Init of enum INT64_LIST_PACKED can be incorrect */
/* JADX WARN: Init of enum UINT64_LIST_PACKED can be incorrect */
/* JADX WARN: Init of enum INT32_LIST_PACKED can be incorrect */
/* JADX WARN: Init of enum FIXED64_LIST_PACKED can be incorrect */
/* JADX WARN: Init of enum FIXED32_LIST_PACKED can be incorrect */
/* JADX WARN: Init of enum BOOL_LIST_PACKED can be incorrect */
/* JADX WARN: Init of enum UINT32_LIST_PACKED can be incorrect */
/* JADX WARN: Init of enum ENUM_LIST_PACKED can be incorrect */
/* JADX WARN: Init of enum SFIXED32_LIST_PACKED can be incorrect */
/* JADX WARN: Init of enum SFIXED64_LIST_PACKED can be incorrect */
/* JADX WARN: Init of enum SINT32_LIST_PACKED can be incorrect */
/* JADX WARN: Init of enum SINT64_LIST_PACKED can be incorrect */
/* JADX WARN: Init of enum GROUP_LIST can be incorrect */
/* loaded from: classes6.dex */
public enum FieldType {
    DOUBLE(0, r29, r47),
    FLOAT(1, r29, r53),
    INT64(2, r29, r60),
    UINT64(3, r29, r60),
    INT32(4, r29, r1),
    FIXED64(5, r29, r60),
    FIXED32(6, r29, r1),
    BOOL(7, r29, r2),
    STRING(8, r29, r38),
    MESSAGE(9, r29, r66),
    BYTES(10, r29, r3),
    UINT32(11, r29, r1),
    ENUM(12, r29, r4),
    SFIXED32(13, r29, r1),
    SFIXED64(14, r29, r60),
    SINT32(15, r29, r1),
    SINT64(16, r29, r60),
    GROUP(17, r29, r66),
    DOUBLE_LIST(18, r65, r47),
    FLOAT_LIST(19, r65, r53),
    INT64_LIST(20, r65, r60),
    UINT64_LIST(21, r65, r60),
    INT32_LIST(22, r65, r1),
    FIXED64_LIST(23, r65, r60),
    FIXED32_LIST(24, r65, r1),
    BOOL_LIST(25, r65, r2),
    STRING_LIST(26, r65, r38),
    MESSAGE_LIST(27, r65, r66),
    BYTES_LIST(28, r65, r3),
    UINT32_LIST(29, r65, r1),
    ENUM_LIST(30, r65, r4),
    SFIXED32_LIST(31, r65, r1),
    SFIXED64_LIST(32, r65, r60),
    SINT32_LIST(33, r65, r1),
    SINT64_LIST(34, r65, r60),
    DOUBLE_LIST_PACKED(35, r3, r47),
    FLOAT_LIST_PACKED(36, r3, r53),
    INT64_LIST_PACKED(37, r3, r60),
    UINT64_LIST_PACKED(38, r3, r60),
    INT32_LIST_PACKED(39, r3, r1),
    FIXED64_LIST_PACKED(40, r3, r60),
    FIXED32_LIST_PACKED(41, r3, r1),
    BOOL_LIST_PACKED(42, r3, r2),
    UINT32_LIST_PACKED(43, r3, r1),
    ENUM_LIST_PACKED(44, r3, r4),
    SFIXED32_LIST_PACKED(45, r3, r1),
    SFIXED64_LIST_PACKED(46, r3, r60),
    SINT32_LIST_PACKED(47, r3, r1),
    SINT64_LIST_PACKED(48, r3, r60),
    GROUP_LIST(49, r65, r66),
    MAP(50, Collection.MAP, JavaType.VOID);
    
    private static final Type[] EMPTY_TYPES = new Type[0];
    private static final FieldType[] VALUES;
    private final Collection collection;
    private final Class<?> elementType;
    private final int id;
    private final JavaType javaType;
    private final boolean primitiveScalar;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.FieldType$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$FieldType$Collection;
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$JavaType;

        static {
            int[] iArr = new int[JavaType.values().length];
            $SwitchMap$com$google$protobuf$JavaType = iArr;
            try {
                iArr[JavaType.BYTE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$JavaType[JavaType.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$JavaType[JavaType.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[Collection.values().length];
            $SwitchMap$com$google$protobuf$FieldType$Collection = iArr2;
            try {
                iArr2[Collection.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$FieldType$Collection[Collection.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$FieldType$Collection[Collection.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes6.dex */
    public enum Collection {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);
        
        private final boolean isList;

        Collection(boolean z) {
            this.isList = z;
        }

        public boolean isList() {
            return this.isList;
        }
    }

    static {
        Collection collection = Collection.SCALAR;
        JavaType javaType = JavaType.DOUBLE;
        JavaType javaType2 = JavaType.FLOAT;
        JavaType javaType3 = JavaType.LONG;
        JavaType javaType4 = JavaType.INT;
        JavaType javaType5 = JavaType.BOOLEAN;
        JavaType javaType6 = JavaType.STRING;
        JavaType javaType7 = JavaType.MESSAGE;
        JavaType javaType8 = JavaType.BYTE_STRING;
        JavaType javaType9 = JavaType.ENUM;
        Collection collection2 = Collection.VECTOR;
        Collection collection3 = Collection.PACKED_VECTOR;
        FieldType[] values = values();
        VALUES = new FieldType[values.length];
        for (FieldType fieldType : values) {
            VALUES[fieldType.id] = fieldType;
        }
    }

    FieldType(int i, Collection collection, JavaType javaType) {
        int i2;
        this.id = i;
        this.collection = collection;
        this.javaType = javaType;
        int i3 = AnonymousClass1.$SwitchMap$com$google$protobuf$FieldType$Collection[collection.ordinal()];
        boolean z = true;
        if (i3 == 1) {
            this.elementType = javaType.getBoxedType();
        } else if (i3 != 2) {
            this.elementType = null;
        } else {
            this.elementType = javaType.getBoxedType();
        }
        this.primitiveScalar = (collection != Collection.SCALAR || (i2 = AnonymousClass1.$SwitchMap$com$google$protobuf$JavaType[javaType.ordinal()]) == 1 || i2 == 2 || i2 == 3) ? false : z;
    }

    public static FieldType forId(int i) {
        if (i < 0) {
            return null;
        }
        FieldType[] fieldTypeArr = VALUES;
        if (i >= fieldTypeArr.length) {
            return null;
        }
        return fieldTypeArr[i];
    }

    private static Type getGenericSuperList(Class<?> cls) {
        Type[] genericInterfaces = cls.getGenericInterfaces();
        for (Type type : genericInterfaces) {
            if ((type instanceof ParameterizedType) && List.class.isAssignableFrom((Class) ((ParameterizedType) type).getRawType())) {
                return type;
            }
        }
        Type genericSuperclass = cls.getGenericSuperclass();
        if (!(genericSuperclass instanceof ParameterizedType) || !List.class.isAssignableFrom((Class) ((ParameterizedType) genericSuperclass).getRawType())) {
            return null;
        }
        return genericSuperclass;
    }

    private static Type getListParameter(Class<?> cls, Type[] typeArr) {
        boolean z;
        while (true) {
            int i = 0;
            if (cls != List.class) {
                Type genericSuperList = getGenericSuperList(cls);
                if (!(genericSuperList instanceof ParameterizedType)) {
                    typeArr = EMPTY_TYPES;
                    Class<?>[] interfaces = cls.getInterfaces();
                    int length = interfaces.length;
                    while (true) {
                        if (i >= length) {
                            cls = cls.getSuperclass();
                            break;
                        }
                        Class<?> cls2 = interfaces[i];
                        if (List.class.isAssignableFrom(cls2)) {
                            cls = cls2;
                            break;
                        }
                        i++;
                    }
                } else {
                    ParameterizedType parameterizedType = (ParameterizedType) genericSuperList;
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    for (int i2 = 0; i2 < actualTypeArguments.length; i2++) {
                        Type type = actualTypeArguments[i2];
                        if (type instanceof TypeVariable) {
                            TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
                            if (typeArr.length == typeParameters.length) {
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= typeParameters.length) {
                                        z = false;
                                        break;
                                    } else if (type == typeParameters[i3]) {
                                        actualTypeArguments[i2] = typeArr[i3];
                                        z = true;
                                        break;
                                    } else {
                                        i3++;
                                    }
                                }
                                if (!z) {
                                    throw new RuntimeException("Unable to find replacement for " + type);
                                }
                            } else {
                                throw new RuntimeException("Type array mismatch");
                            }
                        }
                    }
                    cls = (Class) parameterizedType.getRawType();
                    typeArr = actualTypeArguments;
                }
            } else if (typeArr.length == 1) {
                return typeArr[0];
            } else {
                throw new RuntimeException("Unable to identify parameter type for List<T>");
            }
        }
    }

    private boolean isValidForList(Field field) {
        Class<?> type = field.getType();
        if (!this.javaType.getType().isAssignableFrom(type)) {
            return false;
        }
        Type[] typeArr = EMPTY_TYPES;
        if (field.getGenericType() instanceof ParameterizedType) {
            typeArr = ((ParameterizedType) field.getGenericType()).getActualTypeArguments();
        }
        Type listParameter = getListParameter(type, typeArr);
        if (!(listParameter instanceof Class)) {
            return true;
        }
        return this.elementType.isAssignableFrom((Class) listParameter);
    }

    public JavaType getJavaType() {
        return this.javaType;
    }

    public int id() {
        return this.id;
    }

    public boolean isList() {
        return this.collection.isList();
    }

    public boolean isMap() {
        if (this.collection == Collection.MAP) {
            return true;
        }
        return false;
    }

    public boolean isPacked() {
        return Collection.PACKED_VECTOR.equals(this.collection);
    }

    public boolean isPrimitiveScalar() {
        return this.primitiveScalar;
    }

    public boolean isScalar() {
        if (this.collection == Collection.SCALAR) {
            return true;
        }
        return false;
    }

    public boolean isValidForField(Field field) {
        if (Collection.VECTOR.equals(this.collection)) {
            return isValidForList(field);
        }
        return this.javaType.getType().isAssignableFrom(field.getType());
    }
}
