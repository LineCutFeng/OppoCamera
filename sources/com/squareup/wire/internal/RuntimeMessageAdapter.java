package com.squareup.wire.internal;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.vdo;
import com.oplus.channel.client.data.Action;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.Message.Builder;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* compiled from: RuntimeMessageAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 C*\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0002*\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u00042\b\u0012\u0004\u0012\u0002H\u00010\u0005:\u0001CBS\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f0\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\u0015\u0010\u001f\u001a\u00028\u00002\u0006\u0010 \u001a\u00020!H\u0016¢\u0006\u0002\u0010\"J\u001d\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010(J\u0015\u0010)\u001a\u00020\u000b2\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0002J\b\u0010/\u001a\u00020\u000bH\u0016J9\u00100\u001a\b\u0012\u0004\u0012\u0002H10\u001a\"\u0004\b\u0002\u00102\"\u0004\b\u0003\u001012\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u0002H2\u0012\u0004\u0012\u0002H1042\u0006\u00105\u001a\u0002H2¢\u0006\u0002\u00106J\u000b\u00107\u001a\u00028\u0001¢\u0006\u0002\u00108J\u0015\u00109\u001a\u00028\u00002\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010:J\u0015\u0010;\u001a\u00020\u000e2\u0006\u0010'\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010<JK\u0010=\u001a\u00020$\"\u0004\b\u0002\u001012\b\u0010>\u001a\u0004\u0018\u00018\u00002\f\u00100\u001a\b\u0012\u0004\u0012\u0002H10\u001a2 \u0010?\u001a\u001c\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010.\u0012\u0004\u0012\u0002H1\u0012\u0004\u0012\u00020$0@¢\u0006\u0002\u0010AJ\u0018\u0010B\u001a\u00020,*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\fH\u0002R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007X\u0004¢\u0006\u0002\n\u0000R)\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R%\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f0\u0015¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/squareup/wire/internal/RuntimeMessageAdapter;", "M", "Lcom/squareup/wire/Message;", "B", "Lcom/squareup/wire/Message$Builder;", "Lcom/squareup/wire/ProtoAdapter;", "messageType", "Ljava/lang/Class;", "builderType", "fieldBindings", "", "", "Lcom/squareup/wire/internal/FieldBinding;", "typeUrl", "", "syntax", "Lcom/squareup/wire/Syntax;", "(Ljava/lang/Class;Ljava/lang/Class;Ljava/util/Map;Ljava/lang/String;Lcom/squareup/wire/Syntax;)V", "getFieldBindings", "()Ljava/util/Map;", "fieldBindingsArray", "", "getFieldBindingsArray", "()[Lcom/squareup/wire/internal/FieldBinding;", "[Lcom/squareup/wire/internal/FieldBinding;", "jsonAlternateNames", "", "getJsonAlternateNames", "()Ljava/util/List;", "jsonNames", "getJsonNames", "decode", "reader", "Lcom/squareup/wire/ProtoReader;", "(Lcom/squareup/wire/ProtoReader;)Lcom/squareup/wire/Message;", "encode", "", "writer", "Lcom/squareup/wire/ProtoWriter;", "value", "(Lcom/squareup/wire/ProtoWriter;Lcom/squareup/wire/Message;)V", "encodedSize", "(Lcom/squareup/wire/Message;)I", "equals", "", "other", "", "hashCode", "jsonAdapters", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, Const.IPU_FILTER_RANG_TYPE_DEFAULT, "jsonIntegration", "Lcom/squareup/wire/internal/JsonIntegration;", "framework", "(Lcom/squareup/wire/internal/JsonIntegration;Ljava/lang/Object;)Ljava/util/List;", "newBuilder", "()Lcom/squareup/wire/Message$Builder;", "redact", "(Lcom/squareup/wire/Message;)Lcom/squareup/wire/Message;", "toString", "(Lcom/squareup/wire/Message;)Ljava/lang/String;", "writeAllFields", "message", "encodeValue", "Lkotlin/Function3;", "(Lcom/squareup/wire/Message;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V", "omitIdentity", "Companion", "wire-runtime"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes4.dex */
public final class RuntimeMessageAdapter<M extends Message<M, B>, B extends Message.Builder<M, B>> extends ProtoAdapter<M> {
    public static final Companion Companion = new Companion(null);
    private static final String REDACTED = "██";
    private final Class<B> builderType;
    private final Map<Integer, FieldBinding<M, B>> fieldBindings;
    private final FieldBinding<M, B>[] fieldBindingsArray;
    private final List<String> jsonAlternateNames;
    private final List<String> jsonNames;
    private final Class<M> messageType;

