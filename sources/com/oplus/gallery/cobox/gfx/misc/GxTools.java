package com.oplus.gallery.cobox.gfx.misc;

import android.hardware.HardwareBuffer;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* compiled from: GxTools.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH ¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/cobox/gfx/misc/GxTools;", "", "()V", "uploadTexture", "", TypedValues.AttributesType.S_TARGET, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER, "Landroid/hardware/HardwareBuffer;", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class GxTools {
    public static final GxTools INSTANCE = new GxTools();

    static {
        System.loadLibrary("cobox");
    }

    private GxTools() {
    }

    @Deprecated(message = "为考虑兼容性，建议使用 google graphics 库实现，本接口后续会逐步移除", replaceWith = @ReplaceWith(expression = "EGLExt", imports = {"androidx.opengl.EGLExt"}))
    public final native int uploadTexture(int i, int i2, HardwareBuffer hardwareBuffer);
}
