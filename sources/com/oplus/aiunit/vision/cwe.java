package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.mwe;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.photo_page.ui.section.PhotoSharedMediaSection;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class cwe implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3022a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cwe(PhotoSharedMediaSection photoSharedMediaSection, int i) {
        this.f3022a = i;
        this.b = photoSharedMediaSection;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f3022a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                mwe.a aVar = (mwe.a) obj;
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
            default:
                PhotoSharedMediaSection photoSharedMediaSection = (PhotoSharedMediaSection) obj;
                Intrinsics.checkNotNullParameter(photoSharedMediaSection, "this$0");
                nug Y = photoSharedMediaSection.D().Y();
                Set<fue> set = photoSharedMediaSection.D().Y().e;
                Y.getClass();
                Intrinsics.checkNotNullParameter(set, "selected");
                vtg vtg = Y.h;
                vtg.getClass();
                Intrinsics.checkNotNullParameter(set, "selected");
                Job unused = BuildersKt__Builders_commonKt.launch$default(vtg.c, Dispatchers.getIO(), null, new ttg(set, null), 2, null);
                photoSharedMediaSection.D().Y().j(IndexProtocol.METHOD_DELETE, photoSharedMediaSection.D().Y().e);
                return;
        }
    }
}
