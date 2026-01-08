package androidx.graphics.opengl.egl;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EGLSpec.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00068VX\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/graphics/opengl/egl/EGLException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "error", "", NotificationCompat.CATEGORY_MESSAGE, "", "(ILjava/lang/String;)V", "getError", "()I", "message", "getMessage", "()Ljava/lang/String;", "getMsg", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class EGLException extends RuntimeException {
    private final int error;
    private final String msg;

    public EGLException(int i, String str) {
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        this.error = i;
        this.msg = str;
    }

    public final int getError() {
        return this.error;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Error: " + EGLSpec.Companion.getStatusString(this.error) + ", " + this.msg;
    }

    public final String getMsg() {
        return this.msg;
    }

    public /* synthetic */ EGLException(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? "" : str);
    }
}
