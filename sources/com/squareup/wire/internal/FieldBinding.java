package com.squareup.wire.internal;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.squareup.wire.Message;
import com.squareup.wire.Message.Builder;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.apache.commons.io.FilenameUtils;

/* compiled from: FieldBinding.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000*\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0002*\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u00042\u00020\u0005B%\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH\u0000¢\u0006\u0002\b+J\u0018\u0010,\u001a\u0004\u0018\u00010\u00052\u0006\u0010-\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010.J\u001c\u0010/\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\"\u001a\u00020\u0010H\u0002J(\u00100\u001a\u00020\u00132\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\"\u001a\u00020\u00102\n\u00101\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002J\u0019\u00102\u001a\u0004\u0018\u00010\u00052\u0006\u00103\u001a\u00028\u0001H\u0000¢\u0006\u0004\b4\u00105J\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u000eJ\u001d\u00106\u001a\u0002072\u0006\u00103\u001a\u00028\u00012\b\u00108\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00109J\n\u0010&\u001a\u0006\u0012\u0002\b\u00030\u000eJ\u001f\u00108\u001a\u0002072\u0006\u00103\u001a\u00028\u00012\u0006\u00108\u001a\u00020\u0005H\u0000¢\u0006\u0004\b:\u00109R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0014\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0010X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\"\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0011\u0010$\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0014\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u0011\u0010'\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006;"}, d2 = {"Lcom/squareup/wire/internal/FieldBinding;", "M", "Lcom/squareup/wire/Message;", "B", "Lcom/squareup/wire/Message$Builder;", "", "wireField", "Lcom/squareup/wire/WireField;", "messageField", "Ljava/lang/reflect/Field;", "builderType", "Ljava/lang/Class;", "(Lcom/squareup/wire/WireField;Ljava/lang/reflect/Field;Ljava/lang/Class;)V", "adapter", "Lcom/squareup/wire/ProtoAdapter;", "adapterString", "", "builderField", "builderMethod", "Ljava/lang/reflect/Method;", "declaredName", "getDeclaredName", "()Ljava/lang/String;", "isMap", "", "()Z", "jsonName", "getJsonName", "keyAdapter", "keyAdapterString", "label", "Lcom/squareup/wire/WireField$Label;", "getLabel", "()Lcom/squareup/wire/WireField$Label;", "name", "getName", "redacted", "getRedacted", "singleAdapter", TriggerEvent.NOTIFICATION_TAG, "", "getTag", "()I", "adapter$wire_runtime", "get", "message", "(Lcom/squareup/wire/Message;)Ljava/lang/Object;", "getBuilderField", "getBuilderMethod", "type", "getFromBuilder", "builder", "getFromBuilder$wire_runtime", "(Lcom/squareup/wire/Message$Builder;)Ljava/lang/Object;", "set", "", "value", "(Lcom/squareup/wire/Message$Builder;Ljava/lang/Object;)V", "value$wire_runtime", "wire-runtime"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes4.dex */
public final class FieldBinding<M extends Message<M, B>, B extends Message.Builder<M, B>> {
    private ProtoAdapter<Object> adapter;
    private final String adapterString;
    private final Field builderField;
    private final Method builderMethod;
    private final String declaredName;
    private final String jsonName;
    private ProtoAdapter<?> keyAdapter;
    private final String keyAdapterString;
    private final WireField.Label label;
    private final Field messageField;
    private final String name;
    private final boolean redacted;
    private ProtoAdapter<?> singleAdapter;
    private final int tag;

