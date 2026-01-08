package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Gainmap;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.wod;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.olive_editor.OLiveEditor;
import com.oplus.gallery.photoeditor.editingvvm.output.task.SaveTaskException;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: UpdateCoverTask.kt */
/* loaded from: classes10.dex */
public final class a6n extends jv1 {
    public final String b = "UpdateCoverTask";

    /* compiled from: UpdateCoverTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<run> OK, no need execute when isDeleteCover.";
        }
    }

    /* compiled from: UpdateCoverTask.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$result = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<run>, setCoverResult=" + this.$result;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a6n(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    @Override // com.oplus.aiunit.vision.jv1
    @RequiresApi(34)
    public final void a() {
        m1e m1e;
        boolean z;
        String str;
        int i;
        UHdrMetadataPack uHdrMetadataPack;
        UltraHdrInfo metadata;
        Context context = (Context) b().a("KEY_CONTEXT", "UpdateCoverTask");
        if (context != null && (m1e = (m1e) b().a("KEY_OLIVE_DATA", "UpdateCoverTask")) != null) {
            boolean z2 = true;
            boolean z3 = !m1e.a();
            if (z3 || !m1e.d()) {
                z = false;
            } else {
                z = true;
            }
            if (z3 || z) {
                z2 = false;
            }
            if (z) {
                kg8.c("UpdateCoverTask", 3, a.INSTANCE);
                return;
            }
            Gainmap gainmap = null;
            if (z3) {
                tt7 tt7 = (tt7) b().a("KEY_TEMP_FILE", "UpdateCoverTask");
                if (tt7 != null) {
                    str = tt7.f();
                } else {
                    str = null;
                }
                if (str == null) {
                    return;
                }
            } else if (z2) {
                str = (String) b().a("KEY_FILE_PATH", "UpdateCoverTask");
                if (str == null) {
                    return;
                }
            } else {
                str = (String) b().a("KEY_FILE_PATH", "UpdateCoverTask");
                if (str == null) {
                    return;
                }
            }
            Bitmap a2 = m1e.c().a();
            if (a2 != null) {
                OLiveEditor create = OLiveEditor.create(context, str);
                if (create != null) {
                    rba rba = (rba) b().a("KEY_HDR_IMAGE_CONTENT", "UpdateCoverTask");
                    if (rba != null) {
                        IHdrMetadataPack metadata2 = rba.getMetadata();
                        if (metadata2 instanceof UHdrMetadataPack) {
                            uHdrMetadataPack = (UHdrMetadataPack) metadata2;
                        } else {
                            uHdrMetadataPack = null;
                        }
                        if (!(uHdrMetadataPack == null || (metadata = uHdrMetadataPack.getMetadata()) == null)) {
                            gainmap = com.oplus.gallery.addon.graphics.a.d(rba.f(), metadata);
                        }
                        a2.setGainmap(gainmap);
                    }
                    ColorSpace colorSpace = (ColorSpace) b().a("KEY_COLOR_SPACE", "UpdateCoverTask");
                    Integer num = (Integer) b().a("KEY_QUALITY", "UpdateCoverTask");
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = 100;
                    }
                    tt7 tt72 = new tt7(k52.b(context), "tmp_cover.jpg");
                    k52.d(a2, "image/jpeg", colorSpace, i, tt72);
                    int cover = create.setCover(tt72.f(), TimeUnit.MILLISECONDS.toMicros(m1e.c().b()));
                    List list = (List) b().a("KEY_OLIVE_EDITOR_EFFECTS", "UpdateCoverTask");
                    String f = tt72.f();
                    Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
                    npd b2 = wod.a.a(f).b();
                    if (b2 != null) {
                        ay4.a(list, b2, create);
                    }
                    b().b().put("KEY_EFFECT_BITMAP", a2);
                    kg8.c("UpdateCoverTask", 3, new b(cover));
                    return;
                }
                throw new SaveTaskException(3, "modify cover but oliveEditor null!");
            }
            throw new SaveTaskException(3, "modify cover but bitmap null!");
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
