package com.oplus.gallery.cobox.codec.solutions.v2;

import com.oplus.aiunit.vision.wdo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IllegalSolutionFormatException.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tR\u0014\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/cobox/codec/solutions/v2/IllegalSolutionFormatException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "message", "", "solutionPositionDesc", "solutionLineNumber", "", "solutionColumnNumber", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getMessage", "()Ljava/lang/String;", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIllegalSolutionFormatException.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IllegalSolutionFormatException.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/IllegalSolutionFormatException\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
/* loaded from: classes8.dex */
public final class IllegalSolutionFormatException extends IllegalArgumentException {
    private final String message;

    public /* synthetic */ IllegalSolutionFormatException(String str, String str2, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public IllegalSolutionFormatException(String str, String str2, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(str, "message");
        StringBuilder a2 = wdo.a(str);
        if (!(str2 == null && num == null && num2 == null)) {
            a2.append(" at ");
            if (str2 != null) {
                a2.append(str2);
            }
            if (!(num == null && num2 == null)) {
                a2.append("(");
                if (num != null) {
                    a2.append(num.intValue());
                }
                if (num2 != null) {
                    a2.append(num2.intValue());
                }
                a2.append(")");
            }
        }
        String sb = a2.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        this.message = sb;
    }
}
