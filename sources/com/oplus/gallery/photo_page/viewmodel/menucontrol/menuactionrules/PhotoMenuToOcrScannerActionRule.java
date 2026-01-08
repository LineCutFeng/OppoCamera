package com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules;

import androidx.annotation.IdRes;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.j3g;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.voe;
import com.oplus.aiunit.vision.x0h;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.yeg;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuToOcrScannerActionRule.kt */
/* loaded from: classes8.dex */
public final class PhotoMenuToOcrScannerActionRule extends j3g {
    public final OcrScannerPageType k;
    public final BaseActivity l;

    /* compiled from: PhotoMenuToOcrScannerActionRule.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuToOcrScannerActionRule$OcrScannerPageType;", "", "(Ljava/lang/String;I)V", "DOCUMENT_SCANNER", "SUPER_TEXT", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class OcrScannerPageType extends Enum<OcrScannerPageType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ OcrScannerPageType[] $VALUES;
        public static final OcrScannerPageType DOCUMENT_SCANNER = new OcrScannerPageType("DOCUMENT_SCANNER", 0);
        public static final OcrScannerPageType SUPER_TEXT = new OcrScannerPageType("SUPER_TEXT", 1);

        private static final /* synthetic */ OcrScannerPageType[] $values() {
            return new OcrScannerPageType[]{DOCUMENT_SCANNER, SUPER_TEXT};
        }

        static {
            OcrScannerPageType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private OcrScannerPageType(String str, int i) {
        }

        public static EnumEntries<OcrScannerPageType> getEntries() {
            return $ENTRIES;
        }

        public static OcrScannerPageType valueOf(String str) {
            return (OcrScannerPageType) Enum.valueOf(OcrScannerPageType.class, str);
        }

        public static OcrScannerPageType[] values() {
            return (OcrScannerPageType[]) $VALUES.clone();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoMenuToOcrScannerActionRule(@IdRes int i, OcrScannerPageType ocrScannerPageType, PhotoViewModel photoViewModel, BaseActivity baseActivity) {
        super("PhotoMenuToOcrScannerActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(ocrScannerPageType, "ocrScannerPageType");
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.k = ocrScannerPageType;
        this.l = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        boolean z;
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        if (vlc.f(qlc) == null) {
            kg8.l("PhotoMenuToOcrScannerActionRule", 3, "mediaUri is null", null);
            function0.invoke();
            return;
        }
        if (this.k != OcrScannerPageType.SUPER_TEXT || !Intrinsics.areEqual(voe.d(y11.f.f(), "support_super_text"), Boolean.TRUE)) {
            z = false;
        } else {
            z = true;
        }
        x0h x0h = new x0h();
        BaseActivity baseActivity = this.l;
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        x0h.d = baseActivity;
        x0h.e = Boolean.FALSE;
        x0h.f = z;
        List<fue> listOf = CollectionsKt.listOf(qlc.b);
        Intrinsics.checkNotNullParameter(listOf, "mediaIds");
        x0h.g = listOf;
        x0h.f8198a = h();
        jxc.f(53, x0h.a(), new yeg(function0), 8);
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final boolean j() {
        return true;
    }
}
