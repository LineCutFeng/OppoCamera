package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: KeyName.kt */
/* loaded from: classes9.dex */
public final class seb {
    public static final a d = new a();
    public static final ArrayMap<String, seb> e = new ArrayMap<>();

    /* renamed from: a  reason: collision with root package name */
    public final pkd f9873a;
    public final String b;
    public final Lazy c = LazyKt.lazy(new b(this));

    /* compiled from: KeyName.kt */
    @SourceDebugExtension({"SMAP\nKeyName.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyName.kt\ncom/oplus/gallery/foundation/opengl2/render/param/KeyName$Companion\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,296:1\n372#2,7:297\n*S KotlinDebug\n*F\n+ 1 KeyName.kt\ncom/oplus/gallery/foundation/opengl2/render/param/KeyName$Companion\n*L\n289#1:297,7\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {
        public final synchronized seb a(pkd pkd, String str) {
            seb seb;
            Intrinsics.checkNotNullParameter(pkd, "<this>");
            Intrinsics.checkNotNullParameter(str, "keyName");
            ArrayMap<String, seb> arrayMap = seb.e;
            String str2 = pkd + '{' + str + '}';
            seb = arrayMap.get(str2);
            if (seb == null) {
                seb = new seb(pkd, str);
                arrayMap.put(str2, seb);
            }
            return seb;
        }
    }

    /* compiled from: KeyName.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ seb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(seb seb) {
            super(0);
            this.this$0 = seb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            a aVar = seb.d;
            seb seb = this.this$0;
            pkd pkd = seb.f9873a;
            return pkd + '{' + seb.b + '}';
        }
    }

    public seb(pkd pkd, String str) {
        this.f9873a = pkd;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(seb.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.foundation.opengl2.render.param.KeyName");
        return Intrinsics.areEqual((String) this.c.getValue(), (String) ((seb) obj).c.getValue());
    }

    public final int hashCode() {
        return ((String) this.c.getValue()).hashCode();
    }

    public final String toString() {
        return (String) this.c.getValue();
    }
}
