package com.squareup.wire;

import com.oplus.aiunit.vision.lda;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Syntax.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/squareup/wire/Syntax;", "", "string", "", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "PROTO_2", "PROTO_3", "Companion", "wire-runtime"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes4.dex */
public enum Syntax {
    PROTO_2("proto2"),
    PROTO_3("proto3");
    
    public static final Companion Companion = new Companion(null);
    private final String string;

    /* compiled from: Syntax.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\u0007"}, d2 = {"Lcom/squareup/wire/Syntax$Companion;", "", "()V", "get", "Lcom/squareup/wire/Syntax;", "string", "", "wire-runtime"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public final Syntax get(String str) {
            Intrinsics.checkNotNullParameter(str, "string");
            Syntax[] values = Syntax.values();
            for (Syntax syntax : values) {
                if (Intrinsics.areEqual(syntax.string, str)) {
                    return syntax;
                }
            }
            throw new IllegalArgumentException(lda.b("unexpected syntax: ", str));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    Syntax(String str) {
        this.string = str;
    }

    @Override // java.lang.Enum, java.lang.Object
    public String toString() {
        return this.string;
    }
}
