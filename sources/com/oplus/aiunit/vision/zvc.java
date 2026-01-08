package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import com.oplus.aiunit.vision.y11;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.viewgallery.ViewGalleryActivity;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MemoriesViewAction.kt */
@SourceDebugExtension({"SMAP\nMemoriesViewAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoriesViewAction.kt\ncom/oplus/gallery/basebiz/viewgallery/viewaction/MemoriesViewAction\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,75:1\n13309#2,2:76\n*S KotlinDebug\n*F\n+ 1 MemoriesViewAction.kt\ncom/oplus/gallery/basebiz/viewgallery/viewaction/MemoriesViewAction\n*L\n46#1:76,2\n*E\n"})
/* loaded from: classes8.dex */
public final class zvc extends fln {
    public final String b = "MemoriesViewAction";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zvc(ViewGalleryActivity viewGalleryActivity, l6b l6b) {
        super(viewGalleryActivity, l6b);
        Intrinsics.checkNotNullParameter(viewGalleryActivity, "activity");
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
    }

    @Override // com.oplus.aiunit.vision.fln
    public final String b() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.fln
    public final boolean d(ka7 ka7, Intent intent) {
        Intrinsics.checkNotNullParameter(ka7, "ensuredIntent");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        int intExtra = intent.getIntExtra("key_memories_set_id", -1);
        intent.getIntExtra("key_memories_type", -1);
        kg8.e(this.b, bic.a("onHandleIntent memoriesId=", intExtra), null);
        BaseActivity baseActivity = this.f4198a;
        if (intExtra > 0) {
            Bundle bundle = new Bundle();
            bundle.putAll(intent.getExtras());
            f(bundle, "router://main/memories_detail_fragment");
            WeakReference weakReference = new WeakReference(baseActivity);
            rkb.f9520a.getClass();
            rkb.c("memory_album_page", weakReference);
        } else {
            f(null, "router://main/memories_album_set_fragment");
            WeakReference weakReference2 = new WeakReference(baseActivity);
            rkb.f9520a.getClass();
            rkb.c("memory_album_set_page", weakReference2);
        }
        kg8.e("MemoriesViewAction", "onHandleIntent, handle by MemoriesViewAction.", null);
        return true;
    }

    @Override // com.oplus.aiunit.vision.fln
    public final void e(l6b l6b) {
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
        for (String str : (String[]) y11.a.G.getValue()) {
            l6b.a(str);
        }
    }
}
