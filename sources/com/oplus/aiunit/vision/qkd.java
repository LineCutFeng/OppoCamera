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
/* loaded from: classes12.dex */
public final class qkd {
    public static final ArrayMap<String, qkd> c = new ArrayMap<>();
    public static final qkd d = b.a(new String[]{"stable"});
    public static final qkd e = b.a(new String[]{"next"});

    /* renamed from: a  reason: collision with root package name */
    public final String[] f9034a;
    public final Lazy b = LazyKt.lazy(new a(this));

    /* compiled from: NodePath.kt */
    /* loaded from: classes12.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ qkd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qkd qkd) {
            super(0);
            this.this$0 = qkd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ArrayMap<String, qkd> arrayMap = qkd.c;
            return ArraysKt___ArraysKt.joinToString$default(this.this$0.f9034a, "/", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
    }

    /* compiled from: NodePath.kt */
    @SourceDebugExtension({"SMAP\nNodePath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodePath.kt\ncom/oplus/tbluniformeditor/common/opengl2/render/param/NodePath$Companion\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,145:1\n361#2,7:146\n*S KotlinDebug\n*F\n+ 1 NodePath.kt\ncom/oplus/tbluniformeditor/common/opengl2/render/param/NodePath$Companion\n*L\n137#1:146,7\n*E\n"})
    /* loaded from: classes12.dex */
    public static final class b {
        public static qkd a(String[] strArr) {
            Intrinsics.checkNotNullParameter(strArr, "<this>");
            ArrayMap<String, qkd> arrayMap = qkd.c;
            String str = ArraysKt___ArraysKt.joinToString$default(strArr, "/", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            qkd qkd = arrayMap.get(str);
            if (qkd == null) {
                qkd = new qkd(strArr);
                arrayMap.put(str, qkd);
            }
            return qkd;
        }
    }

    static {
        b.a(new String[]{"procedural"});
    }

    public qkd(String[] strArr) {
        boolean z;
        this.f9034a = strArr;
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
        if (!Intrinsics.areEqual(qkd.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.tbluniformeditor.common.opengl2.render.param.NodePath");
        return Arrays.equals(this.f9034a, ((qkd) obj).f9034a);
    }

    public final int hashCode() {
        return ((String) this.b.getValue()).hashCode();
    }

    public final String toString() {
        return (String) this.b.getValue();
    }
}
