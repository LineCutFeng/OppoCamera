package com.oplus.gallery.business_lib.template.editor.ui;

import android.graphics.Rect;
import com.oplus.aiunit.vision.ogj;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WindowSizeForm.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/business_lib/template/editor/ui/WindowSizeForm;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "STANDARD_PORTRAIT", "STANDARD_LANDSCAPE", "TABLET_LANDSCAPE", "MULTI_WINDOW", "MICRO_SIZE", "STANDARD_PORTRAIT_MIDDLE", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class WindowSizeForm extends Enum<WindowSizeForm> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WindowSizeForm[] $VALUES;
    public static final int MICRO_WINDOW_SIZE = 400;
    public static final int STANDARD_LANDSCAPE_WINDOW_HEIGHT = 360;
    public static final int STANDARD_LANDSCAPE_WINDOW_WIDTH = 600;
    private static final int STANDARD_PORTRAIT_MIDDLE_WINDOW_HEIGHT = 900;
    private static final int TABLET_LANDSCAPE_WINDOW_WIDTH = 840;
    public static final WindowSizeForm STANDARD_PORTRAIT = new WindowSizeForm("STANDARD_PORTRAIT", 0);
    public static final WindowSizeForm STANDARD_LANDSCAPE = new WindowSizeForm("STANDARD_LANDSCAPE", 1);
    public static final WindowSizeForm TABLET_LANDSCAPE = new WindowSizeForm("TABLET_LANDSCAPE", 2);
    public static final WindowSizeForm MULTI_WINDOW = new WindowSizeForm("MULTI_WINDOW", 3);
    public static final WindowSizeForm MICRO_SIZE = new WindowSizeForm("MICRO_SIZE", 4);
    public static final WindowSizeForm STANDARD_PORTRAIT_MIDDLE = new WindowSizeForm("STANDARD_PORTRAIT_MIDDLE", 5);
    public static final a Companion = new a();

    /* compiled from: WindowSizeForm.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static WindowSizeForm a(AppUiResponder.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "config");
            Rect rect = ogj.f8043a;
            int q = ogj.q(bVar.f14055a.f14056a.intValue());
            int q2 = ogj.q(bVar.b.f14056a.intValue());
            if (bVar.h.f14056a.booleanValue() && q > q2) {
                return WindowSizeForm.STANDARD_LANDSCAPE;
            }
            if (q < 400 && q2 < 400) {
                return WindowSizeForm.MICRO_SIZE;
            }
            if (bVar.i.f14056a.booleanValue()) {
                return WindowSizeForm.MULTI_WINDOW;
            }
            if (q >= 840 && bVar.g.f14056a == AppUiResponder.ScreenMode.SMALL) {
                return WindowSizeForm.TABLET_LANDSCAPE;
            }
            if (q >= 600 && q2 >= 900) {
                return WindowSizeForm.STANDARD_PORTRAIT_MIDDLE;
            }
            if (q >= 600) {
                return WindowSizeForm.STANDARD_LANDSCAPE;
            }
            return WindowSizeForm.STANDARD_PORTRAIT;
        }
    }

    private static final /* synthetic */ WindowSizeForm[] $values() {
        return new WindowSizeForm[]{STANDARD_PORTRAIT, STANDARD_LANDSCAPE, TABLET_LANDSCAPE, MULTI_WINDOW, MICRO_SIZE, STANDARD_PORTRAIT_MIDDLE};
    }

    static {
        WindowSizeForm[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private WindowSizeForm(String str, int i) {
    }

    public static EnumEntries<WindowSizeForm> getEntries() {
        return $ENTRIES;
    }

    public static WindowSizeForm valueOf(String str) {
        return (WindowSizeForm) Enum.valueOf(WindowSizeForm.class, str);
    }

    public static WindowSizeForm[] values() {
        return (WindowSizeForm[]) $VALUES.clone();
    }
}
