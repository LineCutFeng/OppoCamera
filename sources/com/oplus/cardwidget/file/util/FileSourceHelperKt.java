package com.oplus.cardwidget.file.util;

import android.content.Context;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vp1;
import com.oplus.cardwidget.util.Logger;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"TAG", "", "loadFromAsset", "", "context", "Landroid/content/Context;", "com.oplus.card.widget.cardwidget"}, k = 2, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class FileSourceHelperKt {
    @Keep
    public static final byte[] loadFromAsset(String str, Context context) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            InputStream open = context.getAssets().open(str);
            Intrinsics.checkNotNullExpressionValue(open, "context.assets.open(this)");
            Charset charset = Charsets.UTF_8;
            InputStreamReader inputStreamReader = new InputStreamReader(open, charset);
            String readText = TextStreamsKt.readText(inputStreamReader);
            inputStreamReader.close();
            if (readText != null) {
                byte[] bytes = readText.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                return bytes;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        } catch (Throwable th) {
            Throwable c = vp1.c(th);
            if (c == null) {
                return null;
            }
            Logger.INSTANCE.e("FileSourceHelper", Intrinsics.stringPlus("loadFromAsset error: ", c.getMessage()));
            return null;
        }
    }
}
