package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.photo_page.ui.section.PhotoSharedMediaSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class zve implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13154a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zve(Object obj, int i) {
        this.f13154a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f13154a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                mwe.c cVar = (mwe.c) obj;
                Intrinsics.checkNotNullParameter(cVar, "$positiveClick");
                cVar.b();
                return;
            default:
                PhotoSharedMediaSection photoSharedMediaSection = (PhotoSharedMediaSection) obj;
                Intrinsics.checkNotNullParameter(photoSharedMediaSection, "this$0");
                photoSharedMediaSection.D().Y().i();
                photoSharedMediaSection.D().Y().h();
                return;
        }
    }
}
