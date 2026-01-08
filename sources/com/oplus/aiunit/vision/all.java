package com.oplus.aiunit.vision;

import com.oplus.gallery.searchpage.SearchResultFragment;
import com.oplus.gallery.videoeditorpage.video.business.transition.b;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class all implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1982a;
    public final /* synthetic */ Object b;

    public /* synthetic */ all(Object obj, int i) {
        this.f1982a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i;
        int i2 = this.f1982a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return "dealConfigAlbumDir continue " + ((m95) obj);
            case 1:
                SearchResultFragment.i iVar = (SearchResultFragment.i) obj;
                iVar.getClass();
                StringBuilder sb = new StringBuilder("[SearchResultLoader] getPersonGroupId = ");
                ArrayList<CharSequence> arrayList = zjj.f13028a;
                synchronized (zjj.class) {
                    i = zjj.b;
                }
                sb.append(i);
                sb.append(", mQuery = ");
                sb.append(iVar.c);
                return sb.toString();
            default:
                ((b) obj).w.B(false);
                return null;
        }
    }
}
