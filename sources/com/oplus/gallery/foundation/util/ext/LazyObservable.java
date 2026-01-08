package com.oplus.gallery.foundation.util.ext;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.reflect.KProperty;

/* compiled from: DelegatesEx.kt */
/* loaded from: classes9.dex */
public interface LazyObservable<T> {

    /* compiled from: DelegatesEx.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/foundation/util/ext/LazyObservable$Type;", "", "(Ljava/lang/String;I)V", "GENERAL", "ATOMIC", "SYNCHRONIZED", "libutil_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Type extends Enum<Type> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type GENERAL = new Type("GENERAL", 0);
        public static final Type ATOMIC = new Type("ATOMIC", 1);
        public static final Type SYNCHRONIZED = new Type("SYNCHRONIZED", 2);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{GENERAL, ATOMIC, SYNCHRONIZED};
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Type(String str, int i) {
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    T getValue(Object obj, KProperty<?> kProperty);

    void setValue(Object obj, KProperty<?> kProperty, T t);
}
