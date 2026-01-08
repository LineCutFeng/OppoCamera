package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.searchpage.locationsuggestion.LocationSuggestionViewModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class o55 implements o9e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7894a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o55(Object obj, int i) {
        this.f7894a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.o9e
    public final void onContentChanged(a aVar, Uri uri) {
        int i = this.f7894a;
        Object obj = this.b;
        switch (i) {
            case 0:
                p55 p55 = (p55) obj;
                Intrinsics.checkNotNullParameter(p55, "this$0");
                Intrinsics.checkNotNullParameter(aVar, "<anonymous parameter 0>");
                for (Map.Entry entry : p55.d.entrySet()) {
                    ((q9e) entry.getKey()).a(p55.getId());
                }
                return;
            default:
                LocationSuggestionViewModel locationSuggestionViewModel = (LocationSuggestionViewModel) obj;
                Intrinsics.checkNotNullParameter(locationSuggestionViewModel, "this$0");
                Intrinsics.checkNotNullParameter(aVar, "<anonymous parameter 0>");
                locationSuggestionViewModel.D(true);
                return;
        }
    }
}
