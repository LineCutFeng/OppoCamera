package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.media3.common.Bundleable;
import androidx.media3.session.CommandButton;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiEffectView;
import com.oplus.vfxsdk.magicediteffect.VFXTextureView;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import org.apache.commons.io.function.IOFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class tl4 implements Bundleable.Creator, VFXTextureView.e, IOFunction {
    public static Object a(StringBuilder sb, String str, String str2, Map map, String str3) {
        sb.append(str);
        sb.append(str2);
        return map.get(str3);
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        return Long.valueOf(Files.size((Path) obj));
    }

    @Override // com.oplus.vfxsdk.magicediteffect.VFXTextureView.e
    public void f() {
        int i = AIGraffitiEffectView.e;
        kg8.e("AIGraffitiEffectView", "[init] onRepairEffectFinish", null);
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return CommandButton.a(bundle);
    }
}