    public FieldBinding(WireField wireField, Field field, Class<B> cls) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(wireField, "wireField");
        Intrinsics.checkNotNullParameter(field, "messageField");
        Intrinsics.checkNotNullParameter(cls, "builderType");
        this.messageField = field;
        this.label = wireField.label();
        String name = field.getName();
        Intrinsics.checkNotNullExpressionValue(name, "messageField.name");
        this.name = name;
        boolean z2 = true;
        if (wireField.declaredName().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = field.getName();
            Intrinsics.checkNotNullExpressionValue(str, "messageField.name");
        } else {
            str = wireField.declaredName();
        }
        this.declaredName = str;
        this.jsonName = !(wireField.jsonName().length() != 0 ? false : z2) ? wireField.jsonName() : str;
        this.tag = wireField.tag();
        this.keyAdapterString = wireField.keyAdapter();
        this.adapterString = wireField.adapter();
        this.redacted = wireField.redacted();
        this.builderField = getBuilderField(cls, name);
        Class<?> type = field.getType();
        Intrinsics.checkNotNullExpressionValue(type, "messageField.type");
        this.builderMethod = getBuilderMethod(cls, name, type);
    }

    private final Field getBuilderField(Class<?> cls, String str) {
        try {
            Field field = cls.getField(str);
            Intrinsics.checkNotNullExpressionValue(field, "builderType.getField(name)");
            return field;
        } catch (NoSuchFieldException unused) {
            throw new AssertionError("No builder field " + cls.getName() + FilenameUtils.EXTENSION_SEPARATOR + str);
        }
    }

    private final Method getBuilderMethod(Class<?> cls, String str, Class<?> cls2) {
        try {
            Method method = cls.getMethod(str, cls2);
            Intrinsics.checkNotNullExpressionValue(method, "builderType.getMethod(name, type)");
            return method;
        } catch (NoSuchMethodException unused) {
            throw new AssertionError("No builder method " + cls.getName() + FilenameUtils.EXTENSION_SEPARATOR + str + '(' + cls2.getName() + ')');
        }
    }

    public final ProtoAdapter<Object> adapter$wire_runtime() {
        ProtoAdapter<Object> protoAdapter = this.adapter;
        if (protoAdapter != null) {
            return protoAdapter;
        }
        if (isMap()) {
            ProtoAdapter<?> keyAdapter = keyAdapter();
            if (keyAdapter != null) {
                ProtoAdapter<?> singleAdapter = singleAdapter();
                if (singleAdapter != null) {
                    ProtoAdapter<Object> newMapAdapter = ProtoAdapter.Companion.newMapAdapter(keyAdapter, singleAdapter);
                    if (newMapAdapter != null) {
                        this.adapter = newMapAdapter;
                        return newMapAdapter;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
                }
                throw new NullPointerException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
            }
            throw new NullPointerException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
        }
        ProtoAdapter<?> withLabel$wire_runtime = singleAdapter().withLabel$wire_runtime(this.label);
        if (withLabel$wire_runtime != null) {
            this.adapter = withLabel$wire_runtime;
            return withLabel$wire_runtime;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
    }

    public final Object get(M m) {
        Intrinsics.checkNotNullParameter(m, "message");
        return this.messageField.get(m);
    }

    public final String getDeclaredName() {
        return this.declaredName;
    }

    public final Object getFromBuilder$wire_runtime(B b) {
        Intrinsics.checkNotNullParameter(b, "builder");
        return this.builderField.get(b);
    }

    public final String getJsonName() {
        return this.jsonName;
    }

    public final WireField.Label getLabel() {
        return this.label;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getRedacted() {
        return this.redacted;
    }

    public final int getTag() {
        return this.tag;
    }

    public final boolean isMap() {
        if (this.keyAdapterString.length() > 0) {
            return true;
        }
        return false;
    }

    public final ProtoAdapter<?> keyAdapter() {
        ProtoAdapter<?> protoAdapter = this.keyAdapter;
        if (protoAdapter != null) {
            return protoAdapter;
        }
        ProtoAdapter<?> protoAdapter2 = ProtoAdapter.Companion.get(this.keyAdapterString);
        this.keyAdapter = protoAdapter2;
        return protoAdapter2;
    }

    public final void set(B b, Object obj) {
        Intrinsics.checkNotNullParameter(b, "builder");
        if (this.label.isOneOf()) {
            this.builderMethod.invoke(b, obj);
        } else {
            this.builderField.set(b, obj);
        }
    }

    public final ProtoAdapter<?> singleAdapter() {
        ProtoAdapter<?> protoAdapter = this.singleAdapter;
        if (protoAdapter != null) {
            return protoAdapter;
        }
        ProtoAdapter<?> protoAdapter2 = ProtoAdapter.Companion.get(this.adapterString);
        this.singleAdapter = protoAdapter2;
        return protoAdapter2;
    }

    public final void value$wire_runtime(B b, Object obj) {
        boolean z;
        Intrinsics.checkNotNullParameter(b, "builder");
        Intrinsics.checkNotNullParameter(obj, "value");
        Class<?> cls = null;
        if (this.label.isRepeated()) {
            Object fromBuilder$wire_runtime = getFromBuilder$wire_runtime(b);
            if (TypeIntrinsics.isMutableList(fromBuilder$wire_runtime)) {
                if (fromBuilder$wire_runtime != null) {
                    TypeIntrinsics.asMutableList(fromBuilder$wire_runtime).add(obj);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any>");
            } else if (fromBuilder$wire_runtime instanceof List) {
                List mutableList = CollectionsKt.toMutableList((Collection) fromBuilder$wire_runtime);
                mutableList.add(obj);
                set(b, mutableList);
            } else {
                if (fromBuilder$wire_runtime != null) {
                    cls = fromBuilder$wire_runtime.getClass();
                }
                throw new ClassCastException("Expected a list type, got " + cls + FilenameUtils.EXTENSION_SEPARATOR);
            }
        } else {
            if (this.keyAdapterString.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Object fromBuilder$wire_runtime2 = getFromBuilder$wire_runtime(b);
                if (TypeIntrinsics.isMutableMap(fromBuilder$wire_runtime2)) {
                    ((Map) fromBuilder$wire_runtime2).putAll((Map) obj);
                } else if (fromBuilder$wire_runtime2 instanceof Map) {
                    Map mutableMap = MapsKt.toMutableMap((Map) fromBuilder$wire_runtime2);
                    mutableMap.putAll((Map) obj);
                    set(b, mutableMap);
                } else {
                    if (fromBuilder$wire_runtime2 != null) {
                        cls = fromBuilder$wire_runtime2.getClass();
                    }
                    throw new ClassCastException("Expected a map type, got " + cls + FilenameUtils.EXTENSION_SEPARATOR);
                }
            } else {
                set(b, obj);
            }
        }
    }
}
