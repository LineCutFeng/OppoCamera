package com.oplus.gallery.business_lib.cloudsync;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;

/* compiled from: SyncStateInfo.kt */
/* loaded from: classes8.dex */
public abstract class SyncStateInfo {
    public static final Lazy<Map<Integer, Drawable>> f = LazyKt.lazy(a.INSTANCE);
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public String f13551a = "";
    @JvmField
    public final ArrayList b = new ArrayList();
    public final int c = 1;
    public Function0<Unit> d;
    public String e;

    /* compiled from: SyncStateInfo.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/business_lib/cloudsync/SyncStateInfo$Importance;", "", "(Ljava/lang/String;I)V", "HIGH", "LOW", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class Importance extends Enum<Importance> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Importance[] $VALUES;
        public static final Importance HIGH = new Importance("HIGH", 0);
        public static final Importance LOW = new Importance("LOW", 1);

        private static final /* synthetic */ Importance[] $values() {
            return new Importance[]{HIGH, LOW};
        }

        static {
            Importance[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Importance(String str, int i) {
        }

        public static EnumEntries<Importance> getEntries() {
            return $ENTRIES;
        }

        public static Importance valueOf(String str) {
            return (Importance) Enum.valueOf(Importance.class, str);
        }

        public static Importance[] values() {
            return (Importance[]) $VALUES.clone();
        }
    }

    /* compiled from: SyncStateInfo.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Map<Integer, Drawable>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, Drawable> invoke() {
            return new LinkedHashMap();
        }
    }

    /* compiled from: SyncStateInfo.kt */
    /* loaded from: classes8.dex */
    public static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f13552a;
        public final boolean b = false;

        public b(String str) {
            Intrinsics.checkNotNullParameter(str, "text");
            this.f13552a = str;
        }

        public abstract void a(Context context);
    }

    public abstract int a();

    public Function0<Unit> b() {
        return this.d;
    }

    public abstract Importance c();

    public boolean d() {
        return false;
    }

    public boolean e() {
        return false;
    }

    public List<b> f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CollectionsKt.emptyList();
    }

    public abstract String g(Context context);

    public final String toString() {
        return Reflection.getOrCreateKotlinClass(getClass()).getSimpleName() + ",text=" + this.f13551a;
    }
}
