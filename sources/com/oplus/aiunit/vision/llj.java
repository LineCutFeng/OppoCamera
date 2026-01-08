package com.oplus.aiunit.vision;

import com.oplus.gallery.searchpage.SearchResultFragment;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class llj implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchResultFragment.i f6828a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;

    public /* synthetic */ llj(SearchResultFragment.i iVar, int i, int i2, String str, int i3, int i4, int i5, int i6) {
        this.f6828a = iVar;
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = i6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "[generateResult] mQuery = " + this.f6828a.c + ", type = " + this.b + ", count = " + this.c + ", name = " + this.d + ", coverPersonId = " + this.e + ", coverMemoriesId = " + this.f + ", coverGalleryId = " + this.g + ", albumType = " + this.h;
    }
}
