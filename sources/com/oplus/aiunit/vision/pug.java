package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoSharedMediaViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoSharedMediaViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSharedMediaViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/sharedmedia/PhotoSharedMediaViewModel$onBind$1$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n1#2:217\n*E\n"})
/* loaded from: classes8.dex */
public final class pug extends Lambda implements Function0<Unit> {
    final /* synthetic */ jj5 $it;
    final /* synthetic */ nug this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pug(jj5 jj5, nug nug) {
        super(0);
        this.$it = jj5;
        this.this$0 = nug;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoItemViewData photoItemViewData;
        Set<fue> set;
        fue fue;
        jj5 jj5 = this.$it;
        if (jj5 != null && (photoItemViewData = jj5.b) != null) {
            nug nug = this.this$0;
            Function1<Integer, qlc> function1 = nug.d;
            int i = photoItemViewData.b;
            qlc invoke = function1.invoke(Integer.valueOf(i));
            if (invoke == null || (fue = invoke.b) == null || (set = SetsKt.setOf(fue)) == null) {
                set = SetsKt.emptySet();
            }
            Intrinsics.checkNotNullParameter(set, "<set-?>");
            nug.e = set;
            vtg vtg = this.this$0.h;
            qlc invoke2 = vtg.b.invoke(Integer.valueOf(i));
            nik nik = null;
            if (invoke2 == null) {
                z2c.a("[changeCurrentIndex] is null for ", i, "PhotoShareAlbumProxy", null);
                invoke2 = null;
            }
            if (invoke2 instanceof nik) {
                nik = (nik) invoke2;
            }
            vtg.f = nik;
        }
    }
}
