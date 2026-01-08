package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NodePath.kt */
/* loaded from: classes9.dex */
public final class pkd {
    public static final ArrayMap<String, pkd> c = new ArrayMap<>();
    public static final pkd d = a.a(new String[]{"stable"});
    public static final pkd e = a.a(new String[]{"procedural"});
    public static final pkd f = a.a(new String[]{"next"});

    /* renamed from: a  reason: collision with root package name */
    public final String[] f8539a;
    public final Lazy b = LazyKt.lazy(new b(this));

    /* compiled from: NodePath.kt */
    @SourceDebugExtension({"SMAP\nNodePath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodePath.kt\ncom/oplus/gallery/foundation/opengl2/render/param/NodePath$Companion\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,145:1\n372#2,7:146\n*S KotlinDebug\n*F\n+ 1 NodePath.kt\ncom/oplus/gallery/foundation/opengl2/render/param/NodePath$Companion\n*L\n137#1:146,7\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {
        public static pkd a(String[] strArr) {
            Intrinsics.checkNotNullParameter(strArr, "<this>");
            ArrayMap<String, pkd> arrayMap = pkd.c;
            String str = ArraysKt___ArraysKt.joinToString$default(strArr, "/", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            pkd pkd = arrayMap.get(str);
            if (pkd == null) {
                pkd = new pkd(strArr);
                arrayMap.put(str, pkd);
            }
            return pkd;
        }
    }

    /* compiled from: NodePath.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ pkd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(pkd pkd) {
            super(0);
            this.this$0 = pkd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ArrayMap<String, pkd> arrayMap = pkd.c;
            return ArraysKt___ArraysKt.joinToString$default(this.this$0.f8539a, "/", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
    }

    public pkd(String[] strArr) {
        boolean z;
        this.f8539a = strArr;
        if (strArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            throw new IllegalArgumentException("nodes must not empty!");
        }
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
        if (!Intrinsics.areEqual(pkd.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.foundation.opengl2.render.param.NodePath");
        return Arrays.equals(this.f8539a, ((pkd) obj).f8539a);
    }

    public final int hashCode() {
        return ((String) this.b.getValue()).hashCode();
    }

    public final String toString() {
        return (String) this.b.getValue();
    }
}
