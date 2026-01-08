package com.oplus.aiunit.core.exts;

import android.os.Bundle;
import androidx.annotation.Keep;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.FramePackage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ext.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u000e\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0006H\u0007\u001a\u000e\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\u0006H\u0007\u001a\u000e\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u0006H\u0007\u001a\u0016\u0010\n\u001a\u00020\u0006*\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0007\u001a\u0016\u0010\f\u001a\u00020\u0006*\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0007\u001a\u0016\u0010\u000e\u001a\u00020\u0006*\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"CONFIG_PACKAGE_NAME", "", "FRAME_PACKAGE_NAME", "PLUGIN_ID_NAME", "getConfigPackage", "Lcom/oplus/aiunit/core/ConfigPackage;", "Landroid/os/Bundle;", "getFramePackage", "Lcom/oplus/aiunit/core/FramePackage;", "getPluginId", "setConfigPackage", "configPackage", "setFramePackage", "framePackage", "setPluginId", ExtKt.PLUGIN_ID_NAME, "aiunit.sdk.core_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ExtKt {
    private static final String CONFIG_PACKAGE_NAME = "ConfigPackage";
    private static final String FRAME_PACKAGE_NAME = "FramePackage";
    private static final String PLUGIN_ID_NAME = "pluginId";

    @Keep
    public static final ConfigPackage getConfigPackage(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return (ConfigPackage) bundle.getParcelable(CONFIG_PACKAGE_NAME);
    }

    @Keep
    public static final FramePackage getFramePackage(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return (FramePackage) bundle.getParcelable(FRAME_PACKAGE_NAME);
    }

    @Keep
    public static final String getPluginId(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return bundle.getString(PLUGIN_ID_NAME);
    }

    @Keep
    public static final Bundle setConfigPackage(Bundle bundle, ConfigPackage configPackage) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        bundle.putParcelable(CONFIG_PACKAGE_NAME, configPackage);
        return bundle;
    }

    @Keep
    public static final Bundle setFramePackage(Bundle bundle, FramePackage framePackage) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        bundle.putParcelable(FRAME_PACKAGE_NAME, framePackage);
        return bundle;
    }

    @Keep
    public static final Bundle setPluginId(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        bundle.putString(PLUGIN_ID_NAME, str);
        return bundle;
    }
}
