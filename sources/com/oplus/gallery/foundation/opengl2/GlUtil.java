package com.oplus.gallery.foundation.opengl2;

import android.opengl.GLES20;
import android.opengl.GLU;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.kg8;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GlUtil.kt */
@SourceDebugExtension({"SMAP\nGlUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlUtil.kt\ncom/oplus/gallery/foundation/opengl2/GlUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1#2:63\n*E\n"})
/* loaded from: classes9.dex */
public final class GlUtil {

    /* compiled from: GlUtil.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/foundation/opengl2/GlUtil$GlException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "(Ljava/lang/String;)V", "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class GlException extends Exception {
        public GlException() {
            this(null, 1, null);
        }

        public GlException(String str) {
            super(str);
        }

        public /* synthetic */ GlException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }
    }

    @JvmStatic
    public static final void a() {
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError == 0) {
                break;
            }
            if (z) {
                sb.append('\n');
            }
            StringBuilder sb2 = new StringBuilder("glError: ");
            String hexString = Integer.toHexString(glGetError);
            Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
            String upperCase = hexString.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            sb2.append(upperCase);
            sb2.append(", ");
            sb.append(sb2.toString());
            sb.append(GLU.gluErrorString(glGetError));
            z = true;
        }
        if (z) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            sb.append("\nCall Stack:\n");
            Intrinsics.checkNotNull(stackTrace);
            for (StackTraceElement stackTraceElement : stackTrace) {
                sb.append(stackTraceElement.getClassName() + FilenameUtils.EXTENSION_SEPARATOR + stackTraceElement.getMethodName() + '(' + stackTraceElement.getFileName() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + stackTraceElement.getLineNumber() + ")\n");
            }
            kg8.l("GlUtil", 3, sb.toString(), new GlException(sb.toString()));
        }
    }

    @JvmStatic
    public static final void b(boolean z, String str) {
        if (!z) {
            kg8.l("GlUtil", 3, str, null);
        }
    }
}
