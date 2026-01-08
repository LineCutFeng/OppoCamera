package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainFragment;
import com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class vve implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11431a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vve(Object obj, int i) {
        this.f11431a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f11431a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                mwe.a aVar = (mwe.a) obj;
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
            case 1:
                l6i l6i = (l6i) obj;
                Intrinsics.checkNotNullParameter(l6i, "this$0");
                b3a<l6i> b3a = l6i.i;
                if (b3a != null) {
                    b3a.a(l6i);
                    return;
                }
                return;
            case 2:
                SharedAlbumMainFragment sharedAlbumMainFragment = (SharedAlbumMainFragment) obj;
                int i3 = SharedAlbumMainFragment.e0;
                Intrinsics.checkNotNullParameter(sharedAlbumMainFragment, "this$0");
                vck.a(sharedAlbumMainFragment);
                return;
            default:
                MemoriesActivity memoriesActivity = (MemoriesActivity) obj;
                memoriesActivity.m0 = true;
                memoriesActivity.r0(false);
                return;
        }
    }
}
