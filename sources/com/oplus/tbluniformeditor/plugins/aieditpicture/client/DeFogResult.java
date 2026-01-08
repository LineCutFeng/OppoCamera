package com.oplus.tbluniformeditor.plugins.aieditpicture.client;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: DeFogClient.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aieditpicture/client/DeFogResult;", "", "()V", "img", "Landroid/graphics/Bitmap;", "getImg", "()Landroid/graphics/Bitmap;", "setImg", "(Landroid/graphics/Bitmap;)V", "toString", "", "Companion", "libaieditpictureplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class DeFogResult {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DeFogResult";
    private Bitmap img;

    /* compiled from: DeFogClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aieditpicture/client/DeFogResult$Companion;", "", "()V", "TAG", "", "libaieditpictureplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes12.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final Bitmap getImg() {
        return this.img;
    }

    public final void setImg(Bitmap bitmap) {
        this.img = bitmap;
    }

    public String toString() {
        Integer num;
        Integer num2;
        StringBuilder sb = new StringBuilder("DeFogResult{ img = ");
        Bitmap bitmap = this.img;
        Bitmap.Config config = null;
        if (bitmap != null) {
            num = Integer.valueOf(bitmap.getWidth());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(", ");
        Bitmap bitmap2 = this.img;
        if (bitmap2 != null) {
            num2 = Integer.valueOf(bitmap2.getHeight());
        } else {
            num2 = null;
        }
        sb.append(num2);
        sb.append(", ");
        Bitmap bitmap3 = this.img;
        if (bitmap3 != null) {
            config = bitmap3.getConfig();
        }
        sb.append(config);
        return sb.toString();
    }
}
