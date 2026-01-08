package com.oplus.gallery.business_lib.ui.dialog.ui;

import android.graphics.Rect;
import com.oplus.aiunit.vision.ogj;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DialogSizeForm.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/dialog/ui/DialogSizeForm;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "SMALL_SCREEN", "MEDIUM_SCREEN_NARROW", "MEDIUM_SCREEN_BROAD", "EXPANDED_SCREEN", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class DialogSizeForm extends Enum<DialogSizeForm> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DialogSizeForm[] $VALUES;
    private static final int BOARD_SCREEN_MIN_HEIGHT = 480;
    private static final int EXPANDED_SCREEN_MIN_WIDTH = 840;
    private static final int MEDIUM_SCREEN_MIN_WIDTH = 600;
    public static final DialogSizeForm SMALL_SCREEN = new DialogSizeForm("SMALL_SCREEN", 0);
    public static final DialogSizeForm MEDIUM_SCREEN_NARROW = new DialogSizeForm("MEDIUM_SCREEN_NARROW", 1);
    public static final DialogSizeForm MEDIUM_SCREEN_BROAD = new DialogSizeForm("MEDIUM_SCREEN_BROAD", 2);
    public static final DialogSizeForm EXPANDED_SCREEN = new DialogSizeForm("EXPANDED_SCREEN", 3);
    public static final a Companion = new a();

    /* compiled from: DialogSizeForm.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static DialogSizeForm a(AppUiResponder.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "<this>");
            Rect rect = ogj.f8043a;
            int q = ogj.q(bVar.f14055a.f14056a.intValue());
            int q2 = ogj.q(bVar.b.f14056a.intValue());
            if (q < 600) {
                return DialogSizeForm.SMALL_SCREEN;
            }
            if (q >= 840) {
                return DialogSizeForm.EXPANDED_SCREEN;
            }
            if (q2 < 480) {
                return DialogSizeForm.MEDIUM_SCREEN_NARROW;
            }
            return DialogSizeForm.MEDIUM_SCREEN_BROAD;
        }
    }

    private static final /* synthetic */ DialogSizeForm[] $values() {
        return new DialogSizeForm[]{SMALL_SCREEN, MEDIUM_SCREEN_NARROW, MEDIUM_SCREEN_BROAD, EXPANDED_SCREEN};
    }

    static {
        DialogSizeForm[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DialogSizeForm(String str, int i) {
    }

    public static EnumEntries<DialogSizeForm> getEntries() {
        return $ENTRIES;
    }

    public static DialogSizeForm valueOf(String str) {
        return (DialogSizeForm) Enum.valueOf(DialogSizeForm.class, str);
    }

    public static DialogSizeForm[] values() {
        return (DialogSizeForm[]) $VALUES.clone();
    }
}
