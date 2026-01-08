package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AbstractCacheStack.kt */
@SourceDebugExtension({"SMAP\nAbstractCacheStack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractCacheStack.kt\ncom/oplus/gallery/pictureeditorpage/frame/AbstractCacheStack\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,211:1\n1#2:212\n*E\n"})
/* loaded from: classes10.dex */
public abstract class op<T, R, S> implements eia<T, R> {
    public final Lazy b;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<S> f8146a = new ArrayList<>();
    public int c = -1;

    /* compiled from: AbstractCacheStack.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<ex7> {
        final /* synthetic */ String $cacheName;
        final /* synthetic */ Context $context;
        final /* synthetic */ op<T, R, S> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.aiunit.vision.op<? super T, ? extends R, S> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, op<? super T, ? extends R, S> opVar, String str) {
            super(0);
            this.$context = context;
            this.this$0 = opVar;
            this.$cacheName = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ex7 invoke() {
            return new ex7(this.$context, String.valueOf(this.this$0.hashCode()), this.$cacheName);
        }
    }

    public op(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "cacheName");
        this.b = LazyKt.lazy(new a(context, this, str));
    }

    @Override // com.oplus.aiunit.vision.eia
    public final synchronized R a() {
        if (this.f8146a.isEmpty()) {
            kg8.o(h(), "[undo] error because saveEntryList is empty", null);
            return null;
        }
        int i = this.c;
        if (i < 0) {
            this.c = -1;
        } else if (i == 0) {
            kg8.o(h(), "[undo] error because ptr == 0", null);
            return null;
        }
        int i2 = this.c - 1;
        this.c = i2;
        S s = this.f8146a.get(i2);
        if (s == null) {
            return null;
        }
        return i(null, s);
    }

    @Override // com.oplus.aiunit.vision.eia
    public final synchronized boolean b() {
        boolean z;
        if (this.c > 0) {
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.eia
    public final synchronized R c(int i) {
        if (i >= 0) {
            if (i < this.f8146a.size()) {
                S s = this.f8146a.get(i);
                if (s == null) {
                    return null;
                }
                return i(null, s);
            }
        }
        String h = h();
        kg8.o(h, "[peek] error because index " + i + " is illegal, allSize:" + this.f8146a.size(), null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.eia
    public final synchronized void clear() {
        ((ex7) this.b.getValue()).a();
    }

    @Override // com.oplus.aiunit.vision.eia
    public final synchronized boolean d() {
        boolean z;
        z = true;
        if (this.c >= this.f8146a.size() - 1) {
            z = false;
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.eia
    public final synchronized R e() {
        if (this.f8146a.isEmpty()) {
            kg8.o(h(), "[redo] error because saveEntryList is empty", null);
            return null;
        }
        int i = this.c + 1;
        this.c = i;
        if (i >= this.f8146a.size()) {
            this.c = this.f8146a.size() - 1;
        }
        S s = this.f8146a.get(this.c);
        if (s == null) {
            return null;
        }
        return i(null, s);
    }

    @Override // com.oplus.aiunit.vision.eia
    public final int f() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.eia
    public final Object g(int i, Object obj) {
        if (i >= 0) {
            ArrayList<S> arrayList = this.f8146a;
            if (i < arrayList.size()) {
                S j = j(obj, arrayList.get(i));
                if (j == null) {
                    kg8.o(h(), "[fix] error because saveEntry fail", null);
                    j = null;
                }
                arrayList.set(i, j);
                if (j != null) {
                    return i(obj, j);
                }
                return null;
            }
        }
        bm9.a("[fix] error, illegal index:", i, h(), null);
        return null;
    }

    public abstract String h();

    public abstract R i(T t, S s);

    public abstract S j(T t, S s);

    @Override // com.oplus.aiunit.vision.eia
    public final synchronized R peek() {
        int i;
        if (!this.f8146a.isEmpty() && (i = this.c) >= 0) {
            if (i >= this.f8146a.size()) {
                this.c = this.f8146a.size() - 1;
            }
            S s = this.f8146a.get(this.c);
            if (s == null) {
                return null;
            }
            return i(null, s);
        }
        kg8.o(h(), "[peek] error because saveEntryList is empty or ptr < 0", null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.eia
    public final synchronized R push(T t) {
        R r;
        while (this.c < this.f8146a.size() - 1) {
            CollectionsKt.removeLast(this.f8146a);
            ((ex7) this.b.getValue()).c();
        }
        r = null;
        S j = j(t, null);
        if (j == null) {
            kg8.o(h(), "[push] error because saveEntry fail", null);
            j = null;
        }
        this.f8146a.add(j);
        this.c = this.f8146a.size() - 1;
        if (j != null) {
            r = i(t, j);
        }
        return r;
    }
}