    /* compiled from: RuntimeMessageAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JN\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u0006\"\u0014\b\u0002\u0010\u0007*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\t\"\u0014\b\u0003\u0010\b*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00070\fH\u0007J`\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u0006\"\u0014\b\u0002\u0010\u0007*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\t\"\u0014\b\u0003\u0010\b*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00070\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0007JH\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\b0\f\"\u0014\b\u0002\u0010\u0007*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\t\"\u0014\b\u0003\u0010\b*\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00070\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/squareup/wire/internal/RuntimeMessageAdapter$Companion;", "", "()V", "REDACTED", "", Action.LIFE_CIRCLE_VALUE_CREATE, "Lcom/squareup/wire/internal/RuntimeMessageAdapter;", "M", "B", "Lcom/squareup/wire/Message;", "Lcom/squareup/wire/Message$Builder;", "messageType", "Ljava/lang/Class;", "typeUrl", "syntax", "Lcom/squareup/wire/Syntax;", "getBuilderType", "wire-runtime"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        private final <M extends Message<M, B>, B extends Message.Builder<M, B>> Class<B> getBuilderType(Class<M> cls) {
            try {
                return (Class<B>) Class.forName(cls.getName().concat("$Builder"));
            } catch (ClassNotFoundException unused) {
                throw new IllegalArgumentException("No builder class found for message type ".concat(cls.getName()));
            }
        }

        @JvmStatic
        public final <M extends Message<M, B>, B extends Message.Builder<M, B>> RuntimeMessageAdapter<M, B> create(Class<M> cls, String str, Syntax syntax) {
            Intrinsics.checkNotNullParameter(cls, "messageType");
            Intrinsics.checkNotNullParameter(syntax, "syntax");
            Class<B> builderType = getBuilderType(cls);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                WireField wireField = (WireField) field.getAnnotation(WireField.class);
                if (wireField != null) {
                    Integer valueOf = Integer.valueOf(wireField.tag());
                    Intrinsics.checkNotNullExpressionValue(field, "messageField");
                    linkedHashMap.put(valueOf, new FieldBinding(wireField, field, builderType));
                }
            }
            Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
            Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "Collections.unmodifiableMap(fieldBindings)");
            return new RuntimeMessageAdapter<>(cls, builderType, unmodifiableMap, str, syntax);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final <M extends Message<M, B>, B extends Message.Builder<M, B>> RuntimeMessageAdapter<M, B> create(Class<M> cls) {
            Intrinsics.checkNotNullParameter(cls, "messageType");
            ProtoAdapter protoAdapter = ProtoAdapter.Companion.get(cls);
            return create(cls, protoAdapter.getTypeUrl(), protoAdapter.getSyntax());
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public RuntimeMessageAdapter(Class<M> cls, Class<B> cls2, Map<Integer, FieldBinding<M, B>> map, String str, Syntax syntax) {
        super(FieldEncoding.LENGTH_DELIMITED, JvmClassMappingKt.getKotlinClass(cls), str, syntax);
        String str2;
        Intrinsics.checkNotNullParameter(cls, "messageType");
        Intrinsics.checkNotNullParameter(cls2, "builderType");
        Intrinsics.checkNotNullParameter(map, "fieldBindings");
        Intrinsics.checkNotNullParameter(syntax, "syntax");
        this.messageType = cls;
        this.builderType = cls2;
        this.fieldBindings = map;
        Object[] array = map.values().toArray(new FieldBinding[0]);
        if (array != null) {
            FieldBinding<M, B>[] fieldBindingArr = (FieldBinding[]) array;
            this.fieldBindingsArray = fieldBindingArr;
            ArrayList arrayList = new ArrayList(fieldBindingArr.length);
            for (FieldBinding<M, B> fieldBinding : fieldBindingArr) {
                arrayList.add(fieldBinding.getJsonName());
            }
            this.jsonNames = arrayList;
            FieldBinding<M, B>[] fieldBindingArr2 = this.fieldBindingsArray;
            ArrayList arrayList2 = new ArrayList(fieldBindingArr2.length);
            for (FieldBinding<M, B> fieldBinding2 : fieldBindingArr2) {
                if (!Intrinsics.areEqual(fieldBinding2.getJsonName(), fieldBinding2.getDeclaredName())) {
                    str2 = fieldBinding2.getDeclaredName();
                } else if (!Intrinsics.areEqual(fieldBinding2.getJsonName(), fieldBinding2.getName())) {
                    str2 = fieldBinding2.getName();
                } else {
                    str2 = null;
                }
                arrayList2.add(str2);
            }
            this.jsonAlternateNames = arrayList2;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @JvmStatic
    public static final <M extends Message<M, B>, B extends Message.Builder<M, B>> RuntimeMessageAdapter<M, B> create(Class<M> cls) {
        return Companion.create(cls);
    }

    private final boolean omitIdentity(FieldBinding<M, B> fieldBinding) {
        if (fieldBinding.getLabel() == WireField.Label.OMIT_IDENTITY) {
            return true;
        }
        if (fieldBinding.getLabel().isRepeated() && getSyntax() == Syntax.PROTO_3) {
            return true;
        }
        if (!fieldBinding.isMap() || getSyntax() != Syntax.PROTO_3) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.squareup.wire.internal.RuntimeMessageAdapter<M extends com.squareup.wire.Message<M, B>, B extends com.squareup.wire.Message$Builder<M, B>> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Object obj) {
        encode(protoWriter, (ProtoWriter) ((Message) obj));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.squareup.wire.internal.RuntimeMessageAdapter<M extends com.squareup.wire.Message<M, B>, B extends com.squareup.wire.Message$Builder<M, B>> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ int encodedSize(Object obj) {
        return encodedSize((RuntimeMessageAdapter<M, B>) ((Message) obj));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RuntimeMessageAdapter) || !Intrinsics.areEqual(((RuntimeMessageAdapter) obj).messageType, this.messageType)) {
            return false;
        }
        return true;
    }

    public final Map<Integer, FieldBinding<M, B>> getFieldBindings() {
        return this.fieldBindings;
    }

    public final FieldBinding<M, B>[] getFieldBindingsArray() {
        return this.fieldBindingsArray;
    }

    public final List<String> getJsonAlternateNames() {
        return this.jsonAlternateNames;
    }

    public final List<String> getJsonNames() {
        return this.jsonNames;
    }

    public int hashCode() {
        return this.messageType.hashCode();
    }

    public final <F, A> List<A> jsonAdapters(JsonIntegration<F, A> jsonIntegration, F f) {
        Intrinsics.checkNotNullParameter(jsonIntegration, "jsonIntegration");
        Object[] array = this.fieldBindings.values().toArray(new FieldBinding[0]);
        if (array != null) {
            FieldBinding<M, B>[] fieldBindingArr = (FieldBinding[]) array;
            ArrayList arrayList = new ArrayList(fieldBindingArr.length);
            for (FieldBinding<M, B> fieldBinding : fieldBindingArr) {
                arrayList.add(jsonIntegration.jsonAdapter(f, getSyntax(), fieldBinding));
            }
            return arrayList;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final B newBuilder() {
        B newInstance = this.builderType.newInstance();
        Intrinsics.checkNotNullExpressionValue(newInstance, "builderType.newInstance()");
        return newInstance;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.squareup.wire.internal.RuntimeMessageAdapter<M extends com.squareup.wire.Message<M, B>, B extends com.squareup.wire.Message$Builder<M, B>> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ Object redact(Object obj) {
        return redact((RuntimeMessageAdapter<M, B>) ((Message) obj));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.squareup.wire.internal.RuntimeMessageAdapter<M extends com.squareup.wire.Message<M, B>, B extends com.squareup.wire.Message$Builder<M, B>> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ String toString(Object obj) {
        return toString((RuntimeMessageAdapter<M, B>) ((Message) obj));
    }

    public final <A> void writeAllFields(M m, List<? extends A> list, Function3<? super String, Object, ? super A, Unit> function3) {
        Intrinsics.checkNotNullParameter(list, "jsonAdapters");
        Intrinsics.checkNotNullParameter(function3, "encodeValue");
        int length = this.fieldBindingsArray.length;
        for (int i = 0; i < length; i++) {
            FieldBinding<M, B> fieldBinding = this.fieldBindingsArray[i];
            Intrinsics.checkNotNull(m);
            Object obj = fieldBinding.get(m);
            if (!omitIdentity(fieldBinding) || !Intrinsics.areEqual(obj, fieldBinding.adapter$wire_runtime().getIdentity())) {
                function3.invoke(this.jsonNames.get(i), obj, (Object) list.get(i));
            }
        }
    }

    @JvmStatic
    public static final <M extends Message<M, B>, B extends Message.Builder<M, B>> RuntimeMessageAdapter<M, B> create(Class<M> cls, String str, Syntax syntax) {
        return Companion.create(cls, str, syntax);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public M decode(ProtoReader protoReader) {
        ProtoAdapter<?> protoAdapter;
        Intrinsics.checkNotNullParameter(protoReader, "reader");
        B newBuilder = newBuilder();
        long beginMessage = protoReader.beginMessage();
        while (true) {
            int nextTag = protoReader.nextTag();
            if (nextTag == -1) {
                protoReader.endMessageAndGetUnknownFields(beginMessage);
                return (M) newBuilder.build();
            }
            FieldBinding<M, B> fieldBinding = this.fieldBindings.get(Integer.valueOf(nextTag));
            if (fieldBinding != null) {
                try {
                    if (fieldBinding.isMap()) {
                        protoAdapter = fieldBinding.adapter$wire_runtime();
                    } else {
                        protoAdapter = fieldBinding.singleAdapter();
                    }
                    Object decode = protoAdapter.decode(protoReader);
                    Intrinsics.checkNotNull(decode);
                    fieldBinding.value$wire_runtime(newBuilder, decode);
                } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                    newBuilder.addUnknownField(nextTag, FieldEncoding.VARINT, Long.valueOf((long) e.value));
                }
            } else {
                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                Intrinsics.checkNotNull(peekFieldEncoding);
                newBuilder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
            }
        }
    }

    public void encode(ProtoWriter protoWriter, M m) {
        Intrinsics.checkNotNullParameter(protoWriter, "writer");
        Intrinsics.checkNotNullParameter(m, "value");
        for (FieldBinding<M, B> fieldBinding : this.fieldBindings.values()) {
            Object obj = fieldBinding.get(m);
            if (obj != null) {
                fieldBinding.adapter$wire_runtime().encodeWithTag(protoWriter, fieldBinding.getTag(), obj);
            }
        }
        protoWriter.writeBytes(m.unknownFields());
    }

    public int encodedSize(M m) {
        Intrinsics.checkNotNullParameter(m, "value");
        int cachedSerializedSize$wire_runtime = m.getCachedSerializedSize$wire_runtime();
        if (cachedSerializedSize$wire_runtime != 0) {
            return cachedSerializedSize$wire_runtime;
        }
        int i = 0;
        for (FieldBinding<M, B> fieldBinding : this.fieldBindings.values()) {
            Object obj = fieldBinding.get(m);
            if (obj != null) {
                i = fieldBinding.adapter$wire_runtime().encodedSizeWithTag(fieldBinding.getTag(), obj) + i;
            }
        }
        int size = m.unknownFields().size() + i;
        m.setCachedSerializedSize$wire_runtime(size);
        return size;
    }

    public M redact(M m) {
        Class javaObjectType;
        Intrinsics.checkNotNullParameter(m, "value");
        Message.Builder newBuilder = m.newBuilder();
        for (FieldBinding<M, B> fieldBinding : this.fieldBindings.values()) {
            Class cls = null;
            r3 = null;
            String str = null;
            if (!fieldBinding.getRedacted() || fieldBinding.getLabel() != WireField.Label.REQUIRED) {
                KClass<?> type = fieldBinding.singleAdapter().getType();
                if (type != null) {
                    cls = JvmClassMappingKt.getJavaObjectType(type);
                }
                boolean isAssignableFrom = Message.class.isAssignableFrom(cls);
                if (fieldBinding.getRedacted() || (isAssignableFrom && !fieldBinding.getLabel().isRepeated())) {
                    Object fromBuilder$wire_runtime = fieldBinding.getFromBuilder$wire_runtime(newBuilder);
                    if (fromBuilder$wire_runtime != null) {
                        fieldBinding.set(newBuilder, fieldBinding.adapter$wire_runtime().redact(fromBuilder$wire_runtime));
                    }
                } else if (isAssignableFrom && fieldBinding.getLabel().isRepeated()) {
                    Object fromBuilder$wire_runtime2 = fieldBinding.getFromBuilder$wire_runtime(newBuilder);
                    if (fromBuilder$wire_runtime2 != null) {
                        List list = (List) fromBuilder$wire_runtime2;
                        ProtoAdapter<?> singleAdapter = fieldBinding.singleAdapter();
                        if (singleAdapter != null) {
                            fieldBinding.set(newBuilder, Internal.m91redactElements(list, singleAdapter));
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                    }
                }
            } else {
                StringBuilder sb = new StringBuilder("Field '");
                sb.append(fieldBinding.getName());
                sb.append("' in ");
                KClass<?> type2 = getType();
                if (!(type2 == null || (javaObjectType = JvmClassMappingKt.getJavaObjectType(type2)) == null)) {
                    str = javaObjectType.getName();
                }
                throw new UnsupportedOperationException(vdo.a(sb, str, " is required and cannot be redacted."));
            }
        }
        newBuilder.clearUnknownFields();
        return (M) newBuilder.build();
    }

    public String toString(M m) {
        Intrinsics.checkNotNullParameter(m, "value");
        StringBuilder sb = new StringBuilder();
        for (FieldBinding<M, B> fieldBinding : this.fieldBindings.values()) {
            Object obj = fieldBinding.get(m);
            if (obj != null) {
                sb.append(", ");
                sb.append(fieldBinding.getName());
                sb.append('=');
                if (fieldBinding.getRedacted()) {
                    obj = REDACTED;
                }
                sb.append(obj);
            }
        }
        sb.replace(0, 2, this.messageType.getSimpleName().concat("{"));
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
